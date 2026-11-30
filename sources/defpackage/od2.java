package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class od2 extends de0 {
    Path H;
    public final hta I;
    public final pd2 J;

    public od2(pd2 pd2Var, Context context, hta htaVar) {
        super(context);
        this.J = pd2Var;
        this.I = htaVar;
        this.H = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = hl.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = fn2.o(-1, 82);
            hta htaVar = this.I;
            htaVar.i(o);
            ImageReceiver imageReceiver2 = this.a;
            htaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            htaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
