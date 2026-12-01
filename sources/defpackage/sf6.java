package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class sf6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public sf6(ag6 ag6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(2131231658).mutate();
        bc0 bc0Var = new bc0((ysb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        bc0Var.q(ag6Var.getUserConfig().f());
        imageReceiver.U(ag6Var.getUserConfig().f(), bc0Var, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = gl.M(62.0f);
        int M2 = gl.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = gl.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(M3);
        imageReceiver.i0(gl.M(6.0f), gl.M(6.0f), gl.M(50.0f), gl.M(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(gl.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(85.0f), 1073741824));
    }
}
