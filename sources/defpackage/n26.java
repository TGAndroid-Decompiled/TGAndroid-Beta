package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class n26 extends d08 {
    private Path o3;
    public final jh8 p3;

    public n26(jh8 jh8Var, Context context) {
        super(context);
        this.p3 = jh8Var;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        jh8 jh8Var = this.p3;
        barView = jh8Var.getBarView();
        RectF rectF = ol.P;
        rectF.set(ol.V1(jh8Var.H1, barView.getLeft() - getLeft(), 0), ol.V1(jh8Var.H1, barView.getTop() - getTop(), 0), ol.V1(jh8Var.H1, barView.getRight() - getLeft(), getWidth()), ol.V1(jh8Var.H1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, ol.M(32.0f), ol.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
