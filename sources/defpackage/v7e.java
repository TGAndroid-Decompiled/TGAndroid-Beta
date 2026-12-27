package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class v7e extends ip {
    public final Paint s;
    public final mj6 w;
    public final x7e x;

    public v7e(x7e x7eVar, Context context) {
        super(context, false, false, false);
        this.x = x7eVar;
        this.s = new Paint(1);
        this.w = new mj6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (qo6.a0) {
            rectF = an.P;
            rectF.set(getWidth() - d(), (getHeight() - an.M(18.0f)) / 2.0f, getWidth(), (an.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = an.P;
            rectF.set(0.0f, (getHeight() - an.M(18.0f)) / 2.0f, d(), (an.M(18.0f) + getHeight()) / 2.0f);
        }
        a8e a8eVar = this.x.n;
        int i = ord.yj;
        String[] strArr = a8e.Q1;
        int q1 = ord.q1(0.1175f, ord.u0(i, a8eVar.K0));
        Paint paint = this.s;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        a8e a8eVar = this.x.n;
        int action = motionEvent.getAction();
        mj6 mj6Var = this.w;
        if (action == 0) {
            String[] strArr = a8e.Q1;
            qj6 qj6Var = new qj6(null, a8eVar.K0, motionEvent.getX(), motionEvent.getY(), 0);
            qj6Var.d(ord.q1(0.1175f, ord.u0(ord.yj, a8eVar.K0)));
            fj6 b = qj6Var.b();
            if (qo6.a0) {
                rectF = an.P;
                rectF.set(getWidth() - d(), (getHeight() - an.M(18.0f)) / 2.0f, getWidth(), (an.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = an.P;
                rectF.set(0.0f, (getHeight() - an.M(18.0f)) / 2.0f, d(), (an.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            mj6Var.a(qj6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            mj6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
