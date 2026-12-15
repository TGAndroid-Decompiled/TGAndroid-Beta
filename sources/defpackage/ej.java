package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class ej extends LinearLayout {
    public final byte a = 1;
    public boolean b;
    public final ly7 c;
    public final Object d;
    public final ly7 e;
    public final ly7 f;

    public ej(Context context, ak akVar, ly7 ly7Var, fo0 fo0Var, go0 go0Var) {
        super(context);
        this.c = ly7Var;
        this.e = fo0Var;
        this.f = go0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        ms9.o(textPaint, bm.M(20.0f));
        textPaint.setColor(akVar.a);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((fo0) this.e).getRight() - bm.M(12.0f), (getHeight() / 2.0f) - bm.M(11.0f), (TextPaint) this.d);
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
        ly7 ly7Var = this.c;
        ly7 ly7Var2 = this.e;
        ly7 ly7Var3 = this.f;
        switch (b) {
            case 0:
                ly7 ly7Var4 = (ly7) this.d;
                this.b = true;
                Point point = bm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ly7Var.setItemCount(i3);
                ly7Var4.setItemCount(i3);
                ly7Var2.setItemCount(i3);
                ly7Var3.setItemCount(i3);
                ly7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                ly7Var4.getLayoutParams().height = bm.M(42.0f) * i3;
                ly7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
                ly7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                go0 go0Var = (go0) ly7Var3;
                fo0 fo0Var = (fo0) ly7Var2;
                this.b = true;
                Point point2 = bm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                ly7Var.setItemCount(i3);
                fo0Var.setItemCount(i3);
                go0Var.setItemCount(i3);
                ly7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                fo0Var.getLayoutParams().height = bm.M(42.0f) * i3;
                go0Var.getLayoutParams().height = bm.M(42.0f) * i3;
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

    public ej(Context context, ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3, ly7 ly7Var4) {
        super(context);
        this.c = ly7Var;
        this.d = ly7Var2;
        this.e = ly7Var3;
        this.f = ly7Var4;
        this.b = false;
    }
}
