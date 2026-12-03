package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class ue1 implements cbc {
    public final do4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final fl2 e;
    public final fl2 f;

    public ue1(Context context, fl2 fl2Var, fl2 fl2Var2) {
        s06 s06Var = new s06();
        f60 f60Var = f60.a;
        s06Var.a(zh0.class, f60Var);
        s06Var.a(w80.class, f60Var);
        m60 m60Var = m60.a;
        s06Var.a(gi6.class, m60Var);
        s06Var.a(bb0.class, m60Var);
        g60 g60Var = g60.a;
        s06Var.a(xk2.class, g60Var);
        s06Var.a(x80.class, g60Var);
        e60 e60Var = e60.a;
        s06Var.a(kk.class, e60Var);
        s06Var.a(u80.class, e60Var);
        l60 l60Var = l60.a;
        s06Var.a(di6.class, l60Var);
        s06Var.a(ab0.class, l60Var);
        h60 h60Var = h60.a;
        s06Var.a(sr2.class, h60Var);
        s06Var.a(y80.class, h60Var);
        k60 k60Var = k60.a;
        s06Var.a(ea4.class, k60Var);
        s06Var.a(ta0.class, k60Var);
        j60 j60Var = j60.a;
        s06Var.a(da4.class, j60Var);
        s06Var.a(sa0.class, j60Var);
        n60 n60Var = n60.a;
        s06Var.a(jp7.class, n60Var);
        s06Var.a(db0.class, n60Var);
        i60 i60Var = i60.a;
        s06Var.a(h94.class, i60Var);
        s06Var.a(ra0.class, i60Var);
        s06Var.d = true;
        this.a = new do4(s06Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(p61.c);
        this.e = fl2Var2;
        this.f = fl2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(a10.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.pa0 a(defpackage.pa0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue1.a(pa0):pa0");
    }
}
