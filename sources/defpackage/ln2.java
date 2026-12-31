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
public final class ln2 extends FrameLayout {
    public final ImageView a;
    public final wo b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public int f;
    public float h;
    public ValueAnimator n;

    public ln2(Context context, vm0 vm0Var) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        Paint paint2 = new Paint(1);
        this.d = paint2;
        this.h = 1.0f;
        u8i.a(this);
        wo woVar = new wo(false, true, true);
        this.b = woVar;
        woVar.u(-9866632);
        woVar.w(pm.M(9.0f));
        woVar.setCallback(this);
        woVar.x(pm.r1("fonts/num.otf"));
        woVar.K = true;
        paint.setColor(-14670806);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        FrameLayout frameLayout = new FrameLayout(context);
        ogb ogbVar = new ogb();
        ogbVar.a = vm0Var;
        ogbVar.a();
        ogbVar.g.setColor(-14670806);
        ogbVar.invalidateSelf();
        ogbVar.f = pm.M(1.0f);
        frameLayout.setBackground(ogbVar);
        addView(frameLayout, g2i.e(40, 40, 17));
        ImageView m = of4.m(context, 2131231791);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(m, g2i.e(20, 20, 17));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setImageResource(2131231792);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, mode));
        frameLayout.addView(imageView, g2i.e(20, 20, 17));
        imageView.setPivotX(pm.M(10.27f));
        imageView.setPivotY(pm.M(9.58f));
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
            qp8.u(animate.rotation(f), t43.h, 420L);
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
        wo woVar = this.b;
        float i = woVar.i() * f;
        float max = Math.max(pm.M(12.0f), woVar.c() + pm.M(6.0f));
        canvas.save();
        RectF rectF = pm.P;
        rectF.set(getWidth() - max, 0.0f, getWidth(), pm.M(13.0f));
        canvas.scale(i, i, rectF.centerX(), rectF.centerY());
        rectF.inset(-pm.M(2.0f), -pm.M(2.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.d);
        rectF.set(getWidth() - max, 0.0f, getWidth(), pm.M(13.0f));
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, this.c);
        canvas.translate(((max - woVar.c()) / 2.0f) + rectF.left, pm.M(7.0f));
        woVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public void setCount(int i) {
        String E;
        if (i <= 0) {
            E = "";
        } else {
            E = rf6.E(i, ',');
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
            ofFloat.addUpdateListener(new ls1(this, (byte) 18));
            this.n.addListener(new qf2(this, (byte) 4));
            c50.p(2.5f, this.n);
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
