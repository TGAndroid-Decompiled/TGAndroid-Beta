package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class f7a extends FrameLayout {
    private final Path a;
    public final h7a b;

    public f7a(h7a h7aVar, Activity activity) {
        super(activity);
        this.b = h7aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h7a h7aVar = this.b;
        RectF rectF = h7aVar.S;
        if (view != h7aVar.O && view != h7aVar.y) {
            if (view == h7aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + h7aVar.O.getX(), rectF.centerY() + h7aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, bm.U1(h7aVar.U, 0.0f, h7aVar.s), getWidth(), bm.U1(h7aVar.V, getHeight(), h7aVar.s));
                canvas.translate(-h7aVar.Q.getX(), -h7aVar.Q.getY());
                canvas.translate(h7aVar.O.getX() + rectF.left, h7aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / h7aVar.Q.getMeasuredWidth(), rectF.height() / h7aVar.Q.getMeasuredHeight(), h7aVar.Q.getX(), h7aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, bm.U1(h7aVar.U, 0.0f, h7aVar.s), getWidth(), bm.U1(h7aVar.V, getHeight(), h7aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
