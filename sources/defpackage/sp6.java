package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class sp6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public sp6(aq6 aq6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(2131231661).mutate();
        le0 le0Var = new le0((z6c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        le0Var.q(aq6Var.getUserConfig().f());
        imageReceiver.T(aq6Var.getUserConfig().f(), le0Var, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = cn.M(62.0f);
        int M2 = cn.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = cn.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.p0(M3);
        imageReceiver.h0(cn.M(6.0f), cn.M(6.0f), cn.M(50.0f), cn.M(50.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(85.0f), 1073741824));
    }
}
