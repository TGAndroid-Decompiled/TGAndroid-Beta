package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class bf3 implements g77 {
    public final vn2 a;
    public final gj2 b;
    public yji c;
    public boolean d;

    public bf3(Context context, ud3 ud3Var) {
        gj2 gj2Var = new gj2(context, (byte) 24);
        yji yjiVar = new yji((byte) 18);
        this.b = gj2Var;
        this.c = yjiVar;
        vn2 vn2Var = new vn2(ud3Var, yjiVar);
        this.a = vn2Var;
        if (gj2Var != ((gj2) vn2Var.e)) {
            vn2Var.e = gj2Var;
            ((HashMap) vn2Var.c).clear();
            ((HashMap) vn2Var.d).clear();
        }
    }

    public static g77 e(Class cls, gj2 gj2Var) {
        try {
            return (g77) cls.getConstructor(g93.class).newInstance(gj2Var);
        } catch (Exception e) {
            xha.p(e);
            return null;
        }
    }

    @Override
    public final g77 a() {
        vn2 vn2Var = this.a;
        synchronized (((ud3) vn2Var.b)) {
        }
        for (g77 g77Var : ((HashMap) vn2Var.d).values()) {
            g77Var.a();
        }
        return this;
    }

    @Override
    public final g77 b() {
        synchronized (((ud3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final g77 c(yji yjiVar) {
        this.c = yjiVar;
        vn2 vn2Var = this.a;
        vn2Var.f = yjiVar;
        ud3 ud3Var = (ud3) vn2Var.b;
        synchronized (ud3Var) {
            ud3Var.b = yjiVar;
        }
        for (g77 g77Var : ((HashMap) vn2Var.d).values()) {
            g77Var.c(yjiVar);
        }
        return this;
    }

    @Override
    public final ri0 d(u07 u07Var) {
        Uri parse;
        boolean z;
        p07 p07Var;
        m07 m07Var;
        l07 l07Var;
        u07 u07Var2 = u07Var;
        u07Var2.b.getClass();
        String scheme = u07Var2.b.a.getScheme();
        Uri uri = null;
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(u07Var2.b.b, "application/x-image-uri");
        p07 p07Var2 = u07Var2.b;
        if (!equals) {
            int O = lbf.O(p07Var2.a, p07Var2.b);
            if (u07Var2.b.h != -9223372036854775807L) {
                ud3 ud3Var = (ud3) this.a.b;
                synchronized (ud3Var) {
                    ud3Var.c = true;
                }
                this.a.J();
            }
            try {
                vn2 vn2Var = this.a;
                HashMap hashMap = (HashMap) vn2Var.d;
                g77 g77Var = (g77) hashMap.get(Integer.valueOf(O));
                if (g77Var == null) {
                    g77Var = (g77) vn2Var.u(O).get();
                    g77Var.c((yji) vn2Var.f);
                    g77Var.a();
                    g77Var.b();
                    hashMap.put(Integer.valueOf(O), g77Var);
                }
                n07 a = u07Var2.c.a();
                o07 o07Var = u07Var2.c;
                if (o07Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (o07Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (o07Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (o07Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (o07Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                o07 o07Var2 = new o07(a);
                if (!o07Var2.equals(u07Var2.c)) {
                    h07 h07Var = new h07();
                    h07Var.f = u07Var2.e.a();
                    h07Var.b = u07Var2.a;
                    h07Var.k = u07Var2.d;
                    h07Var.l = u07Var2.c.a();
                    h07Var.m = u07Var2.f;
                    p07 p07Var3 = u07Var2.b;
                    if (p07Var3 != null) {
                        h07Var.d = p07Var3.f;
                        h07Var.c = p07Var3.b;
                        h07Var.e = p07Var3.a;
                        h07Var.h = p07Var3.e;
                        h07Var.i = p07Var3.g;
                        m07 m07Var2 = p07Var3.c;
                        if (m07Var2 != null) {
                            ?? obj = new Object();
                            obj.a = m07Var2.a;
                            obj.b = m07Var2.b;
                            obj.c = m07Var2.c;
                            obj.d = m07Var2.d;
                            obj.e = m07Var2.e;
                            obj.f = m07Var2.f;
                            obj.g = m07Var2.g;
                            obj.h = m07Var2.h;
                            l07Var = obj;
                        } else {
                            l07Var = new l07();
                        }
                        h07Var.g = l07Var;
                        h07Var.j = p07Var3.d;
                        h07Var.a = p07Var3.h;
                    }
                    h07Var.l = o07Var2.a();
                    u07Var2 = h07Var.a();
                }
                ri0 d = g77Var.d(u07Var2);
                fv5 fv5Var = u07Var2.b.g;
                if (!fv5Var.isEmpty()) {
                    ri0[] ri0VarArr = new ri0[fv5Var.size() + 1];
                    ri0VarArr[0] = d;
                    int i = 0;
                    while (i < fv5Var.size()) {
                        dt4 dt4Var = new dt4();
                        dt4Var.s = xn7.n(((t07) fv5Var.get(i)).b);
                        dt4Var.d = ((t07) fv5Var.get(i)).c;
                        dt4Var.e = ((t07) fv5Var.get(i)).d;
                        dt4Var.f = ((t07) fv5Var.get(i)).e;
                        dt4Var.b = ((t07) fv5Var.get(i)).f;
                        dt4Var.a = ((t07) fv5Var.get(i)).g;
                        et4 et4Var = new et4(dt4Var);
                        f92 f92Var = new f92(this, et4Var, (byte) 23);
                        gj2 gj2Var = this.b;
                        c18 c18Var = new c18(f92Var, (byte) 29);
                        cl2 cl2Var = new cl2((byte) 6);
                        d8i d8iVar = new d8i((byte) 18);
                        if (this.c.h(et4Var)) {
                            dt4 a2 = et4Var.a();
                            a2.s = xn7.n("application/x-media3-cues");
                            a2.k = et4Var.t;
                            a2.T = this.c.x(et4Var);
                            et4Var = new et4(a2);
                        }
                        et4 et4Var2 = et4Var;
                        int i2 = i + 1;
                        String uri2 = ((t07) fv5Var.get(i)).a.toString();
                        i07 i07Var = new i07();
                        l07 l07Var2 = new l07();
                        List list = Collections.EMPTY_LIST;
                        yr4 yr4Var = fv5.b;
                        gj9 gj9Var = gj9.e;
                        Uri uri3 = uri;
                        n07 n07Var = new n07();
                        q07 q07Var = q07.d;
                        if (uri2 == null) {
                            parse = uri3;
                        } else {
                            parse = Uri.parse(uri2);
                        }
                        if (l07Var2.b != null && l07Var2.a == null) {
                            z = false;
                        } else {
                            z = true;
                        }
                        wyh.q(z);
                        if (parse != null) {
                            if (l07Var2.a != null) {
                                m07Var = new m07(l07Var2);
                            } else {
                                m07Var = uri3;
                            }
                            p07Var = new p07(parse, null, m07Var, null, list, null, gj9Var, -9223372036854775807L);
                        } else {
                            p07Var = uri3;
                        }
                        u07 u07Var3 = new u07("", new j07(i07Var), p07Var, new o07(n07Var), c17.M, q07Var);
                        u07Var3.b.getClass();
                        ri0VarArr[i2] = new n69(u07Var3, gj2Var, c18Var, cl2Var.s(u07Var3), d8iVar, 1048576, et4Var2);
                        i++;
                        uri = uri3;
                    }
                    d = new sa7(ri0VarArr);
                }
                boolean z2 = this.d;
                k07 k07Var = u07Var2.e;
                if (k07Var.b != 0 || k07Var.d != Long.MIN_VALUE || k07Var.f) {
                    i64 i64Var = new i64(d);
                    k07 k07Var2 = u07Var2.e;
                    wyh.q(!i64Var.c);
                    i64Var.e = k07Var2.a();
                    wyh.q(!i64Var.c);
                    i64Var.b = z2;
                    i64Var.c = true;
                    d = new il2(i64Var);
                }
                u07Var2.b.getClass();
                if (u07Var2.b.d == null) {
                    return d;
                }
                tgg.g("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                xha.p(e);
                return null;
            }
        }
        long j = p07Var2.h;
        String str = lbf.a;
        throw null;
    }
}
