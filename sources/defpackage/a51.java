package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class a51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final tm c;
    public final e51 d;

    public a51(e51 e51Var, Context context) {
        super(context);
        this.d = e51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new tm(220L, this, j63.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        e51 e51Var = this.d;
        float e = this.c.e(false, e51Var.n.getWidth()) / 2.0f;
        float y = e51Var.n.getY();
        float scaleY = 1.0f - e51Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (e51Var.n.getScaleX() * e)), (int) ((scaleY * e51Var.n.getHeight()) + y), (int) ((e51Var.n.getScaleX() * e) + width), (int) (e51Var.n.getY() + e51Var.n.getHeight()));
        e51Var.r.setBounds(rect);
        e51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        e51 e51Var = this.d;
        e51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, ol.M(36.0f) + e51Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
