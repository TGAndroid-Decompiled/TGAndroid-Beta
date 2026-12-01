package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class he1 implements gac {
    public final uh4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final rk2 e;
    public final rk2 f;

    public he1(Context context, rk2 rk2Var, rk2 rk2Var2) {
        xz5 xz5Var = new xz5();
        r50 r50Var = r50.a;
        xz5Var.a(lh0.class, r50Var);
        xz5Var.a(i80.class, r50Var);
        y50 y50Var = y50.a;
        xz5Var.a(lh6.class, y50Var);
        xz5Var.a(na0.class, y50Var);
        s50 s50Var = s50.a;
        xz5Var.a(jk2.class, s50Var);
        xz5Var.a(j80.class, s50Var);
        q50 q50Var = q50.a;
        xz5Var.a(bk.class, q50Var);
        xz5Var.a(g80.class, q50Var);
        x50 x50Var = x50.a;
        xz5Var.a(ih6.class, x50Var);
        xz5Var.a(ma0.class, x50Var);
        t50 t50Var = t50.a;
        xz5Var.a(er2.class, t50Var);
        xz5Var.a(k80.class, t50Var);
        w50 w50Var = w50.a;
        xz5Var.a(k94.class, w50Var);
        xz5Var.a(fa0.class, w50Var);
        v50 v50Var = v50.a;
        xz5Var.a(j94.class, v50Var);
        xz5Var.a(ea0.class, v50Var);
        z50 z50Var = z50.a;
        xz5Var.a(to7.class, z50Var);
        xz5Var.a(pa0.class, z50Var);
        u50 u50Var = u50.a;
        xz5Var.a(m84.class, u50Var);
        xz5Var.a(da0.class, u50Var);
        xz5Var.d = true;
        this.a = new uh4(xz5Var, (byte) 12);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(c61.c);
        this.e = rk2Var2;
        this.f = rk2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(m00.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.ba0 a(defpackage.ba0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he1.a(ba0):ba0");
    }
}
