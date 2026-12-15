package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class ff3 implements b67 {
    public final mo2 a;
    public final x37 b;
    public ytf c;

    public ff3(Context context, zd3 zd3Var) {
        x37 x37Var = new x37(context, (byte) 19);
        ytf ytfVar = new ytf((byte) 17);
        this.b = x37Var;
        this.c = ytfVar;
        mo2 mo2Var = new mo2(zd3Var, ytfVar);
        this.a = mo2Var;
        if (x37Var != ((x37) mo2Var.e)) {
            mo2Var.e = x37Var;
            ((HashMap) mo2Var.c).clear();
            ((HashMap) mo2Var.d).clear();
        }
    }

    public static b67 e(Class cls, x37 x37Var) {
        try {
            return (b67) cls.getConstructor(aa3.class).newInstance(x37Var);
        } catch (Exception e) {
            mja.l(e);
            return null;
        }
    }

    @Override
    public final b67 a() {
        mo2 mo2Var = this.a;
        synchronized (((zd3) mo2Var.b)) {
        }
        for (b67 b67Var : ((HashMap) mo2Var.d).values()) {
            b67Var.a();
        }
        return this;
    }

    @Override
    public final b67 b() {
        synchronized (((zd3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final b67 c(ytf ytfVar) {
        this.c = ytfVar;
        mo2 mo2Var = this.a;
        mo2Var.f = ytfVar;
        zd3 zd3Var = (zd3) mo2Var.b;
        synchronized (zd3Var) {
            zd3Var.b = ytfVar;
        }
        for (b67 b67Var : ((HashMap) mo2Var.d).values()) {
            b67Var.c(ytfVar);
        }
        return this;
    }

    @Override
    public final bi0 d(nz6 nz6Var) {
        iz6 iz6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        iz6 iz6Var2;
        fz6 fz6Var;
        iz6 iz6Var3;
        long j;
        Uri uri;
        String str;
        zy6 zy6Var;
        String str2;
        boolean z3;
        iz6 iz6Var4;
        fz6 fz6Var2;
        ez6 ez6Var;
        nz6 nz6Var2 = nz6Var;
        nz6Var2.b.getClass();
        String scheme = nz6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(nz6Var2.b.b, "application/x-image-uri");
        iz6 iz6Var5 = nz6Var2.b;
        if (!equals) {
            int M = smc.M(iz6Var5.a, iz6Var5.b);
            if (nz6Var2.b.h != -9223372036854775807L) {
                zd3 zd3Var = (zd3) this.a.b;
                synchronized (zd3Var) {
                    zd3Var.c = true;
                }
                this.a.G();
            }
            try {
                mo2 mo2Var = this.a;
                HashMap hashMap = (HashMap) mo2Var.d;
                b67 b67Var = (b67) hashMap.get(Integer.valueOf(M));
                if (b67Var == null) {
                    b67Var = (b67) mo2Var.s(M).get();
                    b67Var.c((ytf) mo2Var.f);
                    b67Var.a();
                    b67Var.b();
                    hashMap.put(Integer.valueOf(M), b67Var);
                }
                gz6 a = nz6Var2.c.a();
                hz6 hz6Var = nz6Var2.c;
                if (hz6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (hz6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (hz6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (hz6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (hz6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                hz6 hz6Var2 = new hz6(a);
                if (!hz6Var2.equals(nz6Var2.c)) {
                    ez6 ez6Var2 = new ez6();
                    List list = Collections.EMPTY_LIST;
                    zu5 zu5Var = bv5.b;
                    bv5 bv5Var = li9.e;
                    jz6 jz6Var = jz6.d;
                    bz6 a2 = nz6Var2.e.a();
                    String str3 = nz6Var2.a;
                    vz6 vz6Var = nz6Var2.d;
                    nz6Var2.c.a();
                    jz6 jz6Var2 = nz6Var2.f;
                    iz6 iz6Var6 = nz6Var2.b;
                    if (iz6Var6 != null) {
                        String str4 = iz6Var6.f;
                        String str5 = iz6Var6.b;
                        Uri uri2 = iz6Var6.a;
                        list = iz6Var6.e;
                        bv5Var = iz6Var6.g;
                        iz6Var3 = null;
                        fz6 fz6Var3 = iz6Var6.c;
                        if (fz6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = fz6Var3.a;
                            obj.b = fz6Var3.b;
                            obj.c = fz6Var3.c;
                            obj.d = fz6Var3.d;
                            obj.e = fz6Var3.e;
                            obj.f = fz6Var3.f;
                            obj.g = fz6Var3.g;
                            obj.h = fz6Var3.h;
                            ez6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            ez6Var = new ez6();
                        }
                        zy6 zy6Var2 = iz6Var6.d;
                        j = iz6Var6.h;
                        ez6Var2 = ez6Var;
                        zy6Var = zy6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        iz6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        zy6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    bv5 bv5Var2 = bv5Var;
                    gz6 a3 = hz6Var2.a();
                    if (ez6Var2.b != null && ez6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    o7f.p(z3);
                    if (uri != null) {
                        if (ez6Var2.a != null) {
                            fz6Var2 = new fz6(ez6Var2);
                        } else {
                            fz6Var2 = iz6Var3;
                        }
                        iz6Var4 = new iz6(uri, str, fz6Var2, zy6Var, list2, str2, bv5Var2, j);
                    } else {
                        iz6Var4 = iz6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? cz6Var = new cz6(a2);
                    hz6 hz6Var3 = new hz6(a3);
                    if (vz6Var == null) {
                        vz6Var = vz6.M;
                    }
                    nz6Var2 = new nz6(str6, cz6Var, iz6Var4, hz6Var3, vz6Var, jz6Var2);
                    iz6Var = iz6Var3;
                } else {
                    iz6Var = null;
                    z = true;
                    i = 0;
                }
                bi0 d = b67Var.d(nz6Var2);
                bv5 bv5Var3 = nz6Var2.b.g;
                if (!bv5Var3.isEmpty()) {
                    bi0[] bi0VarArr = new bi0[bv5Var3.size() + 1];
                    bi0VarArr[i] = d;
                    for (int i2 = i; i2 < bv5Var3.size(); i2++) {
                        hs4 hs4Var = new hs4();
                        hs4Var.s = wm7.n(((mz6) bv5Var3.get(i2)).b);
                        hs4Var.d = ((mz6) bv5Var3.get(i2)).c;
                        hs4Var.e = ((mz6) bv5Var3.get(i2)).d;
                        hs4Var.f = ((mz6) bv5Var3.get(i2)).e;
                        hs4Var.b = ((mz6) bv5Var3.get(i2)).f;
                        hs4Var.a = ((mz6) bv5Var3.get(i2)).g;
                        is4 is4Var = new is4(hs4Var);
                        l92 l92Var = new l92(this, is4Var, (byte) 22);
                        x37 x37Var = this.b;
                        a88 a88Var = new a88(l92Var, (byte) 21);
                        y37 y37Var = new y37();
                        cif cifVar = new cif((byte) 17);
                        if (this.c.g(is4Var)) {
                            hs4 a4 = is4Var.a();
                            a4.s = wm7.n("application/x-media3-cues");
                            a4.k = is4Var.t;
                            a4.T = this.c.y(is4Var);
                            is4Var = new is4(a4);
                        }
                        is4 is4Var2 = is4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((mz6) bv5Var3.get(i2)).a.toString();
                        bz6 bz6Var = new bz6();
                        ez6 ez6Var3 = new ez6();
                        List list3 = Collections.EMPTY_LIST;
                        zu5 zu5Var2 = bv5.b;
                        li9 li9Var = li9.e;
                        gz6 gz6Var = new gz6();
                        jz6 jz6Var3 = jz6.d;
                        if (uri3 == null) {
                            parse = iz6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (ez6Var3.b != null && ez6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        o7f.p(z2);
                        if (parse != null) {
                            if (ez6Var3.a != null) {
                                fz6Var = new fz6(ez6Var3);
                            } else {
                                fz6Var = iz6Var;
                            }
                            iz6Var2 = new iz6(parse, null, fz6Var, null, list3, null, li9Var, -9223372036854775807L);
                        } else {
                            iz6Var2 = iz6Var;
                        }
                        nz6 nz6Var3 = new nz6("", new cz6(bz6Var), iz6Var2, new hz6(gz6Var), vz6.M, jz6Var3);
                        nz6Var3.b.getClass();
                        bi0VarArr[i3] = new m59(nz6Var3, x37Var, a88Var, y37Var.G(nz6Var3), cifVar, 1048576, is4Var2);
                    }
                    d = new q97(bi0VarArr);
                }
                dz6 dz6Var = nz6Var2.e;
                if (dz6Var.b != 0 || dz6Var.d != Long.MIN_VALUE || dz6Var.f) {
                    oy oyVar = new oy(d);
                    dz6 dz6Var2 = nz6Var2.e;
                    o7f.p(!oyVar.b);
                    oyVar.d = dz6Var2.a();
                    o7f.p(!oyVar.b);
                    oyVar.b = z;
                    d = new yl2(oyVar);
                }
                nz6Var2.b.getClass();
                if (nz6Var2.b.d == null) {
                    return d;
                }
                nqd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                mja.l(e);
                return null;
            }
        }
        long j2 = iz6Var5.h;
        String str7 = smc.a;
        throw null;
    }
}
