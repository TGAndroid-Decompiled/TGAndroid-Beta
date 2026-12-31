package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class ue1 implements kcf {
    public final bn3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final wj2 e;
    public final wj2 f;

    public ue1(Context context, wj2 wj2Var, wj2 wj2Var2) {
        h06 h06Var = new h06();
        e70 e70Var = e70.a;
        h06Var.a(ui0.class, e70Var);
        h06Var.a(v90.class, e70Var);
        l70 l70Var = l70.a;
        h06Var.a(ei6.class, l70Var);
        h06Var.a(ac0.class, l70Var);
        f70 f70Var = f70.a;
        h06Var.a(oj2.class, f70Var);
        h06Var.a(w90.class, f70Var);
        d70 d70Var = d70.a;
        h06Var.a(kl.class, d70Var);
        h06Var.a(t90.class, d70Var);
        k70 k70Var = k70.a;
        h06Var.a(bi6.class, k70Var);
        h06Var.a(zb0.class, k70Var);
        g70 g70Var = g70.a;
        h06Var.a(iq2.class, g70Var);
        h06Var.a(x90.class, g70Var);
        j70 j70Var = j70.a;
        h06Var.a(s94.class, j70Var);
        h06Var.a(sb0.class, j70Var);
        i70 i70Var = i70.a;
        h06Var.a(r94.class, i70Var);
        h06Var.a(rb0.class, i70Var);
        m70 m70Var = m70.a;
        h06Var.a(bp7.class, m70Var);
        h06Var.a(cc0.class, m70Var);
        h70 h70Var = h70.a;
        h06Var.a(s84.class, h70Var);
        h06Var.a(qb0.class, h70Var);
        h06Var.d = true;
        this.a = new bn3(h06Var, (byte) 14);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(y61.c);
        this.e = wj2Var2;
        this.f = wj2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(c50.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.ob0 a(defpackage.ob0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue1.a(ob0):ob0");
    }
}
