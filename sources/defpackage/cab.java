package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
public final class cab extends View {
    public final String a;
    public final String b;
    public final p59 c;
    public final Paint d;
    public final TextPaint e;
    public final TextPaint f;
    public final RectF h;
    public float n;
    public final Rect r;

    public cab(Context context, int i, String str, String str2) {
        super(context);
        this.r = new Rect();
        this.a = str;
        this.b = str2;
        p59 p59Var = new p59(i, hl.M(36.0f), hl.M(36.0f), true, null);
        this.c = p59Var;
        p59Var.F(1);
        p59Var.M(this);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setColor(383310040);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setColor(-1);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, getResources().getDisplayMetrics()));
        textPaint.setTypeface(hl.o());
        TextPaint textPaint2 = new TextPaint(1);
        this.f = textPaint2;
        textPaint2.setColor(-1761607681);
        textPaint2.setTextSize(TypedValue.applyDimension(1, 14.0f, getResources().getDisplayMetrics()));
        this.h = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int M = hl.M(40.0f);
        int M2 = (int) ((hl.M(8.0f) * this.n) + hl.M(36.0f));
        int i = M2 / 2;
        int i2 = M - i;
        int measuredHeight = (getMeasuredHeight() / 2) - i;
        p59 p59Var = this.c;
        p59Var.setBounds(i2, measuredHeight, i2 + M2, M2 + measuredHeight);
        p59Var.draw(canvas);
        if (this.n > 0.0f) {
            float O = (1.0f - this.n) * hl.O(4.0f);
            float f = O * 2.0f;
            float measuredWidth = getMeasuredWidth() - f;
            float measuredHeight2 = getMeasuredHeight() - f;
            RectF rectF = this.h;
            rectF.set(O, O, measuredWidth, measuredHeight2);
            int i3 = (int) (this.n * 30.0f);
            Paint paint = this.d;
            paint.setAlpha(i3);
            canvas.drawRoundRect(rectF, hl.O(12.0f), hl.O(12.0f), paint);
            canvas.save();
            float f2 = this.n;
            canvas.scale((f2 * 0.05f) + 1.0f, (f2 * 0.05f) + 1.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        }
        canvas.drawText(this.a, hl.O(80.0f), (getMeasuredHeight() / 2.0f) - hl.O(4.0f), this.e);
        canvas.drawText(this.b, hl.O(80.0f), hl.O(18.0f) + (getMeasuredHeight() / 2.0f), this.f);
        if (this.n > 0.0f) {
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int M = hl.M(40.0f);
        int M2 = hl.M(36.0f);
        int i3 = M2 / 2;
        int i4 = M - i3;
        int measuredHeight = (getMeasuredHeight() / 2) - i3;
        this.c.setBounds(i4, measuredHeight, i4 + M2, M2 + measuredHeight);
    }
}
