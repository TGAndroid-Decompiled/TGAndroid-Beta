package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class g51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final zm c;
    public final k51 d;

    public g51(k51 k51Var, Context context) {
        super(context);
        this.d = k51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new zm(220L, this, n63.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        k51 k51Var = this.d;
        float e = this.c.e(false, k51Var.n.getWidth()) / 2.0f;
        float y = k51Var.n.getY();
        float scaleY = 1.0f - k51Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (k51Var.n.getScaleX() * e)), (int) ((scaleY * k51Var.n.getHeight()) + y), (int) ((k51Var.n.getScaleX() * e) + width), (int) (k51Var.n.getY() + k51Var.n.getHeight()));
        k51Var.r.setBounds(rect);
        k51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        k51 k51Var = this.d;
        k51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, ul.M(36.0f) + k51Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
