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
public final class sq2 extends FrameLayout {
    public final ImageView a;
    public final jo b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public int f;
    public float h;
    public ValueAnimator n;

    public sq2(Context context, an0 an0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.h = 1.0f;
        nkf.a(this);
        jo joVar = new jo(false, true, true);
        this.b = joVar;
        joVar.u(-9866632);
        joVar.w(cm.M(9.0f));
        joVar.setCallback(this);
        joVar.x(cm.q1("fonts/num.otf"));
        joVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        FrameLayout frameLayout = new FrameLayout(context);
        rvb rvbVar = new rvb();
        rvbVar.a = an0Var;
        rvbVar.a();
        rvbVar.g.setColor(-14670806);
        rvbVar.invalidateSelf();
        rvbVar.f = cm.M(1.0f);
        frameLayout.setBackground(rvbVar);
        addView(frameLayout, zdf.e(40, 40, 17));
        ImageView l = nk4.l(context, 2131231790);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        l.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(l, zdf.e(20, 20, 17));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231791);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(imageView, zdf.e(20, 20, 17));
        imageView.setPivotX(cm.M(10.27f));
        imageView.setPivotY(cm.M(9.58f));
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
            wz8.u(animate.rotation(f), i83.h, 420L);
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
        jo joVar = this.b;
        float i = joVar.i() * f;
        float max = Math.max(cm.M(12.0f), joVar.c() + cm.M(6.0f));
        canvas.save();
        RectF rectF = cm.P;
        rectF.set(getWidth() - max, 0.0f, getWidth(), cm.M(13.0f));
        canvas.scale(i, i, rectF.centerX(), rectF.centerY());
        rectF.inset(-cm.M(2.0f), -cm.M(2.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.d);
        rectF.set(getWidth() - max, 0.0f, getWidth(), cm.M(13.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.c);
        canvas.translate(((max - joVar.c()) / 2.0f) + rectF.left, cm.M(7.0f));
        joVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public void setCount(int i) {
        String E;
        if (i <= 0) {
            E = "";
        } else {
            E = on6.E(i, ',');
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
            ofFloat.addUpdateListener(new h12(this, (byte) 17));
            this.n.addListener(new bk2(this, (byte) 3));
            y40.p(2.5f, this.n);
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
