package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class ud1 implements b9c {
    public final bj4 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final yj2 e;
    public final yj2 f;

    public ud1(Context context, yj2 yj2Var, yj2 yj2Var2) {
        zy5 zy5Var = new zy5();
        h50 h50Var = h50.a;
        zy5Var.a(bh0.class, h50Var);
        zy5Var.a(y70.class, h50Var);
        o50 o50Var = o50.a;
        zy5Var.a(ng6.class, o50Var);
        zy5Var.a(da0.class, o50Var);
        i50 i50Var = i50.a;
        zy5Var.a(qj2.class, i50Var);
        zy5Var.a(z70.class, i50Var);
        g50 g50Var = g50.a;
        zy5Var.a(ck.class, g50Var);
        zy5Var.a(w70.class, g50Var);
        n50 n50Var = n50.a;
        zy5Var.a(kg6.class, n50Var);
        zy5Var.a(ca0.class, n50Var);
        j50 j50Var = j50.a;
        zy5Var.a(lq2.class, j50Var);
        zy5Var.a(a80.class, j50Var);
        m50 m50Var = m50.a;
        zy5Var.a(o84.class, m50Var);
        zy5Var.a(v90.class, m50Var);
        l50 l50Var = l50.a;
        zy5Var.a(n84.class, l50Var);
        zy5Var.a(u90.class, l50Var);
        p50 p50Var = p50.a;
        zy5Var.a(tn7.class, p50Var);
        zy5Var.a(fa0.class, p50Var);
        k50 k50Var = k50.a;
        zy5Var.a(q74.class, k50Var);
        zy5Var.a(t90.class, k50Var);
        zy5Var.d = true;
        this.a = new bj4(zy5Var, (byte) 10);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(r51.c);
        this.e = yj2Var2;
        this.f = yj2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(b00.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.r90 a(defpackage.r90 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud1.a(r90):r90");
    }
}
