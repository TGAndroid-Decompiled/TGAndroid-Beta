package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class nq4 extends View {
    public final RectF a;
    private final Path b;
    public final al4 c;
    public long d;
    public final pq4 e;

    public nq4(pq4 pq4Var, Activity activity) {
        super(activity);
        this.e = pq4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new al4(this, (byte) 10);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        oq4 oq4Var;
        sy9 sy9Var;
        pq4 pq4Var = this.e;
        boolean z = pq4Var.e;
        mo8 mo8Var = pq4Var.b;
        long duration = mo8Var.getDuration();
        if (duration > 0 && yle.e2 != null) {
            float a = mvh.a(((float) mo8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = nm.O(1.5f);
            if (z) {
                sy9Var = mo8Var.b0();
            } else {
                sy9Var = null;
            }
            sy9 sy9Var2 = sy9Var;
            if (sy9Var2 != null) {
                sy9Var2.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, yle.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, yle.e2);
            }
        }
        if (z && mo8Var.E() && (oq4Var = pq4Var.k) != null) {
            oq4Var.invalidate();
        }
        al4 al4Var = this.c;
        removeCallbacks(al4Var);
        if (pq4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            pq4Var.u();
        }
        if (mo8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(al4Var, 250L);
        }
    }
}
