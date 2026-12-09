package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
public final class im3 extends wtb {
    public long E;
    public int F;
    public int G;
    public final mm3 H;
    public boolean x;
    public float y;

    public im3(mm3 mm3Var, Context context) {
        super(context);
        this.H = mm3Var;
    }

    @Override
    public final void a() {
        mm3 mm3Var = this.H;
        Drawable drawable = mm3Var.P;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            Drawable drawable2 = mm3Var.P;
            int i = this.F;
            drawable2.setBounds(i, this.G, bounds.width() + i, bounds.height() + this.G);
        }
    }

    @Override
    public final void b() {
        mm3 mm3Var = this.H;
        Drawable drawable = mm3Var.P;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int M = (int) (this.y * bm.M(3.0f));
            int i = bounds.left;
            this.F = i;
            int i2 = bounds.top;
            this.G = i2;
            mm3Var.P.setBounds(i + M, bm.M(1.0f) + i2, bounds.width() + this.F + M, bounds.height() + bm.M(1.0f) + this.G);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.E;
            if (j > 17) {
                j = 17;
            }
            this.E = elapsedRealtime;
            boolean z = this.x;
            float f = this.y;
            if (!z) {
                float f2 = (((float) j) / 664.0f) + f;
                this.y = f2;
                if (f2 >= 1.0f) {
                    this.x = true;
                    this.y = 1.0f;
                }
            } else {
                float f3 = f - (((float) j) / 664.0f);
                this.y = f3;
                if (f3 <= 0.0f) {
                    this.x = false;
                    this.y = 0.0f;
                }
            }
            getTextView().invalidate();
        }
    }
}
