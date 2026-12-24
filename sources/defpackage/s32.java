package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class s32 extends View {
    public final byte a;
    public final a52 b;

    public s32(a52 a52Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = a52Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                a52 a52Var = this.b;
                qa5 qa5Var = a52Var.f1;
                if (qa5Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    a52Var.e4.a(canvas, a52Var.i3);
                    canvas.translate(getLeft(), getTop());
                    qa5Var.draw(canvas);
                    a52Var.g1.draw(canvas);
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
                a52 a52Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, a52Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = a52Var.V1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(cn.M(16.0f) + ceil, cn.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = l8c.w5;
                h8c h8cVar = a52Var.a;
                int u0 = l8c.u0(i, h8cVar);
                textPaint.setColor(or2.p(u0, (int) (((a52Var.h2 * 0.42d) + 0.58d) * Color.alpha(u0))));
                Paint paint = a52Var.X1;
                paint.setColor(l8c.u0(l8c.b5, h8cVar));
                RectF rectF = a52Var.W1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), paint);
                paint.setColor(l8c.u0(l8c.Q9, h8cVar));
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
