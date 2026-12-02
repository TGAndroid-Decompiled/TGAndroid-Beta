package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class te1 implements cbc {
    public final co4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final el2 e;
    public final el2 f;

    public te1(Context context, el2 el2Var, el2 el2Var2) {
        r06 r06Var = new r06();
        e60 e60Var = e60.a;
        r06Var.a(yh0.class, e60Var);
        r06Var.a(v80.class, e60Var);
        l60 l60Var = l60.a;
        r06Var.a(fi6.class, l60Var);
        r06Var.a(ab0.class, l60Var);
        f60 f60Var = f60.a;
        r06Var.a(wk2.class, f60Var);
        r06Var.a(w80.class, f60Var);
        d60 d60Var = d60.a;
        r06Var.a(jk.class, d60Var);
        r06Var.a(t80.class, d60Var);
        k60 k60Var = k60.a;
        r06Var.a(ci6.class, k60Var);
        r06Var.a(za0.class, k60Var);
        g60 g60Var = g60.a;
        r06Var.a(rr2.class, g60Var);
        r06Var.a(x80.class, g60Var);
        j60 j60Var = j60.a;
        r06Var.a(ea4.class, j60Var);
        r06Var.a(sa0.class, j60Var);
        i60 i60Var = i60.a;
        r06Var.a(da4.class, i60Var);
        r06Var.a(ra0.class, i60Var);
        m60 m60Var = m60.a;
        r06Var.a(jp7.class, m60Var);
        r06Var.a(cb0.class, m60Var);
        h60 h60Var = h60.a;
        r06Var.a(g94.class, h60Var);
        r06Var.a(qa0.class, h60Var);
        r06Var.d = true;
        this.a = new co4(r06Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(o61.c);
        this.e = el2Var2;
        this.f = el2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(z00.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.oa0 a(defpackage.oa0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te1.a(oa0):oa0");
    }
}
