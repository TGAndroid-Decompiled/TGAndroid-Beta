package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class g46 extends m28 {
    private Path p3;
    public final vj8 q3;

    public g46(vj8 vj8Var, Context context) {
        super(context);
        this.q3 = vj8Var;
        this.p3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        vj8 vj8Var = this.q3;
        barView = vj8Var.getBarView();
        RectF rectF = am.P;
        rectF.set(am.X1(vj8Var.n1, barView.getLeft() - getLeft(), 0), am.X1(vj8Var.n1, barView.getTop() - getTop(), 0), am.X1(vj8Var.n1, barView.getRight() - getLeft(), getWidth()), am.X1(vj8Var.n1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, am.M(32.0f), am.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
