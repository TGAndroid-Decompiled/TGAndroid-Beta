package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class cb3 implements t73 {
    public final Context a;
    public final ArrayList b;
    public final t73 c;
    public yb4 d;
    public kx e;
    public ew2 f;
    public t73 h;
    public jcc n;
    public m73 r;
    public l69 s;
    public t73 w;

    public cb3(Context context, t73 t73Var) {
        this.a = context.getApplicationContext();
        t73Var.getClass();
        this.c = t73Var;
        this.b = new ArrayList();
    }

    public static void f(t73 t73Var, t6c t6cVar) {
        if (t73Var != null) {
            t73Var.addTransferListener(t6cVar);
        }
    }

    public final void a(t73 t73Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                t73Var.addTransferListener((t6c) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(t6c t6cVar) {
        t6cVar.getClass();
        this.c.addTransferListener(t6cVar);
        this.b.add(t6cVar);
        f(this.d, t6cVar);
        f(this.e, t6cVar);
        f(this.f, t6cVar);
        f(this.h, t6cVar);
        f(this.n, t6cVar);
        f(this.r, t6cVar);
        f(this.s, t6cVar);
    }

    @Override
    public final void close() {
        t73 t73Var = this.w;
        if (t73Var != null) {
            try {
                t73Var.close();
            } finally {
                this.w = null;
            }
        }
    }

    @Override
    public final Map getResponseHeaders() {
        t73 t73Var = this.w;
        if (t73Var == null) {
            return Collections.EMPTY_MAP;
        }
        return t73Var.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        t73 t73Var = this.w;
        if (t73Var == null) {
            return null;
        }
        return t73Var.getUri();
    }

    @Override
    public final long open(z73 z73Var) {
        boolean z;
        t73 t73Var;
        if (this.w == null) {
            z = true;
        } else {
            z = false;
        }
        u0f.p(z);
        Uri uri = z73Var.a;
        String scheme = uri.getScheme();
        String str = egc.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (!isEmpty && !Objects.equals(scheme2, "file")) {
            if ("asset".equals(scheme)) {
                if (this.e == null) {
                    kx kxVar = new kx(context);
                    this.e = kxVar;
                    a(kxVar);
                }
                t73Var = this.e;
                this.w = t73Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    ew2 ew2Var = new ew2(context);
                    this.f = ew2Var;
                    a(ew2Var);
                }
                t73Var = this.f;
                this.w = t73Var;
            } else {
                boolean equals = "rtmp".equals(scheme);
                t73 t73Var2 = this.c;
                if (equals) {
                    t73Var = this.h;
                    if (t73Var == null) {
                        try {
                            t73 t73Var3 = (t73) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                            this.h = t73Var3;
                            a(t73Var3);
                        } catch (ClassNotFoundException unused) {
                            xjd.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            fhc.g("Error instantiating RTMP extension", e);
                            return 0L;
                        }
                        t73 t73Var4 = this.h;
                        if (t73Var4 == null) {
                            this.h = t73Var2;
                        } else {
                            t73Var2 = t73Var4;
                        }
                        t73Var = t73Var2;
                    }
                    this.w = t73Var;
                } else if ("udp".equals(scheme)) {
                    if (this.n == null) {
                        jcc jccVar = new jcc();
                        this.n = jccVar;
                        a(jccVar);
                    }
                    t73Var = this.n;
                    this.w = t73Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? sf0Var = new sf0(false);
                        this.r = sf0Var;
                        a(sf0Var);
                    }
                    t73Var = this.r;
                    this.w = t73Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = t73Var2;
                    t73Var = t73Var2;
                } else {
                    if (this.s == null) {
                        l69 l69Var = new l69(context);
                        this.s = l69Var;
                        a(l69Var);
                    }
                    t73Var = this.s;
                    this.w = t73Var;
                }
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    kx kxVar2 = new kx(context);
                    this.e = kxVar2;
                    a(kxVar2);
                }
                t73Var = this.e;
                this.w = t73Var;
            } else {
                if (this.d == null) {
                    ?? sf0Var2 = new sf0(false);
                    this.d = sf0Var2;
                    a(sf0Var2);
                }
                t73Var = this.d;
                this.w = t73Var;
            }
        }
        return t73Var.open(z73Var);
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        t73 t73Var = this.w;
        t73Var.getClass();
        return t73Var.read(bArr, i, i2);
    }
}
