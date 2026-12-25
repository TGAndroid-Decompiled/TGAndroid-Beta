package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class bi3 implements pc7 {
    public final pq2 a;
    public final la7 b;
    public ntf c;
    public boolean d;

    public bi3(Context context, wg3 wg3Var) {
        la7 la7Var = new la7(context, (byte) 20);
        ntf ntfVar = new ntf((byte) 18);
        this.b = la7Var;
        this.c = ntfVar;
        pq2 pq2Var = new pq2(wg3Var, ntfVar);
        this.a = pq2Var;
        if (la7Var != ((la7) pq2Var.e)) {
            pq2Var.e = la7Var;
            ((HashMap) pq2Var.c).clear();
            ((HashMap) pq2Var.d).clear();
        }
    }

    public static pc7 e(Class cls, la7 la7Var) {
        try {
            return (pc7) cls.getConstructor(ic3.class).newInstance(la7Var);
        } catch (Exception e) {
            wfa.q(e);
            return null;
        }
    }

    @Override
    public final pc7 a() {
        pq2 pq2Var = this.a;
        synchronized (((wg3) pq2Var.b)) {
        }
        for (pc7 pc7Var : ((HashMap) pq2Var.d).values()) {
            pc7Var.a();
        }
        return this;
    }

    @Override
    public final pc7 b(ntf ntfVar) {
        this.c = ntfVar;
        pq2 pq2Var = this.a;
        pq2Var.f = ntfVar;
        wg3 wg3Var = (wg3) pq2Var.b;
        synchronized (wg3Var) {
            wg3Var.b = ntfVar;
        }
        for (pc7 pc7Var : ((HashMap) pq2Var.d).values()) {
            pc7Var.b(ntfVar);
        }
        return this;
    }

    @Override
    public final pc7 c() {
        synchronized (((wg3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final nj0 d(d67 d67Var) {
        Uri parse;
        boolean z;
        y57 y57Var;
        v57 v57Var;
        u57 u57Var;
        d67 d67Var2 = d67Var;
        d67Var2.b.getClass();
        String scheme = d67Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(d67Var2.b.b, "application/x-image-uri");
        y57 y57Var2 = d67Var2.b;
        if (!equals) {
            int O = swc.O(y57Var2.a, y57Var2.b);
            if (d67Var2.b.h != -9223372036854775807L) {
                wg3 wg3Var = (wg3) this.a.b;
                synchronized (wg3Var) {
                    wg3Var.c = true;
                }
                this.a.G();
            }
            try {
                pq2 pq2Var = this.a;
                HashMap hashMap = (HashMap) pq2Var.d;
                pc7 pc7Var = (pc7) hashMap.get(Integer.valueOf(O));
                if (pc7Var == null) {
                    pc7Var = (pc7) pq2Var.s(O).get();
                    pc7Var.b((ntf) pq2Var.f);
                    pc7Var.a();
                    pc7Var.c();
                    hashMap.put(Integer.valueOf(O), pc7Var);
                }
                w57 a = d67Var2.c.a();
                x57 x57Var = d67Var2.c;
                if (x57Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (x57Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (x57Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (x57Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (x57Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                x57 x57Var2 = new x57(a);
                if (!x57Var2.equals(d67Var2.c)) {
                    q57 q57Var = new q57();
                    q57Var.f = d67Var2.e.a();
                    q57Var.b = d67Var2.a;
                    q57Var.k = d67Var2.d;
                    q57Var.l = d67Var2.c.a();
                    q57Var.m = d67Var2.f;
                    y57 y57Var3 = d67Var2.b;
                    if (y57Var3 != null) {
                        q57Var.d = y57Var3.f;
                        q57Var.c = y57Var3.b;
                        q57Var.e = y57Var3.a;
                        q57Var.h = y57Var3.e;
                        q57Var.i = y57Var3.g;
                        v57 v57Var2 = y57Var3.c;
                        if (v57Var2 != null) {
                            ?? obj = new Object();
                            obj.a = v57Var2.a;
                            obj.b = v57Var2.b;
                            obj.c = v57Var2.c;
                            obj.d = v57Var2.d;
                            obj.e = v57Var2.e;
                            obj.f = v57Var2.f;
                            obj.g = v57Var2.g;
                            obj.h = v57Var2.h;
                            u57Var = obj;
                        } else {
                            u57Var = new u57();
                        }
                        q57Var.g = u57Var;
                        q57Var.j = y57Var3.d;
                        q57Var.a = y57Var3.h;
                    }
                    q57Var.l = x57Var2.a();
                    d67Var2 = q57Var.a();
                }
                nj0 d = pc7Var.d(d67Var2);
                x06 x06Var = d67Var2.b.g;
                if (!x06Var.isEmpty()) {
                    nj0[] nj0VarArr = new nj0[x06Var.size() + 1];
                    nj0VarArr[0] = d;
                    for (int i = 0; i < x06Var.size(); i++) {
                        fx4 fx4Var = new fx4();
                        fx4Var.s = lt7.n(((c67) x06Var.get(i)).b);
                        fx4Var.d = ((c67) x06Var.get(i)).c;
                        fx4Var.e = ((c67) x06Var.get(i)).d;
                        fx4Var.f = ((c67) x06Var.get(i)).e;
                        fx4Var.b = ((c67) x06Var.get(i)).f;
                        fx4Var.a = ((c67) x06Var.get(i)).g;
                        gx4 gx4Var = new gx4(fx4Var);
                        jb2 jb2Var = new jb2(this, gx4Var, (byte) 23);
                        la7 la7Var = this.b;
                        dc8 dc8Var = new dc8(jb2Var, (byte) 25);
                        z63 z63Var = new z63((byte) 3);
                        ?? obj2 = new Object();
                        if (this.c.t(gx4Var)) {
                            fx4 a2 = gx4Var.a();
                            a2.s = lt7.n("application/x-media3-cues");
                            a2.k = gx4Var.t;
                            a2.T = this.c.V0(gx4Var);
                            gx4Var = new gx4(a2);
                        }
                        gx4 gx4Var2 = gx4Var;
                        int i2 = i + 1;
                        String uri = ((c67) x06Var.get(i)).a.toString();
                        r57 r57Var = new r57();
                        u57 u57Var2 = new u57();
                        List list = Collections.EMPTY_LIST;
                        zv4 zv4Var = x06.b;
                        zp9 zp9Var = zp9.e;
                        w57 w57Var = new w57();
                        z57 z57Var = z57.d;
                        if (uri == null) {
                            parse = null;
                        } else {
                            parse = Uri.parse(uri);
                        }
                        if (u57Var2.b != null && u57Var2.a == null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        tjf.q(z);
                        if (parse != null) {
                            if (u57Var2.a != null) {
                                v57Var = new v57(u57Var2);
                            } else {
                                v57Var = null;
                            }
                            y57Var = new y57(parse, null, v57Var, null, list, null, zp9Var, -9223372036854775807L);
                        } else {
                            y57Var = null;
                        }
                        d67 d67Var3 = new d67("", new s57(r57Var), y57Var, new x57(w57Var), l67.M, z57Var);
                        d67Var3.b.getClass();
                        nj0VarArr[i2] = new wc9(d67Var3, la7Var, dc8Var, z63Var.q(d67Var3), obj2, 1048576, gx4Var2);
                    }
                    d = new eg7(nj0VarArr);
                }
                boolean z2 = this.d;
                t57 t57Var = d67Var2.e;
                if (t57Var.b != 0 || t57Var.d != Long.MIN_VALUE || t57Var.f) {
                    ba4 ba4Var = new ba4(d);
                    t57 t57Var2 = d67Var2.e;
                    tjf.q(!ba4Var.c);
                    ba4Var.e = t57Var2.a();
                    tjf.q(!ba4Var.c);
                    ba4Var.b = z2;
                    ba4Var.c = true;
                    d = new co2(ba4Var);
                }
                d67Var2.b.getClass();
                if (d67Var2.b.d == null) {
                    return d;
                }
                b2e.g("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                wfa.q(e);
                return null;
            }
        }
        long j = y57Var2.h;
        String str = swc.a;
        throw null;
    }
}
