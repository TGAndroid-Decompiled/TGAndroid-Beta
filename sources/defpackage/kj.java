package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class kj extends LinearLayout {
    public final byte a = 1;
    public boolean b;
    public final ns7 c;
    public final Object d;
    public final ns7 e;
    public final ns7 f;

    public kj(Context context, gk gkVar, ns7 ns7Var, wn0 wn0Var, xn0 xn0Var) {
        super(context);
        this.c = ns7Var;
        this.e = wn0Var;
        this.f = xn0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        mk9.p(textPaint, hm.L(20.0f));
        textPaint.setColor(gkVar.a);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((wn0) this.e).getRight() - hm.L(12.0f), (getHeight() / 2.0f) - hm.L(11.0f), (TextPaint) this.d);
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
        ns7 ns7Var = this.c;
        ns7 ns7Var2 = this.e;
        ns7 ns7Var3 = this.f;
        switch (b) {
            case 0:
                ns7 ns7Var4 = (ns7) this.d;
                this.b = true;
                Point point = hm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ns7Var.setItemCount(i3);
                ns7Var4.setItemCount(i3);
                ns7Var2.setItemCount(i3);
                ns7Var3.setItemCount(i3);
                ns7Var.getLayoutParams().height = hm.L(42.0f) * i3;
                ns7Var4.getLayoutParams().height = hm.L(42.0f) * i3;
                ns7Var2.getLayoutParams().height = hm.L(42.0f) * i3;
                ns7Var3.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                xn0 xn0Var = (xn0) ns7Var3;
                wn0 wn0Var = (wn0) ns7Var2;
                this.b = true;
                Point point2 = hm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                ns7Var.setItemCount(i3);
                wn0Var.setItemCount(i3);
                xn0Var.setItemCount(i3);
                ns7Var.getLayoutParams().height = hm.L(42.0f) * i3;
                wn0Var.getLayoutParams().height = hm.L(42.0f) * i3;
                xn0Var.getLayoutParams().height = hm.L(42.0f) * i3;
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

    public kj(Context context, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3, ns7 ns7Var4) {
        super(context);
        this.c = ns7Var;
        this.d = ns7Var2;
        this.e = ns7Var3;
        this.f = ns7Var4;
        this.b = false;
    }
}
