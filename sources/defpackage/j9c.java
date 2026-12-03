package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
public final class j9c extends un {
    public final Paint s;
    public final ja6 w;
    public final l9c x;

    public j9c(l9c l9cVar, Context context) {
        super(context, false, false, false);
        this.x = l9cVar;
        this.s = new Paint(1);
        this.w = new ja6();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        if (of6.a0) {
            rectF = ol.P;
            rectF.set(getWidth() - d(), (getHeight() - ol.M(18.0f)) / 2.0f, getWidth(), (ol.M(18.0f) + getHeight()) / 2.0f);
        } else {
            rectF = ol.P;
            rectF.set(0.0f, (getHeight() - ol.M(18.0f)) / 2.0f, d(), (ol.M(18.0f) + getHeight()) / 2.0f);
        }
        o9c o9cVar = this.x.n;
        int i = wtb.Gj;
        String[] strArr = o9c.N1;
        int p1 = wtb.p1(0.1175f, wtb.v0(i, o9cVar.H0));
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
        o9c o9cVar = this.x.n;
        int action = motionEvent.getAction();
        ja6 ja6Var = this.w;
        if (action == 0) {
            String[] strArr = o9c.N1;
            na6 na6Var = new na6(null, o9cVar.H0, motionEvent.getX(), motionEvent.getY(), 0);
            na6Var.d(wtb.p1(0.1175f, wtb.v0(wtb.Gj, o9cVar.H0)));
            ca6 b = na6Var.b();
            if (of6.a0) {
                rectF = ol.P;
                rectF.set(getWidth() - d(), (getHeight() - ol.M(18.0f)) / 2.0f, getWidth(), (ol.M(18.0f) + getHeight()) / 2.0f);
            } else {
                rectF = ol.P;
                rectF.set(0.0f, (getHeight() - ol.M(18.0f)) / 2.0f, d(), (ol.M(18.0f) + getHeight()) / 2.0f);
            }
            b.addRect(rectF, Path.Direction.CW);
            ja6Var.a(na6Var, null);
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1) {
                performClick();
            }
            ja6Var.e(true);
            invalidate();
        }
        return super.onTouchEvent(motionEvent);
    }
}
