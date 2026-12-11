package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class re3 implements a57 {
    public final ao2 a;
    public final w27 b;
    public rrf c;

    public re3(Context context, ld3 ld3Var) {
        w27 w27Var = new w27(context, (byte) 19);
        rrf rrfVar = new rrf((byte) 17);
        this.b = w27Var;
        this.c = rrfVar;
        ao2 ao2Var = new ao2(ld3Var, rrfVar);
        this.a = ao2Var;
        if (w27Var != ((w27) ao2Var.e)) {
            ao2Var.e = w27Var;
            ((HashMap) ao2Var.c).clear();
            ((HashMap) ao2Var.d).clear();
        }
    }

    public static a57 e(Class cls, w27 w27Var) {
        try {
            return (a57) cls.getConstructor(m93.class).newInstance(w27Var);
        } catch (Exception e) {
            sma.l(e);
            return null;
        }
    }

    @Override
    public final a57 a() {
        ao2 ao2Var = this.a;
        synchronized (((ld3) ao2Var.b)) {
        }
        for (a57 a57Var : ((HashMap) ao2Var.d).values()) {
            a57Var.a();
        }
        return this;
    }

    @Override
    public final a57 b() {
        synchronized (((ld3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final a57 c(rrf rrfVar) {
        this.c = rrfVar;
        ao2 ao2Var = this.a;
        ao2Var.f = rrfVar;
        ld3 ld3Var = (ld3) ao2Var.b;
        synchronized (ld3Var) {
            ld3Var.b = rrfVar;
        }
        for (a57 a57Var : ((HashMap) ao2Var.d).values()) {
            a57Var.c(rrfVar);
        }
        return this;
    }

    @Override
    public final bi0 d(my6 my6Var) {
        hy6 hy6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        hy6 hy6Var2;
        ey6 ey6Var;
        hy6 hy6Var3;
        long j;
        Uri uri;
        String str;
        yx6 yx6Var;
        String str2;
        boolean z3;
        hy6 hy6Var4;
        ey6 ey6Var2;
        dy6 dy6Var;
        my6 my6Var2 = my6Var;
        my6Var2.b.getClass();
        String scheme = my6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(my6Var2.b.b, "application/x-image-uri");
        hy6 hy6Var5 = my6Var2.b;
        if (!equals) {
            int M = nkc.M(hy6Var5.a, hy6Var5.b);
            if (my6Var2.b.h != -9223372036854775807L) {
                ld3 ld3Var = (ld3) this.a.b;
                synchronized (ld3Var) {
                    ld3Var.c = true;
                }
                this.a.F();
            }
            try {
                ao2 ao2Var = this.a;
                HashMap hashMap = (HashMap) ao2Var.d;
                a57 a57Var = (a57) hashMap.get(Integer.valueOf(M));
                if (a57Var == null) {
                    a57Var = (a57) ao2Var.t(M).get();
                    a57Var.c((rrf) ao2Var.f);
                    a57Var.a();
                    a57Var.b();
                    hashMap.put(Integer.valueOf(M), a57Var);
                }
                fy6 a = my6Var2.c.a();
                gy6 gy6Var = my6Var2.c;
                if (gy6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (gy6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (gy6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (gy6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (gy6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                gy6 gy6Var2 = new gy6(a);
                if (!gy6Var2.equals(my6Var2.c)) {
                    dy6 dy6Var2 = new dy6();
                    List list = Collections.EMPTY_LIST;
                    zt5 zt5Var = bu5.b;
                    bu5 bu5Var = dh9.e;
                    iy6 iy6Var = iy6.d;
                    ay6 a2 = my6Var2.e.a();
                    String str3 = my6Var2.a;
                    uy6 uy6Var = my6Var2.d;
                    my6Var2.c.a();
                    iy6 iy6Var2 = my6Var2.f;
                    hy6 hy6Var6 = my6Var2.b;
                    if (hy6Var6 != null) {
                        String str4 = hy6Var6.f;
                        String str5 = hy6Var6.b;
                        Uri uri2 = hy6Var6.a;
                        list = hy6Var6.e;
                        bu5Var = hy6Var6.g;
                        hy6Var3 = null;
                        ey6 ey6Var3 = hy6Var6.c;
                        if (ey6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = ey6Var3.a;
                            obj.b = ey6Var3.b;
                            obj.c = ey6Var3.c;
                            obj.d = ey6Var3.d;
                            obj.e = ey6Var3.e;
                            obj.f = ey6Var3.f;
                            obj.g = ey6Var3.g;
                            obj.h = ey6Var3.h;
                            dy6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            dy6Var = new dy6();
                        }
                        yx6 yx6Var2 = hy6Var6.d;
                        j = hy6Var6.h;
                        dy6Var2 = dy6Var;
                        yx6Var = yx6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        hy6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        yx6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    bu5 bu5Var2 = bu5Var;
                    fy6 a3 = gy6Var2.a();
                    if (dy6Var2.b != null && dy6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    g5f.p(z3);
                    if (uri != null) {
                        if (dy6Var2.a != null) {
                            ey6Var2 = new ey6(dy6Var2);
                        } else {
                            ey6Var2 = hy6Var3;
                        }
                        hy6Var4 = new hy6(uri, str, ey6Var2, yx6Var, list2, str2, bu5Var2, j);
                    } else {
                        hy6Var4 = hy6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? by6Var = new by6(a2);
                    gy6 gy6Var3 = new gy6(a3);
                    if (uy6Var == null) {
                        uy6Var = uy6.M;
                    }
                    my6Var2 = new my6(str6, by6Var, hy6Var4, gy6Var3, uy6Var, iy6Var2);
                    hy6Var = hy6Var3;
                } else {
                    hy6Var = null;
                    z = true;
                    i = 0;
                }
                bi0 d = a57Var.d(my6Var2);
                bu5 bu5Var3 = my6Var2.b.g;
                if (!bu5Var3.isEmpty()) {
                    bi0[] bi0VarArr = new bi0[bu5Var3.size() + 1];
                    bi0VarArr[i] = d;
                    for (int i2 = i; i2 < bu5Var3.size(); i2++) {
                        rr4 rr4Var = new rr4();
                        rr4Var.s = tl7.n(((ly6) bu5Var3.get(i2)).b);
                        rr4Var.d = ((ly6) bu5Var3.get(i2)).c;
                        rr4Var.e = ((ly6) bu5Var3.get(i2)).d;
                        rr4Var.f = ((ly6) bu5Var3.get(i2)).e;
                        rr4Var.b = ((ly6) bu5Var3.get(i2)).f;
                        rr4Var.a = ((ly6) bu5Var3.get(i2)).g;
                        sr4 sr4Var = new sr4(rr4Var);
                        l92 l92Var = new l92(this, sr4Var, (byte) 22);
                        w27 w27Var = this.b;
                        e68 e68Var = new e68(l92Var, (byte) 22);
                        x27 x27Var = new x27();
                        wff wffVar = new wff((byte) 17);
                        if (this.c.j(sr4Var)) {
                            rr4 a4 = sr4Var.a();
                            a4.s = tl7.n("application/x-media3-cues");
                            a4.k = sr4Var.t;
                            a4.T = this.c.A(sr4Var);
                            sr4Var = new sr4(a4);
                        }
                        sr4 sr4Var2 = sr4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((ly6) bu5Var3.get(i2)).a.toString();
                        ay6 ay6Var = new ay6();
                        dy6 dy6Var3 = new dy6();
                        List list3 = Collections.EMPTY_LIST;
                        zt5 zt5Var2 = bu5.b;
                        dh9 dh9Var = dh9.e;
                        fy6 fy6Var = new fy6();
                        iy6 iy6Var3 = iy6.d;
                        if (uri3 == null) {
                            parse = hy6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (dy6Var3.b != null && dy6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        g5f.p(z2);
                        if (parse != null) {
                            if (dy6Var3.a != null) {
                                ey6Var = new ey6(dy6Var3);
                            } else {
                                ey6Var = hy6Var;
                            }
                            hy6Var2 = new hy6(parse, null, ey6Var, null, list3, null, dh9Var, -9223372036854775807L);
                        } else {
                            hy6Var2 = hy6Var;
                        }
                        my6 my6Var3 = new my6("", new by6(ay6Var), hy6Var2, new gy6(fy6Var), uy6.M, iy6Var3);
                        my6Var3.b.getClass();
                        bi0VarArr[i3] = new e49(my6Var3, w27Var, e68Var, x27Var.H(my6Var3), wffVar, 1048576, sr4Var2);
                    }
                    d = new p87(bi0VarArr);
                }
                cy6 cy6Var = my6Var2.e;
                if (cy6Var.b != 0 || cy6Var.d != Long.MIN_VALUE || cy6Var.f) {
                    ny nyVar = new ny(d);
                    cy6 cy6Var2 = my6Var2.e;
                    g5f.p(!nyVar.b);
                    nyVar.d = cy6Var2.a();
                    g5f.p(!nyVar.b);
                    nyVar.b = z;
                    d = new ml2(nyVar);
                }
                my6Var2.b.getClass();
                if (my6Var2.b.d == null) {
                    return d;
                }
                hod.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                sma.l(e);
                return null;
            }
        }
        long j2 = hy6Var5.h;
        String str7 = nkc.a;
        throw null;
    }
}
