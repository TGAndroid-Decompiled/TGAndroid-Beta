package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class l32 extends View {
    public final byte a;
    public final t42 b;

    public l32(t42 t42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = t42Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                t42 t42Var = this.b;
                ka5 ka5Var = t42Var.f1;
                if (ka5Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    t42Var.e4.a(canvas, t42Var.i3);
                    canvas.translate(getLeft(), getTop());
                    ka5Var.draw(canvas);
                    t42Var.g1.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 0:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                t42 t42Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, t42Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = t42Var.V1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(an.M(16.0f) + ceil, an.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = ord.w5;
                krd krdVar = t42Var.a;
                int u0 = ord.u0(i, krdVar);
                textPaint.setColor(gr2.p(u0, (int) (((t42Var.h2 * 0.42d) + 0.58d) * Color.alpha(u0))));
                Paint paint = t42Var.X1;
                paint.setColor(ord.u0(ord.b5, krdVar));
                RectF rectF = t42Var.W1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
                paint.setColor(ord.u0(ord.Q9, krdVar));
                rectF.set(an.M(2.0f) + i3, an.M(2.0f), i4 - an.M(2.0f), getMeasuredHeight() - an.M(2.0f));
                canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), an.M(16.2f), textPaint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
