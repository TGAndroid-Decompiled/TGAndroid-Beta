package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class bo4 extends View {
    public final RectF a;
    private final Path b;
    public final lj4 c;
    public long d;
    public final do4 e;

    public bo4(do4 do4Var, Activity activity) {
        super(activity);
        this.e = do4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new lj4(this, (byte) 7);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        co4 co4Var;
        ts9 ts9Var;
        do4 do4Var = this.e;
        boolean z = do4Var.e;
        sj8 sj8Var = do4Var.b;
        long duration = sj8Var.getDuration();
        if (duration > 0 && ave.e2 != null) {
            float a = o3i.a(((float) sj8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = pm.O(1.5f);
            if (z) {
                ts9Var = sj8Var.p0();
            } else {
                ts9Var = null;
            }
            ts9 ts9Var2 = ts9Var;
            if (ts9Var2 != null) {
                ts9Var2.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, ave.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, ave.e2);
            }
        }
        if (z && sj8Var.M() && (co4Var = do4Var.k) != null) {
            co4Var.invalidate();
        }
        lj4 lj4Var = this.c;
        removeCallbacks(lj4Var);
        if (do4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            do4Var.u();
        }
        if (sj8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(lj4Var, 250L);
        }
    }
}
