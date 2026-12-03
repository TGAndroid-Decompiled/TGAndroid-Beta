package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
public final class acb extends View {
    public final String a;
    public final String b;
    public final l79 c;
    public final Paint d;
    public final TextPaint e;
    public final TextPaint f;
    public final RectF h;
    public float n;
    public final Rect r;

    public acb(Context context, int i, String str, String str2) {
        super(context);
        this.r = new Rect();
        this.a = str;
        this.b = str2;
        l79 l79Var = new l79(i, pl.M(36.0f), pl.M(36.0f), true, null);
        this.c = l79Var;
        l79Var.G(1);
        l79Var.N(this);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setColor(383310040);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint.setTypeface(pl.o());
        TextPaint textPaint2 = new TextPaint(1);
        this.f = textPaint2;
        textPaint2.setColor(-1761607681);
        textPaint2.setTextSize(TypedValue.applyDimension(1, 14.0f, getResources().getDisplayMetrics()));
        this.h = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int M = pl.M(40.0f);
        int M2 = (int) ((pl.M(8.0f) * this.n) + pl.M(36.0f));
        int i = M2 / 2;
        int i2 = M - i;
        int measuredHeight = (getMeasuredHeight() / 2) - i;
        l79 l79Var = this.c;
        l79Var.setBounds(i2, measuredHeight, i2 + M2, M2 + measuredHeight);
        l79Var.draw(canvas);
        if (this.n > 0.0f) {
            float O = (1.0f - this.n) * pl.O(4.0f);
            float f = O * 2.0f;
            float measuredWidth = getMeasuredWidth() - f;
            float measuredHeight2 = getMeasuredHeight() - f;
            RectF rectF = this.h;
            rectF.set(O, O, measuredWidth, measuredHeight2);
            int i3 = (int) (this.n * 30.0f);
            Paint paint = this.d;
            paint.setAlpha(i3);
            canvas.drawRoundRect(rectF, pl.O(12.0f), pl.O(12.0f), paint);
            canvas.save();
            float f2 = this.n;
            canvas.scale((f2 * 0.05f) + 1.0f, (f2 * 0.05f) + 1.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        }
        canvas.drawText(this.a, pl.O(80.0f), (getMeasuredHeight() / 2.0f) - pl.O(4.0f), this.e);
        canvas.drawText(this.b, pl.O(80.0f), pl.O(18.0f) + (getMeasuredHeight() / 2.0f), this.f);
        if (this.n > 0.0f) {
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int M = pl.M(40.0f);
        int M2 = pl.M(36.0f);
        int i3 = M2 / 2;
        int i4 = M - i3;
        int measuredHeight = (getMeasuredHeight() / 2) - i3;
        this.c.setBounds(i4, measuredHeight, i4 + M2, M2 + measuredHeight);
    }
}
