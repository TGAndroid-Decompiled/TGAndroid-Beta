package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class df1 implements kdc {
    public final dd3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final nl2 e;
    public final nl2 f;

    public df1(Context context, nl2 nl2Var, nl2 nl2Var2) {
        j26 j26Var = new j26();
        p60 p60Var = p60.a;
        j26Var.a(ki0.class, p60Var);
        j26Var.a(g90.class, p60Var);
        w60 w60Var = w60.a;
        j26Var.a(zj6.class, w60Var);
        j26Var.a(lb0.class, w60Var);
        q60 q60Var = q60.a;
        j26Var.a(fl2.class, q60Var);
        j26Var.a(h90.class, q60Var);
        o60 o60Var = o60.a;
        j26Var.a(vk.class, o60Var);
        j26Var.a(e90.class, o60Var);
        v60 v60Var = v60.a;
        j26Var.a(wj6.class, v60Var);
        j26Var.a(kb0.class, v60Var);
        r60 r60Var = r60.a;
        j26Var.a(as2.class, r60Var);
        j26Var.a(i90.class, r60Var);
        u60 u60Var = u60.a;
        j26Var.a(ka4.class, u60Var);
        j26Var.a(db0.class, u60Var);
        t60 t60Var = t60.a;
        j26Var.a(ja4.class, t60Var);
        j26Var.a(cb0.class, t60Var);
        x60 x60Var = x60.a;
        j26Var.a(vq7.class, x60Var);
        j26Var.a(nb0.class, x60Var);
        s60 s60Var = s60.a;
        j26Var.a(n94.class, s60Var);
        j26Var.a(bb0.class, s60Var);
        j26Var.d = true;
        this.a = new dd3(j26Var, (byte) 16);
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
            throw new IllegalArgumentException(j10.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.za0 a(defpackage.za0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df1.a(za0):za0");
    }
}
