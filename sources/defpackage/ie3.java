package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class ie3 implements q37 {
    public final rn2 a;
    public final m17 b;
    public lpf c;

    public ie3(Context context, cd3 cd3Var) {
        m17 m17Var = new m17(context, (byte) 20);
        lpf lpfVar = new lpf((byte) 17);
        this.b = m17Var;
        this.c = lpfVar;
        rn2 rn2Var = new rn2(cd3Var, lpfVar);
        this.a = rn2Var;
        if (m17Var != ((m17) rn2Var.e)) {
            rn2Var.e = m17Var;
            ((HashMap) rn2Var.c).clear();
            ((HashMap) rn2Var.d).clear();
        }
    }

    public static q37 e(Class cls, m17 m17Var) {
        try {
            return (q37) cls.getConstructor(e93.class).newInstance(m17Var);
        } catch (Exception e) {
            bqa.k(e);
            return null;
        }
    }

    @Override
    public final q37 a() {
        rn2 rn2Var = this.a;
        synchronized (((cd3) rn2Var.b)) {
        }
        for (q37 q37Var : ((HashMap) rn2Var.d).values()) {
            q37Var.a();
        }
        return this;
    }

    @Override
    public final q37 b() {
        synchronized (((cd3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final q37 c(lpf lpfVar) {
        this.c = lpfVar;
        rn2 rn2Var = this.a;
        rn2Var.f = lpfVar;
        cd3 cd3Var = (cd3) rn2Var.b;
        synchronized (cd3Var) {
            cd3Var.b = lpfVar;
        }
        for (q37 q37Var : ((HashMap) rn2Var.d).values()) {
            q37Var.c(lpfVar);
        }
        return this;
    }

    @Override
    public final ph0 d(bx6 bx6Var) {
        ww6 ww6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        ww6 ww6Var2;
        tw6 tw6Var;
        ww6 ww6Var3;
        long j;
        Uri uri;
        String str;
        nw6 nw6Var;
        String str2;
        boolean z3;
        ww6 ww6Var4;
        tw6 tw6Var2;
        sw6 sw6Var;
        bx6 bx6Var2 = bx6Var;
        bx6Var2.b.getClass();
        String scheme = bx6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(bx6Var2.b.b, "application/x-image-uri");
        ww6 ww6Var5 = bx6Var2.b;
        if (!equals) {
            int M = gic.M(ww6Var5.a, ww6Var5.b);
            if (bx6Var2.b.h != -9223372036854775807L) {
                cd3 cd3Var = (cd3) this.a.b;
                synchronized (cd3Var) {
                    cd3Var.c = true;
                }
                this.a.F();
            }
            try {
                rn2 rn2Var = this.a;
                HashMap hashMap = (HashMap) rn2Var.d;
                q37 q37Var = (q37) hashMap.get(Integer.valueOf(M));
                if (q37Var == null) {
                    q37Var = (q37) rn2Var.s(M).get();
                    q37Var.c((lpf) rn2Var.f);
                    q37Var.a();
                    q37Var.b();
                    hashMap.put(Integer.valueOf(M), q37Var);
                }
                uw6 a = bx6Var2.c.a();
                vw6 vw6Var = bx6Var2.c;
                if (vw6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (vw6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (vw6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (vw6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (vw6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                vw6 vw6Var2 = new vw6(a);
                if (!vw6Var2.equals(bx6Var2.c)) {
                    sw6 sw6Var2 = new sw6();
                    List list = Collections.EMPTY_LIST;
                    gs5 gs5Var = is5.b;
                    is5 is5Var = se9.e;
                    xw6 xw6Var = xw6.d;
                    pw6 a2 = bx6Var2.e.a();
                    String str3 = bx6Var2.a;
                    jx6 jx6Var = bx6Var2.d;
                    bx6Var2.c.a();
                    xw6 xw6Var2 = bx6Var2.f;
                    ww6 ww6Var6 = bx6Var2.b;
                    if (ww6Var6 != null) {
                        String str4 = ww6Var6.f;
                        String str5 = ww6Var6.b;
                        Uri uri2 = ww6Var6.a;
                        list = ww6Var6.e;
                        is5Var = ww6Var6.g;
                        ww6Var3 = null;
                        tw6 tw6Var3 = ww6Var6.c;
                        if (tw6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = tw6Var3.a;
                            obj.b = tw6Var3.b;
                            obj.c = tw6Var3.c;
                            obj.d = tw6Var3.d;
                            obj.e = tw6Var3.e;
                            obj.f = tw6Var3.f;
                            obj.g = tw6Var3.g;
                            obj.h = tw6Var3.h;
                            sw6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            sw6Var = new sw6();
                        }
                        nw6 nw6Var2 = ww6Var6.d;
                        j = ww6Var6.h;
                        sw6Var2 = sw6Var;
                        nw6Var = nw6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        ww6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        nw6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    is5 is5Var2 = is5Var;
                    uw6 a3 = vw6Var2.a();
                    if (sw6Var2.b != null && sw6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    v2f.p(z3);
                    if (uri != null) {
                        if (sw6Var2.a != null) {
                            tw6Var2 = new tw6(sw6Var2);
                        } else {
                            tw6Var2 = ww6Var3;
                        }
                        ww6Var4 = new ww6(uri, str, tw6Var2, nw6Var, list2, str2, is5Var2, j);
                    } else {
                        ww6Var4 = ww6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? qw6Var = new qw6(a2);
                    vw6 vw6Var3 = new vw6(a3);
                    if (jx6Var == null) {
                        jx6Var = jx6.M;
                    }
                    bx6Var2 = new bx6(str6, qw6Var, ww6Var4, vw6Var3, jx6Var, xw6Var2);
                    ww6Var = ww6Var3;
                } else {
                    ww6Var = null;
                    z = true;
                    i = 0;
                }
                ph0 d = q37Var.d(bx6Var2);
                is5 is5Var3 = bx6Var2.b.g;
                if (!is5Var3.isEmpty()) {
                    ph0[] ph0VarArr = new ph0[is5Var3.size() + 1];
                    ph0VarArr[i] = d;
                    for (int i2 = i; i2 < is5Var3.size(); i2++) {
                        br4 br4Var = new br4();
                        br4Var.s = ik7.n(((ax6) is5Var3.get(i2)).b);
                        br4Var.d = ((ax6) is5Var3.get(i2)).c;
                        br4Var.e = ((ax6) is5Var3.get(i2)).d;
                        br4Var.f = ((ax6) is5Var3.get(i2)).e;
                        br4Var.b = ((ax6) is5Var3.get(i2)).f;
                        br4Var.a = ((ax6) is5Var3.get(i2)).g;
                        cr4 cr4Var = new cr4(br4Var);
                        e92 e92Var = new e92(this, cr4Var, (byte) 22);
                        m17 m17Var = this.b;
                        h48 h48Var = new h48(e92Var, (byte) 21);
                        n17 n17Var = new n17();
                        qdf qdfVar = new qdf((byte) 17);
                        if (this.c.k(cr4Var)) {
                            br4 a4 = cr4Var.a();
                            a4.s = ik7.n("application/x-media3-cues");
                            a4.k = cr4Var.t;
                            a4.T = this.c.B(cr4Var);
                            cr4Var = new cr4(a4);
                        }
                        cr4 cr4Var2 = cr4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((ax6) is5Var3.get(i2)).a.toString();
                        pw6 pw6Var = new pw6();
                        sw6 sw6Var3 = new sw6();
                        List list3 = Collections.EMPTY_LIST;
                        gs5 gs5Var2 = is5.b;
                        se9 se9Var = se9.e;
                        uw6 uw6Var = new uw6();
                        xw6 xw6Var3 = xw6.d;
                        if (uri3 == null) {
                            parse = ww6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (sw6Var3.b != null && sw6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        v2f.p(z2);
                        if (parse != null) {
                            if (sw6Var3.a != null) {
                                tw6Var = new tw6(sw6Var3);
                            } else {
                                tw6Var = ww6Var;
                            }
                            ww6Var2 = new ww6(parse, null, tw6Var, null, list3, null, se9Var, -9223372036854775807L);
                        } else {
                            ww6Var2 = ww6Var;
                        }
                        bx6 bx6Var3 = new bx6("", new qw6(pw6Var), ww6Var2, new vw6(uw6Var), jx6.M, xw6Var3);
                        bx6Var3.b.getClass();
                        ph0VarArr[i3] = new n19(bx6Var3, m17Var, h48Var, n17Var.H(bx6Var3), qdfVar, 1048576, cr4Var2);
                    }
                    d = new f77(ph0VarArr);
                }
                rw6 rw6Var = bx6Var2.e;
                if (rw6Var.b != 0 || rw6Var.d != Long.MIN_VALUE || rw6Var.f) {
                    dy dyVar = new dy(d);
                    rw6 rw6Var2 = bx6Var2.e;
                    v2f.p(!dyVar.b);
                    dyVar.d = rw6Var2.a();
                    v2f.p(!dyVar.b);
                    dyVar.b = z;
                    d = new dl2(dyVar);
                }
                bx6Var2.b.getClass();
                if (bx6Var2.b.d == null) {
                    return d;
                }
                amd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                bqa.k(e);
                return null;
            }
        }
        long j2 = ww6Var5.h;
        String str7 = gic.a;
        throw null;
    }
}
