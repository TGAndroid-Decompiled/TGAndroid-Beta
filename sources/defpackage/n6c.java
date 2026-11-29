package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class n6c extends jo {
    public final Paint s;
    public final k86 w;
    public final p6c x;

    public n6c(p6c p6cVar, Context context) {
        super(context, false, false, false);
        this.x = p6cVar;
        this.s = new Paint(1);
        this.w = new k86();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (nd6.a0) {
            rectF = hm.P;
            rectF.set(getWidth() - d(), (getHeight() - hm.L(18.0f)) / 2.0f, getWidth(), (hm.L(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = hm.P;
            rectF.set(0.0f, (getHeight() - hm.L(18.0f)) / 2.0f, d(), (hm.L(18.0f) + getHeight()) / 2.0f);
        }
        s6c s6cVar = this.x.n;
        int i = brb.Gj;
        String[] strArr = s6c.R1;
        int p1 = brb.p1(0.1175f, brb.v0(i, s6cVar.J0));
        Paint paint = this.s;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, hm.L(4.0f), hm.L(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        s6c s6cVar = this.x.n;
        int action = motionEvent.getAction();
        k86 k86Var = this.w;
        if (action == 0) {
            String[] strArr = s6c.R1;
            o86 o86Var = new o86(null, s6cVar.J0, motionEvent.getX(), motionEvent.getY(), 0);
            o86Var.d(brb.p1(0.1175f, brb.v0(brb.Gj, s6cVar.J0)));
            d86 b = o86Var.b();
            if (nd6.a0) {
                rectF = hm.P;
                rectF.set(getWidth() - d(), (getHeight() - hm.L(18.0f)) / 2.0f, getWidth(), (hm.L(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = hm.P;
                rectF.set(0.0f, (getHeight() - hm.L(18.0f)) / 2.0f, d(), (hm.L(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            k86Var.a(o86Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            k86Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
