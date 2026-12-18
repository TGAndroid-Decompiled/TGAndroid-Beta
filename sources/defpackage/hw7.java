package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class hw7 extends FrameLayout {
    public final FrameLayout a;
    public final View b;
    public final ImageView c;
    public final eq0 d;
    public boolean e;
    public ValueAnimator f;
    public boolean h;
    public float n;
    public ValueAnimator r;

    public hw7(Context context, an0 an0Var) {
        super(context);
        nkf.a(this);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        rvb rvbVar = new rvb();
        rvbVar.a = an0Var;
        rvbVar.a();
        rvbVar.g.setColor(-14670806);
        rvbVar.invalidateSelf();
        rvbVar.f = cm.M(1.0f);
        frameLayout.setBackground(rvbVar);
        addView(frameLayout, zdf.e(40, 40, 17));
        View view = new View(context);
        this.b = view;
        view.setBackground(j6c.H(cm.M(40.0f), -13522392));
        frameLayout.addView(view, zdf.e(38, 38, 17));
        view.setAlpha(0.0f);
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
        eq0 eq0Var = new eq0(context);
        this.d = eq0Var;
        addView(eq0Var, zdf.e(42, 42, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.75f);
        imageView.setScaleY(0.75f);
        imageView.setColorFilter(new PorterDuffColorFilter(-2960428, PorterDuff.Mode.SRC_IN));
        frameLayout.addView(imageView, zdf.e(40, 40, 17));
        b(false, false);
    }

    public final void a(boolean z, boolean z2) {
        int i;
        if (this.e == z && z2) {
            return;
        }
        this.e = z;
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f = null;
        }
        boolean z3 = true;
        float f = 1.0f;
        eq0 eq0Var = this.d;
        if (!z2) {
            if (z) {
                f = 0.0f;
            }
            eq0Var.setAlpha(f);
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            eq0Var.setVisibility(i);
        } else {
            eq0Var.setVisibility(0);
            float alpha = eq0Var.getAlpha();
            if (z) {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(alpha, f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new gw7(this, (byte) 0));
            this.f.setDuration(320L);
            this.f.setInterpolator(i83.h);
            this.f.start();
        }
        if (!this.h && z) {
            z3 = false;
        }
        c(z3, z2);
    }

    public final void b(boolean z, boolean z2) {
        boolean z3;
        this.h = z;
        int i = 2131232445;
        ImageView imageView = this.c;
        if (!z2) {
            if (z) {
                i = 2131232441;
            }
            cm.O3(imageView, i);
        } else {
            if (z) {
                i = 2131232441;
            }
            imageView.setImageResource(i);
        }
        if (!z && this.e) {
            z3 = false;
        } else {
            z3 = true;
        }
        c(z3, z2);
    }

    public final void c(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r = null;
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.n = f;
            View view = this.b;
            view.setAlpha(1.0f - f);
            view.setScaleX(1.0f - this.n);
            view.setScaleY(1.0f - this.n);
            this.c.setColorFilter(new PorterDuffColorFilter(lq2.f(this.n, -1, -2960428), PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
            return;
        }
        float f2 = this.n;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.r = ofFloat;
        ofFloat.addUpdateListener(new gw7(this, (byte) 1));
        this.r.setInterpolator(i83.h);
        this.r.setDuration(420L);
        this.r.start();
    }
}
