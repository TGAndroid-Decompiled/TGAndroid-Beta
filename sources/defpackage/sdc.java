package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class sdc extends jo {
    public final Paint s;
    public final cd6 w;
    public final udc x;

    public sdc(udc udcVar, Context context) {
        super(context, false, false, false);
        this.x = udcVar;
        this.s = new Paint(1);
        this.w = new cd6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (hi6.a0) {
            rectF = bm.P;
            rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = bm.P;
            rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
        }
        xdc xdcVar = this.x.n;
        int i = cyb.yj;
        String[] strArr = xdc.N1;
        int p1 = cyb.p1(0.1175f, cyb.u0(i, xdcVar.H0));
        Paint paint = this.s;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        xdc xdcVar = this.x.n;
        int action = motionEvent.getAction();
        cd6 cd6Var = this.w;
        if (action == 0) {
            String[] strArr = xdc.N1;
            gd6 gd6Var = new gd6(null, xdcVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
            gd6Var.d(cyb.p1(0.1175f, cyb.u0(cyb.yj, xdcVar.H0)));
            vc6 b = gd6Var.b();
            if (hi6.a0) {
                rectF = bm.P;
                rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = bm.P;
                rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            cd6Var.a(gd6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            cd6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
