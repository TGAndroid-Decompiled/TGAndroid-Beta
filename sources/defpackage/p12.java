package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class p12 extends View {
    public final byte a;
    public final x22 b;

    public p12(x22 x22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = x22Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                x22 x22Var = this.b;
                l25 l25Var = x22Var.c1;
                if (l25Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    x22Var.b4.a(canvas, x22Var.f3);
                    canvas.translate(getLeft(), getTop());
                    l25Var.draw(canvas);
                    x22Var.d1.draw(canvas);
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
                x22 x22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, x22Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = x22Var.S1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(pl.M(16.0f) + ceil, pl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = wtb.C5;
                stb stbVar = x22Var.a;
                int v0 = wtb.v0(i, stbVar);
                textPaint.setColor(mo2.o(v0, (int) (((x22Var.e2 * 0.42d) + 0.58d) * Color.alpha(v0))));
                Paint paint = x22Var.U1;
                paint.setColor(wtb.v0(wtb.h5, stbVar));
                RectF rectF = x22Var.T1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), paint);
                paint.setColor(wtb.v0(wtb.W9, stbVar));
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
