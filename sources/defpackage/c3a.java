package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class c3a extends FrameLayout {
    private final Path a;
    public final e3a b;

    public c3a(e3a e3aVar, Activity activity) {
        super(activity);
        this.b = e3aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        e3a e3aVar = this.b;
        RectF rectF = e3aVar.S;
        if (view != e3aVar.O && view != e3aVar.y) {
            if (view == e3aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + e3aVar.O.getX(), rectF.centerY() + e3aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, gl.S1(e3aVar.U, 0.0f, e3aVar.s), getWidth(), gl.S1(e3aVar.V, getHeight(), e3aVar.s));
                canvas.translate(-e3aVar.Q.getX(), -e3aVar.Q.getY());
                canvas.translate(e3aVar.O.getX() + rectF.left, e3aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / e3aVar.Q.getMeasuredWidth(), rectF.height() / e3aVar.Q.getMeasuredHeight(), e3aVar.Q.getX(), e3aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, gl.S1(e3aVar.U, 0.0f, e3aVar.s), getWidth(), gl.S1(e3aVar.V, getHeight(), e3aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
