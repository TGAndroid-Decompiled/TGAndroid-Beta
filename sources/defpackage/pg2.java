package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class pg2 extends xf0 {
    Path K;
    public final b7b L;
    public final qg2 M;

    public pg2(qg2 qg2Var, Context context, b7b b7bVar) {
        super(context);
        this.M = qg2Var;
        this.L = b7bVar;
        this.K = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.M.h) {
            this.K.rewind();
            RectF rectF = cm.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), this.a.w());
            this.K.addRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int o = lq2.o(-1, 82);
            b7b b7bVar = this.L;
            b7bVar.h(o);
            ImageReceiver imageReceiver2 = this.a;
            b7bVar.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) this.a.w());
            b7bVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
