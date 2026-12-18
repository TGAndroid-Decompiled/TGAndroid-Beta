package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class lt4 extends View {
    public final RectF a;
    private final Path b;
    public final cp4 c;
    public long d;
    public final nt4 e;

    public lt4(nt4 nt4Var, Activity activity) {
        super(activity);
        this.e = nt4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new cp4(this, (byte) 5);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        mt4 mt4Var;
        a5a a5aVar;
        nt4 nt4Var = this.e;
        boolean z = nt4Var.e;
        wt8 wt8Var = nt4Var.b;
        long duration = wt8Var.getDuration();
        if (duration > 0 && j6c.e2 != null) {
            float a = dff.a(((float) wt8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = cm.O(1.5f);
            if (z) {
                a5aVar = wt8Var.o0();
            } else {
                a5aVar = null;
            }
            a5a a5aVar2 = a5aVar;
            if (a5aVar2 != null) {
                a5aVar2.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, j6c.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, j6c.e2);
            }
        }
        if (z && wt8Var.I() && (mt4Var = nt4Var.k) != null) {
            mt4Var.invalidate();
        }
        cp4 cp4Var = this.c;
        removeCallbacks(cp4Var);
        if (nt4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            nt4Var.u();
        }
        if (wt8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(cp4Var, 250L);
        }
    }
}
