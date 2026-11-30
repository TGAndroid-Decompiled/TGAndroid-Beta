package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class vc3 implements z17 {
    public final km2 a;
    public final uh2 b;
    public jnf c;

    public vc3(Context context, pb3 pb3Var) {
        uh2 uh2Var = new uh2(context);
        jnf jnfVar = new jnf((byte) 17);
        this.b = uh2Var;
        this.c = jnfVar;
        km2 km2Var = new km2(pb3Var, jnfVar);
        this.a = km2Var;
        if (uh2Var != ((uh2) km2Var.e)) {
            km2Var.e = uh2Var;
            ((HashMap) km2Var.c).clear();
            ((HashMap) km2Var.d).clear();
        }
    }

    public static z17 e(Class cls, uh2 uh2Var) {
        try {
            return (z17) cls.getConstructor(r73.class).newInstance(uh2Var);
        } catch (Exception e) {
            qja.k(e);
            return null;
        }
    }

    @Override
    public final z17 a() {
        km2 km2Var = this.a;
        synchronized (((pb3) km2Var.b)) {
        }
        for (z17 z17Var : ((HashMap) km2Var.d).values()) {
            z17Var.a();
        }
        return this;
    }

    @Override
    public final z17 b() {
        synchronized (((pb3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final z17 c(jnf jnfVar) {
        this.c = jnfVar;
        km2 km2Var = this.a;
        km2Var.f = jnfVar;
        pb3 pb3Var = (pb3) km2Var.b;
        synchronized (pb3Var) {
            pb3Var.b = jnfVar;
        }
        for (z17 z17Var : ((HashMap) km2Var.d).values()) {
            z17Var.c(jnfVar);
        }
        return this;
    }

    @Override
    public final rg0 d(lv6 lv6Var) {
        gv6 gv6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        gv6 gv6Var2;
        dv6 dv6Var;
        gv6 gv6Var3;
        long j;
        Uri uri;
        String str;
        xu6 xu6Var;
        String str2;
        boolean z3;
        gv6 gv6Var4;
        dv6 dv6Var2;
        cv6 cv6Var;
        lv6 lv6Var2 = lv6Var;
        lv6Var2.b.getClass();
        String scheme = lv6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(lv6Var2.b.b, "application/x-image-uri");
        gv6 gv6Var5 = lv6Var2.b;
        if (!equals) {
            int M = egc.M(gv6Var5.a, gv6Var5.b);
            if (lv6Var2.b.h != -9223372036854775807L) {
                pb3 pb3Var = (pb3) this.a.b;
                synchronized (pb3Var) {
                    pb3Var.c = true;
                }
                this.a.F();
            }
            try {
                km2 km2Var = this.a;
                HashMap hashMap = (HashMap) km2Var.d;
                z17 z17Var = (z17) hashMap.get(Integer.valueOf(M));
                if (z17Var == null) {
                    z17Var = (z17) km2Var.s(M).get();
                    z17Var.c((jnf) km2Var.f);
                    z17Var.a();
                    z17Var.b();
                    hashMap.put(Integer.valueOf(M), z17Var);
                }
                ev6 a = lv6Var2.c.a();
                fv6 fv6Var = lv6Var2.c;
                if (fv6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (fv6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (fv6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (fv6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (fv6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                fv6 fv6Var2 = new fv6(a);
                if (!fv6Var2.equals(lv6Var2.c)) {
                    cv6 cv6Var2 = new cv6();
                    List list = Collections.EMPTY_LIST;
                    qq5 qq5Var = sq5.b;
                    sq5 sq5Var = yc9.e;
                    hv6 hv6Var = hv6.d;
                    zu6 a2 = lv6Var2.e.a();
                    String str3 = lv6Var2.a;
                    tv6 tv6Var = lv6Var2.d;
                    lv6Var2.c.a();
                    hv6 hv6Var2 = lv6Var2.f;
                    gv6 gv6Var6 = lv6Var2.b;
                    if (gv6Var6 != null) {
                        String str4 = gv6Var6.f;
                        String str5 = gv6Var6.b;
                        Uri uri2 = gv6Var6.a;
                        list = gv6Var6.e;
                        sq5Var = gv6Var6.g;
                        gv6Var3 = null;
                        dv6 dv6Var3 = gv6Var6.c;
                        if (dv6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = dv6Var3.a;
                            obj.b = dv6Var3.b;
                            obj.c = dv6Var3.c;
                            obj.d = dv6Var3.d;
                            obj.e = dv6Var3.e;
                            obj.f = dv6Var3.f;
                            obj.g = dv6Var3.g;
                            obj.h = dv6Var3.h;
                            cv6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            cv6Var = new cv6();
                        }
                        xu6 xu6Var2 = gv6Var6.d;
                        j = gv6Var6.h;
                        cv6Var2 = cv6Var;
                        xu6Var = xu6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        gv6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        xu6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    sq5 sq5Var2 = sq5Var;
                    ev6 a3 = fv6Var2.a();
                    if (cv6Var2.b != null && cv6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    u0f.p(z3);
                    if (uri != null) {
                        if (cv6Var2.a != null) {
                            dv6Var2 = new dv6(cv6Var2);
                        } else {
                            dv6Var2 = gv6Var3;
                        }
                        gv6Var4 = new gv6(uri, str, dv6Var2, xu6Var, list2, str2, sq5Var2, j);
                    } else {
                        gv6Var4 = gv6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? av6Var = new av6(a2);
                    fv6 fv6Var3 = new fv6(a3);
                    if (tv6Var == null) {
                        tv6Var = tv6.M;
                    }
                    lv6Var2 = new lv6(str6, av6Var, gv6Var4, fv6Var3, tv6Var, hv6Var2);
                    gv6Var = gv6Var3;
                } else {
                    gv6Var = null;
                    z = true;
                    i = 0;
                }
                rg0 d = z17Var.d(lv6Var2);
                sq5 sq5Var3 = lv6Var2.b.g;
                if (!sq5Var3.isEmpty()) {
                    rg0[] rg0VarArr = new rg0[sq5Var3.size() + 1];
                    rg0VarArr[i] = d;
                    for (int i2 = i; i2 < sq5Var3.size(); i2++) {
                        mp4 mp4Var = new mp4();
                        mp4Var.s = oi7.n(((kv6) sq5Var3.get(i2)).b);
                        mp4Var.d = ((kv6) sq5Var3.get(i2)).c;
                        mp4Var.e = ((kv6) sq5Var3.get(i2)).d;
                        mp4Var.f = ((kv6) sq5Var3.get(i2)).e;
                        mp4Var.b = ((kv6) sq5Var3.get(i2)).f;
                        mp4Var.a = ((kv6) sq5Var3.get(i2)).g;
                        np4 np4Var = new np4(mp4Var);
                        x72 x72Var = new x72(this, np4Var, (byte) 22);
                        uh2 uh2Var = this.b;
                        o28 o28Var = new o28(x72Var, (byte) 21);
                        wz6 wz6Var = new wz6();
                        obf obfVar = new obf((byte) 17);
                        if (this.c.j(np4Var)) {
                            mp4 a4 = np4Var.a();
                            a4.s = oi7.n("application/x-media3-cues");
                            a4.k = np4Var.t;
                            a4.T = this.c.B(np4Var);
                            np4Var = new np4(a4);
                        }
                        np4 np4Var2 = np4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((kv6) sq5Var3.get(i2)).a.toString();
                        zu6 zu6Var = new zu6();
                        cv6 cv6Var3 = new cv6();
                        List list3 = Collections.EMPTY_LIST;
                        qq5 qq5Var2 = sq5.b;
                        yc9 yc9Var = yc9.e;
                        ev6 ev6Var = new ev6();
                        hv6 hv6Var3 = hv6.d;
                        if (uri3 == null) {
                            parse = gv6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (cv6Var3.b != null && cv6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        u0f.p(z2);
                        if (parse != null) {
                            if (cv6Var3.a != null) {
                                dv6Var = new dv6(cv6Var3);
                            } else {
                                dv6Var = gv6Var;
                            }
                            gv6Var2 = new gv6(parse, null, dv6Var, null, list3, null, yc9Var, -9223372036854775807L);
                        } else {
                            gv6Var2 = gv6Var;
                        }
                        lv6 lv6Var3 = new lv6("", new av6(zu6Var), gv6Var2, new fv6(ev6Var), tv6.M, hv6Var3);
                        lv6Var3.b.getClass();
                        rg0VarArr[i3] = new tz8(lv6Var3, uh2Var, o28Var, wz6Var.F(lv6Var3), obfVar, 1048576, np4Var2);
                    }
                    d = new o57(rg0VarArr);
                }
                bv6 bv6Var = lv6Var2.e;
                if (bv6Var.b != 0 || bv6Var.d != Long.MIN_VALUE || bv6Var.f) {
                    qx qxVar = new qx(d);
                    bv6 bv6Var2 = lv6Var2.e;
                    u0f.p(!qxVar.b);
                    qxVar.d = bv6Var2.a();
                    u0f.p(!qxVar.b);
                    qxVar.b = z;
                    d = new xj2(qxVar);
                }
                lv6Var2.b.getClass();
                if (lv6Var2.b.d == null) {
                    return d;
                }
                xjd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                qja.k(e);
                return null;
            }
        }
        long j2 = gv6Var5.h;
        String str7 = egc.a;
        throw null;
    }
}
