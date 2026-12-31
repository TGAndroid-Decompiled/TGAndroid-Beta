package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class n02 extends View {
    public final byte a;
    public final s12 b;

    public n02(s12 s12Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = s12Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                s12 s12Var = this.b;
                p35 p35Var = s12Var.f1;
                if (p35Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    s12Var.e4.a(canvas, s12Var.i3);
                    canvas.translate(getLeft(), getTop());
                    p35Var.draw(canvas);
                    s12Var.g1.draw(canvas);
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
                s12 s12Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, s12Var.K1.getSelectedItemsCount())));
                TextPaint textPaint = s12Var.V1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(pm.M(16.0f) + ceil, pm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = ave.w5;
                wue wueVar = s12Var.a;
                int u0 = ave.u0(i, wueVar);
                textPaint.setColor(en2.p(u0, (int) (((s12Var.h2 * 0.42d) + 0.58d) * Color.alpha(u0))));
                Paint paint = s12Var.X1;
                paint.setColor(ave.u0(ave.b5, wueVar));
                RectF rectF = s12Var.W1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
                paint.setColor(ave.u0(ave.Q9, wueVar));
                rectF.set(pm.M(2.0f) + i3, pm.M(2.0f), i4 - pm.M(2.0f), getMeasuredHeight() - pm.M(2.0f));
                canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), pm.M(16.2f), textPaint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
