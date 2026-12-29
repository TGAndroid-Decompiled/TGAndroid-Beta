package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class g8a extends FrameLayout {
    private final Path a;
    public final i8a b;

    public g8a(i8a i8aVar, Activity activity) {
        super(activity);
        this.b = i8aVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i8a i8aVar = this.b;
        RectF rectF = i8aVar.V;
        if (view != i8aVar.R && view != i8aVar.y) {
            if (view == i8aVar.T) {
                canvas.save();
                if (i8aVar.X == null) {
                    this.a.rewind();
                    this.a.addCircle(rectF.centerX() + i8aVar.R.getX(), rectF.centerY() + i8aVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.a);
                }
                canvas.clipRect(0.0f, nm.V1(i8aVar.Y, 0.0f, i8aVar.s), getWidth(), nm.V1(i8aVar.Z, getHeight(), i8aVar.s));
                canvas.translate(-i8aVar.T.getX(), -i8aVar.T.getY());
                canvas.translate(i8aVar.R.getX() + rectF.left, i8aVar.R.getY() + rectF.top);
                canvas.scale(rectF.width() / i8aVar.T.getMeasuredWidth(), rectF.height() / i8aVar.T.getMeasuredHeight(), i8aVar.T.getX(), i8aVar.T.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, nm.V1(i8aVar.Y, 0.0f, i8aVar.s), getWidth(), nm.V1(i8aVar.Z, getHeight(), i8aVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
