package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class d3a extends FrameLayout {
    private final Path a;
    public final f3a b;

    public d3a(f3a f3aVar, Activity activity) {
        super(activity);
        this.b = f3aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        f3a f3aVar = this.b;
        RectF rectF = f3aVar.S;
        if (view != f3aVar.O && view != f3aVar.y) {
            if (view == f3aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + f3aVar.O.getX(), rectF.centerY() + f3aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, gl.S1(f3aVar.U, 0.0f, f3aVar.s), getWidth(), gl.S1(f3aVar.V, getHeight(), f3aVar.s));
                canvas.translate(-f3aVar.Q.getX(), -f3aVar.Q.getY());
                canvas.translate(f3aVar.O.getX() + rectF.left, f3aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / f3aVar.Q.getMeasuredWidth(), rectF.height() / f3aVar.Q.getMeasuredHeight(), f3aVar.Q.getX(), f3aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, gl.S1(f3aVar.U, 0.0f, f3aVar.s), getWidth(), gl.S1(f3aVar.V, getHeight(), f3aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
