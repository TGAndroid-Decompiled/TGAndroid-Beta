package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class k9c extends vn {
    public final Paint s;
    public final la6 w;
    public final m9c x;

    public k9c(m9c m9cVar, Context context) {
        super(context, false, false, false);
        this.x = m9cVar;
        this.s = new Paint(1);
        this.w = new la6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (qf6.a0) {
            rectF = pl.P;
            rectF.set(getWidth() - d(), (getHeight() - pl.M(18.0f)) / 2.0f, getWidth(), (pl.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = pl.P;
            rectF.set(0.0f, (getHeight() - pl.M(18.0f)) / 2.0f, d(), (pl.M(18.0f) + getHeight()) / 2.0f);
        }
        p9c p9cVar = this.x.n;
        int i = wtb.Gj;
        String[] strArr = p9c.N1;
        int p1 = wtb.p1(0.1175f, wtb.v0(i, p9cVar.H0));
        Paint paint = this.s;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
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
        la6 la6Var = this.w;
        if (action == 0) {
            String[] strArr = p9c.N1;
            pa6 pa6Var = new pa6(null, p9cVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
            pa6Var.d(wtb.p1(0.1175f, wtb.v0(wtb.Gj, p9cVar.H0)));
            ea6 b = pa6Var.b();
            if (qf6.a0) {
                rectF = pl.P;
                rectF.set(getWidth() - d(), (getHeight() - pl.M(18.0f)) / 2.0f, getWidth(), (pl.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = pl.P;
                rectF.set(0.0f, (getHeight() - pl.M(18.0f)) / 2.0f, d(), (pl.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            la6Var.a(pa6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            la6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
