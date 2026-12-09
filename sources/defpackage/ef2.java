package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class ef2 extends lf0 {
    Path H;
    public final wxa I;
    public final ff2 J;

    public ef2(ff2 ff2Var, Context context, wxa wxaVar) {
        super(context);
        this.J = ff2Var;
        this.I = wxaVar;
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
            int o = vo2.o(-1, 82);
            wxa wxaVar = this.I;
            wxaVar.h(o);
            ImageReceiver imageReceiver2 = this.a;
            wxaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            wxaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
