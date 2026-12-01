package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class un4 extends View {
    public final RectF a;
    public final ql4 b;
    public long c;
    public final xn4 d;

    public un4(xn4 xn4Var, Activity activity) {
        super(activity);
        this.d = xn4Var;
        this.a = new RectF();
        this.b = new ql4(this, (byte) 3);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        xn4 xn4Var = this.d;
        xi8 xi8Var = xn4Var.b;
        long duration = xi8Var.getDuration();
        if (duration > 0 && ctb.k2 != null) {
            float a = aze.a(((float) xi8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = gl.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, ctb.k2);
        }
        ql4 ql4Var = this.b;
        removeCallbacks(ql4Var);
        if (xn4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            xn4Var.u();
        }
        if (xi8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(ql4Var, 250L);
        }
    }
}
