package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class ef1 implements qdc {
    public final wr3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final nl2 e;
    public final nl2 f;

    public ef1(Context context, nl2 nl2Var, nl2 nl2Var2) {
        l26 l26Var = new l26();
        p60 p60Var = p60.a;
        l26Var.a(ji0.class, p60Var);
        l26Var.a(g90.class, p60Var);
        w60 w60Var = w60.a;
        l26Var.a(ak6.class, w60Var);
        l26Var.a(lb0.class, w60Var);
        q60 q60Var = q60.a;
        l26Var.a(fl2.class, q60Var);
        l26Var.a(h90.class, q60Var);
        o60 o60Var = o60.a;
        l26Var.a(wk.class, o60Var);
        l26Var.a(e90.class, o60Var);
        v60 v60Var = v60.a;
        l26Var.a(xj6.class, v60Var);
        l26Var.a(kb0.class, v60Var);
        r60 r60Var = r60.a;
        l26Var.a(bs2.class, r60Var);
        l26Var.a(i90.class, r60Var);
        u60 u60Var = u60.a;
        l26Var.a(la4.class, u60Var);
        l26Var.a(db0.class, u60Var);
        t60 t60Var = t60.a;
        l26Var.a(ka4.class, t60Var);
        l26Var.a(cb0.class, t60Var);
        x60 x60Var = x60.a;
        l26Var.a(ir7.class, x60Var);
        l26Var.a(nb0.class, x60Var);
        s60 s60Var = s60.a;
        l26Var.a(o94.class, s60Var);
        l26Var.a(bb0.class, s60Var);
        l26Var.d = true;
        this.a = new wr3(l26Var, (byte) 13);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(z61.c);
        this.e = nl2Var2;
        this.f = nl2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(k10.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.za0 a(defpackage.za0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef1.a(za0):za0");
    }
}
