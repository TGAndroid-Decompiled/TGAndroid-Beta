package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class m12 extends View {
    public final byte a;
    public final u22 b;

    public m12(u22 u22Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = u22Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                u22 u22Var = this.b;
                d55 d55Var = u22Var.c1;
                if (d55Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    u22Var.b4.a(canvas, u22Var.f3);
                    canvas.translate(getLeft(), getTop());
                    d55Var.draw(canvas);
                    u22Var.d1.draw(canvas);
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
                u22 u22Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, u22Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = u22Var.S1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(bm.M(16.0f) + ceil, bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = p0c.w5;
                k0c k0cVar = u22Var.a;
                int u0 = p0c.u0(i, k0cVar);
                textPaint.setColor(fp2.p(u0, (int) (((u22Var.e2 * 0.42d) + 0.58d) * Color.alpha(u0))));
                Paint paint = u22Var.U1;
                paint.setColor(p0c.u0(p0c.b5, k0cVar));
                RectF rectF = u22Var.T1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(p0c.u0(p0c.Q9, k0cVar));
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
