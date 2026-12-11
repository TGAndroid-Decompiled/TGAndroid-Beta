package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class bp4 extends View {
    public final RectF a;
    public final wk4 b;
    public long c;
    public final ep4 d;

    public bp4(ep4 ep4Var, Activity activity) {
        super(activity);
        this.d = ep4Var;
        this.a = new RectF();
        this.b = new wk4(this, (byte) 5);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ep4 ep4Var = this.d;
        am8 am8Var = ep4Var.b;
        long duration = am8Var.getDuration();
        if (duration > 0 && jwb.k2 != null) {
            float a = i2f.a(((float) am8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = am.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, jwb.k2);
        }
        wk4 wk4Var = this.b;
        removeCallbacks(wk4Var);
        if (ep4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            ep4Var.u();
        }
        if (am8Var.f()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(wk4Var, 250L);
        }
    }
}
