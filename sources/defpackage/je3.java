package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class je3 implements s37 {
    public final sn2 a;
    public final o17 b;
    public lpf c;

    public je3(Context context, dd3 dd3Var) {
        o17 o17Var = new o17(context, (byte) 20);
        lpf lpfVar = new lpf((byte) 17);
        this.b = o17Var;
        this.c = lpfVar;
        sn2 sn2Var = new sn2(dd3Var, lpfVar);
        this.a = sn2Var;
        if (o17Var != ((o17) sn2Var.e)) {
            sn2Var.e = o17Var;
            ((HashMap) sn2Var.c).clear();
            ((HashMap) sn2Var.d).clear();
        }
    }

    public static s37 e(Class cls, o17 o17Var) {
        try {
            return (s37) cls.getConstructor(f93.class).newInstance(o17Var);
        } catch (Exception e) {
            cqa.k(e);
            return null;
        }
    }

    @Override
    public final s37 a() {
        sn2 sn2Var = this.a;
        synchronized (((dd3) sn2Var.b)) {
        }
        for (s37 s37Var : ((HashMap) sn2Var.d).values()) {
            s37Var.a();
        }
        return this;
    }

    @Override
    public final s37 b() {
        synchronized (((dd3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final s37 c(lpf lpfVar) {
        this.c = lpfVar;
        sn2 sn2Var = this.a;
        sn2Var.f = lpfVar;
        dd3 dd3Var = (dd3) sn2Var.b;
        synchronized (dd3Var) {
            dd3Var.b = lpfVar;
        }
        for (s37 s37Var : ((HashMap) sn2Var.d).values()) {
            s37Var.c(lpfVar);
        }
        return this;
    }

    @Override
    public final qh0 d(dx6 dx6Var) {
        yw6 yw6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        yw6 yw6Var2;
        vw6 vw6Var;
        yw6 yw6Var3;
        long j;
        Uri uri;
        String str;
        pw6 pw6Var;
        String str2;
        boolean z3;
        yw6 yw6Var4;
        vw6 vw6Var2;
        uw6 uw6Var;
        dx6 dx6Var2 = dx6Var;
        dx6Var2.b.getClass();
        String scheme = dx6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(dx6Var2.b.b, "application/x-image-uri");
        yw6 yw6Var5 = dx6Var2.b;
        if (!equals) {
            int M = hic.M(yw6Var5.a, yw6Var5.b);
            if (dx6Var2.b.h != -9223372036854775807L) {
                dd3 dd3Var = (dd3) this.a.b;
                synchronized (dd3Var) {
                    dd3Var.c = true;
                }
                this.a.F();
            }
            try {
                sn2 sn2Var = this.a;
                HashMap hashMap = (HashMap) sn2Var.d;
                s37 s37Var = (s37) hashMap.get(Integer.valueOf(M));
                if (s37Var == null) {
                    s37Var = (s37) sn2Var.s(M).get();
                    s37Var.c((lpf) sn2Var.f);
                    s37Var.a();
                    s37Var.b();
                    hashMap.put(Integer.valueOf(M), s37Var);
                }
                ww6 a = dx6Var2.c.a();
                xw6 xw6Var = dx6Var2.c;
                if (xw6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (xw6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (xw6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (xw6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (xw6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                xw6 xw6Var2 = new xw6(a);
                if (!xw6Var2.equals(dx6Var2.c)) {
                    uw6 uw6Var2 = new uw6();
                    List list = Collections.EMPTY_LIST;
                    is5 is5Var = ks5.b;
                    ks5 ks5Var = te9.e;
                    zw6 zw6Var = zw6.d;
                    rw6 a2 = dx6Var2.e.a();
                    String str3 = dx6Var2.a;
                    lx6 lx6Var = dx6Var2.d;
                    dx6Var2.c.a();
                    zw6 zw6Var2 = dx6Var2.f;
                    yw6 yw6Var6 = dx6Var2.b;
                    if (yw6Var6 != null) {
                        String str4 = yw6Var6.f;
                        String str5 = yw6Var6.b;
                        Uri uri2 = yw6Var6.a;
                        list = yw6Var6.e;
                        ks5Var = yw6Var6.g;
                        yw6Var3 = null;
                        vw6 vw6Var3 = yw6Var6.c;
                        if (vw6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = vw6Var3.a;
                            obj.b = vw6Var3.b;
                            obj.c = vw6Var3.c;
                            obj.d = vw6Var3.d;
                            obj.e = vw6Var3.e;
                            obj.f = vw6Var3.f;
                            obj.g = vw6Var3.g;
                            obj.h = vw6Var3.h;
                            uw6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            uw6Var = new uw6();
                        }
                        pw6 pw6Var2 = yw6Var6.d;
                        j = yw6Var6.h;
                        uw6Var2 = uw6Var;
                        pw6Var = pw6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        yw6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        pw6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    ks5 ks5Var2 = ks5Var;
                    ww6 a3 = xw6Var2.a();
                    if (uw6Var2.b != null && uw6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    v2f.p(z3);
                    if (uri != null) {
                        if (uw6Var2.a != null) {
                            vw6Var2 = new vw6(uw6Var2);
                        } else {
                            vw6Var2 = yw6Var3;
                        }
                        yw6Var4 = new yw6(uri, str, vw6Var2, pw6Var, list2, str2, ks5Var2, j);
                    } else {
                        yw6Var4 = yw6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? sw6Var = new sw6(a2);
                    xw6 xw6Var3 = new xw6(a3);
                    if (lx6Var == null) {
                        lx6Var = lx6.M;
                    }
                    dx6Var2 = new dx6(str6, sw6Var, yw6Var4, xw6Var3, lx6Var, zw6Var2);
                    yw6Var = yw6Var3;
                } else {
                    yw6Var = null;
                    z = true;
                    i = 0;
                }
                qh0 d = s37Var.d(dx6Var2);
                ks5 ks5Var3 = dx6Var2.b.g;
                if (!ks5Var3.isEmpty()) {
                    qh0[] qh0VarArr = new qh0[ks5Var3.size() + 1];
                    qh0VarArr[i] = d;
                    for (int i2 = i; i2 < ks5Var3.size(); i2++) {
                        dr4 dr4Var = new dr4();
                        dr4Var.s = jk7.n(((cx6) ks5Var3.get(i2)).b);
                        dr4Var.d = ((cx6) ks5Var3.get(i2)).c;
                        dr4Var.e = ((cx6) ks5Var3.get(i2)).d;
                        dr4Var.f = ((cx6) ks5Var3.get(i2)).e;
                        dr4Var.b = ((cx6) ks5Var3.get(i2)).f;
                        dr4Var.a = ((cx6) ks5Var3.get(i2)).g;
                        er4 er4Var = new er4(dr4Var);
                        f92 f92Var = new f92(this, er4Var, (byte) 22);
                        o17 o17Var = this.b;
                        i48 i48Var = new i48(f92Var, (byte) 21);
                        p17 p17Var = new p17();
                        qdf qdfVar = new qdf((byte) 17);
                        if (this.c.k(er4Var)) {
                            dr4 a4 = er4Var.a();
                            a4.s = jk7.n("application/x-media3-cues");
                            a4.k = er4Var.t;
                            a4.T = this.c.B(er4Var);
                            er4Var = new er4(a4);
                        }
                        er4 er4Var2 = er4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((cx6) ks5Var3.get(i2)).a.toString();
                        rw6 rw6Var = new rw6();
                        uw6 uw6Var3 = new uw6();
                        List list3 = Collections.EMPTY_LIST;
                        is5 is5Var2 = ks5.b;
                        te9 te9Var = te9.e;
                        ww6 ww6Var = new ww6();
                        zw6 zw6Var3 = zw6.d;
                        if (uri3 == null) {
                            parse = yw6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (uw6Var3.b != null && uw6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        v2f.p(z2);
                        if (parse != null) {
                            if (uw6Var3.a != null) {
                                vw6Var = new vw6(uw6Var3);
                            } else {
                                vw6Var = yw6Var;
                            }
                            yw6Var2 = new yw6(parse, null, vw6Var, null, list3, null, te9Var, -9223372036854775807L);
                        } else {
                            yw6Var2 = yw6Var;
                        }
                        dx6 dx6Var3 = new dx6("", new sw6(rw6Var), yw6Var2, new xw6(ww6Var), lx6.M, zw6Var3);
                        dx6Var3.b.getClass();
                        qh0VarArr[i3] = new o19(dx6Var3, o17Var, i48Var, p17Var.H(dx6Var3), qdfVar, 1048576, er4Var2);
                    }
                    d = new h77(qh0VarArr);
                }
                tw6 tw6Var = dx6Var2.e;
                if (tw6Var.b != 0 || tw6Var.d != Long.MIN_VALUE || tw6Var.f) {
                    ey eyVar = new ey(d);
                    tw6 tw6Var2 = dx6Var2.e;
                    v2f.p(!eyVar.b);
                    eyVar.d = tw6Var2.a();
                    v2f.p(!eyVar.b);
                    eyVar.b = z;
                    d = new el2(eyVar);
                }
                dx6Var2.b.getClass();
                if (dx6Var2.b.d == null) {
                    return d;
                }
                amd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                cqa.k(e);
                return null;
            }
        }
        long j2 = yw6Var5.h;
        String str7 = hic.a;
        throw null;
    }
}
