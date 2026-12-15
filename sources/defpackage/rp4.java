package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class rp4 extends View {
    public final RectF a;
    public final kl4 b;
    public long c;
    public final tp4 d;

    public rp4(tp4 tp4Var, Activity activity) {
        super(activity);
        this.d = tp4Var;
        this.a = new RectF();
        this.b = new kl4(this, (byte) 5);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        tp4 tp4Var = this.d;
        dn8 dn8Var = tp4Var.b;
        long duration = dn8Var.getDuration();
        if (duration > 0 && cyb.e2 != null) {
            float a = m4f.a(((float) dn8Var.n()) / ((float) duration), 0.0f, 1.0f);
            float O = bm.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, cyb.e2);
        }
        kl4 kl4Var = this.b;
        removeCallbacks(kl4Var);
        if (tp4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            tp4Var.u();
        }
        if (dn8Var.k()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(kl4Var, 250L);
        }
    }
}
