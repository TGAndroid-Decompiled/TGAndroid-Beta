package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class df1 implements dic {
    public final pr4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final zl2 e;
    public final zl2 f;

    public df1(Context context, zl2 zl2Var, zl2 zl2Var2) {
        v36 v36Var = new v36();
        q60 q60Var = q60.a;
        v36Var.a(ki0.class, q60Var);
        v36Var.a(h90.class, q60Var);
        x60 x60Var = x60.a;
        v36Var.a(ml6.class, x60Var);
        v36Var.a(mb0.class, x60Var);
        r60 r60Var = r60.a;
        v36Var.a(rl2.class, r60Var);
        v36Var.a(i90.class, r60Var);
        p60 p60Var = p60.a;
        v36Var.a(wk.class, p60Var);
        v36Var.a(f90.class, p60Var);
        w60 w60Var = w60.a;
        v36Var.a(jl6.class, w60Var);
        v36Var.a(lb0.class, w60Var);
        s60 s60Var = s60.a;
        v36Var.a(ks2.class, s60Var);
        v36Var.a(j90.class, s60Var);
        v60 v60Var = v60.a;
        v36Var.a(ya4.class, v60Var);
        v36Var.a(eb0.class, v60Var);
        u60 u60Var = u60.a;
        v36Var.a(xa4.class, u60Var);
        v36Var.a(db0.class, u60Var);
        y60 y60Var = y60.a;
        v36Var.a(zs7.class, y60Var);
        v36Var.a(ob0.class, y60Var);
        t60 t60Var = t60.a;
        v36Var.a(ba4.class, t60Var);
        v36Var.a(cb0.class, t60Var);
        v36Var.d = true;
        this.a = new pr4(v36Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(z61.c);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df1.a(ab0):ab0");
    }
}
