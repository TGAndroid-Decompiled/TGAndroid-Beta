package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class ebc extends ao {
    public final Paint s;
    public final ab6 w;
    public final gbc x;

    public ebc(gbc gbcVar, Context context) {
        super(context, false, false, false);
        this.x = gbcVar;
        this.s = new Paint(1);
        this.w = new ab6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (fg6.a0) {
            rectF = ul.P;
            rectF.set(getWidth() - d(), (getHeight() - ul.M(18.0f)) / 2.0f, getWidth(), (ul.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = ul.P;
            rectF.set(0.0f, (getHeight() - ul.M(18.0f)) / 2.0f, d(), (ul.M(18.0f) + getHeight()) / 2.0f);
        }
        jbc jbcVar = this.x.n;
        int i = svb.Ej;
        String[] strArr = jbc.N1;
        int r1 = svb.r1(0.1175f, svb.w0(i, jbcVar.H0));
        Paint paint = this.s;
        paint.setColor(r1);
        canvas.drawRoundRect(rectF, ul.M(4.0f), ul.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        jbc jbcVar = this.x.n;
        int action = motionEvent.getAction();
        ab6 ab6Var = this.w;
        if (action == 0) {
            String[] strArr = jbc.N1;
            eb6 eb6Var = new eb6(null, jbcVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
            eb6Var.d(svb.r1(0.1175f, svb.w0(svb.Ej, jbcVar.H0)));
            ta6 b = eb6Var.b();
            if (fg6.a0) {
                rectF = ul.P;
                rectF.set(getWidth() - d(), (getHeight() - ul.M(18.0f)) / 2.0f, getWidth(), (ul.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = ul.P;
                rectF.set(0.0f, (getHeight() - ul.M(18.0f)) / 2.0f, d(), (ul.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            ab6Var.a(eb6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            ab6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
