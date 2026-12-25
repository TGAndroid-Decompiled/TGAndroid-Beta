package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ib6 extends ya8 {
    private Path r3;
    public final fs8 s3;

    public ib6(fs8 fs8Var, Context context) {
        super(context);
        this.s3 = fs8Var;
        this.r3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        fs8 fs8Var = this.s3;
        barView = fs8Var.getBarView();
        RectF rectF = cn.P;
        rectF.set(cn.Y1(fs8Var.s1, barView.getLeft() - getLeft(), 0), cn.Y1(fs8Var.s1, barView.getTop() - getTop(), 0), cn.Y1(fs8Var.s1, barView.getRight() - getLeft(), getWidth()), cn.Y1(fs8Var.s1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, cn.M(32.0f), cn.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
