package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class af2 extends gf0 {
    Path H;
    public final axa I;
    public final bf2 J;

    public af2(bf2 bf2Var, Context context, axa axaVar) {
        super(context);
        this.J = bf2Var;
        this.I = axaVar;
        this.H = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = ul.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = qo2.o(-1, 82);
            axa axaVar = this.I;
            axaVar.h(o);
            ImageReceiver imageReceiver2 = this.a;
            axaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            axaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
