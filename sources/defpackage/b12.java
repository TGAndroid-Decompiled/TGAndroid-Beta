package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class b12 extends View {
    public final byte a;
    public final j22 b;

    public b12(j22 j22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = j22Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                j22 j22Var = this.b;
                q15 q15Var = j22Var.c1;
                if (q15Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    j22Var.b4.a(canvas, j22Var.f3);
                    canvas.translate(getLeft(), getTop());
                    q15Var.draw(canvas);
                    j22Var.d1.draw(canvas);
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
                j22 j22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, j22Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = j22Var.S1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(gl.M(16.0f) + ceil, gl.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = ctb.C5;
                ysb ysbVar = j22Var.a;
                int v0 = ctb.v0(i, ysbVar);
                textPaint.setColor(yn2.o(v0, (int) (((j22Var.e2 * 0.42d) + 0.58d) * Color.alpha(v0))));
                Paint paint = j22Var.U1;
                paint.setColor(ctb.v0(ctb.h5, ysbVar));
                RectF rectF = j22Var.T1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
                paint.setColor(ctb.v0(ctb.W9, ysbVar));
                rectF.set(gl.M(2.0f) + i3, gl.M(2.0f), i4 - gl.M(2.0f), getMeasuredHeight() - gl.M(2.0f));
                canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), gl.M(16.2f), textPaint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
