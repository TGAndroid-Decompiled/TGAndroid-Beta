package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ue6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public ue6(cf6 cf6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(2131231658).mutate();
        rb0 rb0Var = new rb0((trb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        rb0Var.q(cf6Var.getUserConfig().f());
        imageReceiver.U(cf6Var.getUserConfig().f(), rb0Var, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = hl.M(62.0f);
        int M2 = hl.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = hl.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(M3);
        imageReceiver.i0(hl.M(6.0f), hl.M(6.0f), hl.M(50.0f), hl.M(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(hl.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(85.0f), 1073741824));
    }
}
