package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class db6 extends tb8 {
    private Path r3;
    public final bt8 s3;

    public db6(bt8 bt8Var, Context context) {
        super(context);
        this.s3 = bt8Var;
        this.r3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        bt8 bt8Var = this.s3;
        barView = bt8Var.getBarView();
        RectF rectF = an.P;
        rectF.set(an.Y1(bt8Var.s1, barView.getLeft() - getLeft(), 0), an.Y1(bt8Var.s1, barView.getTop() - getTop(), 0), an.Y1(bt8Var.s1, barView.getRight() - getLeft(), getWidth()), an.Y1(bt8Var.s1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, an.M(32.0f), an.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
