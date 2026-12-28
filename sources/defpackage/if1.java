package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;
public final class if1 implements l0f {
    public final yd3 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final il2 e;
    public final il2 f;

    public if1(Context context, il2 il2Var, il2 il2Var2) {
        r36 r36Var = new r36();
        j70 j70Var = j70.a;
        r36Var.a(aj0.class, j70Var);
        r36Var.a(aa0.class, j70Var);
        q70 q70Var = q70.a;
        r36Var.a(al6.class, q70Var);
        r36Var.a(fc0.class, q70Var);
        k70 k70Var = k70.a;
        r36Var.a(zk2.class, k70Var);
        r36Var.a(ba0.class, k70Var);
        i70 i70Var = i70.a;
        r36Var.a(il.class, i70Var);
        r36Var.a(y90.class, i70Var);
        p70 p70Var = p70.a;
        r36Var.a(xk6.class, p70Var);
        r36Var.a(ec0.class, p70Var);
        l70 l70Var = l70.a;
        r36Var.a(xr2.class, l70Var);
        r36Var.a(ca0.class, l70Var);
        o70 o70Var = o70.a;
        r36Var.a(sb4.class, o70Var);
        r36Var.a(xb0.class, o70Var);
        n70 n70Var = n70.a;
        r36Var.a(rb4.class, n70Var);
        r36Var.a(wb0.class, n70Var);
        r70 r70Var = r70.a;
        r36Var.a(cs7.class, r70Var);
        r36Var.a(hc0.class, r70Var);
        m70 m70Var = m70.a;
        r36Var.a(sa4.class, m70Var);
        r36Var.a(vb0.class, m70Var);
        r36Var.d = true;
        this.a = new yd3(r36Var, (byte) 21);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(j71.c);
        this.e = il2Var2;
        this.f = il2Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(h50.i("Invalid url: ", str), e);
        }
    }

    public final defpackage.tb0 a(defpackage.tb0 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if1.a(tb0):tb0");
    }
}
