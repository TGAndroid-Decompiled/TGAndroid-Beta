package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class as extends LinearLayout implements ptb {
    public static final int h = 0;
    public Paint a;
    public Paint b;
    public zr c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int w0 = wtb.w0(null, wtb.G6, false);
        int i = wtb.I6;
        textView.setTextColor(mo2.f(f, w0, wtb.w0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(mo2.f(f, mo2.o(wtb.w0(null, wtb.M6, false), 63), wtb.w0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, pl.M(pl.T1(0.5f, 2.0f, f))));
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
            duration.setInterpolator(gv3.e);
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
        RectF rectF = pl.P;
        zr zrVar = this.c;
        rectF.set(zrVar.getLeft() + strokeWidth, zrVar.getTop() + strokeWidth, zrVar.getRight() - strokeWidth, zrVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), paint);
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f && this.d != null) {
                a(this.e);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
