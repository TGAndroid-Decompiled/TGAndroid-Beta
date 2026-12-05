package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class ie3 implements c47 {
    public final rn2 a;
    public final y17 b;
    public arf c;

    public ie3(Context context, cd3 cd3Var) {
        y17 y17Var = new y17(context, (byte) 20);
        arf arfVar = new arf((byte) 17);
        this.b = y17Var;
        this.c = arfVar;
        rn2 rn2Var = new rn2(cd3Var, arfVar);
        this.a = rn2Var;
        if (y17Var != ((y17) rn2Var.e)) {
            rn2Var.e = y17Var;
            ((HashMap) rn2Var.c).clear();
            ((HashMap) rn2Var.d).clear();
        }
    }

    public static c47 e(Class cls, y17 y17Var) {
        try {
            return (c47) cls.getConstructor(e93.class).newInstance(y17Var);
        } catch (Exception e) {
            rla.l(e);
            return null;
        }
    }

    @Override
    public final c47 a() {
        rn2 rn2Var = this.a;
        synchronized (((cd3) rn2Var.b)) {
        }
        for (c47 c47Var : ((HashMap) rn2Var.d).values()) {
            c47Var.a();
        }
        return this;
    }

    @Override
    public final c47 b() {
        synchronized (((cd3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final c47 c(arf arfVar) {
        this.c = arfVar;
        rn2 rn2Var = this.a;
        rn2Var.f = arfVar;
        cd3 cd3Var = (cd3) rn2Var.b;
        synchronized (cd3Var) {
            cd3Var.b = arfVar;
        }
        for (c47 c47Var : ((HashMap) rn2Var.d).values()) {
            c47Var.c(arfVar);
        }
        return this;
    }

    @Override
    public final qh0 d(nx6 nx6Var) {
        ix6 ix6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        ix6 ix6Var2;
        fx6 fx6Var;
        ix6 ix6Var3;
        long j;
        Uri uri;
        String str;
        zw6 zw6Var;
        String str2;
        boolean z3;
        ix6 ix6Var4;
        fx6 fx6Var2;
        ex6 ex6Var;
        nx6 nx6Var2 = nx6Var;
        nx6Var2.b.getClass();
        String scheme = nx6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(nx6Var2.b.b, "application/x-image-uri");
        ix6 ix6Var5 = nx6Var2.b;
        if (!equals) {
            int M = wjc.M(ix6Var5.a, ix6Var5.b);
            if (nx6Var2.b.h != -9223372036854775807L) {
                cd3 cd3Var = (cd3) this.a.b;
                synchronized (cd3Var) {
                    cd3Var.c = true;
                }
                this.a.F();
            }
            try {
                rn2 rn2Var = this.a;
                HashMap hashMap = (HashMap) rn2Var.d;
                c47 c47Var = (c47) hashMap.get(Integer.valueOf(M));
                if (c47Var == null) {
                    c47Var = (c47) rn2Var.r(M).get();
                    c47Var.c((arf) rn2Var.f);
                    c47Var.a();
                    c47Var.b();
                    hashMap.put(Integer.valueOf(M), c47Var);
                }
                gx6 a = nx6Var2.c.a();
                hx6 hx6Var = nx6Var2.c;
                if (hx6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (hx6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (hx6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (hx6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (hx6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                hx6 hx6Var2 = new hx6(a);
                if (!hx6Var2.equals(nx6Var2.c)) {
                    ex6 ex6Var2 = new ex6();
                    List list = Collections.EMPTY_LIST;
                    ps5 ps5Var = rs5.b;
                    rs5 rs5Var = yf9.e;
                    jx6 jx6Var = jx6.d;
                    bx6 a2 = nx6Var2.e.a();
                    String str3 = nx6Var2.a;
                    vx6 vx6Var = nx6Var2.d;
                    nx6Var2.c.a();
                    jx6 jx6Var2 = nx6Var2.f;
                    ix6 ix6Var6 = nx6Var2.b;
                    if (ix6Var6 != null) {
                        String str4 = ix6Var6.f;
                        String str5 = ix6Var6.b;
                        Uri uri2 = ix6Var6.a;
                        list = ix6Var6.e;
                        rs5Var = ix6Var6.g;
                        ix6Var3 = null;
                        fx6 fx6Var3 = ix6Var6.c;
                        if (fx6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = fx6Var3.a;
                            obj.b = fx6Var3.b;
                            obj.c = fx6Var3.c;
                            obj.d = fx6Var3.d;
                            obj.e = fx6Var3.e;
                            obj.f = fx6Var3.f;
                            obj.g = fx6Var3.g;
                            obj.h = fx6Var3.h;
                            ex6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            ex6Var = new ex6();
                        }
                        zw6 zw6Var2 = ix6Var6.d;
                        j = ix6Var6.h;
                        ex6Var2 = ex6Var;
                        zw6Var = zw6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        ix6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        zw6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    rs5 rs5Var2 = rs5Var;
                    gx6 a3 = hx6Var2.a();
                    if (ex6Var2.b != null && ex6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    q4f.p(z3);
                    if (uri != null) {
                        if (ex6Var2.a != null) {
                            fx6Var2 = new fx6(ex6Var2);
                        } else {
                            fx6Var2 = ix6Var3;
                        }
                        ix6Var4 = new ix6(uri, str, fx6Var2, zw6Var, list2, str2, rs5Var2, j);
                    } else {
                        ix6Var4 = ix6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? cx6Var = new cx6(a2);
                    hx6 hx6Var3 = new hx6(a3);
                    if (vx6Var == null) {
                        vx6Var = vx6.M;
                    }
                    nx6Var2 = new nx6(str6, cx6Var, ix6Var4, hx6Var3, vx6Var, jx6Var2);
                    ix6Var = ix6Var3;
                } else {
                    ix6Var = null;
                    z = true;
                    i = 0;
                }
                qh0 d = c47Var.d(nx6Var2);
                rs5 rs5Var3 = nx6Var2.b.g;
                if (!rs5Var3.isEmpty()) {
                    qh0[] qh0VarArr = new qh0[rs5Var3.size() + 1];
                    qh0VarArr[i] = d;
                    for (int i2 = i; i2 < rs5Var3.size(); i2++) {
                        lr4 lr4Var = new lr4();
                        lr4Var.s = uk7.n(((mx6) rs5Var3.get(i2)).b);
                        lr4Var.d = ((mx6) rs5Var3.get(i2)).c;
                        lr4Var.e = ((mx6) rs5Var3.get(i2)).d;
                        lr4Var.f = ((mx6) rs5Var3.get(i2)).e;
                        lr4Var.b = ((mx6) rs5Var3.get(i2)).f;
                        lr4Var.a = ((mx6) rs5Var3.get(i2)).g;
                        mr4 mr4Var = new mr4(lr4Var);
                        e92 e92Var = new e92(this, mr4Var, (byte) 22);
                        y17 y17Var = this.b;
                        r58 r58Var = new r58(e92Var, (byte) 21);
                        z17 z17Var = new z17();
                        fff fffVar = new fff((byte) 17);
                        if (this.c.i(mr4Var)) {
                            lr4 a4 = mr4Var.a();
                            a4.s = uk7.n("application/x-media3-cues");
                            a4.k = mr4Var.t;
                            a4.T = this.c.I(mr4Var);
                            mr4Var = new mr4(a4);
                        }
                        mr4 mr4Var2 = mr4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((mx6) rs5Var3.get(i2)).a.toString();
                        bx6 bx6Var = new bx6();
                        ex6 ex6Var3 = new ex6();
                        List list3 = Collections.EMPTY_LIST;
                        ps5 ps5Var2 = rs5.b;
                        yf9 yf9Var = yf9.e;
                        gx6 gx6Var = new gx6();
                        jx6 jx6Var3 = jx6.d;
                        if (uri3 == null) {
                            parse = ix6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (ex6Var3.b != null && ex6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        q4f.p(z2);
                        if (parse != null) {
                            if (ex6Var3.a != null) {
                                fx6Var = new fx6(ex6Var3);
                            } else {
                                fx6Var = ix6Var;
                            }
                            ix6Var2 = new ix6(parse, null, fx6Var, null, list3, null, yf9Var, -9223372036854775807L);
                        } else {
                            ix6Var2 = ix6Var;
                        }
                        nx6 nx6Var3 = new nx6("", new cx6(bx6Var), ix6Var2, new hx6(gx6Var), vx6.M, jx6Var3);
                        nx6Var3.b.getClass();
                        qh0VarArr[i3] = new v29(nx6Var3, y17Var, r58Var, z17Var.H(nx6Var3), fffVar, 1048576, mr4Var2);
                    }
                    d = new r77(qh0VarArr);
                }
                dx6 dx6Var = nx6Var2.e;
                if (dx6Var.b != 0 || dx6Var.d != Long.MIN_VALUE || dx6Var.f) {
                    ey eyVar = new ey(d);
                    dx6 dx6Var2 = nx6Var2.e;
                    q4f.p(!eyVar.b);
                    eyVar.d = dx6Var2.a();
                    q4f.p(!eyVar.b);
                    eyVar.b = z;
                    d = new dl2(eyVar);
                }
                nx6Var2.b.getClass();
                if (nx6Var2.b.d == null) {
                    return d;
                }
                qnd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                rla.l(e);
                return null;
            }
        }
        long j2 = ix6Var5.h;
        String str7 = wjc.a;
        throw null;
    }
}
