package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class nd2 extends de0 {
    Path H;
    public final zra I;
    public final od2 J;

    public nd2(od2 od2Var, Context context, zra zraVar) {
        super(context);
        this.J = od2Var;
        this.I = zraVar;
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
            int o = en2.o(-1, 82);
            zra zraVar = this.I;
            zraVar.i(o);
            ImageReceiver imageReceiver2 = this.a;
            zraVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            zraVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
