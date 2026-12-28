package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class uj extends LinearLayout {
    public final byte a = 1;
    public boolean b;
    public final wy7 c;
    public final Object d;
    public final wy7 e;
    public final wy7 f;

    public uj(Context context, nk nkVar, wy7 wy7Var, vo0 vo0Var, wo0 wo0Var) {
        super(context);
        this.c = wy7Var;
        this.e = vo0Var;
        this.f = wo0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        g59.o(textPaint, nm.M(20.0f));
        textPaint.setColor(nkVar.a);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((vo0) this.e).getRight() - nm.M(12.0f), (getHeight() / 2.0f) - nm.M(11.0f), (TextPaint) this.d);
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
        wy7 wy7Var = this.c;
        wy7 wy7Var2 = this.e;
        wy7 wy7Var3 = this.f;
        switch (b) {
            case 0:
                wy7 wy7Var4 = (wy7) this.d;
                this.b = true;
                Point point = nm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                wy7Var.setItemCount(i3);
                wy7Var4.setItemCount(i3);
                wy7Var2.setItemCount(i3);
                wy7Var3.setItemCount(i3);
                wy7Var.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var4.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                wo0 wo0Var = (wo0) wy7Var3;
                vo0 vo0Var = (vo0) wy7Var2;
                this.b = true;
                Point point2 = nm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                wy7Var.setItemCount(i3);
                vo0Var.setItemCount(i3);
                wo0Var.setItemCount(i3);
                wy7Var.getLayoutParams().height = nm.M(42.0f) * i3;
                vo0Var.getLayoutParams().height = nm.M(42.0f) * i3;
                wo0Var.getLayoutParams().height = nm.M(42.0f) * i3;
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

    public uj(Context context, wy7 wy7Var, wy7 wy7Var2, wy7 wy7Var3, wy7 wy7Var4) {
        super(context);
        this.c = wy7Var;
        this.d = wy7Var2;
        this.e = wy7Var3;
        this.f = wy7Var4;
        this.b = false;
    }
}
