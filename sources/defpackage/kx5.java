package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
public final class kx5 implements z05 {
    public final lx5 a;

    public kx5(lx5 lx5Var) {
        this.a = lx5Var;
    }

    @Override
    public final void g(Throwable th) {
        this.a.d.a(td4.a(2000, th));
    }

    @Override
    public final void onSuccess(Object obj) {
        ew4 ew4Var;
        Bitmap bitmap = (Bitmap) obj;
        this.a.i = (byte) 50;
        dw4 dw4Var = new dw4();
        dw4Var.A = bitmap.getHeight();
        dw4Var.z = bitmap.getWidth();
        dw4Var.s = ns7.n("image/raw");
        dw4Var.K = rp2.i;
        ew4 ew4Var2 = new ew4(dw4Var);
        if (this.a.e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            dw4 a = ew4Var2.a();
            a.s = ns7.n("image/jpeg_r");
            ew4Var = new ew4(a);
        } else {
            ew4Var = ew4Var2;
        }
        try {
            this.a.d.g(2, ew4Var2);
            this.a.f.submit(new dn4(this, bitmap, ew4Var, (byte) 23));
        } catch (RuntimeException e) {
            this.a.d.a(td4.a(1000, e));
        }
    }
}
