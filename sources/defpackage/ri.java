package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class ri extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final ev7 c;
    public final Object d;
    public final ev7 e;
    public final ev7 f;

    public ri(Context context, nj njVar, ev7 ev7Var, tn0 tn0Var, un0 un0Var) {
        super(context);
        this.c = ev7Var;
        this.e = tn0Var;
        this.f = un0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        cn9.p(textPaint, ol.M(20.0f));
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
        ev7 ev7Var = this.c;
        ev7 ev7Var2 = this.e;
        ev7 ev7Var3 = this.f;
        switch (b) {
            case 0:
                ev7 ev7Var4 = (ev7) this.d;
                this.b = true;
                Point point = ol.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                ev7Var.setItemCount(i3);
                ev7Var4.setItemCount(i3);
                ev7Var2.setItemCount(i3);
                ev7Var3.setItemCount(i3);
                ev7Var.getLayoutParams().height = ol.M(42.0f) * i3;
                ev7Var4.getLayoutParams().height = ol.M(42.0f) * i3;
                ev7Var2.getLayoutParams().height = ol.M(42.0f) * i3;
                ev7Var3.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                un0 un0Var = (un0) ev7Var3;
                tn0 tn0Var = (tn0) ev7Var2;
                this.b = true;
                Point point2 = ol.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                ev7Var.setItemCount(i3);
                tn0Var.setItemCount(i3);
                un0Var.setItemCount(i3);
                ev7Var.getLayoutParams().height = ol.M(42.0f) * i3;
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

    public ri(Context context, ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3, ev7 ev7Var4) {
        super(context);
        this.c = ev7Var;
        this.d = ev7Var2;
        this.e = ev7Var3;
        this.f = ev7Var4;
        this.b = false;
    }
}
