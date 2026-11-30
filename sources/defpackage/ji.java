package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class ji extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final cs7 c;
    public final Object d;
    public final cs7 e;
    public final cs7 f;

    public ji(Context context, fj fjVar, cs7 cs7Var, wm0 wm0Var, xm0 xm0Var) {
        super(context);
        this.c = cs7Var;
        this.e = wm0Var;
        this.f = xm0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        ck9.p(textPaint, gl.M(20.0f));
        textPaint.setColor(fjVar.a);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((wm0) this.e).getRight() - gl.M(12.0f), (getHeight() / 2.0f) - gl.M(11.0f), (TextPaint) this.d);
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
        cs7 cs7Var = this.c;
        cs7 cs7Var2 = this.e;
        cs7 cs7Var3 = this.f;
        switch (b) {
            case 0:
                cs7 cs7Var4 = (cs7) this.d;
                this.b = true;
                Point point = gl.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                cs7Var.setItemCount(i3);
                cs7Var4.setItemCount(i3);
                cs7Var2.setItemCount(i3);
                cs7Var3.setItemCount(i3);
                cs7Var.getLayoutParams().height = gl.M(42.0f) * i3;
                cs7Var4.getLayoutParams().height = gl.M(42.0f) * i3;
                cs7Var2.getLayoutParams().height = gl.M(42.0f) * i3;
                cs7Var3.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                xm0 xm0Var = (xm0) cs7Var3;
                wm0 wm0Var = (wm0) cs7Var2;
                this.b = true;
                Point point2 = gl.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                cs7Var.setItemCount(i3);
                wm0Var.setItemCount(i3);
                xm0Var.setItemCount(i3);
                cs7Var.getLayoutParams().height = gl.M(42.0f) * i3;
                wm0Var.getLayoutParams().height = gl.M(42.0f) * i3;
                xm0Var.getLayoutParams().height = gl.M(42.0f) * i3;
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

    public ji(Context context, cs7 cs7Var, cs7 cs7Var2, cs7 cs7Var3, cs7 cs7Var4) {
        super(context);
        this.c = cs7Var;
        this.d = cs7Var2;
        this.e = cs7Var3;
        this.f = cs7Var4;
        this.b = false;
    }
}
