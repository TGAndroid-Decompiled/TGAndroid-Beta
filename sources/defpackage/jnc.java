package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class jnc extends kp {
    public final Paint s;
    public final qj6 w;
    public final lnc x;

    public jnc(lnc lncVar, Context context) {
        super(context, false, false, false);
        this.x = lncVar;
        this.s = new Paint(1);
        this.w = new qj6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (uo6.a0) {
            rectF = cn.P;
            rectF.set(getWidth() - d(), (getHeight() - cn.M(18.0f)) / 2.0f, getWidth(), (cn.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = cn.P;
            rectF.set(0.0f, (getHeight() - cn.M(18.0f)) / 2.0f, d(), (cn.M(18.0f) + getHeight()) / 2.0f);
        }
        onc oncVar = this.x.n;
        int i = d7c.yj;
        String[] strArr = onc.Q1;
        int q1 = d7c.q1(0.1175f, d7c.u0(i, oncVar.K0));
        Paint paint = this.s;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        onc oncVar = this.x.n;
        int action = motionEvent.getAction();
        qj6 qj6Var = this.w;
        if (action == 0) {
            String[] strArr = onc.Q1;
            uj6 uj6Var = new uj6(null, oncVar.K0, motionEvent.getX(), motionEvent.getY(), 0);
            uj6Var.d(d7c.q1(0.1175f, d7c.u0(d7c.yj, oncVar.K0)));
            jj6 b = uj6Var.b();
            if (uo6.a0) {
                rectF = cn.P;
                rectF.set(getWidth() - d(), (getHeight() - cn.M(18.0f)) / 2.0f, getWidth(), (cn.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = cn.P;
                rectF.set(0.0f, (getHeight() - cn.M(18.0f)) / 2.0f, d(), (cn.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            qj6Var.a(uj6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            qj6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
