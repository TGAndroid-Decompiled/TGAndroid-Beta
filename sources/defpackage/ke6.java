package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ke6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public ke6(se6 se6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(2131231656).mutate();
        rc0 rc0Var = new rc0((wqb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        rc0Var.q(se6Var.getUserConfig().f());
        imageReceiver.U(se6Var.getUserConfig().f(), rc0Var, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int L = hm.L(62.0f);
        int L2 = hm.L(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, L, L2);
        drawable.draw(canvas);
        int L3 = hm.L(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(L3);
        imageReceiver.i0(hm.L(6.0f), hm.L(6.0f), hm.L(50.0f), hm.L(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hm.L(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(85.0f), 1073741824));
    }
}
