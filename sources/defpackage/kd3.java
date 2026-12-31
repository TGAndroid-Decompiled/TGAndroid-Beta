package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class kd3 implements j37 {
    public final hm2 a;
    public final e17 b;
    public jri c;
    public boolean d;

    public kd3(Context context, fc3 fc3Var) {
        e17 e17Var = new e17(context, (byte) 25);
        jri jriVar = new jri((byte) 18);
        this.b = e17Var;
        this.c = jriVar;
        hm2 hm2Var = new hm2(fc3Var, jriVar);
        this.a = hm2Var;
        if (e17Var != ((e17) hm2Var.e)) {
            hm2Var.e = e17Var;
            ((HashMap) hm2Var.c).clear();
            ((HashMap) hm2Var.d).clear();
        }
    }

    public static j37 e(Class cls, e17 e17Var) {
        try {
            return (j37) cls.getConstructor(r73.class).newInstance(e17Var);
        } catch (Exception e) {
            qba.p(e);
            return null;
        }
    }

    @Override
    public final j37 a() {
        hm2 hm2Var = this.a;
        synchronized (((fc3) hm2Var.b)) {
        }
        for (j37 j37Var : ((HashMap) hm2Var.d).values()) {
            j37Var.a();
        }
        return this;
    }

    @Override
    public final j37 b() {
        synchronized (((fc3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final j37 c(jri jriVar) {
        this.c = jriVar;
        hm2 hm2Var = this.a;
        hm2Var.f = jriVar;
        fc3 fc3Var = (fc3) hm2Var.b;
        synchronized (fc3Var) {
            fc3Var.b = jriVar;
        }
        for (j37 j37Var : ((HashMap) hm2Var.d).values()) {
            j37Var.c(jriVar);
        }
        return this;
    }

    @Override
    public final li0 d(ww6 ww6Var) {
        Uri parse;
        boolean z;
        sw6 sw6Var;
        pw6 pw6Var;
        ow6 ow6Var;
        ww6 ww6Var2 = ww6Var;
        ww6Var2.b.getClass();
        String scheme = ww6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(ww6Var2.b.b, "application/x-image-uri");
        sw6 sw6Var2 = ww6Var2.b;
        if (!equals) {
            int O = pjf.O(sw6Var2.a, sw6Var2.b);
            if (ww6Var2.b.h != -9223372036854775807L) {
                fc3 fc3Var = (fc3) this.a.b;
                synchronized (fc3Var) {
                    fc3Var.c = true;
                }
                this.a.L();
            }
            try {
                hm2 hm2Var = this.a;
                HashMap hashMap = (HashMap) hm2Var.d;
                j37 j37Var = (j37) hashMap.get(Integer.valueOf(O));
                if (j37Var == null) {
                    j37Var = (j37) hm2Var.w(O).get();
                    j37Var.c((jri) hm2Var.f);
                    j37Var.a();
                    j37Var.b();
                    hashMap.put(Integer.valueOf(O), j37Var);
                }
                qw6 a = ww6Var2.c.a();
                rw6 rw6Var = ww6Var2.c;
                if (rw6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (rw6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (rw6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (rw6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (rw6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                rw6 rw6Var2 = new rw6(a);
                if (!rw6Var2.equals(ww6Var2.c)) {
                    kw6 kw6Var = new kw6();
                    kw6Var.f = ww6Var2.e.a();
                    kw6Var.b = ww6Var2.a;
                    kw6Var.k = ww6Var2.d;
                    kw6Var.l = ww6Var2.c.a();
                    kw6Var.m = ww6Var2.f;
                    sw6 sw6Var3 = ww6Var2.b;
                    if (sw6Var3 != null) {
                        kw6Var.d = sw6Var3.f;
                        kw6Var.c = sw6Var3.b;
                        kw6Var.e = sw6Var3.a;
                        kw6Var.h = sw6Var3.e;
                        kw6Var.i = sw6Var3.g;
                        pw6 pw6Var2 = sw6Var3.c;
                        if (pw6Var2 != null) {
                            ?? obj = new Object();
                            obj.a = pw6Var2.a;
                            obj.b = pw6Var2.b;
                            obj.c = pw6Var2.c;
                            obj.d = pw6Var2.d;
                            obj.e = pw6Var2.e;
                            obj.f = pw6Var2.f;
                            obj.g = pw6Var2.g;
                            obj.h = pw6Var2.h;
                            ow6Var = obj;
                        } else {
                            ow6Var = new ow6();
                        }
                        kw6Var.g = ow6Var;
                        kw6Var.j = sw6Var3.d;
                        kw6Var.a = sw6Var3.h;
                    }
                    kw6Var.l = rw6Var2.a();
                    ww6Var2 = kw6Var.a();
                }
                li0 d = j37Var.d(ww6Var2);
                vr5 vr5Var = ww6Var2.b.g;
                if (!vr5Var.isEmpty()) {
                    li0[] li0VarArr = new li0[vr5Var.size() + 1];
                    li0VarArr[0] = d;
                    for (int i = 0; i < vr5Var.size(); i++) {
                        pq4 pq4Var = new pq4();
                        pq4Var.s = rj7.n(((vw6) vr5Var.get(i)).b);
                        pq4Var.d = ((vw6) vr5Var.get(i)).c;
                        pq4Var.e = ((vw6) vr5Var.get(i)).d;
                        pq4Var.f = ((vw6) vr5Var.get(i)).e;
                        pq4Var.b = ((vw6) vr5Var.get(i)).f;
                        pq4Var.a = ((vw6) vr5Var.get(i)).g;
                        qq4 qq4Var = new qq4(pq4Var);
                        y72 y72Var = new y72(this, qq4Var, (byte) 23);
                        e17 e17Var = this.b;
                        s09 s09Var = new s09(y72Var, (byte) 1);
                        oh2 oh2Var = new oh2((byte) 8);
                        ?? obj2 = new Object();
                        if (this.c.l(qq4Var)) {
                            pq4 a2 = qq4Var.a();
                            a2.s = rj7.n("application/x-media3-cues");
                            a2.k = qq4Var.t;
                            a2.T = this.c.C(qq4Var);
                            qq4Var = new qq4(a2);
                        }
                        qq4 qq4Var2 = qq4Var;
                        int i2 = i + 1;
                        String uri = ((vw6) vr5Var.get(i)).a.toString();
                        lw6 lw6Var = new lw6();
                        ow6 ow6Var2 = new ow6();
                        List list = Collections.EMPTY_LIST;
                        mp4 mp4Var = vr5.b;
                        wd9 wd9Var = wd9.e;
                        qw6 qw6Var = new qw6();
                        tw6 tw6Var = tw6.d;
                        if (uri == null) {
                            parse = null;
                        } else {
                            parse = Uri.parse(uri);
                        }
                        if (ow6Var2.b != null && ow6Var2.a == null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        a7i.q(z);
                        if (parse != null) {
                            if (ow6Var2.a != null) {
                                pw6Var = new pw6(ow6Var2);
                            } else {
                                pw6Var = null;
                            }
                            sw6Var = new sw6(parse, null, pw6Var, null, list, null, wd9Var, -9223372036854775807L);
                        } else {
                            sw6Var = null;
                        }
                        ww6 ww6Var3 = new ww6("", new mw6(lw6Var), sw6Var, new rw6(qw6Var), ex6.M, tw6Var);
                        ww6Var3.b.getClass();
                        li0VarArr[i2] = new g19(ww6Var3, e17Var, s09Var, oh2Var.s(ww6Var3), obj2, 1048576, qq4Var2);
                    }
                    d = new s67(li0VarArr);
                }
                boolean z2 = this.d;
                nw6 nw6Var = ww6Var2.e;
                if (nw6Var.b != 0 || nw6Var.d != Long.MIN_VALUE || nw6Var.f) {
                    k44 k44Var = new k44(d);
                    nw6 nw6Var2 = ww6Var2.e;
                    a7i.q(!k44Var.c);
                    k44Var.e = nw6Var2.a();
                    a7i.q(!k44Var.c);
                    k44Var.b = z2;
                    k44Var.c = true;
                    d = new vj2(k44Var);
                }
                ww6Var2.b.getClass();
                if (ww6Var2.b.d == null) {
                    return d;
                }
                log.g("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                qba.p(e);
                return null;
            }
        }
        long j = sw6Var2.h;
        String str = pjf.a;
        throw null;
    }
}
