package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class hf1 implements kfc {
    public final wl4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final zl2 e;
    public final zl2 f;

    public hf1(Context context, zl2 zl2Var, zl2 zl2Var2) {
        h36 h36Var = new h36();
        q60 q60Var = q60.a;
        h36Var.a(ki0.class, q60Var);
        h36Var.a(h90.class, q60Var);
        x60 x60Var = x60.a;
        h36Var.a(xk6.class, x60Var);
        h36Var.a(mb0.class, x60Var);
        r60 r60Var = r60.a;
        h36Var.a(rl2.class, r60Var);
        h36Var.a(i90.class, r60Var);
        p60 p60Var = p60.a;
        h36Var.a(wk.class, p60Var);
        h36Var.a(f90.class, p60Var);
        w60 w60Var = w60.a;
        h36Var.a(uk6.class, w60Var);
        h36Var.a(lb0.class, w60Var);
        s60 s60Var = s60.a;
        h36Var.a(ms2.class, s60Var);
        h36Var.a(j90.class, s60Var);
        v60 v60Var = v60.a;
        h36Var.a(ab4.class, v60Var);
        h36Var.a(eb0.class, v60Var);
        u60 u60Var = u60.a;
        h36Var.a(za4.class, u60Var);
        h36Var.a(db0.class, u60Var);
        y60 y60Var = y60.a;
        h36Var.a(ur7.class, y60Var);
        h36Var.a(ob0.class, y60Var);
        t60 t60Var = t60.a;
        h36Var.a(da4.class, t60Var);
        h36Var.a(cb0.class, t60Var);
        h36Var.d = true;
        this.a = new wl4(h36Var, (byte) 12);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(c71.c);
        this.e = zl2Var2;
        this.f = zl2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(o40.j("Invalid url: ", str), e);
        }
    }

    public final defpackage.ab0 a(defpackage.ab0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf1.a(ab0):ab0");
    }
}
