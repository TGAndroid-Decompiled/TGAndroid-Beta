package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class af2 extends cg0 {
    Path K;
    public final pxa L;
    public final bf2 M;

    public af2(bf2 bf2Var, Context context, pxa pxaVar) {
        super(context);
        this.M = bf2Var;
        this.L = pxaVar;
        this.K = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.M.h) {
            this.K.rewind();
            RectF rectF = nm.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), this.a.w());
            this.K.addRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int p = ro2.p(-1, 82);
            pxa pxaVar = this.L;
            pxaVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            pxaVar.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) this.a.w());
            pxaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
