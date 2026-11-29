package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class te1 implements e8c {
    public final dj4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final wk2 e;
    public final wk2 f;

    public te1(Context context, wk2 wk2Var, wk2 wk2Var2) {
        ry5 ry5Var = new ry5();
        h60 h60Var = h60.a;
        ry5Var.a(bi0.class, h60Var);
        ry5Var.a(y80.class, h60Var);
        o60 o60Var = o60.a;
        ry5Var.a(dg6.class, o60Var);
        ry5Var.a(db0.class, o60Var);
        i60 i60Var = i60.a;
        ry5Var.a(ok2.class, i60Var);
        ry5Var.a(z80.class, i60Var);
        g60 g60Var = g60.a;
        ry5Var.a(cl.class, g60Var);
        ry5Var.a(w80.class, g60Var);
        n60 n60Var = n60.a;
        ry5Var.a(ag6.class, n60Var);
        ry5Var.a(cb0.class, n60Var);
        j60 j60Var = j60.a;
        ry5Var.a(hr2.class, j60Var);
        ry5Var.a(a90.class, j60Var);
        m60 m60Var = m60.a;
        ry5Var.a(g94.class, m60Var);
        ry5Var.a(va0.class, m60Var);
        l60 l60Var = l60.a;
        ry5Var.a(f94.class, l60Var);
        ry5Var.a(ua0.class, l60Var);
        p60 p60Var = p60.a;
        ry5Var.a(mn7.class, p60Var);
        ry5Var.a(fb0.class, p60Var);
        k60 k60Var = k60.a;
        ry5Var.a(i84.class, k60Var);
        ry5Var.a(ta0.class, k60Var);
        ry5Var.d = true;
        this.a = new dj4(ry5Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(q61.c);
        this.e = wk2Var2;
        this.f = wk2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(b10.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.ra0 a(defpackage.ra0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te1.a(ra0):ra0");
    }
}
