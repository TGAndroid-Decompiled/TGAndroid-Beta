package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class ve2 extends af0 {
    Path H;
    public final fva I;
    public final we2 J;

    public ve2(we2 we2Var, Context context, fva fvaVar) {
        super(context);
        this.J = we2Var;
        this.I = fvaVar;
        this.H = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = ol.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = lo2.o(-1, 82);
            fva fvaVar = this.I;
            fvaVar.i(o);
            ImageReceiver imageReceiver2 = this.a;
            fvaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            fvaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
