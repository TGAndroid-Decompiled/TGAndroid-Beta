package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class sp4 extends View {
    public final RectF a;
    public final ll4 b;
    public long c;
    public final up4 d;

    public sp4(up4 up4Var, Activity activity) {
        super(activity);
        this.d = up4Var;
        this.a = new RectF();
        this.b = new ll4(this, (byte) 5);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        up4 up4Var = this.d;
        en8 en8Var = up4Var.b;
        long duration = en8Var.getDuration();
        if (duration > 0 && eyb.e2 != null) {
            float a = o4f.a(((float) en8Var.n()) / ((float) duration), 0.0f, 1.0f);
            float O = bm.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, eyb.e2);
        }
        ll4 ll4Var = this.b;
        removeCallbacks(ll4Var);
        if (up4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            up4Var.u();
        }
        if (en8Var.k()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(ll4Var, 250L);
        }
    }
}
