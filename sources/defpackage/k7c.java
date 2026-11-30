package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class k7c extends in {
    public final Paint s;
    public final s86 w;
    public final m7c x;

    public k7c(m7c m7cVar, Context context) {
        super(context, false, false, false);
        this.x = m7cVar;
        this.s = new Paint(1);
        this.w = new s86();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (xd6.a0) {
            rectF = hl.P;
            rectF.set(getWidth() - d(), (getHeight() - hl.M(18.0f)) / 2.0f, getWidth(), (hl.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = hl.P;
            rectF.set(0.0f, (getHeight() - hl.M(18.0f)) / 2.0f, d(), (hl.M(18.0f) + getHeight()) / 2.0f);
        }
        p7c p7cVar = this.x.n;
        int i = xrb.Gj;
        String[] strArr = p7c.R1;
        int p1 = xrb.p1(0.1175f, xrb.v0(i, p7cVar.J0));
        Paint paint = this.s;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        p7c p7cVar = this.x.n;
        int action = motionEvent.getAction();
        s86 s86Var = this.w;
        if (action == 0) {
            String[] strArr = p7c.R1;
            w86 w86Var = new w86(null, p7cVar.J0, motionEvent.getX(), motionEvent.getY(), 0);
            w86Var.d(xrb.p1(0.1175f, xrb.v0(xrb.Gj, p7cVar.J0)));
            l86 b = w86Var.b();
            if (xd6.a0) {
                rectF = hl.P;
                rectF.set(getWidth() - d(), (getHeight() - hl.M(18.0f)) / 2.0f, getWidth(), (hl.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = hl.P;
                rectF.set(0.0f, (getHeight() - hl.M(18.0f)) / 2.0f, d(), (hl.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            s86Var.a(w86Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            s86Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
