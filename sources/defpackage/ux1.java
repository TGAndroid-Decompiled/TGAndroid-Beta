package defpackage;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class ux1 extends FrameLayout implements ag4, hrd {
    public final bp0 a;
    public final bp0 b;
    public ImageView c;
    public ImageView d;
    public lm2 e;
    public krd f;
    public float h;
    public int n;
    public eo0 r;

    public ux1(Context context) {
        super(context);
        d93 d93Var = d93.h;
        this.a = new bp0(0, this, d93Var, 320L, false);
        this.b = new bp0(1, this, d93Var, 320L, true);
        this.h = 1.0f;
    }

    public static ux1 c(go0 go0Var, et1 et1Var, krd krdVar, Context context) {
        int i = ord.Fl;
        int u0 = ord.u0(i, krdVar);
        ux1 ux1Var = new ux1(context);
        ux1Var.f = krdVar;
        ux1Var.setBlurredBackgroundDrawable(go0Var.c(ux1Var, et1Var, false));
        ux1Var.setIconColor(u0);
        int M = an.M(22.0f);
        int q1 = ord.q1(0.15f, u0);
        int M2 = an.M(6.0f);
        e4a U = ord.U(M, q1, M2, M2, M2, M2);
        msd K = qsd.K(0.15f, i);
        ux1Var.setBackground(U);
        qsd.j(ux1Var, U, null, K, krdVar);
        return ux1Var;
    }

    public static ux1 d(Context context, go0 go0Var, wn0 wn0Var, krd krdVar, int i, int i2) {
        int i3 = ord.Fl;
        int u0 = ord.u0(i3, krdVar);
        ux1 ux1Var = new ux1(context);
        ux1Var.f = krdVar;
        ux1Var.setBlurredBackgroundDrawable(go0Var.c(ux1Var, wn0Var, false));
        ux1Var.f(i, i2);
        ux1Var.setIconColor(u0);
        int M = an.M(22.0f);
        int q1 = ord.q1(0.15f, u0);
        int M2 = an.M(6.0f);
        e4a U = ord.U(M, q1, M2, M2, M2, M2);
        msd K = qsd.K(0.15f, i3);
        ux1Var.setBackground(U);
        qsd.j(ux1Var, U, null, K, krdVar);
        return ux1Var;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            a();
            b();
        }
        if (i == 1) {
            a();
            b();
        }
    }

    public final void a() {
        int i;
        float f = 1.0f - this.a.e;
        float V1 = an.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.c.setScaleX(an.V1(0.4f, 1.0f, f));
            this.c.setScaleY(an.V1(0.4f, 1.0f, f) * this.h);
            ImageView imageView2 = this.c;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
        }
    }

    public final void b() {
        int i;
        float f = this.a.e;
        float V1 = an.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.d.setScaleX(an.V1(0.4f, 1.0f, f));
            this.d.setScaleY(an.V1(0.4f, 1.0f, f));
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            if (this.d.getVisibility() != i) {
                this.d.setVisibility(i);
                this.e.c = -1L;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        this.r.draw(canvas);
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.a(z, z2);
    }

    public final void f(int i, int i2) {
        if (this.c == null) {
            if (i == 0) {
                return;
            }
            ImageView imageView = new ImageView(getContext());
            this.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(this.c, tzg.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(eo0 eo0Var) {
        this.r = eo0Var;
        eo0Var.r(an.M(6.0f));
        this.r.s(an.M(22.0f));
    }

    @Override
    public void setEnabled(boolean z) {
        e(z, false);
    }

    public void setIcon(int i) {
        f(i, 48);
    }

    public void setIconColor(int i) {
        BlendMode blendMode;
        ImageView imageView = this.c;
        if (imageView == null) {
            return;
        }
        this.n = i;
        if (Build.VERSION.SDK_INT >= 29) {
            tx1.j();
            blendMode = BlendMode.SRC_IN;
            imageView.setColorFilter(new BlendModeColorFilter(i, blendMode));
            return;
        }
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    public void setIconPadding(int i) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setPadding(0, i, 0, 0);
        }
    }

    @Override
    public final void updateColors() {
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.updateColors();
            invalidate();
        }
        int u0 = ord.u0(ord.Fl, this.f);
        if (this.c != null && u0 != this.n) {
            setIconColor(u0);
        }
        int M = an.M(22.0f);
        int q1 = ord.q1(0.15f, u0);
        if (getBackground() instanceof RippleDrawable) {
            ord.G1(getBackground(), q1, true);
            return;
        }
        int M2 = an.M(6.0f);
        setBackground(ord.U(M, q1, M2, M2, M2, M2));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void e0(float f, int i) {
    }
}
