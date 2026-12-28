package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class uye extends vo {
    public final Paint s;
    public final hd6 w;
    public final wye x;

    public uye(wye wyeVar, Context context) {
        super(context, false, false, false);
        this.x = wyeVar;
        this.s = new Paint(1);
        this.w = new hd6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (ki6.a0) {
            rectF = nm.P;
            rectF.set(getWidth() - d(), (getHeight() - nm.M(18.0f)) / 2.0f, getWidth(), (nm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = nm.P;
            rectF.set(0.0f, (getHeight() - nm.M(18.0f)) / 2.0f, d(), (nm.M(18.0f) + getHeight()) / 2.0f);
        }
        yye yyeVar = this.x.n;
        int i = aje.yj;
        String[] strArr = yye.Q1;
        int q1 = aje.q1(0.1175f, aje.u0(i, yyeVar.K0));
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
        yye yyeVar = this.x.n;
        int action = motionEvent.getAction();
        hd6 hd6Var = this.w;
        if (action == 0) {
            String[] strArr = yye.Q1;
            ld6 ld6Var = new ld6(null, yyeVar.K0, motionEvent.getX(), motionEvent.getY(), 0);
            ld6Var.d(aje.q1(0.1175f, aje.u0(aje.yj, yyeVar.K0)));
            ad6 b = ld6Var.b();
            if (ki6.a0) {
                rectF = nm.P;
                rectF.set(getWidth() - d(), (getHeight() - nm.M(18.0f)) / 2.0f, getWidth(), (nm.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = nm.P;
                rectF.set(0.0f, (getHeight() - nm.M(18.0f)) / 2.0f, d(), (nm.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            hd6Var.a(ld6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            hd6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
