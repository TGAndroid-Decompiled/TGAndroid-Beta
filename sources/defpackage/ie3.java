package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class ie3 implements r37 {
    public final rn2 a;
    public final n17 b;
    public mpf c;

    public ie3(Context context, cd3 cd3Var) {
        n17 n17Var = new n17(context, (byte) 20);
        mpf mpfVar = new mpf((byte) 17);
        this.b = n17Var;
        this.c = mpfVar;
        rn2 rn2Var = new rn2(cd3Var, mpfVar);
        this.a = rn2Var;
        if (n17Var != ((n17) rn2Var.e)) {
            rn2Var.e = n17Var;
            ((HashMap) rn2Var.c).clear();
            ((HashMap) rn2Var.d).clear();
        }
    }

    public static r37 e(Class cls, n17 n17Var) {
        try {
            return (r37) cls.getConstructor(e93.class).newInstance(n17Var);
        } catch (Exception e) {
            cqa.k(e);
            return null;
        }
    }

    @Override
    public final r37 a() {
        rn2 rn2Var = this.a;
        synchronized (((cd3) rn2Var.b)) {
        }
        for (r37 r37Var : ((HashMap) rn2Var.d).values()) {
            r37Var.a();
        }
        return this;
    }

    @Override
    public final r37 b() {
        synchronized (((cd3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final r37 c(mpf mpfVar) {
        this.c = mpfVar;
        rn2 rn2Var = this.a;
        rn2Var.f = mpfVar;
        cd3 cd3Var = (cd3) rn2Var.b;
        synchronized (cd3Var) {
            cd3Var.b = mpfVar;
        }
        for (r37 r37Var : ((HashMap) rn2Var.d).values()) {
            r37Var.c(mpfVar);
        }
        return this;
    }

    @Override
    public final ph0 d(cx6 cx6Var) {
        xw6 xw6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        xw6 xw6Var2;
        uw6 uw6Var;
        xw6 xw6Var3;
        long j;
        Uri uri;
        String str;
        ow6 ow6Var;
        String str2;
        boolean z3;
        xw6 xw6Var4;
        uw6 uw6Var2;
        tw6 tw6Var;
        cx6 cx6Var2 = cx6Var;
        cx6Var2.b.getClass();
        String scheme = cx6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(cx6Var2.b.b, "application/x-image-uri");
        xw6 xw6Var5 = cx6Var2.b;
        if (!equals) {
            int M = hic.M(xw6Var5.a, xw6Var5.b);
            if (cx6Var2.b.h != -9223372036854775807L) {
                cd3 cd3Var = (cd3) this.a.b;
                synchronized (cd3Var) {
                    cd3Var.c = true;
                }
                this.a.F();
            }
            try {
                rn2 rn2Var = this.a;
                HashMap hashMap = (HashMap) rn2Var.d;
                r37 r37Var = (r37) hashMap.get(Integer.valueOf(M));
                if (r37Var == null) {
                    r37Var = (r37) rn2Var.s(M).get();
                    r37Var.c((mpf) rn2Var.f);
                    r37Var.a();
                    r37Var.b();
                    hashMap.put(Integer.valueOf(M), r37Var);
                }
                vw6 a = cx6Var2.c.a();
                ww6 ww6Var = cx6Var2.c;
                if (ww6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (ww6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (ww6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (ww6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (ww6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                ww6 ww6Var2 = new ww6(a);
                if (!ww6Var2.equals(cx6Var2.c)) {
                    tw6 tw6Var2 = new tw6();
                    List list = Collections.EMPTY_LIST;
                    hs5 hs5Var = js5.b;
                    js5 js5Var = te9.e;
                    yw6 yw6Var = yw6.d;
                    qw6 a2 = cx6Var2.e.a();
                    String str3 = cx6Var2.a;
                    kx6 kx6Var = cx6Var2.d;
                    cx6Var2.c.a();
                    yw6 yw6Var2 = cx6Var2.f;
                    xw6 xw6Var6 = cx6Var2.b;
                    if (xw6Var6 != null) {
                        String str4 = xw6Var6.f;
                        String str5 = xw6Var6.b;
                        Uri uri2 = xw6Var6.a;
                        list = xw6Var6.e;
                        js5Var = xw6Var6.g;
                        xw6Var3 = null;
                        uw6 uw6Var3 = xw6Var6.c;
                        if (uw6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = uw6Var3.a;
                            obj.b = uw6Var3.b;
                            obj.c = uw6Var3.c;
                            obj.d = uw6Var3.d;
                            obj.e = uw6Var3.e;
                            obj.f = uw6Var3.f;
                            obj.g = uw6Var3.g;
                            obj.h = uw6Var3.h;
                            tw6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            tw6Var = new tw6();
                        }
                        ow6 ow6Var2 = xw6Var6.d;
                        j = xw6Var6.h;
                        tw6Var2 = tw6Var;
                        ow6Var = ow6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        xw6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        ow6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    js5 js5Var2 = js5Var;
                    vw6 a3 = ww6Var2.a();
                    if (tw6Var2.b != null && tw6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    w2f.p(z3);
                    if (uri != null) {
                        if (tw6Var2.a != null) {
                            uw6Var2 = new uw6(tw6Var2);
                        } else {
                            uw6Var2 = xw6Var3;
                        }
                        xw6Var4 = new xw6(uri, str, uw6Var2, ow6Var, list2, str2, js5Var2, j);
                    } else {
                        xw6Var4 = xw6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? rw6Var = new rw6(a2);
                    ww6 ww6Var3 = new ww6(a3);
                    if (kx6Var == null) {
                        kx6Var = kx6.M;
                    }
                    cx6Var2 = new cx6(str6, rw6Var, xw6Var4, ww6Var3, kx6Var, yw6Var2);
                    xw6Var = xw6Var3;
                } else {
                    xw6Var = null;
                    z = true;
                    i = 0;
                }
                ph0 d = r37Var.d(cx6Var2);
                js5 js5Var3 = cx6Var2.b.g;
                if (!js5Var3.isEmpty()) {
                    ph0[] ph0VarArr = new ph0[js5Var3.size() + 1];
                    ph0VarArr[i] = d;
                    for (int i2 = i; i2 < js5Var3.size(); i2++) {
                        cr4 cr4Var = new cr4();
                        cr4Var.s = jk7.n(((bx6) js5Var3.get(i2)).b);
                        cr4Var.d = ((bx6) js5Var3.get(i2)).c;
                        cr4Var.e = ((bx6) js5Var3.get(i2)).d;
                        cr4Var.f = ((bx6) js5Var3.get(i2)).e;
                        cr4Var.b = ((bx6) js5Var3.get(i2)).f;
                        cr4Var.a = ((bx6) js5Var3.get(i2)).g;
                        dr4 dr4Var = new dr4(cr4Var);
                        e92 e92Var = new e92(this, dr4Var, (byte) 22);
                        n17 n17Var = this.b;
                        i48 i48Var = new i48(e92Var, (byte) 21);
                        o17 o17Var = new o17();
                        rdf rdfVar = new rdf((byte) 17);
                        if (this.c.k(dr4Var)) {
                            cr4 a4 = dr4Var.a();
                            a4.s = jk7.n("application/x-media3-cues");
                            a4.k = dr4Var.t;
                            a4.T = this.c.B(dr4Var);
                            dr4Var = new dr4(a4);
                        }
                        dr4 dr4Var2 = dr4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((bx6) js5Var3.get(i2)).a.toString();
                        qw6 qw6Var = new qw6();
                        tw6 tw6Var3 = new tw6();
                        List list3 = Collections.EMPTY_LIST;
                        hs5 hs5Var2 = js5.b;
                        te9 te9Var = te9.e;
                        vw6 vw6Var = new vw6();
                        yw6 yw6Var3 = yw6.d;
                        if (uri3 == null) {
                            parse = xw6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (tw6Var3.b != null && tw6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        w2f.p(z2);
                        if (parse != null) {
                            if (tw6Var3.a != null) {
                                uw6Var = new uw6(tw6Var3);
                            } else {
                                uw6Var = xw6Var;
                            }
                            xw6Var2 = new xw6(parse, null, uw6Var, null, list3, null, te9Var, -9223372036854775807L);
                        } else {
                            xw6Var2 = xw6Var;
                        }
                        cx6 cx6Var3 = new cx6("", new rw6(qw6Var), xw6Var2, new ww6(vw6Var), kx6.M, yw6Var3);
                        cx6Var3.b.getClass();
                        ph0VarArr[i3] = new o19(cx6Var3, n17Var, i48Var, o17Var.H(cx6Var3), rdfVar, 1048576, dr4Var2);
                    }
                    d = new g77(ph0VarArr);
                }
                sw6 sw6Var = cx6Var2.e;
                if (sw6Var.b != 0 || sw6Var.d != Long.MIN_VALUE || sw6Var.f) {
                    dy dyVar = new dy(d);
                    sw6 sw6Var2 = cx6Var2.e;
                    w2f.p(!dyVar.b);
                    dyVar.d = sw6Var2.a();
                    w2f.p(!dyVar.b);
                    dyVar.b = z;
                    d = new dl2(dyVar);
                }
                cx6Var2.b.getClass();
                if (cx6Var2.b.d == null) {
                    return d;
                }
                bmd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                cqa.k(e);
                return null;
            }
        }
        long j2 = xw6Var5.h;
        String str7 = hic.a;
        throw null;
    }
}
