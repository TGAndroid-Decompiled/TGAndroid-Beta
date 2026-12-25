package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class a71 extends FrameLayout {
    public int a;
    public final Rect b;
    public final io c;
    public final e71 d;

    public a71(e71 e71Var, Context context) {
        super(context);
        this.d = e71Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new io(220L, this, k93.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        e71 e71Var = this.d;
        float f = this.c.f(false, e71Var.n.getWidth()) / 2.0f;
        float y = e71Var.n.getY();
        float scaleY = 1.0f - e71Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (e71Var.n.getScaleX() * f)), (int) ((scaleY * e71Var.n.getHeight()) + y), (int) ((e71Var.n.getScaleX() * f) + width), (int) (e71Var.n.getY() + e71Var.n.getHeight()));
        e71Var.r.setBounds(rect);
        e71Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        e71 e71Var = this.d;
        e71Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, cn.M(36.0f) + e71Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
