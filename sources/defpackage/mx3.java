package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
public final class mx3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final StaticLayout c;
    public final float d;
    public final float e;
    private final Path f;
    public bg3 h;
    public boolean n;
    public final go r;

    public mx3(Context context) {
        super(context);
        Point point;
        float f;
        float f2;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Path();
        go goVar = new go(this);
        this.r = goVar;
        paint.setColor(-869783512);
        paint.setPathEffect(new CornerPathEffect(an.M(6.0f)));
        textPaint.setTextSize(an.M(14.0f));
        textPaint.setColor(-1);
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(qo6.N0("StoryDraftSaved"), textPaint, point.x, TextUtils.TruncateAt.END), textPaint, an.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = staticLayout.getLineWidth(0);
        } else {
            f = 0.0f;
        }
        this.d = f;
        if (staticLayout.getLineCount() > 0) {
            f2 = staticLayout.getLineLeft(0);
        } else {
            f2 = 0.0f;
        }
        this.e = f2;
        goVar.f(true, 0.0f);
    }

    public final void a(boolean z) {
        bg3 bg3Var;
        if (!z && (bg3Var = this.h) != null) {
            an.r(bg3Var);
            this.h = null;
        }
        this.n = z;
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float e = this.r.e(this.n);
        if (e <= 0.0f) {
            return;
        }
        canvas.save();
        if (this.n) {
            f = d93.k.getInterpolation(e);
        } else {
            f = 1.0f;
        }
        canvas.translate(0.0f, f * an.M(12.0f));
        float interpolation = d93.h.getInterpolation(e);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float M = an.M(22.0f) + this.d;
        float min = (measuredWidth / 2.0f) - Math.min(an.M(135.0f), 0.35f * measuredWidth);
        float v = xr1.v(M, 2.0f, min, an.M(8.0f));
        this.f.rewind();
        this.f.moveTo(v, 0.0f);
        float f2 = M + v;
        this.f.lineTo(f2, 0.0f);
        this.f.lineTo(f2, measuredHeight - an.M(18.0f));
        this.f.lineTo(an.M(7.0f) + min, measuredHeight - an.M(18.0f));
        this.f.lineTo(an.M(1.0f) + min, measuredHeight - an.M(12.0f));
        this.f.lineTo(min - an.M(1.0f), measuredHeight - an.M(12.0f));
        this.f.lineTo(min - an.M(7.0f), measuredHeight - an.M(18.0f));
        this.f.lineTo(v, measuredHeight - an.M(18.0f));
        this.f.close();
        Paint paint = this.a;
        paint.setAlpha((int) (204.0f * interpolation));
        canvas.drawPath(this.f, paint);
        canvas.save();
        StaticLayout staticLayout = this.c;
        canvas.translate((v + an.M(11.0f)) - this.e, ((measuredHeight - an.M(18.0f)) - staticLayout.getHeight()) / 2.0f);
        this.b.setAlpha((int) (interpolation * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(50.0f));
    }
}
