package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class bf3 implements e77 {
    public final ko2 a;
    public final vj2 b;
    public gxf c;

    public bf3(Context context, td3 td3Var) {
        vj2 vj2Var = new vj2(context);
        gxf gxfVar = new gxf((byte) 17);
        this.b = vj2Var;
        this.c = gxfVar;
        ko2 ko2Var = new ko2(td3Var, gxfVar);
        this.a = ko2Var;
        if (vj2Var != ((vj2) ko2Var.e)) {
            ko2Var.e = vj2Var;
            ((HashMap) ko2Var.c).clear();
            ((HashMap) ko2Var.d).clear();
        }
    }

    public static e77 e(Class cls, vj2 vj2Var) {
        try {
            return (e77) cls.getConstructor(v93.class).newInstance(vj2Var);
        } catch (Exception e) {
            ila.m(e);
            return null;
        }
    }

    @Override
    public final e77 a() {
        ko2 ko2Var = this.a;
        synchronized (((td3) ko2Var.b)) {
        }
        for (e77 e77Var : ((HashMap) ko2Var.d).values()) {
            e77Var.a();
        }
        return this;
    }

    @Override
    public final e77 b() {
        synchronized (((td3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final e77 c(gxf gxfVar) {
        this.c = gxfVar;
        ko2 ko2Var = this.a;
        ko2Var.f = gxfVar;
        td3 td3Var = (td3) ko2Var.b;
        synchronized (td3Var) {
            td3Var.b = gxfVar;
        }
        for (e77 e77Var : ((HashMap) ko2Var.d).values()) {
            e77Var.c(gxfVar);
        }
        return this;
    }

    @Override
    public final bi0 d(p07 p07Var) {
        k07 k07Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        k07 k07Var2;
        h07 h07Var;
        k07 k07Var3;
        long j;
        Uri uri;
        String str;
        b07 b07Var;
        String str2;
        boolean z3;
        k07 k07Var4;
        h07 h07Var2;
        g07 g07Var;
        p07 p07Var2 = p07Var;
        p07Var2.b.getClass();
        String scheme = p07Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(p07Var2.b.b, "application/x-image-uri");
        k07 k07Var5 = p07Var2.b;
        if (!equals) {
            int M = spc.M(k07Var5.a, k07Var5.b);
            if (p07Var2.b.h != -9223372036854775807L) {
                td3 td3Var = (td3) this.a.b;
                synchronized (td3Var) {
                    td3Var.c = true;
                }
                this.a.E();
            }
            try {
                ko2 ko2Var = this.a;
                HashMap hashMap = (HashMap) ko2Var.d;
                e77 e77Var = (e77) hashMap.get(Integer.valueOf(M));
                if (e77Var == null) {
                    e77Var = (e77) ko2Var.s(M).get();
                    e77Var.c((gxf) ko2Var.f);
                    e77Var.a();
                    e77Var.b();
                    hashMap.put(Integer.valueOf(M), e77Var);
                }
                i07 a = p07Var2.c.a();
                j07 j07Var = p07Var2.c;
                if (j07Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (j07Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (j07Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (j07Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (j07Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                j07 j07Var2 = new j07(a);
                if (!j07Var2.equals(p07Var2.c)) {
                    g07 g07Var2 = new g07();
                    List list = Collections.EMPTY_LIST;
                    jv5 jv5Var = lv5.b;
                    lv5 lv5Var = gk9.e;
                    l07 l07Var = l07.d;
                    d07 a2 = p07Var2.e.a();
                    String str3 = p07Var2.a;
                    x07 x07Var = p07Var2.d;
                    p07Var2.c.a();
                    l07 l07Var2 = p07Var2.f;
                    k07 k07Var6 = p07Var2.b;
                    if (k07Var6 != null) {
                        String str4 = k07Var6.f;
                        String str5 = k07Var6.b;
                        Uri uri2 = k07Var6.a;
                        list = k07Var6.e;
                        lv5Var = k07Var6.g;
                        k07Var3 = null;
                        h07 h07Var3 = k07Var6.c;
                        if (h07Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = h07Var3.a;
                            obj.b = h07Var3.b;
                            obj.c = h07Var3.c;
                            obj.d = h07Var3.d;
                            obj.e = h07Var3.e;
                            obj.f = h07Var3.f;
                            obj.g = h07Var3.g;
                            obj.h = h07Var3.h;
                            g07Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            g07Var = new g07();
                        }
                        b07 b07Var2 = k07Var6.d;
                        j = k07Var6.h;
                        g07Var2 = g07Var;
                        b07Var = b07Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        k07Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        b07Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    lv5 lv5Var2 = lv5Var;
                    i07 a3 = j07Var2.a();
                    if (g07Var2.b != null && g07Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    uaf.p(z3);
                    if (uri != null) {
                        if (g07Var2.a != null) {
                            h07Var2 = new h07(g07Var2);
                        } else {
                            h07Var2 = k07Var3;
                        }
                        k07Var4 = new k07(uri, str, h07Var2, b07Var, list2, str2, lv5Var2, j);
                    } else {
                        k07Var4 = k07Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? e07Var = new e07(a2);
                    j07 j07Var3 = new j07(a3);
                    if (x07Var == null) {
                        x07Var = x07.M;
                    }
                    p07Var2 = new p07(str6, e07Var, k07Var4, j07Var3, x07Var, l07Var2);
                    k07Var = k07Var3;
                } else {
                    k07Var = null;
                    z = true;
                    i = 0;
                }
                bi0 d = e77Var.d(p07Var2);
                lv5 lv5Var3 = p07Var2.b.g;
                if (!lv5Var3.isEmpty()) {
                    bi0[] bi0VarArr = new bi0[lv5Var3.size() + 1];
                    bi0VarArr[i] = d;
                    for (int i2 = i; i2 < lv5Var3.size(); i2++) {
                        hs4 hs4Var = new hs4();
                        hs4Var.s = yn7.n(((o07) lv5Var3.get(i2)).b);
                        hs4Var.d = ((o07) lv5Var3.get(i2)).c;
                        hs4Var.e = ((o07) lv5Var3.get(i2)).d;
                        hs4Var.f = ((o07) lv5Var3.get(i2)).e;
                        hs4Var.b = ((o07) lv5Var3.get(i2)).f;
                        hs4Var.a = ((o07) lv5Var3.get(i2)).g;
                        is4 is4Var = new is4(hs4Var);
                        g92 g92Var = new g92(this, is4Var, (byte) 22);
                        vj2 vj2Var = this.b;
                        e78 e78Var = new e78(g92Var, (byte) 24);
                        b57 b57Var = new b57();
                        klf klfVar = new klf((byte) 17);
                        if (this.c.g(is4Var)) {
                            hs4 a4 = is4Var.a();
                            a4.s = yn7.n("application/x-media3-cues");
                            a4.k = is4Var.t;
                            a4.T = this.c.y(is4Var);
                            is4Var = new is4(a4);
                        }
                        is4 is4Var2 = is4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((o07) lv5Var3.get(i2)).a.toString();
                        d07 d07Var = new d07();
                        g07 g07Var3 = new g07();
                        List list3 = Collections.EMPTY_LIST;
                        jv5 jv5Var2 = lv5.b;
                        gk9 gk9Var = gk9.e;
                        i07 i07Var = new i07();
                        l07 l07Var3 = l07.d;
                        if (uri3 == null) {
                            parse = k07Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (g07Var3.b != null && g07Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        uaf.p(z2);
                        if (parse != null) {
                            if (g07Var3.a != null) {
                                h07Var = new h07(g07Var3);
                            } else {
                                h07Var = k07Var;
                            }
                            k07Var2 = new k07(parse, null, h07Var, null, list3, null, gk9Var, -9223372036854775807L);
                        } else {
                            k07Var2 = k07Var;
                        }
                        p07 p07Var3 = new p07("", new e07(d07Var), k07Var2, new j07(i07Var), x07.M, l07Var3);
                        p07Var3.b.getClass();
                        bi0VarArr[i3] = new g79(p07Var3, vj2Var, e78Var, b57Var.G(p07Var3), klfVar, 1048576, is4Var2);
                    }
                    d = new sa7(bi0VarArr);
                }
                f07 f07Var = p07Var2.e;
                if (f07Var.b != 0 || f07Var.d != Long.MIN_VALUE || f07Var.f) {
                    oy oyVar = new oy(d);
                    f07 f07Var2 = p07Var2.e;
                    uaf.p(!oyVar.b);
                    oyVar.d = f07Var2.a();
                    uaf.p(!oyVar.b);
                    oyVar.b = z;
                    d = new yl2(oyVar);
                }
                p07Var2.b.getClass();
                if (p07Var2.b.d == null) {
                    return d;
                }
                rtd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                ila.m(e);
                return null;
            }
        }
        long j2 = k07Var5.h;
        String str7 = spc.a;
        throw null;
    }
}
