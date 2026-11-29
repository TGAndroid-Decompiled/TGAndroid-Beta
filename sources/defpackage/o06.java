package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class o06 extends nx7 {
    private Path o3;
    public final re8 p3;

    public o06(re8 re8Var, Context context) {
        super(context);
        this.p3 = re8Var;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        re8 re8Var = this.p3;
        barView = re8Var.getBarView();
        RectF rectF = hm.P;
        rectF.set(hm.U1(re8Var.D1, barView.getLeft() - getLeft(), 0), hm.U1(re8Var.D1, barView.getTop() - getTop(), 0), hm.U1(re8Var.D1, barView.getRight() - getLeft(), getWidth()), hm.U1(re8Var.D1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, hm.L(32.0f), hm.L(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
