package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class rg1 implements o9e {
    public final bl3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final xn2 e;
    public final xn2 f;

    public rg1(Context context, xn2 xn2Var, xn2 xn2Var2) {
        o96 o96Var = new o96();
        z70 z70Var = z70.a;
        o96Var.c(tj0.class, z70Var);
        o96Var.c(qa0.class, z70Var);
        g80 g80Var = g80.a;
        o96Var.c(hr6.class, g80Var);
        o96Var.c(vc0.class, g80Var);
        a80 a80Var = a80.a;
        o96Var.c(pn2.class, a80Var);
        o96Var.c(ra0.class, a80Var);
        y70 y70Var = y70.a;
        o96Var.c(vl.class, y70Var);
        o96Var.c(oa0.class, y70Var);
        f80 f80Var = f80.a;
        o96Var.c(er6.class, f80Var);
        o96Var.c(uc0.class, f80Var);
        b80 b80Var = b80.a;
        o96Var.c(mu2.class, b80Var);
        o96Var.c(sa0.class, b80Var);
        e80 e80Var = e80.a;
        o96Var.c(if4.class, e80Var);
        o96Var.c(nc0.class, e80Var);
        d80 d80Var = d80.a;
        o96Var.c(hf4.class, d80Var);
        o96Var.c(mc0.class, d80Var);
        h80 h80Var = h80.a;
        o96Var.c(iz7.class, h80Var);
        o96Var.c(xc0.class, h80Var);
        c80 c80Var = c80.a;
        o96Var.c(he4.class, c80Var);
        o96Var.c(lc0.class, c80Var);
        o96Var.d = true;
        this.a = new bl3(o96Var, (byte) 14);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(n81.c);
        this.e = xn2Var2;
        this.f = xn2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(w50.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.jc0 a(defpackage.jc0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg1.a(jc0):jc0");
    }
}
