package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class ff3 implements z57 {
    public final mo2 a;
    public final v37 b;
    public wtf c;

    public ff3(Context context, zd3 zd3Var) {
        v37 v37Var = new v37(context, (byte) 19);
        wtf wtfVar = new wtf((byte) 17);
        this.b = v37Var;
        this.c = wtfVar;
        mo2 mo2Var = new mo2(zd3Var, wtfVar);
        this.a = mo2Var;
        if (v37Var != ((v37) mo2Var.e)) {
            mo2Var.e = v37Var;
            ((HashMap) mo2Var.c).clear();
            ((HashMap) mo2Var.d).clear();
        }
    }

    public static z57 e(Class cls, v37 v37Var) {
        try {
            return (z57) cls.getConstructor(aa3.class).newInstance(v37Var);
        } catch (Exception e) {
            kja.l(e);
            return null;
        }
    }

    @Override
    public final z57 a() {
        mo2 mo2Var = this.a;
        synchronized (((zd3) mo2Var.b)) {
        }
        for (z57 z57Var : ((HashMap) mo2Var.d).values()) {
            z57Var.a();
        }
        return this;
    }

    @Override
    public final z57 b() {
        synchronized (((zd3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final z57 c(wtf wtfVar) {
        this.c = wtfVar;
        mo2 mo2Var = this.a;
        mo2Var.f = wtfVar;
        zd3 zd3Var = (zd3) mo2Var.b;
        synchronized (zd3Var) {
            zd3Var.b = wtfVar;
        }
        for (z57 z57Var : ((HashMap) mo2Var.d).values()) {
            z57Var.c(wtfVar);
        }
        return this;
    }

    @Override
    public final bi0 d(lz6 lz6Var) {
        gz6 gz6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        gz6 gz6Var2;
        dz6 dz6Var;
        gz6 gz6Var3;
        long j;
        Uri uri;
        String str;
        xy6 xy6Var;
        String str2;
        boolean z3;
        gz6 gz6Var4;
        dz6 dz6Var2;
        cz6 cz6Var;
        lz6 lz6Var2 = lz6Var;
        lz6Var2.b.getClass();
        String scheme = lz6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(lz6Var2.b.b, "application/x-image-uri");
        gz6 gz6Var5 = lz6Var2.b;
        if (!equals) {
            int M = pmc.M(gz6Var5.a, gz6Var5.b);
            if (lz6Var2.b.h != -9223372036854775807L) {
                zd3 zd3Var = (zd3) this.a.b;
                synchronized (zd3Var) {
                    zd3Var.c = true;
                }
                this.a.G();
            }
            try {
                mo2 mo2Var = this.a;
                HashMap hashMap = (HashMap) mo2Var.d;
                z57 z57Var = (z57) hashMap.get(Integer.valueOf(M));
                if (z57Var == null) {
                    z57Var = (z57) mo2Var.s(M).get();
                    z57Var.c((wtf) mo2Var.f);
                    z57Var.a();
                    z57Var.b();
                    hashMap.put(Integer.valueOf(M), z57Var);
                }
                ez6 a = lz6Var2.c.a();
                fz6 fz6Var = lz6Var2.c;
                if (fz6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (fz6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (fz6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (fz6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (fz6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                fz6 fz6Var2 = new fz6(a);
                if (!fz6Var2.equals(lz6Var2.c)) {
                    cz6 cz6Var2 = new cz6();
                    List list = Collections.EMPTY_LIST;
                    xu5 xu5Var = zu5.b;
                    zu5 zu5Var = ji9.e;
                    hz6 hz6Var = hz6.d;
                    zy6 a2 = lz6Var2.e.a();
                    String str3 = lz6Var2.a;
                    tz6 tz6Var = lz6Var2.d;
                    lz6Var2.c.a();
                    hz6 hz6Var2 = lz6Var2.f;
                    gz6 gz6Var6 = lz6Var2.b;
                    if (gz6Var6 != null) {
                        String str4 = gz6Var6.f;
                        String str5 = gz6Var6.b;
                        Uri uri2 = gz6Var6.a;
                        list = gz6Var6.e;
                        zu5Var = gz6Var6.g;
                        gz6Var3 = null;
                        dz6 dz6Var3 = gz6Var6.c;
                        if (dz6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = dz6Var3.a;
                            obj.b = dz6Var3.b;
                            obj.c = dz6Var3.c;
                            obj.d = dz6Var3.d;
                            obj.e = dz6Var3.e;
                            obj.f = dz6Var3.f;
                            obj.g = dz6Var3.g;
                            obj.h = dz6Var3.h;
                            cz6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            cz6Var = new cz6();
                        }
                        xy6 xy6Var2 = gz6Var6.d;
                        j = gz6Var6.h;
                        cz6Var2 = cz6Var;
                        xy6Var = xy6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        gz6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        xy6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    zu5 zu5Var2 = zu5Var;
                    ez6 a3 = fz6Var2.a();
                    if (cz6Var2.b != null && cz6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    m7f.p(z3);
                    if (uri != null) {
                        if (cz6Var2.a != null) {
                            dz6Var2 = new dz6(cz6Var2);
                        } else {
                            dz6Var2 = gz6Var3;
                        }
                        gz6Var4 = new gz6(uri, str, dz6Var2, xy6Var, list2, str2, zu5Var2, j);
                    } else {
                        gz6Var4 = gz6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? az6Var = new az6(a2);
                    fz6 fz6Var3 = new fz6(a3);
                    if (tz6Var == null) {
                        tz6Var = tz6.M;
                    }
                    lz6Var2 = new lz6(str6, az6Var, gz6Var4, fz6Var3, tz6Var, hz6Var2);
                    gz6Var = gz6Var3;
                } else {
                    gz6Var = null;
                    z = true;
                    i = 0;
                }
                bi0 d = z57Var.d(lz6Var2);
                zu5 zu5Var3 = lz6Var2.b.g;
                if (!zu5Var3.isEmpty()) {
                    bi0[] bi0VarArr = new bi0[zu5Var3.size() + 1];
                    bi0VarArr[i] = d;
                    for (int i2 = i; i2 < zu5Var3.size(); i2++) {
                        hs4 hs4Var = new hs4();
                        hs4Var.s = um7.n(((kz6) zu5Var3.get(i2)).b);
                        hs4Var.d = ((kz6) zu5Var3.get(i2)).c;
                        hs4Var.e = ((kz6) zu5Var3.get(i2)).d;
                        hs4Var.f = ((kz6) zu5Var3.get(i2)).e;
                        hs4Var.b = ((kz6) zu5Var3.get(i2)).f;
                        hs4Var.a = ((kz6) zu5Var3.get(i2)).g;
                        is4 is4Var = new is4(hs4Var);
                        l92 l92Var = new l92(this, is4Var, (byte) 22);
                        v37 v37Var = this.b;
                        y78 y78Var = new y78(l92Var, (byte) 21);
                        w37 w37Var = new w37();
                        aif aifVar = new aif((byte) 17);
                        if (this.c.g(is4Var)) {
                            hs4 a4 = is4Var.a();
                            a4.s = um7.n("application/x-media3-cues");
                            a4.k = is4Var.t;
                            a4.T = this.c.y(is4Var);
                            is4Var = new is4(a4);
                        }
                        is4 is4Var2 = is4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((kz6) zu5Var3.get(i2)).a.toString();
                        zy6 zy6Var = new zy6();
                        cz6 cz6Var3 = new cz6();
                        List list3 = Collections.EMPTY_LIST;
                        xu5 xu5Var2 = zu5.b;
                        ji9 ji9Var = ji9.e;
                        ez6 ez6Var = new ez6();
                        hz6 hz6Var3 = hz6.d;
                        if (uri3 == null) {
                            parse = gz6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (cz6Var3.b != null && cz6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        m7f.p(z2);
                        if (parse != null) {
                            if (cz6Var3.a != null) {
                                dz6Var = new dz6(cz6Var3);
                            } else {
                                dz6Var = gz6Var;
                            }
                            gz6Var2 = new gz6(parse, null, dz6Var, null, list3, null, ji9Var, -9223372036854775807L);
                        } else {
                            gz6Var2 = gz6Var;
                        }
                        lz6 lz6Var3 = new lz6("", new az6(zy6Var), gz6Var2, new fz6(ez6Var), tz6.M, hz6Var3);
                        lz6Var3.b.getClass();
                        bi0VarArr[i3] = new k59(lz6Var3, v37Var, y78Var, w37Var.G(lz6Var3), aifVar, 1048576, is4Var2);
                    }
                    d = new o97(bi0VarArr);
                }
                bz6 bz6Var = lz6Var2.e;
                if (bz6Var.b != 0 || bz6Var.d != Long.MIN_VALUE || bz6Var.f) {
                    oy oyVar = new oy(d);
                    bz6 bz6Var2 = lz6Var2.e;
                    m7f.p(!oyVar.b);
                    oyVar.d = bz6Var2.a();
                    m7f.p(!oyVar.b);
                    oyVar.b = z;
                    d = new yl2(oyVar);
                }
                lz6Var2.b.getClass();
                if (lz6Var2.b.d == null) {
                    return d;
                }
                lqd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                kja.l(e);
                return null;
            }
        }
        long j2 = gz6Var5.h;
        String str7 = pmc.a;
        throw null;
    }
}
