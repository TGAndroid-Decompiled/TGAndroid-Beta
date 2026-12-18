package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class pbb extends View {
    public final dcb a;
    public final ImageReceiver b;
    public final Drawable c;

    public pbb(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        dcb dcbVar = new dcb(this, starGift, 60, 0.27f);
        this.a = dcbVar;
        dcbVar.O = (byte) 3;
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(cm.M(30.0f));
        imageReceiver.T(tLObject, ld0Var, null);
        Drawable mutate = context.getDrawable(2131231006).mutate();
        this.c = mutate;
        m7c.x(this, mutate, j6c.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(cm.M(-12.0f), cm.M(-12.0f), cm.M(12.0f), cm.M(12.0f));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (cm.M(156.0f) / 2);
        int height = (getHeight() / 2) - cm.M(30.0f);
        dcb dcbVar = this.a;
        dcbVar.setBounds(width, height, cm.M(60.0f) + width, cm.M(60.0f) + height);
        dcbVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(cm.M(96.0f) + width, height, cm.M(60.0f), cm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(100.0f), 1073741824));
    }
}
