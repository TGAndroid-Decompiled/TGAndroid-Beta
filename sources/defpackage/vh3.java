package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class vh3 implements wc7 {
    public final jq2 a;
    public final sa7 b;
    public ceh c;
    public boolean d;

    public vh3(Context context, qg3 qg3Var) {
        sa7 sa7Var = new sa7(context, (byte) 20);
        ceh cehVar = new ceh((byte) 18);
        this.b = sa7Var;
        this.c = cehVar;
        jq2 jq2Var = new jq2(qg3Var, cehVar);
        this.a = jq2Var;
        if (sa7Var != ((sa7) jq2Var.e)) {
            jq2Var.e = sa7Var;
            ((HashMap) jq2Var.c).clear();
            ((HashMap) jq2Var.d).clear();
        }
    }

    public static wc7 e(Class cls, sa7 sa7Var) {
        try {
            return (wc7) cls.getConstructor(cc3.class).newInstance(sa7Var);
        } catch (Exception e) {
            oga.r(e);
            return null;
        }
    }

    @Override
    public final wc7 a() {
        jq2 jq2Var = this.a;
        synchronized (((qg3) jq2Var.b)) {
        }
        for (wc7 wc7Var : ((HashMap) jq2Var.d).values()) {
            wc7Var.a();
        }
        return this;
    }

    @Override
    public final wc7 b(ceh cehVar) {
        this.c = cehVar;
        jq2 jq2Var = this.a;
        jq2Var.f = cehVar;
        qg3 qg3Var = (qg3) jq2Var.b;
        synchronized (qg3Var) {
            qg3Var.b = cehVar;
        }
        for (wc7 wc7Var : ((HashMap) jq2Var.d).values()) {
            wc7Var.b(cehVar);
        }
        return this;
    }

    @Override
    public final wc7 c() {
        synchronized (((qg3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final kj0 d(l67 l67Var) {
        Uri parse;
        boolean z;
        g67 g67Var;
        d67 d67Var;
        c67 c67Var;
        l67 l67Var2 = l67Var;
        l67Var2.b.getClass();
        String scheme = l67Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(l67Var2.b.b, "application/x-image-uri");
        g67 g67Var2 = l67Var2.b;
        if (!equals) {
            int O = ghe.O(g67Var2.a, g67Var2.b);
            if (l67Var2.b.h != -9223372036854775807L) {
                qg3 qg3Var = (qg3) this.a.b;
                synchronized (qg3Var) {
                    qg3Var.c = true;
                }
                this.a.F();
            }
            try {
                jq2 jq2Var = this.a;
                HashMap hashMap = (HashMap) jq2Var.d;
                wc7 wc7Var = (wc7) hashMap.get(Integer.valueOf(O));
                if (wc7Var == null) {
                    wc7Var = (wc7) jq2Var.p(O).get();
                    wc7Var.b((ceh) jq2Var.f);
                    wc7Var.a();
                    wc7Var.c();
                    hashMap.put(Integer.valueOf(O), wc7Var);
                }
                e67 a = l67Var2.c.a();
                f67 f67Var = l67Var2.c;
                if (f67Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (f67Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (f67Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (f67Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (f67Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                f67 f67Var2 = new f67(a);
                if (!f67Var2.equals(l67Var2.c)) {
                    y57 y57Var = new y57();
                    y57Var.f = l67Var2.e.a();
                    y57Var.b = l67Var2.a;
                    y57Var.k = l67Var2.d;
                    y57Var.l = l67Var2.c.a();
                    y57Var.m = l67Var2.f;
                    g67 g67Var3 = l67Var2.b;
                    if (g67Var3 != null) {
                        y57Var.d = g67Var3.f;
                        y57Var.c = g67Var3.b;
                        y57Var.e = g67Var3.a;
                        y57Var.h = g67Var3.e;
                        y57Var.i = g67Var3.g;
                        d67 d67Var2 = g67Var3.c;
                        if (d67Var2 != null) {
                            ?? obj = new Object();
                            obj.a = d67Var2.a;
                            obj.b = d67Var2.b;
                            obj.c = d67Var2.c;
                            obj.d = d67Var2.d;
                            obj.e = d67Var2.e;
                            obj.f = d67Var2.f;
                            obj.g = d67Var2.g;
                            obj.h = d67Var2.h;
                            c67Var = obj;
                        } else {
                            c67Var = new c67();
                        }
                        y57Var.g = c67Var;
                        y57Var.j = g67Var3.d;
                        y57Var.a = g67Var3.h;
                    }
                    y57Var.l = f67Var2.a();
                    l67Var2 = y57Var.a();
                }
                kj0 d = wc7Var.d(l67Var2);
                t06 t06Var = l67Var2.b.g;
                if (!t06Var.isEmpty()) {
                    kj0[] kj0VarArr = new kj0[t06Var.size() + 1];
                    kj0VarArr[0] = d;
                    for (int i = 0; i < t06Var.size(); i++) {
                        bx4 bx4Var = new bx4();
                        bx4Var.s = vt7.n(((k67) t06Var.get(i)).b);
                        bx4Var.d = ((k67) t06Var.get(i)).c;
                        bx4Var.e = ((k67) t06Var.get(i)).d;
                        bx4Var.f = ((k67) t06Var.get(i)).e;
                        bx4Var.b = ((k67) t06Var.get(i)).f;
                        bx4Var.a = ((k67) t06Var.get(i)).g;
                        cx4 cx4Var = new cx4(bx4Var);
                        eb2 eb2Var = new eb2(this, cx4Var, (byte) 23);
                        sa7 sa7Var = this.b;
                        ha8 ha8Var = new ha8(eb2Var, (byte) 27);
                        t63 t63Var = new t63((byte) 3);
                        ?? obj2 = new Object();
                        if (this.c.t(cx4Var)) {
                            bx4 a2 = cx4Var.a();
                            a2.s = vt7.n("application/x-media3-cues");
                            a2.k = cx4Var.t;
                            a2.T = this.c.V0(cx4Var);
                            cx4Var = new cx4(a2);
                        }
                        cx4 cx4Var2 = cx4Var;
                        int i2 = i + 1;
                        String uri = ((k67) t06Var.get(i)).a.toString();
                        z57 z57Var = new z57();
                        c67 c67Var2 = new c67();
                        List list = Collections.EMPTY_LIST;
                        vv4 vv4Var = t06.b;
                        tq9 tq9Var = tq9.e;
                        e67 e67Var = new e67();
                        h67 h67Var = h67.d;
                        if (uri == null) {
                            parse = null;
                        } else {
                            parse = Uri.parse(uri);
                        }
                        if (c67Var2.b != null && c67Var2.a == null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        i4h.q(z);
                        if (parse != null) {
                            if (c67Var2.a != null) {
                                d67Var = new d67(c67Var2);
                            } else {
                                d67Var = null;
                            }
                            g67Var = new g67(parse, null, d67Var, null, list, null, tq9Var, -9223372036854775807L);
                        } else {
                            g67Var = null;
                        }
                        l67 l67Var3 = new l67("", new a67(z57Var), g67Var, new f67(e67Var), t67.M, h67Var);
                        l67Var3.b.getClass();
                        kj0VarArr[i2] = new sd9(l67Var3, sa7Var, ha8Var, t63Var.q(l67Var3), obj2, 1048576, cx4Var2);
                    }
                    d = new kg7(kj0VarArr);
                }
                boolean z2 = this.d;
                b67 b67Var = l67Var2.e;
                if (b67Var.b != 0 || b67Var.d != Long.MIN_VALUE || b67Var.f) {
                    x94 x94Var = new x94(d);
                    b67 b67Var2 = l67Var2.e;
                    i4h.q(!x94Var.c);
                    x94Var.e = b67Var2.a();
                    i4h.q(!x94Var.c);
                    x94Var.b = z2;
                    x94Var.c = true;
                    d = new wn2(x94Var);
                }
                l67Var2.b.getClass();
                if (l67Var2.b.d == null) {
                    return d;
                }
                rmf.g("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                oga.r(e);
                return null;
            }
        }
        long j = g67Var2.h;
        String str = ghe.a;
        throw null;
    }
}
