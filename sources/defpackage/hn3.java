package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
public final class hn3 extends fje {
    public long H;
    public int I;
    public int J;
    public final ln3 K;
    public boolean x;
    public float y;

    public hn3(ln3 ln3Var, Context context) {
        super(context);
        this.K = ln3Var;
    }

    @Override
    public final void a() {
        ln3 ln3Var = this.K;
        Drawable drawable = ln3Var.S;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            Drawable drawable2 = ln3Var.S;
            int i = this.I;
            drawable2.setBounds(i, this.J, bounds.width() + i, bounds.height() + this.J);
        }
    }

    @Override
    public final void b() {
        ln3 ln3Var = this.K;
        Drawable drawable = ln3Var.S;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int M = (int) (this.y * nm.M(3.0f));
            int i = bounds.left;
            this.I = i;
            int i2 = bounds.top;
            this.J = i2;
            ln3Var.S.setBounds(i + M, nm.M(1.0f) + i2, bounds.width() + this.I + M, bounds.height() + nm.M(1.0f) + this.J);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.H;
            if (j > 17) {
                j = 17;
            }
            this.H = elapsedRealtime;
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
