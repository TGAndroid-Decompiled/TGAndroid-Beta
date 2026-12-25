package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class q32 extends View {
    public final byte a;
    public final y42 b;

    public q32(y42 y42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = y42Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                y42 y42Var = this.b;
                oa5 oa5Var = y42Var.f1;
                if (oa5Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    y42Var.e4.a(canvas, y42Var.i3);
                    canvas.translate(getLeft(), getTop());
                    oa5Var.draw(canvas);
                    y42Var.g1.draw(canvas);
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
                y42 y42Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, y42Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = y42Var.V1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(cn.M(16.0f) + ceil, cn.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = d7c.w5;
                z6c z6cVar = y42Var.a;
                int u0 = d7c.u0(i, z6cVar);
                textPaint.setColor(mr2.p(u0, (int) (((y42Var.h2 * 0.42d) + 0.58d) * Color.alpha(u0))));
                Paint paint = y42Var.X1;
                paint.setColor(d7c.u0(d7c.b5, z6cVar));
                RectF rectF = y42Var.W1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), paint);
                paint.setColor(d7c.u0(d7c.Q9, z6cVar));
                rectF.set(cn.M(2.0f) + i3, cn.M(2.0f), i4 - cn.M(2.0f), getMeasuredHeight() - cn.M(2.0f));
                canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), cn.M(16.2f), textPaint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
