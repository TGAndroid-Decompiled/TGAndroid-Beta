package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
public final class qu4 extends View {
    public final RectF a;
    private final Path b;
    public final dp4 c;
    public long d;
    public final su4 e;

    public qu4(su4 su4Var, Activity activity) {
        super(activity);
        this.e = su4Var;
        this.a = new RectF();
        this.b = new Path();
        this.c = new dp4(this, (byte) 9);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ru4 ru4Var;
        p6a p6aVar;
        su4 su4Var = this.e;
        boolean z = su4Var.e;
        iv8 iv8Var = su4Var.b;
        long duration = iv8Var.getDuration();
        if (duration > 0 && l8c.e2 != null) {
            float a = qhf.a(((float) iv8Var.k()) / ((float) duration), 0.0f, 1.0f);
            float O = cn.O(1.5f);
            if (z) {
                p6aVar = iv8Var.s0();
            } else {
                p6aVar = null;
            }
            p6a p6aVar2 = p6aVar;
            if (p6aVar2 != null) {
                p6aVar2.h(0.0f, 0.0f, getWidth(), O, a, this.b);
                canvas.drawPath(this.b, l8c.e2);
            } else {
                RectF rectF = this.a;
                rectF.set(O, O, getWidth() - O, getHeight() - O);
                canvas.drawArc(rectF, -90.0f, a * 360.0f, false, l8c.e2);
            }
        }
        if (z && iv8Var.N() && (ru4Var = su4Var.k) != null) {
            ru4Var.invalidate();
        }
        dp4 dp4Var = this.c;
        removeCallbacks(dp4Var);
        if (su4Var.O) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.d > 500) {
            this.d = elapsedRealtime;
            su4Var.u();
        }
        if (iv8Var.g()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(dp4Var, 250L);
        }
    }
}
