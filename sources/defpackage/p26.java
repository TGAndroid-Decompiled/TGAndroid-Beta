package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class p26 extends e08 {
    private Path o3;
    public final kh8 p3;

    public p26(kh8 kh8Var, Context context) {
        super(context);
        this.p3 = kh8Var;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        kh8 kh8Var = this.p3;
        barView = kh8Var.getBarView();
        RectF rectF = pl.P;
        rectF.set(pl.W1(kh8Var.H1, barView.getLeft() - getLeft(), 0), pl.W1(kh8Var.H1, barView.getTop() - getTop(), 0), pl.W1(kh8Var.H1, barView.getRight() - getLeft(), getWidth()), pl.W1(kh8Var.H1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, pl.M(32.0f), pl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
