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
public final class vr2 extends FrameLayout {
    public final ImageView a;
    public final jp b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public int f;
    public float h;
    public ValueAnimator n;

    public vr2(Context context, bo0 bo0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.h = 1.0f;
        anf.a(this);
        jp jpVar = new jp(false, true, true);
        this.b = jpVar;
        jpVar.u(-9866632);
        jpVar.w(cn.M(9.0f));
        jpVar.setCallback(this);
        jpVar.x(cn.r1("fonts/num.otf"));
        jpVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        FrameLayout frameLayout = new FrameLayout(context);
        sxb sxbVar = new sxb();
        sxbVar.a = bo0Var;
        sxbVar.a();
        sxbVar.g.setColor(-14670806);
        sxbVar.invalidateSelf();
        sxbVar.f = cn.M(1.0f);
        frameLayout.setBackground(sxbVar);
        addView(frameLayout, mgf.e(40, 40, 17));
        ImageView l = rl4.l(context, 2131231791);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        l.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(l, mgf.e(20, 20, 17));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231792);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(imageView, mgf.e(20, 20, 17));
        imageView.setPivotX(cn.M(10.27f));
        imageView.setPivotY(cn.M(9.58f));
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
            j19.u(animate.rotation(f), m93.h, 420L);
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
        jp jpVar = this.b;
        float i = jpVar.i() * f;
        float max = Math.max(cn.M(12.0f), jpVar.c() + cn.M(6.0f));
        canvas.save();
        RectF rectF = cn.P;
        rectF.set(getWidth() - max, 0.0f, getWidth(), cn.M(13.0f));
        canvas.scale(i, i, rectF.centerX(), rectF.centerY());
        rectF.inset(-cn.M(2.0f), -cn.M(2.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.d);
        rectF.set(getWidth() - max, 0.0f, getWidth(), cn.M(13.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.c);
        canvas.translate(((max - jpVar.c()) / 2.0f) + rectF.left, cn.M(7.0f));
        jpVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public void setCount(int i) {
        String E;
        if (i <= 0) {
            E = "";
        } else {
            E = xo6.E(i, ',');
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
            ofFloat.addUpdateListener(new cv1(this, (byte) 18));
            this.n.addListener(new zi2(this, (byte) 5));
            y50.p(2.5f, this.n);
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
