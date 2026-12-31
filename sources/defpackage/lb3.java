package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
public final class lb3 implements t73 {
    public final Context a;
    public final ArrayList b;
    public final t73 c;
    public ld4 d;
    public py e;
    public cw2 f;
    public t73 h;
    public jff n;
    public m73 r;
    public x79 s;
    public t73 w;

    public lb3(Context context, t73 t73Var) {
        this.a = context.getApplicationContext();
        t73Var.getClass();
        this.c = t73Var;
        this.b = new ArrayList();
    }

    public static void b(t73 t73Var, l9f l9fVar) {
        if (t73Var != null) {
            t73Var.addTransferListener(l9fVar);
        }
    }

    public final void a(t73 t73Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                t73Var.addTransferListener((l9f) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addTransferListener(l9f l9fVar) {
        l9fVar.getClass();
        this.c.addTransferListener(l9fVar);
        this.b.add(l9fVar);
        b(this.d, l9fVar);
        b(this.e, l9fVar);
        b(this.f, l9fVar);
        b(this.h, l9fVar);
        b(this.n, l9fVar);
        b(this.r, l9fVar);
        b(this.s, l9fVar);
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
        a7i.q(z);
        Uri uri = z73Var.a;
        String scheme = uri.getScheme();
        String str = pjf.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (!isEmpty && !Objects.equals(scheme2, "file")) {
            if ("asset".equals(scheme)) {
                if (this.e == null) {
                    py pyVar = new py(context);
                    this.e = pyVar;
                    a(pyVar);
                }
                t73Var = this.e;
                this.w = t73Var;
            } else if ("content".equals(scheme)) {
                if (this.f == null) {
                    cw2 cw2Var = new cw2(context);
                    this.f = cw2Var;
                    a(cw2Var);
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
                            log.g("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                        } catch (Exception e) {
                            v8f.h("Error instantiating RTMP extension", e);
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
                        jff jffVar = new jff();
                        this.n = jffVar;
                        a(jffVar);
                    }
                    t73Var = this.n;
                    this.w = t73Var;
                } else if ("data".equals(scheme)) {
                    if (this.r == null) {
                        ?? kh0Var = new kh0(false);
                        this.r = kh0Var;
                        a(kh0Var);
                    }
                    t73Var = this.r;
                    this.w = t73Var;
                } else if (!"rawresource".equals(scheme) && !"android.resource".equals(scheme)) {
                    this.w = t73Var2;
                    t73Var = t73Var2;
                } else {
                    if (this.s == null) {
                        x79 x79Var = new x79(context);
                        this.s = x79Var;
                        a(x79Var);
                    }
                    t73Var = this.s;
                    this.w = t73Var;
                }
            }
        } else {
            String path = uri.getPath();
            if (path != null && path.startsWith("/android_asset/")) {
                if (this.e == null) {
                    py pyVar2 = new py(context);
                    this.e = pyVar2;
                    a(pyVar2);
                }
                t73Var = this.e;
                this.w = t73Var;
            } else {
                if (this.d == null) {
                    ?? kh0Var2 = new kh0(false);
                    this.d = kh0Var2;
                    a(kh0Var2);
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
