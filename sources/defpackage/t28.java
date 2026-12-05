package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;
public final class t28 extends l18 {
    private Path o3;
    public final fib p3;

    public t28(fib fibVar, Context context) {
        super(context);
        this.p3 = fibVar;
        this.o3 = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        fib fibVar = this.p3;
        barView = fibVar.getBarView();
        RectF rectF = pl.P;
        rectF.set(pl.W1(fibVar.x1, barView.getLeft() - getLeft(), 0), pl.W1(fibVar.x1, barView.getTop() - getTop(), 0), pl.W1(fibVar.x1, barView.getRight() - getLeft(), getWidth()), pl.W1(fibVar.x1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, pl.M(32.0f), pl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
