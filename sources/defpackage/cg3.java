package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class cg3 implements kc3 {
    public final Context a;
    public final ArrayList b;
    public final kc3 c;
    public lj4 d;
    public kz e;
    public p03 f;
    public kc3 h;
    public hsc n;
    public dc3 r;
    public sj9 s;
    public kc3 w;

    public cg3(Context context, kc3 kc3Var) {
        this.a = context.getApplicationContext();
        kc3Var.getClass();
        this.c = kc3Var;
        this.b = new ArrayList();
    }

    public static void b(kc3 kc3Var, kmc kmcVar) {
        if (kc3Var != null) {
            kc3Var.addTransferListener(kmcVar);
        }
    }

    public final void a(kc3 kc3Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                kc3Var.addTransferListener((kmc) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(kmc kmcVar) {
        kmcVar.getClass();
        this.c.addTransferListener(kmcVar);
        this.b.add(kmcVar);
        b(this.d, kmcVar);
        b(this.e, kmcVar);
        b(this.f, kmcVar);
        b(this.h, kmcVar);
        b(this.n, kmcVar);
        b(this.r, kmcVar);
        b(this.s, kmcVar);
    }

    @Override
    public final void close() {
        kc3 kc3Var = this.w;
        if (kc3Var != null) {
            try {
                kc3Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        kc3 kc3Var = this.w;
        if (kc3Var == null) {
            return Collections.EMPTY_MAP;
        }
        return kc3Var.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        kc3 kc3Var = this.w;
        if (kc3Var == null) {
            return null;
        }
        return kc3Var.getUri();
    }

    @Override
    public final long open(qc3 qc3Var) {
        boolean z;
        kc3 kc3Var;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        Uri uri = qc3Var.a;
        String scheme = uri.getScheme();
        String str = swc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (!isEmpty && !Objects.equals(scheme2, "file")) {
            if ("asset".equals(scheme)) {
                if (this.e == null) {
                    kz kzVar = new kz(context);
                    this.e = kzVar;
                    a(kzVar);
                }
                kc3Var = this.e;
                this.w = kc3Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    p03 p03Var = new p03(context);
                    this.f = p03Var;
                    a(p03Var);
                }
                kc3Var = this.f;
                this.w = kc3Var;
            } else {
                boolean equals = "rtmp".equals(scheme);
                kc3 kc3Var2 = this.c;
                if (equals) {
                    kc3Var = this.h;
                    if (kc3Var == null) {
                        try {
                            kc3 kc3Var3 = (kc3) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.h = kc3Var3;
                            a(kc3Var3);
                        } catch (ClassNotFoundException unused) {
                            b2e.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            qac.h("Error instantiating RTMP extension", e);
                            return 0L;
                        }
                        kc3 kc3Var4 = this.h;
                        if (kc3Var4 == null) {
                            this.h = kc3Var2;
                        } else {
                            kc3Var2 = kc3Var4;
                        }
                        kc3Var = kc3Var2;
                    }
                    this.w = kc3Var;
                } else if ("udp".equals(scheme)) {
                    if (this.n == null) {
                        hsc hscVar = new hsc();
                        this.n = hscVar;
                        a(hscVar);
                    }
                    kc3Var = this.n;
                    this.w = kc3Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? mi0Var = new mi0(false);
                        this.r = mi0Var;
                        a(mi0Var);
                    }
                    kc3Var = this.r;
                    this.w = kc3Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = kc3Var2;
                    kc3Var = kc3Var2;
                } else {
                    if (this.s == null) {
                        sj9 sj9Var = new sj9(context);
                        this.s = sj9Var;
                        a(sj9Var);
                    }
                    kc3Var = this.s;
                    this.w = kc3Var;
                }
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    kz kzVar2 = new kz(context);
                    this.e = kzVar2;
                    a(kzVar2);
                }
                kc3Var = this.e;
                this.w = kc3Var;
            } else {
                if (this.d == null) {
                    ?? mi0Var2 = new mi0(false);
                    this.d = mi0Var2;
                    a(mi0Var2);
                }
                kc3Var = this.d;
                this.w = kc3Var;
            }
        }
        return kc3Var.open(qc3Var);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        kc3 kc3Var = this.w;
        kc3Var.getClass();
        return kc3Var.read(bArr, i, i2);
    }
}
