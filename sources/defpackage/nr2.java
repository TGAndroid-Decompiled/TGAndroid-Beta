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
public final class nr2 extends FrameLayout {
    public final ImageView a;
    public final hp b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public int f;
    public float h;
    public ValueAnimator n;

    public nr2(Context context, xn0 xn0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.h = 1.0f;
        m6h.a(this);
        hp hpVar = new hp(false, true, true);
        this.b = hpVar;
        hpVar.u(-9866632);
        hpVar.w(an.M(9.0f));
        hpVar.setCallback(this);
        hpVar.x(an.r1("fonts/num.otf"));
        hpVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        FrameLayout frameLayout = new FrameLayout(context);
        lxb lxbVar = new lxb();
        lxbVar.a = xn0Var;
        lxbVar.a();
        lxbVar.g.setColor(-14670806);
        lxbVar.invalidateSelf();
        lxbVar.f = an.M(1.0f);
        frameLayout.setBackground(lxbVar);
        addView(frameLayout, tzg.e(40, 40, 17));
        ImageView l = kl4.l(context, 2131231791);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        l.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(l, tzg.e(20, 20, 17));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231792);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(imageView, tzg.e(20, 20, 17));
        imageView.setPivotX(an.M(10.27f));
        imageView.setPivotY(an.M(9.58f));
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
            g19.u(animate.rotation(f), d93.h, 420L);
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
        hp hpVar = this.b;
        float i = hpVar.i() * f;
        float max = Math.max(an.M(12.0f), hpVar.c() + an.M(6.0f));
        canvas.save();
        RectF rectF = an.P;
        rectF.set(getWidth() - max, 0.0f, getWidth(), an.M(13.0f));
        canvas.scale(i, i, rectF.centerX(), rectF.centerY());
        rectF.inset(-an.M(2.0f), -an.M(2.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.d);
        rectF.set(getWidth() - max, 0.0f, getWidth(), an.M(13.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.c);
        canvas.translate(((max - hpVar.c()) / 2.0f) + rectF.left, an.M(7.0f));
        hpVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public void setCount(int i) {
        String E;
        if (i <= 0) {
            E = "";
        } else {
            E = qo6.E(i, ',');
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
            ofFloat.addUpdateListener(new vu1(this, (byte) 18));
            this.n.addListener(new qi2(this, (byte) 5));
            w50.p(2.5f, this.n);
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
