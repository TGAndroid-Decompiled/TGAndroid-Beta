package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class ky7 extends cx7 {
    private Path o3;
    public final ndb p3;

    public ky7(ndb ndbVar, Context context) {
        super(context);
        this.p3 = ndbVar;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        ndb ndbVar = this.p3;
        barView = ndbVar.getBarView();
        RectF rectF = gl.P;
        rectF.set(gl.V1(ndbVar.n1, barView.getLeft() - getLeft(), 0), gl.V1(ndbVar.n1, barView.getTop() - getTop(), 0), gl.V1(ndbVar.n1, barView.getRight() - getLeft(), getWidth()), gl.V1(ndbVar.n1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, gl.M(32.0f), gl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
