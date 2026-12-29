package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class bf2 extends cg0 {
    Path K;
    public final kza L;
    public final cf2 M;

    public bf2(cf2 cf2Var, Context context, kza kzaVar) {
        super(context);
        this.M = cf2Var;
        this.L = kzaVar;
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
            int p = so2.p(-1, 82);
            kza kzaVar = this.L;
            kzaVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            kzaVar.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) this.a.w());
            kzaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
