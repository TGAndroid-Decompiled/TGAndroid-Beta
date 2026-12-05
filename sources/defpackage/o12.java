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
    public final w22 b;

    public o12(w22 w22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = w22Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                w22 w22Var = this.b;
                t25 t25Var = w22Var.c1;
                if (t25Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    w22Var.b4.a(canvas, w22Var.f3);
                    canvas.translate(getLeft(), getTop());
                    t25Var.draw(canvas);
                    w22Var.d1.draw(canvas);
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
                w22 w22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, w22Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = w22Var.S1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(pl.M(16.0f) + ceil, pl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = lvb.C5;
                hvb hvbVar = w22Var.a;
                int v0 = lvb.v0(i, hvbVar);
                textPaint.setColor(mo2.o(v0, (int) (((w22Var.e2 * 0.42d) + 0.58d) * Color.alpha(v0))));
                Paint paint = w22Var.U1;
                paint.setColor(lvb.v0(lvb.h5, hvbVar));
                RectF rectF = w22Var.T1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), paint);
                paint.setColor(lvb.v0(lvb.W9, hvbVar));
                rectF.set(pl.M(2.0f) + i3, pl.M(2.0f), i4 - pl.M(2.0f), getMeasuredHeight() - pl.M(2.0f));
                canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), pl.M(16.2f), textPaint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
