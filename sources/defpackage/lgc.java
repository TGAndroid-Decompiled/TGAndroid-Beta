package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class lgc extends jo {
    public final Paint s;
    public final rd6 w;
    public final ngc x;

    public lgc(ngc ngcVar, Context context) {
        super(context, false, false, false);
        this.x = ngcVar;
        this.s = new Paint(1);
        this.w = new rd6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (wi6.a0) {
            rectF = bm.P;
            rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = bm.P;
            rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
        }
        qgc qgcVar = this.x.n;
        int i = p0c.yj;
        String[] strArr = qgc.N1;
        int p1 = p0c.p1(0.1175f, p0c.u0(i, qgcVar.H0));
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
        qgc qgcVar = this.x.n;
        int action = motionEvent.getAction();
        rd6 rd6Var = this.w;
        if (action == 0) {
            String[] strArr = qgc.N1;
            vd6 vd6Var = new vd6(null, qgcVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
            vd6Var.d(p0c.p1(0.1175f, p0c.u0(p0c.yj, qgcVar.H0)));
            kd6 b = vd6Var.b();
            if (wi6.a0) {
                rectF = bm.P;
                rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = bm.P;
                rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            rd6Var.a(vd6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            rd6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
