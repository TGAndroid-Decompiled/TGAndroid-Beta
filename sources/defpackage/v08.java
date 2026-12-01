package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class v08 extends nz7 {
    private Path o3;
    public final yfb p3;

    public v08(yfb yfbVar, Context context) {
        super(context);
        this.p3 = yfbVar;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        yfb yfbVar = this.p3;
        barView = yfbVar.getBarView();
        RectF rectF = gl.P;
        rectF.set(gl.V1(yfbVar.t1, barView.getLeft() - getLeft(), 0), gl.V1(yfbVar.t1, barView.getTop() - getTop(), 0), gl.V1(yfbVar.t1, barView.getRight() - getLeft(), getWidth()), gl.V1(yfbVar.t1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, gl.M(32.0f), gl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
