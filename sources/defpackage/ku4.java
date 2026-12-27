package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class ku4 extends View {
    public final RectF a;
    private final Path b;
    public final bp4 c;
    public long d;
    public final mu4 e;

    public ku4(mu4 mu4Var, Activity activity) {
        super(activity);
        this.e = mu4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new bp4(this, (byte) 8);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        lu4 lu4Var;
        g6a g6aVar;
        mu4 mu4Var = this.e;
        boolean z = mu4Var.e;
        ev8 ev8Var = mu4Var.b;
        long duration = ev8Var.getDuration();
        if (duration > 0 && ord.e2 != null) {
            float a = x0h.a(((float) ev8Var.j()) / ((float) duration), 0.0f, 1.0f);
            float O = an.O(1.5f);
            if (z) {
                g6aVar = ev8Var.s0();
            } else {
                g6aVar = null;
            }
            g6a g6aVar2 = g6aVar;
            if (g6aVar2 != null) {
                g6aVar2.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, ord.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, ord.e2);
            }
        }
        if (z && ev8Var.H() && (lu4Var = mu4Var.k) != null) {
            lu4Var.invalidate();
        }
        bp4 bp4Var = this.c;
        removeCallbacks(bp4Var);
        if (mu4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            mu4Var.u();
        }
        if (ev8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(bp4Var, 250L);
        }
    }
}
