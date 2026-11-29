package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class c51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final mn c;
    public final g51 d;

    public c51(g51 g51Var, Context context) {
        super(context);
        this.d = g51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new mn(220L, this, r53.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        g51 g51Var = this.d;
        float e = this.c.e(false, g51Var.n.getWidth()) / 2.0f;
        float y = g51Var.n.getY();
        float scaleY = 1.0f - g51Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (g51Var.n.getScaleX() * e)), (int) ((scaleY * g51Var.n.getHeight()) + y), (int) ((g51Var.n.getScaleX() * e) + width), (int) (g51Var.n.getY() + g51Var.n.getHeight()));
        g51Var.r.setBounds(rect);
        g51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        g51 g51Var = this.d;
        g51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, hm.L(36.0f) + g51Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
