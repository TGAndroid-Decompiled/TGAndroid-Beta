package defpackage;

import android.content.Context;
import android.net.Uri;
import j$.util.Objects;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
public final class pd3 implements x27 {
    public final dn2 a;
    public final t07 b;
    public mof c;

    public pd3(Context context, jc3 jc3Var) {
        t07 t07Var = new t07(context, (byte) 20);
        mof mofVar = new mof((byte) 17);
        this.b = t07Var;
        this.c = mofVar;
        dn2 dn2Var = new dn2(jc3Var, mofVar);
        this.a = dn2Var;
        if (t07Var != ((t07) dn2Var.e)) {
            dn2Var.e = t07Var;
            ((HashMap) dn2Var.c).clear();
            ((HashMap) dn2Var.d).clear();
        }
    }

    public static x27 e(Class cls, t07 t07Var) {
        try {
            return (x27) cls.getConstructor(l83.class).newInstance(t07Var);
        } catch (Exception e) {
            wka.k(e);
            return null;
        }
    }

    @Override
    public final x27 a() {
        dn2 dn2Var = this.a;
        synchronized (((jc3) dn2Var.b)) {
        }
        for (x27 x27Var : ((HashMap) dn2Var.d).values()) {
            x27Var.a();
        }
        return this;
    }

    @Override
    public final x27 b() {
        synchronized (((jc3) this.a.b)) {
        }
        return this;
    }

    @Override
    public final x27 c(mof mofVar) {
        this.c = mofVar;
        dn2 dn2Var = this.a;
        dn2Var.f = mofVar;
        jc3 jc3Var = (jc3) dn2Var.b;
        synchronized (jc3Var) {
            jc3Var.b = mofVar;
        }
        for (x27 x27Var : ((HashMap) dn2Var.d).values()) {
            x27Var.c(mofVar);
        }
        return this;
    }

    @Override
    public final ch0 d(iw6 iw6Var) {
        dw6 dw6Var;
        boolean z;
        int i;
        Uri parse;
        boolean z2;
        dw6 dw6Var2;
        aw6 aw6Var;
        dw6 dw6Var3;
        long j;
        Uri uri;
        String str;
        uv6 uv6Var;
        String str2;
        boolean z3;
        dw6 dw6Var4;
        aw6 aw6Var2;
        zv6 zv6Var;
        iw6 iw6Var2 = iw6Var;
        iw6Var2.b.getClass();
        String scheme = iw6Var2.b.a.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        boolean equals = Objects.equals(iw6Var2.b.b, "application/x-image-uri");
        dw6 dw6Var5 = iw6Var2.b;
        if (!equals) {
            int M = mhc.M(dw6Var5.a, dw6Var5.b);
            if (iw6Var2.b.h != -9223372036854775807L) {
                jc3 jc3Var = (jc3) this.a.b;
                synchronized (jc3Var) {
                    jc3Var.c = true;
                }
                this.a.G();
            }
            try {
                dn2 dn2Var = this.a;
                HashMap hashMap = (HashMap) dn2Var.d;
                x27 x27Var = (x27) hashMap.get(Integer.valueOf(M));
                if (x27Var == null) {
                    x27Var = (x27) dn2Var.p(M).get();
                    x27Var.c((mof) dn2Var.f);
                    x27Var.a();
                    x27Var.b();
                    hashMap.put(Integer.valueOf(M), x27Var);
                }
                bw6 a = iw6Var2.c.a();
                cw6 cw6Var = iw6Var2.c;
                if (cw6Var.a == -9223372036854775807L) {
                    a.a = -9223372036854775807L;
                }
                if (cw6Var.d == -3.4028235E38f) {
                    a.d = -3.4028235E38f;
                }
                if (cw6Var.e == -3.4028235E38f) {
                    a.e = -3.4028235E38f;
                }
                if (cw6Var.b == -9223372036854775807L) {
                    a.b = -9223372036854775807L;
                }
                if (cw6Var.c == -9223372036854775807L) {
                    a.c = -9223372036854775807L;
                }
                cw6 cw6Var2 = new cw6(a);
                if (!cw6Var2.equals(iw6Var2.c)) {
                    zv6 zv6Var2 = new zv6();
                    List list = Collections.EMPTY_LIST;
                    mr5 mr5Var = or5.b;
                    or5 or5Var = de9.e;
                    ew6 ew6Var = ew6.d;
                    wv6 a2 = iw6Var2.e.a();
                    String str3 = iw6Var2.a;
                    qw6 qw6Var = iw6Var2.d;
                    iw6Var2.c.a();
                    ew6 ew6Var2 = iw6Var2.f;
                    dw6 dw6Var6 = iw6Var2.b;
                    if (dw6Var6 != null) {
                        String str4 = dw6Var6.f;
                        String str5 = dw6Var6.b;
                        Uri uri2 = dw6Var6.a;
                        list = dw6Var6.e;
                        or5Var = dw6Var6.g;
                        dw6Var3 = null;
                        aw6 aw6Var3 = dw6Var6.c;
                        if (aw6Var3 != null) {
                            i = 0;
                            ?? obj = new Object();
                            z = true;
                            obj.a = aw6Var3.a;
                            obj.b = aw6Var3.b;
                            obj.c = aw6Var3.c;
                            obj.d = aw6Var3.d;
                            obj.e = aw6Var3.e;
                            obj.f = aw6Var3.f;
                            obj.g = aw6Var3.g;
                            obj.h = aw6Var3.h;
                            zv6Var = obj;
                        } else {
                            z = true;
                            i = 0;
                            zv6Var = new zv6();
                        }
                        uv6 uv6Var2 = dw6Var6.d;
                        j = dw6Var6.h;
                        zv6Var2 = zv6Var;
                        uv6Var = uv6Var2;
                        str = str5;
                        uri = uri2;
                        str2 = str4;
                    } else {
                        dw6Var3 = null;
                        z = true;
                        i = 0;
                        j = -9223372036854775807L;
                        uri = null;
                        str = null;
                        uv6Var = null;
                        str2 = null;
                    }
                    List list2 = list;
                    or5 or5Var2 = or5Var;
                    bw6 a3 = cw6Var2.a();
                    if (zv6Var2.b != null && zv6Var2.a == null) {
                        z3 = i;
                    } else {
                        z3 = z;
                    }
                    y1f.p(z3);
                    if (uri != null) {
                        if (zv6Var2.a != null) {
                            aw6Var2 = new aw6(zv6Var2);
                        } else {
                            aw6Var2 = dw6Var3;
                        }
                        dw6Var4 = new dw6(uri, str, aw6Var2, uv6Var, list2, str2, or5Var2, j);
                    } else {
                        dw6Var4 = dw6Var3;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str6 = str3;
                    ?? xv6Var = new xv6(a2);
                    cw6 cw6Var3 = new cw6(a3);
                    if (qw6Var == null) {
                        qw6Var = qw6.M;
                    }
                    iw6Var2 = new iw6(str6, xv6Var, dw6Var4, cw6Var3, qw6Var, ew6Var2);
                    dw6Var = dw6Var3;
                } else {
                    dw6Var = null;
                    z = true;
                    i = 0;
                }
                ch0 d = x27Var.d(iw6Var2);
                or5 or5Var3 = iw6Var2.b.g;
                if (!or5Var3.isEmpty()) {
                    ch0[] ch0VarArr = new ch0[or5Var3.size() + 1];
                    ch0VarArr[i] = d;
                    for (int i2 = i; i2 < or5Var3.size(); i2++) {
                        iq4 iq4Var = new iq4();
                        iq4Var.s = pj7.n(((hw6) or5Var3.get(i2)).b);
                        iq4Var.d = ((hw6) or5Var3.get(i2)).c;
                        iq4Var.e = ((hw6) or5Var3.get(i2)).d;
                        iq4Var.f = ((hw6) or5Var3.get(i2)).e;
                        iq4Var.b = ((hw6) or5Var3.get(i2)).f;
                        iq4Var.a = ((hw6) or5Var3.get(i2)).g;
                        jq4 jq4Var = new jq4(iq4Var);
                        r82 r82Var = new r82(this, jq4Var, (byte) 22);
                        t07 t07Var = this.b;
                        s38 s38Var = new s38(r82Var, (byte) 21);
                        u07 u07Var = new u07();
                        rcf rcfVar = new rcf((byte) 17);
                        if (this.c.i(jq4Var)) {
                            iq4 a4 = jq4Var.a();
                            a4.s = pj7.n("application/x-media3-cues");
                            a4.k = jq4Var.t;
                            a4.T = this.c.B(jq4Var);
                            jq4Var = new jq4(a4);
                        }
                        jq4 jq4Var2 = jq4Var;
                        int i3 = i2 + 1;
                        String uri3 = ((hw6) or5Var3.get(i2)).a.toString();
                        wv6 wv6Var = new wv6();
                        zv6 zv6Var3 = new zv6();
                        List list3 = Collections.EMPTY_LIST;
                        mr5 mr5Var2 = or5.b;
                        de9 de9Var = de9.e;
                        bw6 bw6Var = new bw6();
                        ew6 ew6Var3 = ew6.d;
                        if (uri3 == null) {
                            parse = dw6Var;
                        } else {
                            parse = Uri.parse(uri3);
                        }
                        if (zv6Var3.b != null && zv6Var3.a == null) {
                            z2 = i;
                        } else {
                            z2 = z;
                        }
                        y1f.p(z2);
                        if (parse != null) {
                            if (zv6Var3.a != null) {
                                aw6Var = new aw6(zv6Var3);
                            } else {
                                aw6Var = dw6Var;
                            }
                            dw6Var2 = new dw6(parse, null, aw6Var, null, list3, null, de9Var, -9223372036854775807L);
                        } else {
                            dw6Var2 = dw6Var;
                        }
                        iw6 iw6Var3 = new iw6("", new xv6(wv6Var), dw6Var2, new cw6(bw6Var), qw6.M, ew6Var3);
                        iw6Var3.b.getClass();
                        ch0VarArr[i3] = new x09(iw6Var3, t07Var, s38Var, u07Var.H(iw6Var3), rcfVar, 1048576, jq4Var2);
                    }
                    d = new m67(ch0VarArr);
                }
                yv6 yv6Var = iw6Var2.e;
                if (yv6Var.b != 0 || yv6Var.d != Long.MIN_VALUE || yv6Var.f) {
                    px pxVar = new px(d);
                    yv6 yv6Var2 = iw6Var2.e;
                    y1f.p(!pxVar.b);
                    pxVar.d = yv6Var2.a();
                    y1f.p(!pxVar.b);
                    pxVar.b = z;
                    d = new qk2(pxVar);
                }
                iw6Var2.b.getClass();
                if (iw6Var2.b.d == null) {
                    return d;
                }
                bld.f("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return d;
            } catch (ClassNotFoundException e) {
                wka.k(e);
                return null;
            }
        }
        long j2 = dw6Var5.h;
        String str7 = mhc.a;
        throw null;
    }
}
