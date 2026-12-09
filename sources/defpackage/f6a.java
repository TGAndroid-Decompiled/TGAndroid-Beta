package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class f6a extends FrameLayout {
    private final Path a;
    public final h6a b;

    public f6a(h6a h6aVar, Activity activity) {
        super(activity);
        this.b = h6aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h6a h6aVar = this.b;
        RectF rectF = h6aVar.S;
        if (view != h6aVar.O && view != h6aVar.y) {
            if (view == h6aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + h6aVar.O.getX(), rectF.centerY() + h6aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, bm.U1(h6aVar.U, 0.0f, h6aVar.s), getWidth(), bm.U1(h6aVar.V, getHeight(), h6aVar.s));
                canvas.translate(-h6aVar.Q.getX(), -h6aVar.Q.getY());
                canvas.translate(h6aVar.O.getX() + rectF.left, h6aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / h6aVar.Q.getMeasuredWidth(), rectF.height() / h6aVar.Q.getMeasuredHeight(), h6aVar.Q.getX(), h6aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, bm.U1(h6aVar.U, 0.0f, h6aVar.s), getWidth(), bm.U1(h6aVar.V, getHeight(), h6aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
