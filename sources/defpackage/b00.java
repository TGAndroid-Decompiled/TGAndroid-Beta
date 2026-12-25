package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class b00 extends View {
    public final ImageReceiver a;
    public final Drawable b;
    public final Paint c;
    public final Paint d;

    public b00(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        imageReceiver.setAlpha(0.0f);
        imageReceiver.k1 = new l0(this, (byte) 23);
        this.b = context.getDrawable(2131231504).mutate().getConstantState().newDrawable();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(3.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getWidth(), cn.M(10.0f) + getHeight());
        canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), this.d);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0((getWidth() / 2.0f) - cn.M(66.0f), (getHeight() / 2.0f) - (cn.M(42.0f) / 2.0f), cn.M(42.0f), cn.M(42.0f));
        imageReceiver.g(canvas);
        Paint paint = this.c;
        canvas.drawLine((getWidth() / 2.0f) - cn.M(8.0f), getHeight() / 2.0f, (getWidth() / 2.0f) + cn.M(8.0f), getHeight() / 2.0f, paint);
        canvas.drawLine(getWidth() / 2.0f, (getHeight() / 2.0f) - cn.M(8.0f), getWidth() / 2.0f, cn.M(8.0f) + (getHeight() / 2.0f), paint);
        int M = cn.M(24.0f);
        int M2 = cn.M(66.0f);
        int M3 = cn.M(42.0f) / 2;
        Drawable drawable = this.b;
        drawable.setBounds(M + (getWidth() / 2), (getHeight() / 2) - (cn.M(42.0f) / 2), M2 + (getWidth() / 2), M3 + (getHeight() / 2));
        drawable.draw(canvas);
    }

    public void setAttachBot(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_attachMenuBotIcon m0 = i57.m0(tL_attachMenuBot);
        if (m0 != null) {
            this.a.c0(tz5.b(m0.icon), "42_42", fw3.f(m0.icon, d7c.k5, 1.0f, null), "svg", tL_attachMenuBot, 0);
        }
    }

    @Override
    public void setBackgroundColor(int i) {
        this.d.setColor(i);
    }

    public void setColor(int i) {
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.b.setColorFilter(i, mode);
        this.c.setColor(i);
        this.a.r1 = new PorterDuffColorFilter(i, mode);
    }
}
