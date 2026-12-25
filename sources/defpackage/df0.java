package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.TLObject;
public class df0 extends View {
    public final cf0 a;
    public d19 b;
    public t3c c;
    public Paint d;

    public df0(Context context, boolean z) {
        super(context);
        this.a = new cf0(this, z);
    }

    public final void a(boolean z) {
        this.a.a(z, true);
    }

    public final void b(int i, int i2, TLObject tLObject) {
        this.a.j(i, i2, tLObject);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.e();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.f();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.a.g(canvas);
        if (this.c != null) {
            RectF rectF = cn.P;
            rectF.set(getWidth() - cn.M(22.0f), getHeight() - cn.M(22.0f), getWidth() - cn.M(0.0f), getHeight() - cn.M(0.0f));
            this.b.e(rectF);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (rectF.width() / 2.0f) + cn.M(1.33f), this.d);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.b.f);
            this.c.c(rectF.centerX() - (this.c.c / 2.0f), rectF.centerY(), 1.0f, -1, canvas);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        cf0 cf0Var = this.a;
        cf0Var.p = measuredWidth;
        cf0Var.o = getMeasuredHeight();
    }

    public void setAvatarsTextSize(int i) {
        this.a.h(i);
    }

    public void setCentered(boolean z) {
        this.a.l = z;
    }

    public void setCount(int i) {
        this.a.i(i);
    }

    public void setDelegate(Runnable runnable) {
        this.a.j = runnable;
    }

    public void setSize(int i) {
        this.a.s = i;
    }

    public void setStepFactor(float f) {
        this.a.t = f;
    }

    public void setStyle(int i) {
        cf0 cf0Var = this.a;
        cf0Var.k = i;
        cf0Var.d();
    }
}
