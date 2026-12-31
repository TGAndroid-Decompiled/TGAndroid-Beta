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
public final class gz extends View {
    public final ImageReceiver a;
    public final Drawable b;
    public final Paint c;
    public final Paint d;

    public gz(Context context) {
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
        paint.setStrokeWidth(pm.M(3.0f));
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
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), pm.M(10.0f) + getHeight());
        canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), this.d);
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0((getWidth() / 2.0f) - pm.M(66.0f), (getHeight() / 2.0f) - (pm.M(42.0f) / 2.0f), pm.M(42.0f), pm.M(42.0f));
        imageReceiver.g(canvas);
        Paint paint = this.c;
        canvas.drawLine((getWidth() / 2.0f) - pm.M(8.0f), getHeight() / 2.0f, (getWidth() / 2.0f) + pm.M(8.0f), getHeight() / 2.0f, paint);
        canvas.drawLine(getWidth() / 2.0f, (getHeight() / 2.0f) - pm.M(8.0f), getWidth() / 2.0f, pm.M(8.0f) + (getHeight() / 2.0f), paint);
        int M = pm.M(24.0f);
        int M2 = pm.M(66.0f);
        int M3 = pm.M(42.0f) / 2;
        Drawable drawable = this.b;
        drawable.setBounds(M + (getWidth() / 2), (getHeight() / 2) - (pm.M(42.0f) / 2), M2 + (getWidth() / 2), M3 + (getHeight() / 2));
        drawable.draw(canvas);
    }

    public void setAttachBot(mkb mkbVar) {
        okb m0 = cw6.m0(mkbVar);
        if (m0 != null) {
            this.a.b0(tq5.c(m0.icon), "42_42", lr3.f(m0.icon, ave.k5, 1.0f, null), "svg", mkbVar, 0);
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
