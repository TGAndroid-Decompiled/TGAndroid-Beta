package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class jf1 implements d4f {
    public final zd3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final jl2 e;
    public final jl2 f;

    public jf1(Context context, jl2 jl2Var, jl2 jl2Var2) {
        s36 s36Var = new s36();
        j70 j70Var = j70.a;
        s36Var.a(aj0.class, j70Var);
        s36Var.a(aa0.class, j70Var);
        q70 q70Var = q70.a;
        s36Var.a(vl6.class, q70Var);
        s36Var.a(fc0.class, q70Var);
        k70 k70Var = k70.a;
        s36Var.a(al2.class, k70Var);
        s36Var.a(ba0.class, k70Var);
        i70 i70Var = i70.a;
        s36Var.a(il.class, i70Var);
        s36Var.a(y90.class, i70Var);
        p70 p70Var = p70.a;
        s36Var.a(sl6.class, p70Var);
        s36Var.a(ec0.class, p70Var);
        l70 l70Var = l70.a;
        s36Var.a(yr2.class, l70Var);
        s36Var.a(ca0.class, l70Var);
        o70 o70Var = o70.a;
        s36Var.a(tb4.class, o70Var);
        s36Var.a(xb0.class, o70Var);
        n70 n70Var = n70.a;
        s36Var.a(sb4.class, n70Var);
        s36Var.a(wb0.class, n70Var);
        r70 r70Var = r70.a;
        s36Var.a(ht7.class, r70Var);
        s36Var.a(hc0.class, r70Var);
        m70 m70Var = m70.a;
        s36Var.a(ta4.class, m70Var);
        s36Var.a(vb0.class, m70Var);
        s36Var.d = true;
        this.a = new zd3(s36Var, (byte) 21);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(k71.c);
        this.e = jl2Var2;
        this.f = jl2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(h50.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.tb0 a(defpackage.tb0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf1.a(tb0):tb0");
    }
}
