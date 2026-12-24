package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class eg3 implements mc3 {
    public final Context a;
    public final ArrayList b;
    public final mc3 c;
    public nj4 d;
    public kz e;
    public r03 f;
    public mc3 h;
    public qtc n;
    public fc3 r;
    public tk9 s;
    public mc3 w;

    public eg3(Context context, mc3 mc3Var) {
        this.a = context.getApplicationContext();
        mc3Var.getClass();
        this.c = mc3Var;
        this.b = new ArrayList();
    }

    public static void b(mc3 mc3Var, snc sncVar) {
        if (mc3Var != null) {
            mc3Var.addTransferListener(sncVar);
        }
    }

    public final void a(mc3 mc3Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                mc3Var.addTransferListener((snc) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(snc sncVar) {
        sncVar.getClass();
        this.c.addTransferListener(sncVar);
        this.b.add(sncVar);
        b(this.d, sncVar);
        b(this.e, sncVar);
        b(this.f, sncVar);
        b(this.h, sncVar);
        b(this.n, sncVar);
        b(this.r, sncVar);
        b(this.s, sncVar);
    }

    @Override
    public final void close() {
        mc3 mc3Var = this.w;
        if (mc3Var != null) {
            try {
                mc3Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        mc3 mc3Var = this.w;
        if (mc3Var == null) {
            return Collections.EMPTY_MAP;
        }
        return mc3Var.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        mc3 mc3Var = this.w;
        if (mc3Var == null) {
            return null;
        }
        return mc3Var.getUri();
    }

    @Override
    public final long open(sc3 sc3Var) {
        boolean z;
        mc3 mc3Var;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        Uri uri = sc3Var.a;
        String scheme = uri.getScheme();
        String str = ayc.a;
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
                mc3Var = this.e;
                this.w = mc3Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    r03 r03Var = new r03(context);
                    this.f = r03Var;
                    a(r03Var);
                }
                mc3Var = this.f;
                this.w = mc3Var;
            } else {
                boolean equals = "rtmp".equals(scheme);
                mc3 mc3Var2 = this.c;
                if (equals) {
                    mc3Var = this.h;
                    if (mc3Var == null) {
                        try {
                            mc3 mc3Var3 = (mc3) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.h = mc3Var3;
                            a(mc3Var3);
                        } catch (ClassNotFoundException unused) {
                            j3e.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            w5c.i("Error instantiating RTMP extension", e);
                            return 0L;
                        }
                        mc3 mc3Var4 = this.h;
                        if (mc3Var4 == null) {
                            this.h = mc3Var2;
                        } else {
                            mc3Var2 = mc3Var4;
                        }
                        mc3Var = mc3Var2;
                    }
                    this.w = mc3Var;
                } else if ("udp".equals(scheme)) {
                    if (this.n == null) {
                        qtc qtcVar = new qtc();
                        this.n = qtcVar;
                        a(qtcVar);
                    }
                    mc3Var = this.n;
                    this.w = mc3Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? mi0Var = new mi0(false);
                        this.r = mi0Var;
                        a(mi0Var);
                    }
                    mc3Var = this.r;
                    this.w = mc3Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = mc3Var2;
                    mc3Var = mc3Var2;
                } else {
                    if (this.s == null) {
                        tk9 tk9Var = new tk9(context);
                        this.s = tk9Var;
                        a(tk9Var);
                    }
                    mc3Var = this.s;
                    this.w = mc3Var;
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
                mc3Var = this.e;
                this.w = mc3Var;
            } else {
                if (this.d == null) {
                    ?? mi0Var2 = new mi0(false);
                    this.d = mi0Var2;
                    a(mi0Var2);
                }
                mc3Var = this.d;
                this.w = mc3Var;
            }
        }
        return mc3Var.open(sc3Var);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        mc3 mc3Var = this.w;
        mc3Var.getClass();
        return mc3Var.read(bArr, i, i2);
    }
}
