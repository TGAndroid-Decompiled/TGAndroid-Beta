package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class ie2 extends ne0 {
    Path H;
    public final mua I;
    public final je2 J;

    public ie2(je2 je2Var, Context context, mua muaVar) {
        super(context);
        this.J = je2Var;
        this.I = muaVar;
        this.H = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = gl.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = yn2.o(-1, 82);
            mua muaVar = this.I;
            muaVar.i(o);
            ImageReceiver imageReceiver2 = this.a;
            muaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            muaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
