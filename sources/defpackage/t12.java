package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class t12 extends View {
    public final byte a;
    public final b32 b;

    public t12(b32 b32Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = b32Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                b32 b32Var = this.b;
                e45 e45Var = b32Var.c1;
                if (e45Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    b32Var.b4.a(canvas, b32Var.f3);
                    canvas.translate(getLeft(), getTop());
                    e45Var.draw(canvas);
                    b32Var.d1.draw(canvas);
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
                b32 b32Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, b32Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = b32Var.S1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(am.M(16.0f) + ceil, am.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = jwb.C5;
                ewb ewbVar = b32Var.a;
                int w0 = jwb.w0(i, ewbVar);
                textPaint.setColor(vo2.o(w0, (int) (((b32Var.e2 * 0.42d) + 0.58d) * Color.alpha(w0))));
                Paint paint = b32Var.U1;
                paint.setColor(jwb.w0(jwb.h5, ewbVar));
                RectF rectF = b32Var.T1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, am.M(12.0f), am.M(12.0f), paint);
                paint.setColor(jwb.w0(jwb.W9, ewbVar));
                rectF.set(am.M(2.0f) + i3, am.M(2.0f), i4 - am.M(2.0f), getMeasuredHeight() - am.M(2.0f));
                canvas.drawRoundRect(rectF, am.M(10.0f), am.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), am.M(16.2f), textPaint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
