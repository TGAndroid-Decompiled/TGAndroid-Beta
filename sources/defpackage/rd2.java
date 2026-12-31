package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class rd2 extends wf0 {
    Path K;
    public final ssa L;
    public final sd2 M;

    public rd2(sd2 sd2Var, Context context, ssa ssaVar) {
        super(context);
        this.M = sd2Var;
        this.L = ssaVar;
        this.K = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.M.h) {
            this.K.rewind();
            RectF rectF = pm.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), this.a.w());
            this.K.addRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int p = en2.p(-1, 82);
            ssa ssaVar = this.L;
            ssaVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            ssaVar.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) this.a.w());
            ssaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
