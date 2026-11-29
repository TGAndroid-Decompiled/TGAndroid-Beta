package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class o12 extends View {
    public final byte a;
    public final o22 b;

    public o12(o22 o22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = o22Var;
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
                o22 o22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, o22Var.v2.getSelectedItemsCount())));
                TextPaint textPaint = o22Var.G2;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(hm.L(16.0f) + ceil, hm.L(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int v0 = brb.v0(brb.C5, o22Var.J0);
                textPaint.setColor(co2.p(v0, (int) (((o22Var.S2 * 0.42d) + 0.58d) * Color.alpha(v0))));
                Paint paint = o22Var.I2;
                paint.setColor(brb.v0(brb.h5, o22Var.J0));
                RectF rectF = o22Var.H2;
                int i = max / 2;
                int i2 = measuredWidth - i;
                int i3 = i + measuredWidth;
                rectF.set(i2, 0.0f, i3, getMeasuredHeight());
                canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), paint);
                paint.setColor(brb.v0(brb.W9, o22Var.J0));
                rectF.set(hm.L(2.0f) + i2, hm.L(2.0f), i3 - hm.L(2.0f), getMeasuredHeight() - hm.L(2.0f));
                canvas.drawRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), hm.L(16.2f), textPaint);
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
                this.b.V1.setBounds(0, (i2 - hm.n) - hm.L(48.0f), i, i2);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
