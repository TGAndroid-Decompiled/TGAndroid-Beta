package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class v22 extends View {
    public final byte a;
    public final d42 b;

    public v22(d42 d42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = d42Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                d42 d42Var = this.b;
                h95 h95Var = d42Var.f1;
                if (h95Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    d42Var.e4.a(canvas, d42Var.i3);
                    canvas.translate(getLeft(), getTop());
                    h95Var.draw(canvas);
                    d42Var.g1.draw(canvas);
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
                d42 d42Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, d42Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = d42Var.V1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(cm.M(16.0f) + ceil, cm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = j6c.w5;
                f6c f6cVar = d42Var.a;
                int u0 = j6c.u0(i, f6cVar);
                textPaint.setColor(lq2.o(u0, (int) (((d42Var.h2 * 0.42d) + 0.58d) * Color.alpha(u0))));
                Paint paint = d42Var.X1;
                paint.setColor(j6c.u0(j6c.b5, f6cVar));
                RectF rectF = d42Var.W1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), paint);
                paint.setColor(j6c.u0(j6c.Q9, f6cVar));
                rectF.set(cm.M(2.0f) + i3, cm.M(2.0f), i4 - cm.M(2.0f), getMeasuredHeight() - cm.M(2.0f));
                canvas.drawRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), cm.M(16.2f), textPaint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
