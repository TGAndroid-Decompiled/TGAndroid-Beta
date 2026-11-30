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
                int max = Math.max(gl.M(16.0f) + ceil, gl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int v0 = pqb.v0(pqb.C5, s12Var.J0);
                textPaint.setColor(en2.o(v0, (int) (((s12Var.S2 * 0.42d) + 0.58d) * Color.alpha(v0))));
                Paint paint = s12Var.I2;
                paint.setColor(pqb.v0(pqb.h5, s12Var.J0));
                RectF rectF = s12Var.H2;
                int i = max / 2;
                int i2 = measuredWidth - i;
                int i3 = i + measuredWidth;
                rectF.set(i2, 0.0f, i3, getMeasuredHeight());
                canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
                paint.setColor(pqb.v0(pqb.W9, s12Var.J0));
                rectF.set(gl.M(2.0f) + i2, gl.M(2.0f), i3 - gl.M(2.0f), getMeasuredHeight() - gl.M(2.0f));
                canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), gl.M(16.2f), textPaint);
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
                this.b.V1.setBounds(0, (i2 - gl.n) - gl.M(48.0f), i, i2);
                return;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                return;
        }
    }
}
