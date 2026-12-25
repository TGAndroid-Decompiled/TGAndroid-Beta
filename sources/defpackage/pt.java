package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class pt extends LinearLayout implements w6c {
    public static final int h = 0;
    public Paint a;
    public Paint b;
    public ot c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int v0 = d7c.v0(null, d7c.A6, false);
        int i = d7c.C6;
        textView.setTextColor(mr2.f(f, v0, d7c.v0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(mr2.f(f, mr2.p(d7c.v0(null, d7c.G6, false), 63), d7c.v0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, cn.M(cn.V1(0.5f, 2.0f, f))));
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
            duration.setInterpolator(xz3.e);
            duration.addUpdateListener(new f0(this, (byte) 8));
            duration.start();
            return;
        }
        a(f);
    }

    @Override
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = cn.P;
        ot otVar = this.c;
        rectF.set(otVar.getLeft() + strokeWidth, otVar.getTop() + strokeWidth, otVar.getRight() - strokeWidth, otVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), paint);
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f && this.d != null) {
                a(this.e);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
