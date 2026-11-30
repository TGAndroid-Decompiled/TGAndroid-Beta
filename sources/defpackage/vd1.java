package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class vd1 implements u7c {
    public final hk4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final xj2 e;
    public final xj2 f;

    public vd1(Context context, xj2 xj2Var, xj2 xj2Var2) {
        wx5 wx5Var = new wx5();
        h50 h50Var = h50.a;
        wx5Var.a(bh0.class, h50Var);
        wx5Var.a(y70.class, h50Var);
        o50 o50Var = o50.a;
        wx5Var.a(if6.class, o50Var);
        wx5Var.a(da0.class, o50Var);
        i50 i50Var = i50.a;
        wx5Var.a(pj2.class, i50Var);
        wx5Var.a(z70.class, i50Var);
        g50 g50Var = g50.a;
        wx5Var.a(bk.class, g50Var);
        wx5Var.a(w70.class, g50Var);
        n50 n50Var = n50.a;
        wx5Var.a(ff6.class, n50Var);
        wx5Var.a(ca0.class, n50Var);
        j50 j50Var = j50.a;
        wx5Var.a(kq2.class, j50Var);
        wx5Var.a(a80.class, j50Var);
        m50 m50Var = m50.a;
        wx5Var.a(m84.class, m50Var);
        wx5Var.a(v90.class, m50Var);
        l50 l50Var = l50.a;
        wx5Var.a(l84.class, l50Var);
        wx5Var.a(u90.class, l50Var);
        p50 p50Var = p50.a;
        wx5Var.a(rm7.class, p50Var);
        wx5Var.a(fa0.class, p50Var);
        k50 k50Var = k50.a;
        wx5Var.a(o74.class, k50Var);
        wx5Var.a(t90.class, k50Var);
        wx5Var.d = true;
        this.a = new hk4(wx5Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(r51.c);
        this.e = xj2Var2;
        this.f = xj2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(b00.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.r90 a(defpackage.r90 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd1.a(r90):r90");
    }
}
