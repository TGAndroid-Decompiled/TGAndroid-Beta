package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class d6c extends hn {
    public final Paint s;
    public final p76 w;
    public final f6c x;

    public d6c(f6c f6cVar, Context context) {
        super(context, false, false, false);
        this.x = f6cVar;
        this.s = new Paint(1);
        this.w = new p76();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (sc6.a0) {
            rectF = gl.P;
            rectF.set(getWidth() - d(), (getHeight() - gl.M(18.0f)) / 2.0f, getWidth(), (gl.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = gl.P;
            rectF.set(0.0f, (getHeight() - gl.M(18.0f)) / 2.0f, d(), (gl.M(18.0f) + getHeight()) / 2.0f);
        }
        i6c i6cVar = this.x.n;
        int i = pqb.Gj;
        String[] strArr = i6c.R1;
        int p1 = pqb.p1(0.1175f, pqb.v0(i, i6cVar.J0));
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
        i6c i6cVar = this.x.n;
        int action = motionEvent.getAction();
        p76 p76Var = this.w;
        if (action == 0) {
            String[] strArr = i6c.R1;
            t76 t76Var = new t76(null, i6cVar.J0, motionEvent.getX(), motionEvent.getY(), 0);
            t76Var.d(pqb.p1(0.1175f, pqb.v0(pqb.Gj, i6cVar.J0)));
            i76 b = t76Var.b();
            if (sc6.a0) {
                rectF = gl.P;
                rectF.set(getWidth() - d(), (getHeight() - gl.M(18.0f)) / 2.0f, getWidth(), (gl.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = gl.P;
                rectF.set(0.0f, (getHeight() - gl.M(18.0f)) / 2.0f, d(), (gl.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            p76Var.a(t76Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            p76Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
