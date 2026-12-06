package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class fs extends LinearLayout implements kvb {
    public static final int h = 0;
    public Paint a;
    public Paint b;
    public es c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int x0 = svb.x0(null, svb.G6, false);
        int i = svb.I6;
        textView.setTextColor(qo2.f(f, x0, svb.x0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(qo2.f(f, qo2.o(svb.x0(null, svb.M6, false), 63), svb.x0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, ul.M(ul.T1(0.5f, 2.0f, f))));
        invalidate();
    }

    public final void b(boolean z, boolean z2) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.e;
        if (f == f2 && z2) {
            return;
        }
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(250L);
            duration.setInterpolator(lv3.e);
            duration.addUpdateListener(new g0(this, (byte) 6));
            duration.start();
            return;
        }
        a(f);
    }

    @Override
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = ul.P;
        es esVar = this.c;
        rectF.set(esVar.getLeft() + strokeWidth, esVar.getTop() + strokeWidth, esVar.getRight() - strokeWidth, esVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, ul.M(18.0f), ul.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, ul.M(18.0f), ul.M(18.0f), paint);
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f && this.d != null) {
                a(this.e);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
