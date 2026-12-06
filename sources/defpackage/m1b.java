package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class m1b extends View {
    public final a2b a;
    public final ImageReceiver b;
    public final Drawable c;

    public m1b(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        a2b a2bVar = new a2b(this, starGift, 60, 0.27f);
        this.a = a2bVar;
        a2bVar.L = (byte) 3;
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(ul.M(30.0f));
        imageReceiver.U(tLObject, uc0Var, null);
        Drawable mutate = context.getDrawable(2131231006).mutate();
        this.c = mutate;
        qwb.x(this, mutate, svb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(ul.M(-12.0f), ul.M(-12.0f), ul.M(12.0f), ul.M(12.0f));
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
        int width = (getWidth() / 2) - (ul.M(156.0f) / 2);
        int height = (getHeight() / 2) - ul.M(30.0f);
        a2b a2bVar = this.a;
        a2bVar.setBounds(width, height, ul.M(60.0f) + width, ul.M(60.0f) + height);
        a2bVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(ul.M(96.0f) + width, height, ul.M(60.0f), ul.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(100.0f), 1073741824));
    }
}
