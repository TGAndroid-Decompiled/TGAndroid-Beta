package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class ej extends LinearLayout {
    public final byte a = 1;
    public boolean b;
    public final uz7 c;
    public final Object d;
    public final uz7 e;
    public final uz7 f;

    public ej(Context context, ak akVar, uz7 uz7Var, do0 do0Var, eo0 eo0Var) {
        super(context);
        this.c = uz7Var;
        this.e = do0Var;
        this.f = eo0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        nu9.p(textPaint, bm.M(20.0f));
        textPaint.setColor(akVar.a);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((do0) this.e).getRight() - bm.M(12.0f), (getHeight() / 2.0f) - bm.M(11.0f), (TextPaint) this.d);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        uz7 uz7Var = this.c;
        uz7 uz7Var2 = this.e;
        uz7 uz7Var3 = this.f;
        switch (b) {
            case 0:
                uz7 uz7Var4 = (uz7) this.d;
                this.b = true;
                Point point = bm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                uz7Var.setItemCount(i3);
                uz7Var4.setItemCount(i3);
                uz7Var2.setItemCount(i3);
                uz7Var3.setItemCount(i3);
                uz7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                uz7Var4.getLayoutParams().height = bm.M(42.0f) * i3;
                uz7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
                uz7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                eo0 eo0Var = (eo0) uz7Var3;
                do0 do0Var = (do0) uz7Var2;
                this.b = true;
                Point point2 = bm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                uz7Var.setItemCount(i3);
                do0Var.setItemCount(i3);
                eo0Var.setItemCount(i3);
                uz7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                do0Var.getLayoutParams().height = bm.M(42.0f) * i3;
                eo0Var.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    public ej(Context context, uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3, uz7 uz7Var4) {
        super(context);
        this.c = uz7Var;
        this.d = uz7Var2;
        this.e = uz7Var3;
        this.f = uz7Var4;
        this.b = false;
    }
}
