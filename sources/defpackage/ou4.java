package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class ou4 extends View {
    public final RectF a;
    private final Path b;
    public final yo4 c;
    public long d;
    public final qu4 e;

    public ou4(qu4 qu4Var, Activity activity) {
        super(activity);
        this.e = qu4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new yo4(this, (byte) 10);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        pu4 pu4Var;
        o5a o5aVar;
        qu4 qu4Var = this.e;
        boolean z = qu4Var.e;
        iu8 iu8Var = qu4Var.b;
        long duration = iu8Var.getDuration();
        if (duration > 0 && d7c.e2 != null) {
            float a = igf.a(((float) iu8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = cn.O(1.5f);
            if (z) {
                o5aVar = iu8Var.s0();
            } else {
                o5aVar = null;
            }
            o5a o5aVar2 = o5aVar;
            if (o5aVar2 != null) {
                o5aVar2.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, d7c.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, d7c.e2);
            }
        }
        if (z && iu8Var.N() && (pu4Var = qu4Var.k) != null) {
            pu4Var.invalidate();
        }
        yo4 yo4Var = this.c;
        removeCallbacks(yo4Var);
        if (qu4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            qu4Var.u();
        }
        if (iu8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(yo4Var, 250L);
        }
    }
}
