package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class mmc extends ko {
    public final Paint s;
    public final ji6 w;
    public final omc x;

    public mmc(omc omcVar, Context context) {
        super(context, false, false, false);
        this.x = omcVar;
        this.s = new Paint(1);
        this.w = new ji6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (on6.a0) {
            rectF = cm.P;
            rectF.set(getWidth() - d(), (getHeight() - cm.M(18.0f)) / 2.0f, getWidth(), (cm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = cm.P;
            rectF.set(0.0f, (getHeight() - cm.M(18.0f)) / 2.0f, d(), (cm.M(18.0f) + getHeight()) / 2.0f);
        }
        rmc rmcVar = this.x.n;
        int i = j6c.yj;
        String[] strArr = rmc.Q1;
        int p1 = j6c.p1(0.1175f, j6c.u0(i, rmcVar.K0));
        Paint paint = this.s;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, cm.M(4.0f), cm.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        rmc rmcVar = this.x.n;
        int action = motionEvent.getAction();
        ji6 ji6Var = this.w;
        if (action == 0) {
            String[] strArr = rmc.Q1;
            ni6 ni6Var = new ni6(null, rmcVar.K0, motionEvent.getX(), motionEvent.getY(), 0);
            ni6Var.d(j6c.p1(0.1175f, j6c.u0(j6c.yj, rmcVar.K0)));
            ci6 b = ni6Var.b();
            if (on6.a0) {
                rectF = cm.P;
                rectF.set(getWidth() - d(), (getHeight() - cm.M(18.0f)) / 2.0f, getWidth(), (cm.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = cm.P;
                rectF.set(0.0f, (getHeight() - cm.M(18.0f)) / 2.0f, d(), (cm.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            ji6Var.a(ni6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            ji6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
