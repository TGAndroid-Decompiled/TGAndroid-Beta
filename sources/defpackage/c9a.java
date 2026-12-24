package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class c9a extends FrameLayout {
    private final Path a;
    public final e9a b;

    public c9a(e9a e9aVar, Activity activity) {
        super(activity);
        this.b = e9aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        e9a e9aVar = this.b;
        RectF rectF = e9aVar.S;
        if (view != e9aVar.O && view != e9aVar.y) {
            if (view == e9aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + e9aVar.O.getX(), rectF.centerY() + e9aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, bm.V1(e9aVar.U, 0.0f, e9aVar.s), getWidth(), bm.V1(e9aVar.V, getHeight(), e9aVar.s));
                canvas.translate(-e9aVar.Q.getX(), -e9aVar.Q.getY());
                canvas.translate(e9aVar.O.getX() + rectF.left, e9aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / e9aVar.Q.getMeasuredWidth(), rectF.height() / e9aVar.Q.getMeasuredHeight(), e9aVar.Q.getX(), e9aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, bm.V1(e9aVar.U, 0.0f, e9aVar.s), getWidth(), bm.V1(e9aVar.V, getHeight(), e9aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
