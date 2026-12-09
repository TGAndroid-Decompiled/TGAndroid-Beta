package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class dp4 extends View {
    public final RectF a;
    public final ok4 b;
    public long c;
    public final gp4 d;

    public dp4(gp4 gp4Var, Activity activity) {
        super(activity);
        this.d = gp4Var;
        this.a = new RectF();
        this.b = new ok4(this, (byte) 7);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        gp4 gp4Var = this.d;
        km8 km8Var = gp4Var.b;
        long duration = km8Var.getDuration();
        if (duration > 0 && nwb.k2 != null) {
            float a = r2f.a(((float) km8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = bm.O(1.5f);
            RectF rectF = this.a;
            rectF.set(O, O, getWidth() - O, getHeight() - O);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, nwb.k2);
        }
        ok4 ok4Var = this.b;
        removeCallbacks(ok4Var);
        if (gp4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            gp4Var.u();
        }
        if (km8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(ok4Var, 250L);
        }
    }
}
