package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class mdb extends View {
    public final aeb a;
    public final ImageReceiver b;
    public final Drawable c;

    public mdb(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        aeb aebVar = new aeb(this, starGift, 60, 0.27f);
        this.a = aebVar;
        aebVar.O = (byte) 3;
        le0 le0Var = new le0((h8c) null);
        le0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.p0(cn.M(30.0f));
        imageReceiver.T(tLObject, le0Var, null);
        Drawable mutate = context.getDrawable(2131231007).mutate();
        this.c = mutate;
        n9c.x(this, mutate, l8c.t6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(cn.M(-12.0f), cn.M(-12.0f), cn.M(12.0f), cn.M(12.0f));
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
        int width = (getWidth() / 2) - (cn.M(156.0f) / 2);
        int height = (getHeight() / 2) - cn.M(30.0f);
        aeb aebVar = this.a;
        aebVar.setBounds(width, height, cn.M(60.0f) + width, cn.M(60.0f) + height);
        aebVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(cn.M(96.0f) + width, height, cn.M(60.0f), cn.M(60.0f));
        imageReceiver.g(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(100.0f), 1073741824));
    }
}
