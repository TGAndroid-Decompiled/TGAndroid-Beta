package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
public final class ry5 implements e25 {
    public final sy5 a;

    public ry5(sy5 sy5Var) {
        this.a = sy5Var;
    }

    @Override
    public final void g(Throwable th) {
        this.a.d.a(xe4.a(2000, th));
    }

    @Override
    public final void onSuccess(Object obj) {
        ix4 ix4Var;
        Bitmap bitmap = (Bitmap) obj;
        this.a.i = (byte) 50;
        hx4 hx4Var = new hx4();
        hx4Var.A = bitmap.getHeight();
        hx4Var.z = bitmap.getWidth();
        hx4Var.s = zt7.n("image/raw");
        hx4Var.K = tq2.i;
        ix4 ix4Var2 = new ix4(hx4Var);
        if (this.a.e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            hx4 a = ix4Var2.a();
            a.s = zt7.n("image/jpeg_r");
            ix4Var = new ix4(a);
        } else {
            ix4Var = ix4Var2;
        }
        try {
            this.a.d.g(2, ix4Var2);
            this.a.f.submit(new qn4(this, bitmap, ix4Var, (byte) 25));
        } catch (RuntimeException e) {
            this.a.d.a(xe4.a(1000, e));
        }
    }
}
