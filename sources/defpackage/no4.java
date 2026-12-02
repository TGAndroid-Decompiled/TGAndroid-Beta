package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class no4 extends View {
    public final RectF a;
    public final vl4 b;
    public long c;
    public final qo4 d;

    public no4(qo4 qo4Var, Activity activity) {
        super(activity);
        this.d = qo4Var;
        this.a = new RectF();
        this.b = new vl4(this, (byte) 4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        qo4 qo4Var = this.d;
        oj8 oj8Var = qo4Var.b;
        long duration = oj8Var.getDuration();
        if (duration > 0 && xtb.k2 != null) {
            float a = zze.a(((float) oj8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = ol.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, xtb.k2);
        }
        vl4 vl4Var = this.b;
        removeCallbacks(vl4Var);
        if (qo4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            qo4Var.u();
        }
        if (oj8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(vl4Var, 250L);
        }
    }
}
