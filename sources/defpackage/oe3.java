package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class oe3 implements i47 {
    public final vn2 a;
    public final e27 b;
    public grf c;

    public oe3(Context context, id3 id3Var) {
        e27 e27Var = new e27(context, (byte) 19);
        grf grfVar = new grf((byte) 17);
        this.b = e27Var;
        this.c = grfVar;
        vn2 vn2Var = new vn2(id3Var, grfVar);
        this.a = vn2Var;
        if (e27Var != ((e27) vn2Var.e)) {
            vn2Var.e = e27Var;
            ((HashMap) vn2Var.c).clear();
            ((HashMap) vn2Var.d).clear();
        }
    }

    public static i47 e(Class cls, e27 e27Var) {
        try {
            return (i47) cls.getConstructor(j93.class).newInstance(e27Var);
        } catch (Exception e) {
            dma.k(e);
            return null;
        }
    }

    @Override
    public final i47 a() {
        vn2 vn2Var = this.a;
        synchronized (((id3) vn2Var.b)) {
        }
        for (i47 i47Var : ((HashMap) vn2Var.d).values()) {
            i47Var.a();
        }
        return this;
    }

    @Override
    public final i47 b() {
        synchronized (((id3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final i47 c(grf grfVar) {
        this.c = grfVar;
        vn2 vn2Var = this.a;
        vn2Var.f = grfVar;
        id3 id3Var = (id3) vn2Var.b;
        synchronized (id3Var) {
            id3Var.b = grfVar;
        }
        for (i47 i47Var : ((HashMap) vn2Var.d).values()) {
            i47Var.c(grfVar);
        }
        return this;
    }

    @Override
    public final uh0 d(tx6 tx6Var) {
        ox6 ox6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        ox6 ox6Var2;
        lx6 lx6Var;
        ox6 ox6Var3;
        long j;
        Uri uri;
        String str;
        fx6 fx6Var;
        String str2;
        boolean z3;
        ox6 ox6Var4;
        lx6 lx6Var2;
        kx6 kx6Var;
        tx6 tx6Var2 = tx6Var;
        tx6Var2.b.getClass();
        String scheme = tx6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(tx6Var2.b.b, "application/x-image-uri");
        ox6 ox6Var5 = tx6Var2.b;
        if (!equals) {
            int M = dkc.M(ox6Var5.a, ox6Var5.b);
            if (tx6Var2.b.h != -9223372036854775807L) {
                id3 id3Var = (id3) this.a.b;
                synchronized (id3Var) {
                    id3Var.c = true;
                }
                this.a.F();
            }
            try {
                vn2 vn2Var = this.a;
                HashMap hashMap = (HashMap) vn2Var.d;
                i47 i47Var = (i47) hashMap.get(Integer.valueOf(M));
                if (i47Var == null) {
                    i47Var = (i47) vn2Var.t(M).get();
                    i47Var.c((grf) vn2Var.f);
                    i47Var.a();
                    i47Var.b();
                    hashMap.put(Integer.valueOf(M), i47Var);
                }
                mx6 a = tx6Var2.c.a();
                nx6 nx6Var = tx6Var2.c;
                if (nx6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (nx6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (nx6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (nx6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (nx6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                nx6 nx6Var2 = new nx6(a);
                if (!nx6Var2.equals(tx6Var2.c)) {
                    kx6 kx6Var2 = new kx6();
                    List list = Collections.EMPTY_LIST;
                    ws5 ws5Var = ys5.b;
                    ys5 ys5Var = ig9.e;
                    px6 px6Var = px6.d;
                    hx6 a2 = tx6Var2.e.a();
                    String str3 = tx6Var2.a;
                    by6 by6Var = tx6Var2.d;
                    tx6Var2.c.a();
                    px6 px6Var2 = tx6Var2.f;
                    ox6 ox6Var6 = tx6Var2.b;
                    if (ox6Var6 != null) {
                        String str4 = ox6Var6.f;
                        String str5 = ox6Var6.b;
                        Uri uri2 = ox6Var6.a;
                        list = ox6Var6.e;
                        ys5Var = ox6Var6.g;
                        ox6Var3 = null;
                        lx6 lx6Var3 = ox6Var6.c;
                        if (lx6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = lx6Var3.a;
                            obj.b = lx6Var3.b;
                            obj.c = lx6Var3.c;
                            obj.d = lx6Var3.d;
                            obj.e = lx6Var3.e;
                            obj.f = lx6Var3.f;
                            obj.g = lx6Var3.g;
                            obj.h = lx6Var3.h;
                            kx6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            kx6Var = new kx6();
                        }
                        fx6 fx6Var2 = ox6Var6.d;
                        j = ox6Var6.h;
                        kx6Var2 = kx6Var;
                        fx6Var = fx6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        ox6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        fx6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    ys5 ys5Var2 = ys5Var;
                    mx6 a3 = nx6Var2.a();
                    if (kx6Var2.b != null && kx6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    u4f.p(z3);
                    if (uri != null) {
                        if (kx6Var2.a != null) {
                            lx6Var2 = new lx6(kx6Var2);
                        } else {
                            lx6Var2 = ox6Var3;
                        }
                        ox6Var4 = new ox6(uri, str, lx6Var2, fx6Var, list2, str2, ys5Var2, j);
                    } else {
                        ox6Var4 = ox6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? ix6Var = new ix6(a2);
                    nx6 nx6Var3 = new nx6(a3);
                    if (by6Var == null) {
                        by6Var = by6.M;
                    }
                    tx6Var2 = new tx6(str6, ix6Var, ox6Var4, nx6Var3, by6Var, px6Var2);
                    ox6Var = ox6Var3;
                } else {
                    ox6Var = null;
                    z = true;
                    i = 0;
                }
                uh0 d = i47Var.d(tx6Var2);
                ys5 ys5Var3 = tx6Var2.b.g;
                if (!ys5Var3.isEmpty()) {
                    uh0[] uh0VarArr = new uh0[ys5Var3.size() + 1];
                    uh0VarArr[i] = d;
                    for (int i2 = i; i2 < ys5Var3.size(); i2++) {
                        nr4 nr4Var = new nr4();
                        nr4Var.s = al7.n(((sx6) ys5Var3.get(i2)).b);
                        nr4Var.d = ((sx6) ys5Var3.get(i2)).c;
                        nr4Var.e = ((sx6) ys5Var3.get(i2)).d;
                        nr4Var.f = ((sx6) ys5Var3.get(i2)).e;
                        nr4Var.b = ((sx6) ys5Var3.get(i2)).f;
                        nr4Var.a = ((sx6) ys5Var3.get(i2)).g;
                        or4 or4Var = new or4(nr4Var);
                        j92 j92Var = new j92(this, or4Var, (byte) 22);
                        e27 e27Var = this.b;
                        z58 z58Var = new z58(j92Var, (byte) 21);
                        f27 f27Var = new f27();
                        lff lffVar = new lff((byte) 17);
                        if (this.c.j(or4Var)) {
                            nr4 a4 = or4Var.a();
                            a4.s = al7.n("application/x-media3-cues");
                            a4.k = or4Var.t;
                            a4.T = this.c.y(or4Var);
                            or4Var = new or4(a4);
                        }
                        or4 or4Var2 = or4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((sx6) ys5Var3.get(i2)).a.toString();
                        hx6 hx6Var = new hx6();
                        kx6 kx6Var3 = new kx6();
                        List list3 = Collections.EMPTY_LIST;
                        ws5 ws5Var2 = ys5.b;
                        ig9 ig9Var = ig9.e;
                        mx6 mx6Var = new mx6();
                        px6 px6Var3 = px6.d;
                        if (uri3 == null) {
                            parse = ox6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (kx6Var3.b != null && kx6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        u4f.p(z2);
                        if (parse != null) {
                            if (kx6Var3.a != null) {
                                lx6Var = new lx6(kx6Var3);
                            } else {
                                lx6Var = ox6Var;
                            }
                            ox6Var2 = new ox6(parse, null, lx6Var, null, list3, null, ig9Var, -9223372036854775807L);
                        } else {
                            ox6Var2 = ox6Var;
                        }
                        tx6 tx6Var3 = new tx6("", new ix6(hx6Var), ox6Var2, new nx6(mx6Var), by6.M, px6Var3);
                        tx6Var3.b.getClass();
                        uh0VarArr[i3] = new e39(tx6Var3, e27Var, z58Var, f27Var.H(tx6Var3), lffVar, 1048576, or4Var2);
                    }
                    d = new x77(uh0VarArr);
                }
                jx6 jx6Var = tx6Var2.e;
                if (jx6Var.b != 0 || jx6Var.d != Long.MIN_VALUE || jx6Var.f) {
                    jy jyVar = new jy(d);
                    jx6 jx6Var2 = tx6Var2.e;
                    u4f.p(!jyVar.b);
                    jyVar.d = jx6Var2.a();
                    u4f.p(!jyVar.b);
                    jyVar.b = z;
                    d = new il2(jyVar);
                }
                tx6Var2.b.getClass();
                if (tx6Var2.b.d == null) {
                    return d;
                }
                vnd.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                dma.k(e);
                return null;
            }
        }
        long j2 = ox6Var5.h;
        String str7 = dkc.a;
        throw null;
    }
}
