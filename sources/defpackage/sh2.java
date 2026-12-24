package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class sh2 extends yg0 {
    Path K;
    public final y8b L;
    public final th2 M;

    public sh2(th2 th2Var, Context context, y8b y8bVar) {
        super(context);
        this.M = th2Var;
        this.L = y8bVar;
        this.K = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.M.h) {
            this.K.rewind();
            RectF rectF = cn.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), this.a.w());
            this.K.addRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int p = or2.p(-1, 82);
            y8b y8bVar = this.L;
            y8bVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            y8bVar.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) this.a.w());
            y8bVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
