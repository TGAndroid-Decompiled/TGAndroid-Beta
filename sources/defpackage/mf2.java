package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class mf2 extends mf0 {
    Path H;
    public final d1b I;
    public final nf2 J;

    public mf2(nf2 nf2Var, Context context, d1b d1bVar) {
        super(context);
        this.J = nf2Var;
        this.I = d1bVar;
        this.H = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = bm.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.v(), this.a.w());
            this.H.addRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int p = fp2.p(-1, 82);
            d1b d1bVar = this.I;
            d1bVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            d1bVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.v(), (int) this.a.w());
            d1bVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
