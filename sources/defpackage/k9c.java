package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class k9c extends un {
    public final Paint s;
    public final ka6 w;
    public final m9c x;

    public k9c(m9c m9cVar, Context context) {
        super(context, false, false, false);
        this.x = m9cVar;
        this.s = new Paint(1);
        this.w = new ka6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (pf6.a0) {
            rectF = ol.P;
            rectF.set(getWidth() - d(), (getHeight() - ol.M(18.0f)) / 2.0f, getWidth(), (ol.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = ol.P;
            rectF.set(0.0f, (getHeight() - ol.M(18.0f)) / 2.0f, d(), (ol.M(18.0f) + getHeight()) / 2.0f);
        }
        p9c p9cVar = this.x.n;
        int i = xtb.Gj;
        String[] strArr = p9c.N1;
        int p1 = xtb.p1(0.1175f, xtb.v0(i, p9cVar.H0));
        Paint paint = this.s;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, ol.M(4.0f), ol.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        p9c p9cVar = this.x.n;
        int action = motionEvent.getAction();
        ka6 ka6Var = this.w;
        if (action == 0) {
            String[] strArr = p9c.N1;
            oa6 oa6Var = new oa6(null, p9cVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
            oa6Var.d(xtb.p1(0.1175f, xtb.v0(xtb.Gj, p9cVar.H0)));
            da6 b = oa6Var.b();
            if (pf6.a0) {
                rectF = ol.P;
                rectF.set(getWidth() - d(), (getHeight() - ol.M(18.0f)) / 2.0f, getWidth(), (ol.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = ol.P;
                rectF.set(0.0f, (getHeight() - ol.M(18.0f)) / 2.0f, d(), (ol.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            ka6Var.a(oa6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            ka6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
