package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
public final class op5 implements jv4 {
    public final pp5 a;

    public op5(pp5 pp5Var) {
        this.a = pp5Var;
    }

    @Override
    public final void o(Throwable th) {
        this.a.d.a(b94.a(2000, th));
    }

    @Override
    public final void onSuccess(Object obj) {
        qq4 qq4Var;
        Bitmap bitmap = (Bitmap) obj;
        this.a.i = (byte) 50;
        pq4 pq4Var = new pq4();
        pq4Var.A = bitmap.getHeight();
        pq4Var.z = bitmap.getWidth();
        pq4Var.s = rj7.n("image/raw");
        pq4Var.K = jm2.i;
        qq4 qq4Var2 = new qq4(pq4Var);
        if (this.a.e && Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
            pq4 a = qq4Var2.a();
            a.s = rj7.n("image/jpeg_r");
            qq4Var = new qq4(a);
        } else {
            qq4Var = qq4Var2;
        }
        try {
            this.a.d.g(2, qq4Var2);
            this.a.f.submit(new ih4(this, bitmap, qq4Var, (byte) 26));
        } catch (RuntimeException e) {
            this.a.d.a(b94.a(1000, e));
        }
    }
}
