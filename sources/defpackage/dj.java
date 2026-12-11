package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class dj extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final ox7 c;
    public final Object d;
    public final ox7 e;
    public final ox7 f;

    public dj(Context context, zj zjVar, ox7 ox7Var, fo0 fo0Var, go0 go0Var) {
        super(context);
        this.c = ox7Var;
        this.e = fo0Var;
        this.f = go0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        gp9.p(textPaint, am.M(20.0f));
        textPaint.setColor(zjVar.a);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((fo0) this.e).getRight() - am.M(12.0f), (getHeight() / 2.0f) - am.M(11.0f), (TextPaint) this.d);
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
        ox7 ox7Var = this.c;
        ox7 ox7Var2 = this.e;
        ox7 ox7Var3 = this.f;
        switch (b) {
            case 0:
                ox7 ox7Var4 = (ox7) this.d;
                this.b = true;
                Point point = am.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ox7Var.setItemCount(i3);
                ox7Var4.setItemCount(i3);
                ox7Var2.setItemCount(i3);
                ox7Var3.setItemCount(i3);
                ox7Var.getLayoutParams().height = am.M(42.0f) * i3;
                ox7Var4.getLayoutParams().height = am.M(42.0f) * i3;
                ox7Var2.getLayoutParams().height = am.M(42.0f) * i3;
                ox7Var3.getLayoutParams().height = am.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                go0 go0Var = (go0) ox7Var3;
                fo0 fo0Var = (fo0) ox7Var2;
                this.b = true;
                Point point2 = am.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                ox7Var.setItemCount(i3);
                fo0Var.setItemCount(i3);
                go0Var.setItemCount(i3);
                ox7Var.getLayoutParams().height = am.M(42.0f) * i3;
                fo0Var.getLayoutParams().height = am.M(42.0f) * i3;
                go0Var.getLayoutParams().height = am.M(42.0f) * i3;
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

    public dj(Context context, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3, ox7 ox7Var4) {
        super(context);
        this.c = ox7Var;
        this.d = ox7Var2;
        this.e = ox7Var3;
        this.f = ox7Var4;
        this.b = false;
    }
}
