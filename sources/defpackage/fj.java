package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;
public final class fj extends LinearLayout {
    public final byte a = 1;
    public boolean b;
    public final s48 c;
    public final Object d;
    public final s48 e;
    public final s48 f;

    public fj(Context context, bk bkVar, s48 s48Var, vo0 vo0Var, wo0 wo0Var) {
        super(context);
        this.c = s48Var;
        this.e = vo0Var;
        this.f = wo0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        le9.p(textPaint, cm.M(20.0f));
        textPaint.setColor(bkVar.a);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((vo0) this.e).getRight() - cm.M(12.0f), (getHeight() / 2.0f) - cm.M(11.0f), (TextPaint) this.d);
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
        s48 s48Var = this.c;
        s48 s48Var2 = this.e;
        s48 s48Var3 = this.f;
        switch (b) {
            case 0:
                s48 s48Var4 = (s48) this.d;
                this.b = true;
                Point point = cm.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                s48Var.setItemCount(i3);
                s48Var4.setItemCount(i3);
                s48Var2.setItemCount(i3);
                s48Var3.setItemCount(i3);
                s48Var.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var4.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var2.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var3.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                wo0 wo0Var = (wo0) s48Var3;
                vo0 vo0Var = (vo0) s48Var2;
                this.b = true;
                Point point2 = cm.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                s48Var.setItemCount(i3);
                vo0Var.setItemCount(i3);
                wo0Var.setItemCount(i3);
                s48Var.getLayoutParams().height = cm.M(42.0f) * i3;
                vo0Var.getLayoutParams().height = cm.M(42.0f) * i3;
                wo0Var.getLayoutParams().height = cm.M(42.0f) * i3;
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

    public fj(Context context, s48 s48Var, s48 s48Var2, s48 s48Var3, s48 s48Var4) {
        super(context);
        this.c = s48Var;
        this.d = s48Var2;
        this.e = s48Var3;
        this.f = s48Var4;
        this.b = false;
    }
}
