package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class c2b extends View {
    public final q2b a;
    public final ImageReceiver b;
    public final Drawable c;

    public c2b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        q2b q2bVar = new q2b(this, starGift, 60, 0.27f);
        this.a = q2bVar;
        q2bVar.O = (byte) 3;
        sd0 sd0Var = new sd0((wie) null);
        sd0Var.n(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.o0(nm.M(30.0f));
        imageReceiver.S(tLObject, sd0Var, null);
        Drawable mutate = context.getDrawable(2131231007).mutate();
        this.c = mutate;
        cke.x(this, mutate, aje.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(nm.M(-12.0f), nm.M(-12.0f), nm.M(12.0f), nm.M(12.0f));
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
        int width = (getWidth() / 2) - (nm.M(156.0f) / 2);
        int height = (getHeight() / 2) - nm.M(30.0f);
        q2b q2bVar = this.a;
        q2bVar.setBounds(width, height, nm.M(60.0f) + width, nm.M(60.0f) + height);
        q2bVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(nm.M(96.0f) + width, height, nm.M(60.0f), nm.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(100.0f), 1073741824));
    }
}
