package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class u16 extends nz7 {
    private Path o3;
    public final tg8 p3;

    public u16(tg8 tg8Var, Context context) {
        super(context);
        this.p3 = tg8Var;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        tg8 tg8Var = this.p3;
        barView = tg8Var.getBarView();
        RectF rectF = gl.P;
        rectF.set(gl.V1(tg8Var.D1, barView.getLeft() - getLeft(), 0), gl.V1(tg8Var.D1, barView.getTop() - getTop(), 0), gl.V1(tg8Var.D1, barView.getRight() - getLeft(), getWidth()), gl.V1(tg8Var.D1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, gl.M(32.0f), gl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
