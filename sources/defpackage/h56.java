package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class h56 extends s58 {
    private Path r3;
    public final jm8 s3;

    public h56(jm8 jm8Var, Context context) {
        super(context);
        this.s3 = jm8Var;
        this.r3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        jm8 jm8Var = this.s3;
        barView = jm8Var.getBarView();
        RectF rectF = nm.P;
        rectF.set(nm.Y1(jm8Var.s1, barView.getLeft() - getLeft(), 0), nm.Y1(jm8Var.s1, barView.getTop() - getTop(), 0), nm.Y1(jm8Var.s1, barView.getRight() - getLeft(), getWidth()), nm.Y1(jm8Var.s1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, nm.M(32.0f), nm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
