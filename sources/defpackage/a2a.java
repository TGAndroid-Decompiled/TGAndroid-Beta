package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class a2a extends FrameLayout {
    private final Path a;
    public final c2a b;

    public a2a(c2a c2aVar, Activity activity) {
        super(activity);
        this.b = c2aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c2a c2aVar = this.b;
        RectF rectF = c2aVar.S;
        if (view != c2aVar.O && view != c2aVar.y) {
            if (view == c2aVar.Q) {
                canvas.save();
                this.a.rewind();
                this.a.addCircle(rectF.centerX() + c2aVar.O.getX(), rectF.centerY() + c2aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                canvas.clipPath(this.a);
                canvas.clipRect(0.0f, hl.S1(c2aVar.U, 0.0f, c2aVar.s), getWidth(), hl.S1(c2aVar.V, getHeight(), c2aVar.s));
                canvas.translate(-c2aVar.Q.getX(), -c2aVar.Q.getY());
                canvas.translate(c2aVar.O.getX() + rectF.left, c2aVar.O.getY() + rectF.top);
                canvas.scale(rectF.width() / c2aVar.Q.getMeasuredWidth(), rectF.height() / c2aVar.Q.getMeasuredHeight(), c2aVar.Q.getX(), c2aVar.Q.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, hl.S1(c2aVar.U, 0.0f, c2aVar.s), getWidth(), hl.S1(c2aVar.V, getHeight(), c2aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
