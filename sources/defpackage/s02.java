package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class s02 extends View {
    public final byte a;
    public final s12 b;

    public s02(s12 s12Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = s12Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                this.b.V1.draw(canvas);
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                s12 s12Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, s12Var.v2.getSelectedItemsCount())));
                TextPaint textPaint = s12Var.G2;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(hl.M(16.0f) + ceil, hl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int v0 = xrb.v0(xrb.C5, s12Var.J0);
                textPaint.setColor(fn2.o(v0, (int) (((s12Var.S2 * 0.42d) + 0.58d) * Color.alpha(v0))));
                Paint paint = s12Var.I2;
                paint.setColor(xrb.v0(xrb.h5, s12Var.J0));
                RectF rectF = s12Var.H2;
                int i = max / 2;
                int i2 = measuredWidth - i;
                int i3 = i + measuredWidth;
                rectF.set(i2, 0.0f, i3, getMeasuredHeight());
                canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), paint);
                paint.setColor(xrb.v0(xrb.W9, s12Var.J0));
                rectF.set(hl.M(2.0f) + i2, hl.M(2.0f), i3 - hl.M(2.0f), getMeasuredHeight() - hl.M(2.0f));
                canvas.drawRoundRect(rectF, hl.M(10.0f), hl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), hl.M(16.2f), textPaint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                this.b.V1.setBounds(0, (i2 - hl.n) - hl.M(48.0f), i, i2);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
