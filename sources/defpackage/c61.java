package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class c61 extends FrameLayout {
    public int a;
    public final Rect b;
    public final hn c;
    public final g61 d;

    public c61(g61 g61Var, Context context) {
        super(context);
        this.d = g61Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new hn(220L, this, i83.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        g61 g61Var = this.d;
        float e = this.c.e(false, g61Var.n.getWidth()) / 2.0f;
        float y = g61Var.n.getY();
        float scaleY = 1.0f - g61Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (g61Var.n.getScaleX() * e)), (int) ((scaleY * g61Var.n.getHeight()) + y), (int) ((g61Var.n.getScaleX() * e) + width), (int) (g61Var.n.getY() + g61Var.n.getHeight()));
        g61Var.r.setBounds(rect);
        g61Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        g61 g61Var = this.d;
        g61Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, cm.M(36.0f) + g61Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
