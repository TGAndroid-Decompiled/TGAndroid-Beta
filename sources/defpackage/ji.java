package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class ji extends LinearLayout {
    public final byte a = 1;
    public boolean b;
    public final lu7 c;
    public final Object d;
    public final lu7 e;
    public final lu7 f;

    public ji(Context context, fj fjVar, lu7 lu7Var, hn0 hn0Var, in0 in0Var) {
        super(context);
        this.c = lu7Var;
        this.e = hn0Var;
        this.f = in0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        jm9.o(textPaint, gl.M(20.0f));
        textPaint.setColor(fjVar.a);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((hn0) this.e).getRight() - gl.M(12.0f), (getHeight() / 2.0f) - gl.M(11.0f), (TextPaint) this.d);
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
        lu7 lu7Var = this.c;
        lu7 lu7Var2 = this.e;
        lu7 lu7Var3 = this.f;
        switch (b) {
            case 0:
                lu7 lu7Var4 = (lu7) this.d;
                this.b = true;
                Point point = gl.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                lu7Var.setItemCount(i3);
                lu7Var4.setItemCount(i3);
                lu7Var2.setItemCount(i3);
                lu7Var3.setItemCount(i3);
                lu7Var.getLayoutParams().height = gl.M(42.0f) * i3;
                lu7Var4.getLayoutParams().height = gl.M(42.0f) * i3;
                lu7Var2.getLayoutParams().height = gl.M(42.0f) * i3;
                lu7Var3.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                in0 in0Var = (in0) lu7Var3;
                hn0 hn0Var = (hn0) lu7Var2;
                this.b = true;
                Point point2 = gl.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                lu7Var.setItemCount(i3);
                hn0Var.setItemCount(i3);
                in0Var.setItemCount(i3);
                lu7Var.getLayoutParams().height = gl.M(42.0f) * i3;
                hn0Var.getLayoutParams().height = gl.M(42.0f) * i3;
                in0Var.getLayoutParams().height = gl.M(42.0f) * i3;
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

    public ji(Context context, lu7 lu7Var, lu7 lu7Var2, lu7 lu7Var3, lu7 lu7Var4) {
        super(context);
        this.c = lu7Var;
        this.d = lu7Var2;
        this.e = lu7Var3;
        this.f = lu7Var4;
        this.b = false;
    }
}
