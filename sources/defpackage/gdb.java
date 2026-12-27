package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class gdb extends View {
    public final udb a;
    public final ImageReceiver b;
    public final Drawable c;

    public gdb(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        udb udbVar = new udb(this, starGift, 60, 0.27f);
        this.a = udbVar;
        udbVar.O = (byte) 3;
        je0 je0Var = new je0((krd) null);
        je0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(an.M(30.0f));
        imageReceiver.T(tLObject, je0Var, null);
        Drawable mutate = context.getDrawable(2131231007).mutate();
        this.c = mutate;
        qsd.x(this, mutate, ord.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(an.M(-12.0f), an.M(-12.0f), an.M(12.0f), an.M(12.0f));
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
        int width = (getWidth() / 2) - (an.M(156.0f) / 2);
        int height = (getHeight() / 2) - an.M(30.0f);
        udb udbVar = this.a;
        udbVar.setBounds(width, height, an.M(60.0f) + width, an.M(60.0f) + height);
        udbVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(an.M(96.0f) + width, height, an.M(60.0f), an.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(100.0f), 1073741824));
    }
}
