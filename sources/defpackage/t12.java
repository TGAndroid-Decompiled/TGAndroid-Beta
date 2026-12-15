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
                p45 p45Var = b32Var.c1;
                if (p45Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    b32Var.b4.a(canvas, b32Var.f3);
                    canvas.translate(getLeft(), getTop());
                    p45Var.draw(canvas);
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
                int max = Math.max(bm.M(16.0f) + ceil, bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = vxb.w5;
                rxb rxbVar = b32Var.a;
                int u0 = vxb.u0(i, rxbVar);
                textPaint.setColor(hp2.o(u0, (int) (((b32Var.e2 * 0.42d) + 0.58d) * Color.alpha(u0))));
                Paint paint = b32Var.U1;
                paint.setColor(vxb.u0(vxb.b5, rxbVar));
                RectF rectF = b32Var.T1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(vxb.u0(vxb.Q9, rxbVar));
                rectF.set(bm.M(2.0f) + i3, bm.M(2.0f), i4 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), bm.M(16.2f), textPaint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
