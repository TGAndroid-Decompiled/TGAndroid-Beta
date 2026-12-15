package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class u3b extends View {
    public final i4b a;
    public final ImageReceiver b;
    public final Drawable c;

    public u3b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        i4b i4bVar = new i4b(this, starGift, 60, 0.27f);
        this.a = i4bVar;
        i4bVar.L = (byte) 3;
        ad0 ad0Var = new ad0((cyb) null);
        ad0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(bm.M(30.0f));
        imageReceiver.U(tLObject, ad0Var, null);
        Drawable mutate = context.getDrawable(2131231006).mutate();
        this.c = mutate;
        izb.x(this, mutate, gyb.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(bm.M(-12.0f), bm.M(-12.0f), bm.M(12.0f), bm.M(12.0f));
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
        int width = (getWidth() / 2) - (bm.M(156.0f) / 2);
        int height = (getHeight() / 2) - bm.M(30.0f);
        i4b i4bVar = this.a;
        i4bVar.setBounds(width, height, bm.M(60.0f) + width, bm.M(60.0f) + height);
        i4bVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(bm.M(96.0f) + width, height, bm.M(60.0f), bm.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(100.0f), 1073741824));
    }
}
