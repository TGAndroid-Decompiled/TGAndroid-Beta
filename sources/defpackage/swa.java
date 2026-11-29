package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class swa extends View {
    public final gxa a;
    public final ImageReceiver b;
    public final Drawable c;

    public swa(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        gxa gxaVar = new gxa(this, starGift, 60, 0.27f);
        this.a = gxaVar;
        gxaVar.L = (byte) 3;
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(hm.L(30.0f));
        imageReceiver.U(tLObject, rc0Var, null);
        Drawable mutate = context.getDrawable(2131231004).mutate();
        this.c = mutate;
        asb.x(this, mutate, brb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(hm.L(-12.0f), hm.L(-12.0f), hm.L(12.0f), hm.L(12.0f));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (hm.L(156.0f) / 2);
        int height = (getHeight() / 2) - hm.L(30.0f);
        gxa gxaVar = this.a;
        gxaVar.setBounds(width, height, hm.L(60.0f) + width, hm.L(60.0f) + height);
        gxaVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(hm.L(96.0f) + width, height, hm.L(60.0f), hm.L(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(100.0f), 1073741824));
    }
}
