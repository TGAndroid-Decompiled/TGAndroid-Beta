package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class sc3 implements y07 {
    public final jm2 a;
    public final th2 b;
    public rlf c;

    public sc3(Context context, mb3 mb3Var) {
        th2 th2Var = new th2(context);
        rlf rlfVar = new rlf((byte) 17);
        this.b = th2Var;
        this.c = rlfVar;
        jm2 jm2Var = new jm2(mb3Var, rlfVar);
        this.a = jm2Var;
        if (th2Var != ((th2) jm2Var.e)) {
            jm2Var.e = th2Var;
            ((HashMap) jm2Var.c).clear();
            ((HashMap) jm2Var.d).clear();
        }
    }

    public static y07 e(Class cls, th2 th2Var) {
        try {
            return (y07) cls.getConstructor(o73.class).newInstance(th2Var);
        } catch (Exception e) {
            eu9.l(e);
            return null;
        }
    }

    @Override
    public final y07 a() {
        jm2 jm2Var = this.a;
        synchronized (((mb3) jm2Var.b)) {
        }
        for (y07 y07Var : ((HashMap) jm2Var.d).values()) {
            y07Var.a();
        }
        return this;
    }

    @Override
    public final y07 b() {
        synchronized (((mb3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final y07 c(rlf rlfVar) {
        this.c = rlfVar;
        jm2 jm2Var = this.a;
        jm2Var.f = rlfVar;
        mb3 mb3Var = (mb3) jm2Var.b;
        synchronized (mb3Var) {
            mb3Var.b = rlfVar;
        }
        for (y07 y07Var : ((HashMap) jm2Var.d).values()) {
            y07Var.c(rlfVar);
        }
        return this;
    }

    @Override
    public final rg0 d(ju6 ju6Var) {
        eu6 eu6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        eu6 eu6Var2;
        bu6 bu6Var;
        eu6 eu6Var3;
        long j;
        Uri uri;
        String str;
        vt6 vt6Var;
        String str2;
        boolean z3;
        eu6 eu6Var4;
        bu6 bu6Var2;
        au6 au6Var;
        ju6 ju6Var2 = ju6Var;
        ju6Var2.b.getClass();
        String scheme = ju6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(ju6Var2.b.b, "application/x-image-uri");
        eu6 eu6Var5 = ju6Var2.b;
        if (!equals) {
            int M = xec.M(eu6Var5.a, eu6Var5.b);
            if (ju6Var2.b.h != -9223372036854775807L) {
                mb3 mb3Var = (mb3) this.a.b;
                synchronized (mb3Var) {
                    mb3Var.c = true;
                }
                this.a.F();
            }
            try {
                jm2 jm2Var = this.a;
                HashMap hashMap = (HashMap) jm2Var.d;
                y07 y07Var = (y07) hashMap.get(Integer.valueOf(M));
                if (y07Var == null) {
                    y07Var = (y07) jm2Var.s(M).get();
                    y07Var.c((rlf) jm2Var.f);
                    y07Var.a();
                    y07Var.b();
                    hashMap.put(Integer.valueOf(M), y07Var);
                }
                cu6 a = ju6Var2.c.a();
                du6 du6Var = ju6Var2.c;
                if (du6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (du6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (du6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (du6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (du6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                du6 du6Var2 = new du6(a);
                if (!du6Var2.equals(ju6Var2.c)) {
                    au6 au6Var2 = new au6();
                    List list = Collections.EMPTY_LIST;
                    mp5 mp5Var = op5.b;
                    op5 op5Var = rb9.e;
                    fu6 fu6Var = fu6.d;
                    xt6 a2 = ju6Var2.e.a();
                    String str3 = ju6Var2.a;
                    ru6 ru6Var = ju6Var2.d;
                    ju6Var2.c.a();
                    fu6 fu6Var2 = ju6Var2.f;
                    eu6 eu6Var6 = ju6Var2.b;
                    if (eu6Var6 != null) {
                        String str4 = eu6Var6.f;
                        String str5 = eu6Var6.b;
                        Uri uri2 = eu6Var6.a;
                        list = eu6Var6.e;
                        op5Var = eu6Var6.g;
                        eu6Var3 = null;
                        bu6 bu6Var3 = eu6Var6.c;
                        if (bu6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = bu6Var3.a;
                            obj.b = bu6Var3.b;
                            obj.c = bu6Var3.c;
                            obj.d = bu6Var3.d;
                            obj.e = bu6Var3.e;
                            obj.f = bu6Var3.f;
                            obj.g = bu6Var3.g;
                            obj.h = bu6Var3.h;
                            au6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            au6Var = new au6();
                        }
                        vt6 vt6Var2 = eu6Var6.d;
                        j = eu6Var6.h;
                        au6Var2 = au6Var;
                        vt6Var = vt6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        eu6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        vt6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    op5 op5Var2 = op5Var;
                    cu6 a3 = du6Var2.a();
                    if (au6Var2.b != null && au6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    yye.p(z3);
                    if (uri != null) {
                        if (au6Var2.a != null) {
                            bu6Var2 = new bu6(au6Var2);
                        } else {
                            bu6Var2 = eu6Var3;
                        }
                        eu6Var4 = new eu6(uri, str, bu6Var2, vt6Var, list2, str2, op5Var2, j);
                    } else {
                        eu6Var4 = eu6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? yt6Var = new yt6(a2);
                    du6 du6Var3 = new du6(a3);
                    if (ru6Var == null) {
                        ru6Var = ru6.M;
                    }
                    ju6Var2 = new ju6(str6, yt6Var, eu6Var4, du6Var3, ru6Var, fu6Var2);
                    eu6Var = eu6Var3;
                } else {
                    eu6Var = null;
                    z = true;
                    i = 0;
                }
                rg0 d = y07Var.d(ju6Var2);
                op5 op5Var3 = ju6Var2.b.g;
                if (!op5Var3.isEmpty()) {
                    rg0[] rg0VarArr = new rg0[op5Var3.size() + 1];
                    rg0VarArr[i] = d;
                    for (int i2 = i; i2 < op5Var3.size(); i2++) {
                        hp4 hp4Var = new hp4();
                        hp4Var.s = lh7.n(((iu6) op5Var3.get(i2)).b);
                        hp4Var.d = ((iu6) op5Var3.get(i2)).c;
                        hp4Var.e = ((iu6) op5Var3.get(i2)).d;
                        hp4Var.f = ((iu6) op5Var3.get(i2)).e;
                        hp4Var.b = ((iu6) op5Var3.get(i2)).f;
                        hp4Var.a = ((iu6) op5Var3.get(i2)).g;
                        ip4 ip4Var = new ip4(hp4Var);
                        w72 w72Var = new w72(this, ip4Var, (byte) 22);
                        th2 th2Var = this.b;
                        t08 t08Var = new t08(w72Var, (byte) 22);
                        vy6 vy6Var = new vy6();
                        w9f w9fVar = new w9f((byte) 17);
                        if (this.c.j(ip4Var)) {
                            hp4 a4 = ip4Var.a();
                            a4.s = lh7.n("application/x-media3-cues");
                            a4.k = ip4Var.t;
                            a4.T = this.c.y(ip4Var);
                            ip4Var = new ip4(a4);
                        }
                        ip4 ip4Var2 = ip4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((iu6) op5Var3.get(i2)).a.toString();
                        xt6 xt6Var = new xt6();
                        au6 au6Var3 = new au6();
                        List list3 = Collections.EMPTY_LIST;
                        mp5 mp5Var2 = op5.b;
                        rb9 rb9Var = rb9.e;
                        cu6 cu6Var = new cu6();
                        fu6 fu6Var3 = fu6.d;
                        if (uri3 == null) {
                            parse = eu6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (au6Var3.b != null && au6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        yye.p(z2);
                        if (parse != null) {
                            if (au6Var3.a != null) {
                                bu6Var = new bu6(au6Var3);
                            } else {
                                bu6Var = eu6Var;
                            }
                            eu6Var2 = new eu6(parse, null, bu6Var, null, list3, null, rb9Var, -9223372036854775807L);
                        } else {
                            eu6Var2 = eu6Var;
                        }
                        ju6 ju6Var3 = new ju6("", new yt6(xt6Var), eu6Var2, new du6(cu6Var), ru6.M, fu6Var3);
                        ju6Var3.b.getClass();
                        rg0VarArr[i3] = new ky8(ju6Var3, th2Var, t08Var, vy6Var.G(ju6Var3), w9fVar, 1048576, ip4Var2);
                    }
                    d = new m47(rg0VarArr);
                }
                zt6 zt6Var = ju6Var2.e;
                if (zt6Var.b != 0 || zt6Var.d != Long.MIN_VALUE || zt6Var.f) {
                    qx qxVar = new qx(d);
                    zt6 zt6Var2 = ju6Var2.e;
                    yye.p(!qxVar.b);
                    qxVar.d = zt6Var2.a();
                    yye.p(!qxVar.b);
                    qxVar.b = z;
                    d = new wj2(qxVar);
                }
                ju6Var2.b.getClass();
                if (ju6Var2.b.d == null) {
                    return d;
                }
                bid.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                eu9.l(e);
                return null;
            }
        }
        long j2 = eu6Var5.h;
        String str7 = xec.a;
        throw null;
    }
}
