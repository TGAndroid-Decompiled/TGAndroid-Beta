package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class qza extends View {
    public final e0b a;
    public final ImageReceiver b;
    public final Drawable c;

    public qza(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        e0b e0bVar = new e0b(this, starGift, 60, 0.27f);
        this.a = e0bVar;
        e0bVar.L = (byte) 3;
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(ol.M(30.0f));
        imageReceiver.U(tLObject, oc0Var, null);
        Drawable mutate = context.getDrawable(2131231006).mutate();
        this.c = mutate;
        vub.x(this, mutate, xtb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(ol.M(-12.0f), ol.M(-12.0f), ol.M(12.0f), ol.M(12.0f));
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
        int width = (getWidth() / 2) - (ol.M(156.0f) / 2);
        int height = (getHeight() / 2) - ol.M(30.0f);
        e0b e0bVar = this.a;
        e0bVar.setBounds(width, height, ol.M(60.0f) + width, ol.M(60.0f) + height);
        e0bVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(ol.M(96.0f) + width, height, ol.M(60.0f), ol.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(100.0f), 1073741824));
    }
}
