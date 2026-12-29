package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class a2f extends vo {
    public final Paint s;
    public final ld6 w;
    public final e2f x;

    public a2f(e2f e2fVar, Context context) {
        super(context, false, false, false);
        this.x = e2fVar;
        this.s = new Paint(1);
        this.w = new ld6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (fj6.a0) {
            rectF = nm.P;
            rectF.set(getWidth() - d(), (getHeight() - nm.M(18.0f)) / 2.0f, getWidth(), (nm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = nm.P;
            rectF.set(0.0f, (getHeight() - nm.M(18.0f)) / 2.0f, d(), (nm.M(18.0f) + getHeight()) / 2.0f);
        }
        h2f h2fVar = this.x.r;
        int i = yle.yj;
        String[] strArr = h2f.d2;
        int q1 = yle.q1(0.1175f, yle.u0(i, h2fVar.K0));
        Paint paint = this.s;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        h2f h2fVar = this.x.r;
        int action = motionEvent.getAction();
        ld6 ld6Var = this.w;
        if (action == 0) {
            String[] strArr = h2f.d2;
            pd6 pd6Var = new pd6(null, h2fVar.K0, motionEvent.getX(), motionEvent.getY(), 0);
            pd6Var.d(yle.q1(0.1175f, yle.u0(yle.yj, h2fVar.K0)));
            ed6 b = pd6Var.b();
            if (fj6.a0) {
                rectF = nm.P;
                rectF.set(getWidth() - d(), (getHeight() - nm.M(18.0f)) / 2.0f, getWidth(), (nm.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = nm.P;
                rectF.set(0.0f, (getHeight() - nm.M(18.0f)) / 2.0f, d(), (nm.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            ld6Var.a(pd6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            ld6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
