package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class c71 extends FrameLayout {
    public int a;
    public final Rect b;
    public final io c;
    public final g71 d;

    public c71(g71 g71Var, Context context) {
        super(context);
        this.d = g71Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new io(220L, this, m93.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        g71 g71Var = this.d;
        float f = this.c.f(false, g71Var.n.getWidth()) / 2.0f;
        float y = g71Var.n.getY();
        float scaleY = 1.0f - g71Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (g71Var.n.getScaleX() * f)), (int) ((scaleY * g71Var.n.getHeight()) + y), (int) ((g71Var.n.getScaleX() * f) + width), (int) (g71Var.n.getY() + g71Var.n.getHeight()));
        g71Var.r.setBounds(rect);
        g71Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        g71 g71Var = this.d;
        g71Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, cn.M(36.0f) + g71Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
