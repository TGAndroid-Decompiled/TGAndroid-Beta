package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class d1b extends View {
    public final r1b a;
    public final ImageReceiver b;
    public final Drawable c;

    public d1b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        r1b r1bVar = new r1b(this, starGift, 60, 0.27f);
        this.a = r1bVar;
        r1bVar.L = (byte) 3;
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(pl.M(30.0f));
        imageReceiver.U(tLObject, pc0Var, null);
        Drawable mutate = context.getDrawable(2131231006).mutate();
        this.c = mutate;
        jwb.x(this, mutate, lvb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(pl.M(-12.0f), pl.M(-12.0f), pl.M(12.0f), pl.M(12.0f));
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
        int width = (getWidth() / 2) - (pl.M(156.0f) / 2);
        int height = (getHeight() / 2) - pl.M(30.0f);
        r1b r1bVar = this.a;
        r1bVar.setBounds(width, height, pl.M(60.0f) + width, pl.M(60.0f) + height);
        r1bVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(pl.M(96.0f) + width, height, pl.M(60.0f), pl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(100.0f), 1073741824));
    }
}
