package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class df2 extends lf0 {
    Path H;
    public final qxa I;
    public final ef2 J;

    public df2(ef2 ef2Var, Context context, qxa qxaVar) {
        super(context);
        this.J = ef2Var;
        this.I = qxaVar;
        this.H = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = am.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, am.M(2.0f), am.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = vo2.o(-1, 82);
            qxa qxaVar = this.I;
            qxaVar.h(o);
            ImageReceiver imageReceiver2 = this.a;
            qxaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            qxaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
