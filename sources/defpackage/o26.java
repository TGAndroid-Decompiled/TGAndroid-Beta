package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class o26 extends e08 {
    private Path o3;
    public final kh8 p3;

    public o26(kh8 kh8Var, Context context) {
        super(context);
        this.p3 = kh8Var;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        kh8 kh8Var = this.p3;
        barView = kh8Var.getBarView();
        RectF rectF = ol.P;
        rectF.set(ol.V1(kh8Var.H1, barView.getLeft() - getLeft(), 0), ol.V1(kh8Var.H1, barView.getTop() - getTop(), 0), ol.V1(kh8Var.H1, barView.getRight() - getLeft(), getWidth()), ol.V1(kh8Var.H1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, ol.M(32.0f), ol.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
