package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class vg1 implements bpc {
    public final ci3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final do2 e;
    public final do2 f;

    public vg1(Context context, do2 do2Var, do2 do2Var2) {
        t96 t96Var = new t96();
        b80 b80Var = b80.a;
        t96Var.c(wj0.class, b80Var);
        t96Var.c(sa0.class, b80Var);
        i80 i80Var = i80.a;
        t96Var.c(lr6.class, i80Var);
        t96Var.c(xc0.class, i80Var);
        c80 c80Var = c80.a;
        t96Var.c(vn2.class, c80Var);
        t96Var.c(ta0.class, c80Var);
        a80 a80Var = a80.a;
        t96Var.c(xl.class, a80Var);
        t96Var.c(qa0.class, a80Var);
        h80 h80Var = h80.a;
        t96Var.c(ir6.class, h80Var);
        t96Var.c(wc0.class, h80Var);
        d80 d80Var = d80.a;
        t96Var.c(su2.class, d80Var);
        t96Var.c(ua0.class, d80Var);
        g80 g80Var = g80.a;
        t96Var.c(nf4.class, g80Var);
        t96Var.c(pc0.class, g80Var);
        f80 f80Var = f80.a;
        t96Var.c(mf4.class, f80Var);
        t96Var.c(oc0.class, f80Var);
        j80 j80Var = j80.a;
        t96Var.c(xy7.class, j80Var);
        t96Var.c(zc0.class, j80Var);
        e80 e80Var = e80.a;
        t96Var.c(me4.class, e80Var);
        t96Var.c(nc0.class, e80Var);
        t96Var.d = true;
        this.a = new ci3(t96Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(r81.c);
        this.e = do2Var2;
        this.f = do2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(y50.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.lc0 a(defpackage.lc0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg1.a(lc0):lc0");
    }
}
