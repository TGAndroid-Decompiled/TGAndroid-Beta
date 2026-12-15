package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class mf2 extends mf0 {
    Path H;
    public final fza I;
    public final nf2 J;

    public mf2(nf2 nf2Var, Context context, fza fzaVar) {
        super(context);
        this.J = nf2Var;
        this.I = fzaVar;
        this.H = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = bm.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = hp2.o(-1, 82);
            fza fzaVar = this.I;
            fzaVar.h(o);
            ImageReceiver imageReceiver2 = this.a;
            fzaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            fzaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
