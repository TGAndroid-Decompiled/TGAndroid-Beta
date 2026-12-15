package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class ld3 implements ca3 {
    public final Context a;
    public final ArrayList b;
    public final ca3 c;
    public te4 d;
    public iy e;
    public jy2 f;
    public ca3 h;
    public iic n;
    public v93 r;
    public wb9 s;
    public ca3 w;

    public ld3(Context context, ca3 ca3Var) {
        this.a = context.getApplicationContext();
        ca3Var.getClass();
        this.c = ca3Var;
        this.b = new ArrayList();
    }

    public static void c(ca3 ca3Var, ucc uccVar) {
        if (ca3Var != null) {
            ca3Var.addTransferListener(uccVar);
        }
    }

    public final void a(ca3 ca3Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ca3Var.addTransferListener((ucc) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(ucc uccVar) {
        uccVar.getClass();
        this.c.addTransferListener(uccVar);
        this.b.add(uccVar);
        c(this.d, uccVar);
        c(this.e, uccVar);
        c(this.f, uccVar);
        c(this.h, uccVar);
        c(this.n, uccVar);
        c(this.r, uccVar);
        c(this.s, uccVar);
    }

    @Override
    public final void close() {
        ca3 ca3Var = this.w;
        if (ca3Var != null) {
            try {
                ca3Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        ca3 ca3Var = this.w;
        if (ca3Var == null) {
            return Collections.EMPTY_MAP;
        }
        return ca3Var.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        ca3 ca3Var = this.w;
        if (ca3Var == null) {
            return null;
        }
        return ca3Var.getUri();
    }

    @Override
    public final long open(ia3 ia3Var) {
        boolean z;
        ca3 ca3Var;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        a7f.p(z);
        Uri uri = ia3Var.a;
        String scheme = uri.getScheme();
        String str = gmc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (!isEmpty && !Objects.equals(scheme2, "file")) {
            if ("asset".equals(scheme)) {
                if (this.e == null) {
                    iy iyVar = new iy(context);
                    this.e = iyVar;
                    a(iyVar);
                }
                ca3Var = this.e;
                this.w = ca3Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    jy2 jy2Var = new jy2(context);
                    this.f = jy2Var;
                    a(jy2Var);
                }
                ca3Var = this.f;
                this.w = ca3Var;
            } else {
                boolean equals = "rtmp".equals(scheme);
                ca3 ca3Var2 = this.c;
                if (equals) {
                    ca3Var = this.h;
                    if (ca3Var == null) {
                        try {
                            ca3 ca3Var3 = (ca3) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.h = ca3Var3;
                            a(ca3Var3);
                        } catch (ClassNotFoundException unused) {
                            zpd.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            gfc.h("Error instantiating RTMP extension", e);
                            return 0L;
                        }
                        ca3 ca3Var4 = this.h;
                        if (ca3Var4 == null) {
                            this.h = ca3Var2;
                        } else {
                            ca3Var2 = ca3Var4;
                        }
                        ca3Var = ca3Var2;
                    }
                    this.w = ca3Var;
                } else if ("udp".equals(scheme)) {
                    if (this.n == null) {
                        iic iicVar = new iic();
                        this.n = iicVar;
                        a(iicVar);
                    }
                    ca3Var = this.n;
                    this.w = ca3Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? ah0Var = new ah0(false);
                        this.r = ah0Var;
                        a(ah0Var);
                    }
                    ca3Var = this.r;
                    this.w = ca3Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = ca3Var2;
                    ca3Var = ca3Var2;
                } else {
                    if (this.s == null) {
                        wb9 wb9Var = new wb9(context);
                        this.s = wb9Var;
                        a(wb9Var);
                    }
                    ca3Var = this.s;
                    this.w = ca3Var;
                }
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    iy iyVar2 = new iy(context);
                    this.e = iyVar2;
                    a(iyVar2);
                }
                ca3Var = this.e;
                this.w = ca3Var;
            } else {
                if (this.d == null) {
                    ?? ah0Var2 = new ah0(false);
                    this.d = ah0Var2;
                    a(ah0Var2);
                }
                ca3Var = this.d;
                this.w = ca3Var;
            }
        }
        return ca3Var.open(ia3Var);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        ca3 ca3Var = this.w;
        ca3Var.getClass();
        return ca3Var.read(bArr, i, i2);
    }
}
