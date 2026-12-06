package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ch6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public ch6(kh6 kh6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(2131231658).mutate();
        uc0 uc0Var = new uc0((nvb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        uc0Var.q(kh6Var.getUserConfig().f());
        imageReceiver.U(kh6Var.getUserConfig().f(), uc0Var, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = ul.M(62.0f);
        int M2 = ul.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = ul.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(M3);
        imageReceiver.i0(ul.M(6.0f), ul.M(6.0f), ul.M(50.0f), ul.M(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ul.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(85.0f), 1073741824));
    }
}
