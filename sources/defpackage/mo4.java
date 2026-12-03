package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class mo4 extends View {
    public final RectF a;
    public final ul4 b;
    public long c;
    public final po4 d;

    public mo4(po4 po4Var, Activity activity) {
        super(activity);
        this.d = po4Var;
        this.a = new RectF();
        this.b = new ul4(this, (byte) 4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        po4 po4Var = this.d;
        nj8 nj8Var = po4Var.b;
        long duration = nj8Var.getDuration();
        if (duration > 0 && wtb.k2 != null) {
            float a = yze.a(((float) nj8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = ol.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, wtb.k2);
        }
        ul4 ul4Var = this.b;
        removeCallbacks(ul4Var);
        if (po4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            po4Var.u();
        }
        if (nj8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(ul4Var, 250L);
        }
    }
}
