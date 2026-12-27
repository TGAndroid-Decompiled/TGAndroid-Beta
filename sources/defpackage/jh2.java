package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class jh2 extends vg0 {
    Path K;
    public final r8b L;
    public final kh2 M;

    public jh2(kh2 kh2Var, Context context, r8b r8bVar) {
        super(context);
        this.M = kh2Var;
        this.L = r8bVar;
        this.K = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.M.h) {
            this.K.rewind();
            RectF rectF = an.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), this.a.w());
            this.K.addRoundRect(rectF, an.M(2.0f), an.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int p = gr2.p(-1, 82);
            r8b r8bVar = this.L;
            r8bVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            r8bVar.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) this.a.w());
            r8bVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
