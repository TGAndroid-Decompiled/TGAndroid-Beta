package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
public final class vs5 implements zx4 {
    public final ws5 a;

    public vs5(ws5 ws5Var) {
        this.a = ws5Var;
    }

    @Override
    public final void h(Throwable th) {
        this.a.d.a(cb4.a(2000, th));
    }

    @Override
    public final void onSuccess(Object obj) {
        et4 et4Var;
        Bitmap bitmap = (Bitmap) obj;
        this.a.i = (byte) 50;
        dt4 dt4Var = new dt4();
        dt4Var.A = bitmap.getHeight();
        dt4Var.z = bitmap.getWidth();
        dt4Var.s = xn7.n("image/raw");
        dt4Var.K = xn2.i;
        et4 et4Var2 = new et4(dt4Var);
        if (this.a.e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            dt4 a = et4Var2.a();
            a.s = xn7.n("image/jpeg_r");
            et4Var = new et4(a);
        } else {
            et4Var = et4Var2;
        }
        try {
            this.a.d.g(2, et4Var2);
            this.a.f.submit(new oj4(this, bitmap, et4Var, (byte) 26));
        } catch (RuntimeException e) {
            this.a.d.a(cb4.a(1000, e));
        }
    }
}
