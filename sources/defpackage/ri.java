package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class ri extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final fv7 c;
    public final Object d;
    public final fv7 e;
    public final fv7 f;

    public ri(Context context, nj njVar, fv7 fv7Var, tn0 tn0Var, un0 un0Var) {
        super(context);
        this.c = fv7Var;
        this.e = tn0Var;
        this.f = un0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        dn9.p(textPaint, ol.M(20.0f));
        textPaint.setColor(njVar.a);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((tn0) this.e).getRight() - ol.M(12.0f), (getHeight() / 2.0f) - ol.M(11.0f), (TextPaint) this.d);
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
        fv7 fv7Var = this.c;
        fv7 fv7Var2 = this.e;
        fv7 fv7Var3 = this.f;
        switch (b) {
            case 0:
                fv7 fv7Var4 = (fv7) this.d;
                this.b = true;
                Point point = ol.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                fv7Var.setItemCount(i3);
                fv7Var4.setItemCount(i3);
                fv7Var2.setItemCount(i3);
                fv7Var3.setItemCount(i3);
                fv7Var.getLayoutParams().height = ol.M(42.0f) * i3;
                fv7Var4.getLayoutParams().height = ol.M(42.0f) * i3;
                fv7Var2.getLayoutParams().height = ol.M(42.0f) * i3;
                fv7Var3.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                un0 un0Var = (un0) fv7Var3;
                tn0 tn0Var = (tn0) fv7Var2;
                this.b = true;
                Point point2 = ol.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                fv7Var.setItemCount(i3);
                tn0Var.setItemCount(i3);
                un0Var.setItemCount(i3);
                fv7Var.getLayoutParams().height = ol.M(42.0f) * i3;
                tn0Var.getLayoutParams().height = ol.M(42.0f) * i3;
                un0Var.getLayoutParams().height = ol.M(42.0f) * i3;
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

    public ri(Context context, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, fv7 fv7Var4) {
        super(context);
        this.c = fv7Var;
        this.d = fv7Var2;
        this.e = fv7Var3;
        this.f = fv7Var4;
        this.b = false;
    }
}
