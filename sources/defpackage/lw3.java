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
public final class lw3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final StaticLayout c;
    public final float d;
    public final float e;
    private final Path f;
    public pi3 h;
    public boolean n;
    public final hn r;

    public lw3(Context context) {
        super(context);
        Point point;
        float f;
        float f2;
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Path();
        hn hnVar = new hn(this);
        this.r = hnVar;
        paint.setColor(-869783512);
        paint.setPathEffect(new CornerPathEffect(cm.M(6.0f)));
        textPaint.setTextSize(cm.M(14.0f));
        textPaint.setColor(-1);
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(on6.N0("StoryDraftSaved"), textPaint, point.x, TextUtils.TruncateAt.END), textPaint, cm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        hnVar.e(true, 0.0f);
    }

    public final void a(boolean z) {
        pi3 pi3Var;
        if (!z && (pi3Var = this.h) != null) {
            cm.r(pi3Var);
            this.h = null;
        }
        this.n = z;
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float d = this.r.d(this.n);
        if (d <= 0.0f) {
            return;
        }
        canvas.save();
        if (this.n) {
            f = i83.k.getInterpolation(d);
        } else {
            f = 1.0f;
        }
        canvas.translate(0.0f, f * cm.M(12.0f));
        float interpolation = i83.h.getInterpolation(d);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float M = cm.M(22.0f) + this.d;
        float min = (measuredWidth / 2.0f) - Math.min(cm.M(135.0f), 0.35f * measuredWidth);
        float v = fr1.v(M, 2.0f, min, cm.M(8.0f));
        this.f.rewind();
        this.f.moveTo(v, 0.0f);
        float f2 = M + v;
        this.f.lineTo(f2, 0.0f);
        this.f.lineTo(f2, measuredHeight - cm.M(18.0f));
        this.f.lineTo(cm.M(7.0f) + min, measuredHeight - cm.M(18.0f));
        this.f.lineTo(cm.M(1.0f) + min, measuredHeight - cm.M(12.0f));
        this.f.lineTo(min - cm.M(1.0f), measuredHeight - cm.M(12.0f));
        this.f.lineTo(min - cm.M(7.0f), measuredHeight - cm.M(18.0f));
        this.f.lineTo(v, measuredHeight - cm.M(18.0f));
        this.f.close();
        Paint paint = this.a;
        paint.setAlpha((int) (204.0f * interpolation));
        canvas.drawPath(this.f, paint);
        canvas.save();
        StaticLayout staticLayout = this.c;
        canvas.translate((v + cm.M(11.0f)) - this.e, ((measuredHeight - cm.M(18.0f)) - staticLayout.getHeight()) / 2.0f);
        this.b.setAlpha((int) (interpolation * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(50.0f));
    }
}
