package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
public final class iy5 implements y15 {
    public final jy5 a;

    public iy5(jy5 jy5Var) {
        this.a = jy5Var;
    }

    @Override
    public final void g(Throwable th) {
        this.a.d.a(qe4.a(2000, th));
    }

    @Override
    public final void onSuccess(Object obj) {
        cx4 cx4Var;
        Bitmap bitmap = (Bitmap) obj;
        this.a.i = (byte) 50;
        bx4 bx4Var = new bx4();
        bx4Var.A = bitmap.getHeight();
        bx4Var.z = bitmap.getWidth();
        bx4Var.s = vt7.n("image/raw");
        bx4Var.K = lq2.i;
        cx4 cx4Var2 = new cx4(bx4Var);
        if (this.a.e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            bx4 a = cx4Var2.a();
            a.s = vt7.n("image/jpeg_r");
            cx4Var = new cx4(a);
        } else {
            cx4Var = cx4Var2;
        }
        try {
            this.a.d.g(2, cx4Var2);
            this.a.f.submit(new jn4(this, bitmap, cx4Var, (byte) 25));
        } catch (RuntimeException e) {
            this.a.d.a(qe4.a(1000, e));
        }
    }
}
