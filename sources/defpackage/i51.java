package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
public final class i51 extends FrameLayout {
    public int a;
    public final Rect b;
    public final gn c;
    public final m51 d;

    public i51(m51 m51Var, Context context) {
        super(context);
        this.d = m51Var;
        this.a = -1;
        this.b = new Rect();
        this.c = new gn(220L, this, a73.h);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float width = getWidth() / 2.0f;
        m51 m51Var = this.d;
        float f = this.c.f(false, m51Var.n.getWidth()) / 2.0f;
        float y = m51Var.n.getY();
        float scaleY = 1.0f - m51Var.n.getScaleY();
        Rect rect = this.b;
        rect.set((int) (width - (m51Var.n.getScaleX() * f)), (int) ((scaleY * m51Var.n.getHeight()) + y), (int) ((m51Var.n.getScaleX() * f) + width), (int) (m51Var.n.getY() + m51Var.n.getHeight()));
        m51Var.r.setBounds(rect);
        m51Var.r.draw(canvas);
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        m51 m51Var = this.d;
        m51Var.n.measure(i, i2);
        invalidate();
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.max(this.a, bm.M(36.0f) + m51Var.n.getMeasuredHeight()), 1073741824));
        if (this.a < 0) {
            this.a = getMeasuredHeight();
        }
    }
}
