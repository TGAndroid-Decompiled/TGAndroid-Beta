package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class r8c extends hn {
    public final Paint s;
    public final q96 w;
    public final t8c x;

    public r8c(t8c t8cVar, Context context) {
        super(context, false, false, false);
        this.x = t8cVar;
        this.s = new Paint(1);
        this.w = new q96();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (ue6.a0) {
            rectF = gl.P;
            rectF.set(getWidth() - d(), (getHeight() - gl.M(18.0f)) / 2.0f, getWidth(), (gl.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = gl.P;
            rectF.set(0.0f, (getHeight() - gl.M(18.0f)) / 2.0f, d(), (gl.M(18.0f) + getHeight()) / 2.0f);
        }
        w8c w8cVar = this.x.n;
        int i = etb.Gj;
        String[] strArr = w8c.N1;
        int p1 = etb.p1(0.1175f, etb.v0(i, w8cVar.H0));
        Paint paint = this.s;
        paint.setColor(p1);
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        if (this.w.g(canvas)) {
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        RectF rectF;
        w8c w8cVar = this.x.n;
        int action = motionEvent.getAction();
        q96 q96Var = this.w;
        if (action == 0) {
            String[] strArr = w8c.N1;
            u96 u96Var = new u96(null, w8cVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
            u96Var.d(etb.p1(0.1175f, etb.v0(etb.Gj, w8cVar.H0)));
            j96 b = u96Var.b();
            if (ue6.a0) {
                rectF = gl.P;
                rectF.set(getWidth() - d(), (getHeight() - gl.M(18.0f)) / 2.0f, getWidth(), (gl.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = gl.P;
                rectF.set(0.0f, (getHeight() - gl.M(18.0f)) / 2.0f, d(), (gl.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            q96Var.a(u96Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            q96Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
