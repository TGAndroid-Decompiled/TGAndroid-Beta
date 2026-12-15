package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class ldc extends jo {
    public final Paint s;
    public final ad6 w;
    public final ndc x;

    public ldc(ndc ndcVar, Context context) {
        super(context, false, false, false);
        this.x = ndcVar;
        this.s = new Paint(1);
        this.w = new ad6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (fi6.a0) {
            rectF = bm.P;
            rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = bm.P;
            rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
        }
        qdc qdcVar = this.x.n;
        int i = vxb.yj;
        String[] strArr = qdc.N1;
        int p1 = vxb.p1(0.1175f, vxb.u0(i, qdcVar.H0));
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
        qdc qdcVar = this.x.n;
        int action = motionEvent.getAction();
        ad6 ad6Var = this.w;
        if (action == 0) {
            String[] strArr = qdc.N1;
            ed6 ed6Var = new ed6(null, qdcVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
            ed6Var.d(vxb.p1(0.1175f, vxb.u0(vxb.yj, qdcVar.H0)));
            tc6 b = ed6Var.b();
            if (fi6.a0) {
                rectF = bm.P;
                rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = bm.P;
                rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            ad6Var.a(ed6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            ad6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
