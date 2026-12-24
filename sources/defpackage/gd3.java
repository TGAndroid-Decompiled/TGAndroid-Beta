package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class gd3 implements x93 {
    public final Context a;
    public final ArrayList b;
    public final x93 c;
    public te4 d;
    public iy e;
    public gy2 f;
    public x93 h;
    public hlc n;
    public q93 r;
    public yd9 s;
    public x93 w;

    public gd3(Context context, x93 x93Var) {
        this.a = context.getApplicationContext();
        x93Var.getClass();
        this.c = x93Var;
        this.b = new ArrayList();
    }

    public static void g(x93 x93Var, ufc ufcVar) {
        if (x93Var != null) {
            x93Var.addTransferListener(ufcVar);
        }
    }

    public final void a(x93 x93Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                x93Var.addTransferListener((ufc) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(ufc ufcVar) {
        ufcVar.getClass();
        this.c.addTransferListener(ufcVar);
        this.b.add(ufcVar);
        g(this.d, ufcVar);
        g(this.e, ufcVar);
        g(this.f, ufcVar);
        g(this.h, ufcVar);
        g(this.n, ufcVar);
        g(this.r, ufcVar);
        g(this.s, ufcVar);
    }

    @Override
    public final void close() {
        x93 x93Var = this.w;
        if (x93Var != null) {
            try {
                x93Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        x93 x93Var = this.w;
        if (x93Var == null) {
            return Collections.EMPTY_MAP;
        }
        return x93Var.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        x93 x93Var = this.w;
        if (x93Var == null) {
            return null;
        }
        return x93Var.getUri();
    }

    @Override
    public final long open(da3 da3Var) {
        boolean z;
        x93 x93Var;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        uaf.p(z);
        Uri uri = da3Var.a;
        String scheme = uri.getScheme();
        String str = spc.a;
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
                x93Var = this.e;
                this.w = x93Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    gy2 gy2Var = new gy2(context);
                    this.f = gy2Var;
                    a(gy2Var);
                }
                x93Var = this.f;
                this.w = x93Var;
            } else {
                boolean equals = "rtmp".equals(scheme);
                x93 x93Var2 = this.c;
                if (equals) {
                    x93Var = this.h;
                    if (x93Var == null) {
                        try {
                            x93 x93Var3 = (x93) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.h = x93Var3;
                            a(x93Var3);
                        } catch (ClassNotFoundException unused) {
                            rtd.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            gic.h("Error instantiating RTMP extension", e);
                            return 0L;
                        }
                        x93 x93Var4 = this.h;
                        if (x93Var4 == null) {
                            this.h = x93Var2;
                        } else {
                            x93Var2 = x93Var4;
                        }
                        x93Var = x93Var2;
                    }
                    this.w = x93Var;
                } else if ("udp".equals(scheme)) {
                    if (this.n == null) {
                        hlc hlcVar = new hlc();
                        this.n = hlcVar;
                        a(hlcVar);
                    }
                    x93Var = this.n;
                    this.w = x93Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? ah0Var = new ah0(false);
                        this.r = ah0Var;
                        a(ah0Var);
                    }
                    x93Var = this.r;
                    this.w = x93Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = x93Var2;
                    x93Var = x93Var2;
                } else {
                    if (this.s == null) {
                        yd9 yd9Var = new yd9(context);
                        this.s = yd9Var;
                        a(yd9Var);
                    }
                    x93Var = this.s;
                    this.w = x93Var;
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
                x93Var = this.e;
                this.w = x93Var;
            } else {
                if (this.d == null) {
                    ?? ah0Var2 = new ah0(false);
                    this.d = ah0Var2;
                    a(ah0Var2);
                }
                x93Var = this.d;
                this.w = x93Var;
            }
        }
        return x93Var.open(da3Var);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        x93 x93Var = this.w;
        x93Var.getClass();
        return x93Var.read(bArr, i, i2);
    }
}
