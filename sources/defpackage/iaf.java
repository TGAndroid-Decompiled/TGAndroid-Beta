package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class iaf extends xo {
    public final Paint s;
    public final x96 w;
    public final maf x;

    public iaf(maf mafVar, Context context) {
        super(context, false, false, false);
        this.x = mafVar;
        this.s = new Paint(1);
        this.w = new x96();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (rf6.a0) {
            rectF = pm.P;
            rectF.set(getWidth() - d(), (getHeight() - pm.M(18.0f)) / 2.0f, getWidth(), (pm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = pm.P;
            rectF.set(0.0f, (getHeight() - pm.M(18.0f)) / 2.0f, d(), (pm.M(18.0f) + getHeight()) / 2.0f);
        }
        paf pafVar = this.x.r;
        int i = ave.yj;
        String[] strArr = paf.d2;
        int q1 = ave.q1(0.1175f, ave.u0(i, pafVar.K0));
        Paint paint = this.s;
        paint.setColor(q1);
        canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        paf pafVar = this.x.r;
        int action = motionEvent.getAction();
        x96 x96Var = this.w;
        if (action == 0) {
            String[] strArr = paf.d2;
            ba6 ba6Var = new ba6(null, pafVar.K0, motionEvent.getX(), motionEvent.getY(), 0);
            ba6Var.d(ave.q1(0.1175f, ave.u0(ave.yj, pafVar.K0)));
            q96 b = ba6Var.b();
            if (rf6.a0) {
                rectF = pm.P;
                rectF.set(getWidth() - d(), (getHeight() - pm.M(18.0f)) / 2.0f, getWidth(), (pm.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = pm.P;
                rectF.set(0.0f, (getHeight() - pm.M(18.0f)) / 2.0f, d(), (pm.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            x96Var.a(ba6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            x96Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
