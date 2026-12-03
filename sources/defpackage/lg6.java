package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class lg6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public lg6(tg6 tg6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(2131231658).mutate();
        oc0 oc0Var = new oc0((rtb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        oc0Var.q(tg6Var.getUserConfig().f());
        imageReceiver.U(tg6Var.getUserConfig().f(), oc0Var, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = ol.M(62.0f);
        int M2 = ol.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = ol.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(M3);
        imageReceiver.i0(ol.M(6.0f), ol.M(6.0f), ol.M(50.0f), ol.M(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ol.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(85.0f), 1073741824));
    }
}
