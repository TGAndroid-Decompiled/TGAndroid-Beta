package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class op2 extends FrameLayout {
    public final ImageView a;
    public final io b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public int f;
    public float h;
    public ValueAnimator n;

    public op2(Context context, km0 km0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.h = 1.0f;
        r9f.a(this);
        io ioVar = new io(false, true, true);
        this.b = ioVar;
        ioVar.u(-9866632);
        ioVar.w(bm.M(9.0f));
        ioVar.setCallback(this);
        ioVar.x(bm.q1("fonts/num.otf"));
        ioVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        FrameLayout frameLayout = new FrameLayout(context);
        unb unbVar = new unb();
        unbVar.a = km0Var;
        unbVar.a();
        unbVar.g.setColor(-14670806);
        unbVar.invalidateSelf();
        unbVar.f = bm.M(1.0f);
        frameLayout.setBackground(unbVar);
        addView(frameLayout, h3f.e(40, 40, 17));
        ImageView k = io4.k(context, 2131231786);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        k.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(k, h3f.e(20, 20, 17));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231787);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(imageView, h3f.e(20, 20, 17));
        imageView.setPivotX(bm.M(10.27f));
        imageView.setPivotY(bm.M(9.58f));
    }

    public final void a(boolean z, boolean z2) {
        if (z2 && this.e == z) {
            return;
        }
        this.e = z;
        float f = 180.0f;
        ImageView imageView = this.a;
        if (z2) {
            ViewPropertyAnimator animate = imageView.animate();
            if (z) {
                f = 0.0f;
            }
            ct8.u(animate.rotation(f), f73.h, 420L);
            return;
        }
        if (z) {
            f = 0.0f;
        }
        imageView.setRotation(f);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        super.dispatchDraw(canvas);
        float f = this.h;
        io ioVar = this.b;
        float i = ioVar.i() * f;
        float max = Math.max(bm.M(12.0f), ioVar.c() + bm.M(6.0f));
        canvas.save();
        RectF rectF = bm.P;
        rectF.set(getWidth() - max, 0.0f, getWidth(), bm.M(13.0f));
        canvas.scale(i, i, rectF.centerX(), rectF.centerY());
        rectF.inset(-bm.M(2.0f), -bm.M(2.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.d);
        rectF.set(getWidth() - max, 0.0f, getWidth(), bm.M(13.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.c);
        canvas.translate(((max - ioVar.c()) / 2.0f) + rectF.left, bm.M(7.0f));
        ioVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public void setCount(int i) {
        String E;
        if (i <= 0) {
            E = "";
        } else {
            E = hi6.E(i, ',');
        }
        this.b.t(E, true, true);
        if (this.f != i) {
            ValueAnimator valueAnimator = this.n;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.n = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.n = ofFloat;
            ofFloat.addUpdateListener(new h02(this, (byte) 16));
            this.n.addListener(new zi2(this, (byte) 2));
            o40.p(2.5f, this.n);
            this.n.setDuration(200L);
            this.n.start();
            this.f = i;
        }
        invalidate();
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
