package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class ue1 implements qcc {
    public final yi4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final el2 e;
    public final el2 f;

    public ue1(Context context, el2 el2Var, el2 el2Var2) {
        b16 b16Var = new b16();
        f60 f60Var = f60.a;
        b16Var.a(zh0.class, f60Var);
        b16Var.a(w80.class, f60Var);
        m60 m60Var = m60.a;
        b16Var.a(qi6.class, m60Var);
        b16Var.a(bb0.class, m60Var);
        g60 g60Var = g60.a;
        b16Var.a(wk2.class, g60Var);
        b16Var.a(x80.class, g60Var);
        e60 e60Var = e60.a;
        b16Var.a(kk.class, e60Var);
        b16Var.a(u80.class, e60Var);
        l60 l60Var = l60.a;
        b16Var.a(ni6.class, l60Var);
        b16Var.a(ab0.class, l60Var);
        h60 h60Var = h60.a;
        b16Var.a(sr2.class, h60Var);
        b16Var.a(y80.class, h60Var);
        k60 k60Var = k60.a;
        b16Var.a(da4.class, k60Var);
        b16Var.a(ta0.class, k60Var);
        j60 j60Var = j60.a;
        b16Var.a(ca4.class, j60Var);
        b16Var.a(sa0.class, j60Var);
        n60 n60Var = n60.a;
        b16Var.a(up7.class, n60Var);
        b16Var.a(db0.class, n60Var);
        i60 i60Var = i60.a;
        b16Var.a(g94.class, i60Var);
        b16Var.a(ra0.class, i60Var);
        b16Var.d = true;
        this.a = new yi4(b16Var, (byte) 12);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(p61.c);
        this.e = el2Var2;
        this.f = el2Var;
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
