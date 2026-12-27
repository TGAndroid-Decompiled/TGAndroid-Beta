package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class dd8 extends tb8 {
    private Path r3;
    public final qub s3;

    public dd8(qub qubVar, Context context) {
        super(context);
        this.s3 = qubVar;
        this.r3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        qub qubVar = this.s3;
        barView = qubVar.getBarView();
        RectF rectF = an.P;
        rectF.set(an.Y1(qubVar.j1, barView.getLeft() - getLeft(), 0), an.Y1(qubVar.j1, barView.getTop() - getTop(), 0), an.Y1(qubVar.j1, barView.getRight() - getLeft(), getWidth()), an.Y1(qubVar.j1, barView.getBottom() - getTop(), getHeight()));
        this.r3.rewind();
        this.r3.addRoundRect(rectF, an.M(32.0f), an.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.r3);
        super.draw(canvas);
        canvas.restore();
    }
}
