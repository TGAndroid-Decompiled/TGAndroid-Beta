package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
public final class ofa extends FrameLayout {
    private final Path a;
    public final qfa b;

    public ofa(qfa qfaVar, Activity activity) {
        super(activity);
        this.b = qfaVar;
        this.a = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qfa qfaVar = this.b;
        RectF rectF = qfaVar.V;
        if (view != qfaVar.R && view != qfaVar.y) {
            if (view == qfaVar.T) {
                canvas.save();
                if (qfaVar.X == null) {
                    this.a.rewind();
                    this.a.addCircle(rectF.centerX() + qfaVar.R.getX(), rectF.centerY() + qfaVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
                    canvas.clipPath(this.a);
                }
                canvas.clipRect(0.0f, cn.V1(qfaVar.Y, 0.0f, qfaVar.s), getWidth(), cn.V1(qfaVar.Z, getHeight(), qfaVar.s));
                canvas.translate(-qfaVar.T.getX(), -qfaVar.T.getY());
                canvas.translate(qfaVar.R.getX() + rectF.left, qfaVar.R.getY() + rectF.top);
                canvas.scale(rectF.width() / qfaVar.T.getMeasuredWidth(), rectF.height() / qfaVar.T.getMeasuredHeight(), qfaVar.T.getX(), qfaVar.T.getY());
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0.0f, cn.V1(qfaVar.Y, 0.0f, qfaVar.s), getWidth(), cn.V1(qfaVar.Z, getHeight(), qfaVar.s));
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
