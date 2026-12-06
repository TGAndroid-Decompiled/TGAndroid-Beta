package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
public final class em3 extends atb {
    public long E;
    public int F;
    public int G;
    public final im3 H;
    public boolean x;
    public float y;

    public em3(im3 im3Var, Context context) {
        super(context);
        this.H = im3Var;
    }

    @Override
    public final void a() {
        im3 im3Var = this.H;
        Drawable drawable = im3Var.P;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            Drawable drawable2 = im3Var.P;
            int i = this.F;
            drawable2.setBounds(i, this.G, bounds.width() + i, bounds.height() + this.G);
        }
    }

    @Override
    public final void b() {
        im3 im3Var = this.H;
        Drawable drawable = im3Var.P;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int M = (int) (this.y * ul.M(3.0f));
            int i = bounds.left;
            this.F = i;
            int i2 = bounds.top;
            this.G = i2;
            im3Var.P.setBounds(i + M, ul.M(1.0f) + i2, bounds.width() + this.F + M, bounds.height() + ul.M(1.0f) + this.G);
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
