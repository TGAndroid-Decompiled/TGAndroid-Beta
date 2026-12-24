package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class di3 implements ed7 {
    public final rq2 a;
    public final ab7 b;
    public wuf c;
    public boolean d;

    public di3(Context context, yg3 yg3Var) {
        ab7 ab7Var = new ab7(context, (byte) 20);
        wuf wufVar = new wuf((byte) 18);
        this.b = ab7Var;
        this.c = wufVar;
        rq2 rq2Var = new rq2(yg3Var, wufVar);
        this.a = rq2Var;
        if (ab7Var != ((ab7) rq2Var.e)) {
            rq2Var.e = ab7Var;
            ((HashMap) rq2Var.c).clear();
            ((HashMap) rq2Var.d).clear();
        }
    }

    public static ed7 e(Class cls, ab7 ab7Var) {
        try {
            return (ed7) cls.getConstructor(kc3.class).newInstance(ab7Var);
        } catch (Exception e) {
            vga.q(e);
            return null;
        }
    }

    @Override
    public final ed7 a() {
        rq2 rq2Var = this.a;
        synchronized (((yg3) rq2Var.b)) {
        }
        for (ed7 ed7Var : ((HashMap) rq2Var.d).values()) {
            ed7Var.a();
        }
        return this;
    }

    @Override
    public final ed7 b(wuf wufVar) {
        this.c = wufVar;
        rq2 rq2Var = this.a;
        rq2Var.f = wufVar;
        yg3 yg3Var = (yg3) rq2Var.b;
        synchronized (yg3Var) {
            yg3Var.b = wufVar;
        }
        for (ed7 ed7Var : ((HashMap) rq2Var.d).values()) {
            ed7Var.b(wufVar);
        }
        return this;
    }

    @Override
    public final ed7 c() {
        synchronized (((yg3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final nj0 d(s67 s67Var) {
        Uri parse;
        boolean z;
        n67 n67Var;
        k67 k67Var;
        j67 j67Var;
        s67 s67Var2 = s67Var;
        s67Var2.b.getClass();
        String scheme = s67Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(s67Var2.b.b, "application/x-image-uri");
        n67 n67Var2 = s67Var2.b;
        if (!equals) {
            int O = ayc.O(n67Var2.a, n67Var2.b);
            if (s67Var2.b.h != -9223372036854775807L) {
                yg3 yg3Var = (yg3) this.a.b;
                synchronized (yg3Var) {
                    yg3Var.c = true;
                }
                this.a.G();
            }
            try {
                rq2 rq2Var = this.a;
                HashMap hashMap = (HashMap) rq2Var.d;
                ed7 ed7Var = (ed7) hashMap.get(Integer.valueOf(O));
                if (ed7Var == null) {
                    ed7Var = (ed7) rq2Var.s(O).get();
                    ed7Var.b((wuf) rq2Var.f);
                    ed7Var.a();
                    ed7Var.c();
                    hashMap.put(Integer.valueOf(O), ed7Var);
                }
                l67 a = s67Var2.c.a();
                m67 m67Var = s67Var2.c;
                if (m67Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (m67Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (m67Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (m67Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (m67Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                m67 m67Var2 = new m67(a);
                if (!m67Var2.equals(s67Var2.c)) {
                    f67 f67Var = new f67();
                    f67Var.f = s67Var2.e.a();
                    f67Var.b = s67Var2.a;
                    f67Var.k = s67Var2.d;
                    f67Var.l = s67Var2.c.a();
                    f67Var.m = s67Var2.f;
                    n67 n67Var3 = s67Var2.b;
                    if (n67Var3 != null) {
                        f67Var.d = n67Var3.f;
                        f67Var.c = n67Var3.b;
                        f67Var.e = n67Var3.a;
                        f67Var.h = n67Var3.e;
                        f67Var.i = n67Var3.g;
                        k67 k67Var2 = n67Var3.c;
                        if (k67Var2 != null) {
                            ?? obj = new Object();
                            obj.a = k67Var2.a;
                            obj.b = k67Var2.b;
                            obj.c = k67Var2.c;
                            obj.d = k67Var2.d;
                            obj.e = k67Var2.e;
                            obj.f = k67Var2.f;
                            obj.g = k67Var2.g;
                            obj.h = k67Var2.h;
                            j67Var = obj;
                        } else {
                            j67Var = new j67();
                        }
                        f67Var.g = j67Var;
                        f67Var.j = n67Var3.d;
                        f67Var.a = n67Var3.h;
                    }
                    f67Var.l = m67Var2.a();
                    s67Var2 = f67Var.a();
                }
                nj0 d = ed7Var.d(s67Var2);
                b16 b16Var = s67Var2.b.g;
                if (!b16Var.isEmpty()) {
                    nj0[] nj0VarArr = new nj0[b16Var.size() + 1];
                    nj0VarArr[0] = d;
                    for (int i = 0; i < b16Var.size(); i++) {
                        hx4 hx4Var = new hx4();
                        hx4Var.s = zt7.n(((r67) b16Var.get(i)).b);
                        hx4Var.d = ((r67) b16Var.get(i)).c;
                        hx4Var.e = ((r67) b16Var.get(i)).d;
                        hx4Var.f = ((r67) b16Var.get(i)).e;
                        hx4Var.b = ((r67) b16Var.get(i)).f;
                        hx4Var.a = ((r67) b16Var.get(i)).g;
                        ix4 ix4Var = new ix4(hx4Var);
                        lb2 lb2Var = new lb2(this, ix4Var, (byte) 23);
                        ab7 ab7Var = this.b;
                        xc8 xc8Var = new xc8(lb2Var, (byte) 26);
                        b73 b73Var = new b73((byte) 3);
                        ?? obj2 = new Object();
                        if (this.c.t(ix4Var)) {
                            hx4 a2 = ix4Var.a();
                            a2.s = zt7.n("application/x-media3-cues");
                            a2.k = ix4Var.t;
                            a2.T = this.c.W0(ix4Var);
                            ix4Var = new ix4(a2);
                        }
                        ix4 ix4Var2 = ix4Var;
                        int i2 = i + 1;
                        String uri = ((r67) b16Var.get(i)).a.toString();
                        g67 g67Var = new g67();
                        j67 j67Var2 = new j67();
                        List list = Collections.EMPTY_LIST;
                        bw4 bw4Var = b16.b;
                        zq9 zq9Var = zq9.e;
                        l67 l67Var = new l67();
                        o67 o67Var = o67.d;
                        if (uri == null) {
                            parse = null;
                        } else {
                            parse = Uri.parse(uri);
                        }
                        if (j67Var2.b != null && j67Var2.a == null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        alf.q(z);
                        if (parse != null) {
                            if (j67Var2.a != null) {
                                k67Var = new k67(j67Var2);
                            } else {
                                k67Var = null;
                            }
                            n67Var = new n67(parse, null, k67Var, null, list, null, zq9Var, -9223372036854775807L);
                        } else {
                            n67Var = null;
                        }
                        s67 s67Var3 = new s67("", new h67(g67Var), n67Var, new m67(l67Var), a77.M, o67Var);
                        s67Var3.b.getClass();
                        nj0VarArr[i2] = new wd9(s67Var3, ab7Var, xc8Var, b73Var.q(s67Var3), obj2, 1048576, ix4Var2);
                    }
                    d = new tg7(nj0VarArr);
                }
                boolean z2 = this.d;
                i67 i67Var = s67Var2.e;
                if (i67Var.b != 0 || i67Var.d != Long.MIN_VALUE || i67Var.f) {
                    da4 da4Var = new da4(d);
                    i67 i67Var2 = s67Var2.e;
                    alf.q(!da4Var.c);
                    da4Var.e = i67Var2.a();
                    alf.q(!da4Var.c);
                    da4Var.b = z2;
                    da4Var.c = true;
                    d = new eo2(da4Var);
                }
                s67Var2.b.getClass();
                if (s67Var2.b.d == null) {
                    return d;
                }
                j3e.g("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                vga.q(e);
                return null;
            }
        }
        long j = n67Var2.h;
        String str = ayc.a;
        throw null;
    }
}
