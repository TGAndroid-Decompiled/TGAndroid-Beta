package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class ff3 implements v57 {
    public final mo2 a;
    public final r37 b;
    public ktf c;

    public ff3(Context context, zd3 zd3Var) {
        r37 r37Var = new r37(context, (byte) 19);
        ktf ktfVar = new ktf((byte) 17);
        this.b = r37Var;
        this.c = ktfVar;
        mo2 mo2Var = new mo2(zd3Var, ktfVar);
        this.a = mo2Var;
        if (r37Var != ((r37) mo2Var.e)) {
            mo2Var.e = r37Var;
            ((HashMap) mo2Var.c).clear();
            ((HashMap) mo2Var.d).clear();
        }
    }

    public static v57 e(Class cls, r37 r37Var) {
        try {
            return (v57) cls.getConstructor(aa3.class).newInstance(r37Var);
        } catch (Exception e) {
            gja.l(e);
            return null;
        }
    }

    @Override
    public final v57 a() {
        mo2 mo2Var = this.a;
        synchronized (((zd3) mo2Var.b)) {
        }
        for (v57 v57Var : ((HashMap) mo2Var.d).values()) {
            v57Var.a();
        }
        return this;
    }

    @Override
    public final v57 b() {
        synchronized (((zd3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final v57 c(ktf ktfVar) {
        this.c = ktfVar;
        mo2 mo2Var = this.a;
        mo2Var.f = ktfVar;
        zd3 zd3Var = (zd3) mo2Var.b;
        synchronized (zd3Var) {
            zd3Var.b = ktfVar;
        }
        for (v57 v57Var : ((HashMap) mo2Var.d).values()) {
            v57Var.c(ktfVar);
        }
        return this;
    }

    @Override
    public final bi0 d(hz6 hz6Var) {
        cz6 cz6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        cz6 cz6Var2;
        zy6 zy6Var;
        cz6 cz6Var3;
        long j;
        Uri uri;
        String str;
        ty6 ty6Var;
        String str2;
        boolean z3;
        cz6 cz6Var4;
        zy6 zy6Var2;
        yy6 yy6Var;
        hz6 hz6Var2 = hz6Var;
        hz6Var2.b.getClass();
        String scheme = hz6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(hz6Var2.b.b, "application/x-image-uri");
        cz6 cz6Var5 = hz6Var2.b;
        if (!equals) {
            int M = gmc.M(cz6Var5.a, cz6Var5.b);
            if (hz6Var2.b.h != -9223372036854775807L) {
                zd3 zd3Var = (zd3) this.a.b;
                synchronized (zd3Var) {
                    zd3Var.c = true;
                }
                this.a.G();
            }
            try {
                mo2 mo2Var = this.a;
                HashMap hashMap = (HashMap) mo2Var.d;
                v57 v57Var = (v57) hashMap.get(Integer.valueOf(M));
                if (v57Var == null) {
                    v57Var = (v57) mo2Var.s(M).get();
                    v57Var.c((ktf) mo2Var.f);
                    v57Var.a();
                    v57Var.b();
                    hashMap.put(Integer.valueOf(M), v57Var);
                }
                az6 a = hz6Var2.c.a();
                bz6 bz6Var = hz6Var2.c;
                if (bz6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (bz6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (bz6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (bz6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (bz6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                bz6 bz6Var2 = new bz6(a);
                if (!bz6Var2.equals(hz6Var2.c)) {
                    yy6 yy6Var2 = new yy6();
                    List list = Collections.EMPTY_LIST;
                    uu5 uu5Var = wu5.b;
                    wu5 wu5Var = fi9.e;
                    dz6 dz6Var = dz6.d;
                    vy6 a2 = hz6Var2.e.a();
                    String str3 = hz6Var2.a;
                    pz6 pz6Var = hz6Var2.d;
                    hz6Var2.c.a();
                    dz6 dz6Var2 = hz6Var2.f;
                    cz6 cz6Var6 = hz6Var2.b;
                    if (cz6Var6 != null) {
                        String str4 = cz6Var6.f;
                        String str5 = cz6Var6.b;
                        Uri uri2 = cz6Var6.a;
                        list = cz6Var6.e;
                        wu5Var = cz6Var6.g;
                        cz6Var3 = null;
                        zy6 zy6Var3 = cz6Var6.c;
                        if (zy6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = zy6Var3.a;
                            obj.b = zy6Var3.b;
                            obj.c = zy6Var3.c;
                            obj.d = zy6Var3.d;
                            obj.e = zy6Var3.e;
                            obj.f = zy6Var3.f;
                            obj.g = zy6Var3.g;
                            obj.h = zy6Var3.h;
                            yy6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            yy6Var = new yy6();
                        }
                        ty6 ty6Var2 = cz6Var6.d;
                        j = cz6Var6.h;
                        yy6Var2 = yy6Var;
                        ty6Var = ty6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        cz6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        ty6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    wu5 wu5Var2 = wu5Var;
                    az6 a3 = bz6Var2.a();
                    if (yy6Var2.b != null && yy6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    a7f.p(z3);
                    if (uri != null) {
                        if (yy6Var2.a != null) {
                            zy6Var2 = new zy6(yy6Var2);
                        } else {
                            zy6Var2 = cz6Var3;
                        }
                        cz6Var4 = new cz6(uri, str, zy6Var2, ty6Var, list2, str2, wu5Var2, j);
                    } else {
                        cz6Var4 = cz6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? wy6Var = new wy6(a2);
                    bz6 bz6Var3 = new bz6(a3);
                    if (pz6Var == null) {
                        pz6Var = pz6.M;
                    }
                    hz6Var2 = new hz6(str6, wy6Var, cz6Var4, bz6Var3, pz6Var, dz6Var2);
                    cz6Var = cz6Var3;
                } else {
                    cz6Var = null;
                    z = true;
                    i = 0;
                }
                bi0 d = v57Var.d(hz6Var2);
                wu5 wu5Var3 = hz6Var2.b.g;
                if (!wu5Var3.isEmpty()) {
                    bi0[] bi0VarArr = new bi0[wu5Var3.size() + 1];
                    bi0VarArr[i] = d;
                    for (int i2 = i; i2 < wu5Var3.size(); i2++) {
                        es4 es4Var = new es4();
                        es4Var.s = qm7.n(((gz6) wu5Var3.get(i2)).b);
                        es4Var.d = ((gz6) wu5Var3.get(i2)).c;
                        es4Var.e = ((gz6) wu5Var3.get(i2)).d;
                        es4Var.f = ((gz6) wu5Var3.get(i2)).e;
                        es4Var.b = ((gz6) wu5Var3.get(i2)).f;
                        es4Var.a = ((gz6) wu5Var3.get(i2)).g;
                        fs4 fs4Var = new fs4(es4Var);
                        l92 l92Var = new l92(this, fs4Var, (byte) 22);
                        r37 r37Var = this.b;
                        u78 u78Var = new u78(l92Var, (byte) 21);
                        s37 s37Var = new s37();
                        ohf ohfVar = new ohf((byte) 17);
                        if (this.c.g(fs4Var)) {
                            es4 a4 = fs4Var.a();
                            a4.s = qm7.n("application/x-media3-cues");
                            a4.k = fs4Var.t;
                            a4.T = this.c.y(fs4Var);
                            fs4Var = new fs4(a4);
                        }
                        fs4 fs4Var2 = fs4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((gz6) wu5Var3.get(i2)).a.toString();
                        vy6 vy6Var = new vy6();
                        yy6 yy6Var3 = new yy6();
                        List list3 = Collections.EMPTY_LIST;
                        uu5 uu5Var2 = wu5.b;
                        fi9 fi9Var = fi9.e;
                        az6 az6Var = new az6();
                        dz6 dz6Var3 = dz6.d;
                        if (uri3 == null) {
                            parse = cz6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (yy6Var3.b != null && yy6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        a7f.p(z2);
                        if (parse != null) {
                            if (yy6Var3.a != null) {
                                zy6Var = new zy6(yy6Var3);
                            } else {
                                zy6Var = cz6Var;
                            }
                            cz6Var2 = new cz6(parse, null, zy6Var, null, list3, null, fi9Var, -9223372036854775807L);
                        } else {
                            cz6Var2 = cz6Var;
                        }
                        hz6 hz6Var3 = new hz6("", new wy6(vy6Var), cz6Var2, new bz6(az6Var), pz6.M, dz6Var3);
                        hz6Var3.b.getClass();
                        bi0VarArr[i3] = new g59(hz6Var3, r37Var, u78Var, s37Var.G(hz6Var3), ohfVar, 1048576, fs4Var2);
                    }
                    d = new k97(bi0VarArr);
                }
                xy6 xy6Var = hz6Var2.e;
                if (xy6Var.b != 0 || xy6Var.d != Long.MIN_VALUE || xy6Var.f) {
                    oy oyVar = new oy(d);
                    xy6 xy6Var2 = hz6Var2.e;
                    a7f.p(!oyVar.b);
                    oyVar.d = xy6Var2.a();
                    a7f.p(!oyVar.b);
                    oyVar.b = z;
                    d = new yl2(oyVar);
                }
                hz6Var2.b.getClass();
                if (hz6Var2.b.d == null) {
                    return d;
                }
                zpd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                gja.l(e);
                return null;
            }
        }
        long j2 = cz6Var5.h;
        String str7 = gmc.a;
        throw null;
    }
}
