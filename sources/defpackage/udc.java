package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class udc extends jo {
    public final Paint s;
    public final dd6 w;
    public final wdc x;

    public udc(wdc wdcVar, Context context) {
        super(context, false, false, false);
        this.x = wdcVar;
        this.s = new Paint(1);
        this.w = new dd6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (ii6.a0) {
            rectF = bm.P;
            rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = bm.P;
            rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
        }
        zdc zdcVar = this.x.n;
        int i = eyb.yj;
        String[] strArr = zdc.N1;
        int p1 = eyb.p1(0.1175f, eyb.u0(i, zdcVar.H0));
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
        zdc zdcVar = this.x.n;
        int action = motionEvent.getAction();
        dd6 dd6Var = this.w;
        if (action == 0) {
            String[] strArr = zdc.N1;
            hd6 hd6Var = new hd6(null, zdcVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
            hd6Var.d(eyb.p1(0.1175f, eyb.u0(eyb.yj, zdcVar.H0)));
            wc6 b = hd6Var.b();
            if (ii6.a0) {
                rectF = bm.P;
                rectF.set(getWidth() - d(), (getHeight() - bm.M(18.0f)) / 2.0f, getWidth(), (bm.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = bm.P;
                rectF.set(0.0f, (getHeight() - bm.M(18.0f)) / 2.0f, d(), (bm.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            dd6Var.a(hd6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            dd6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
