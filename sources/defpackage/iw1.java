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
public final class iw1 extends FrameLayout implements wa4, kvb {
    public final in0 a;
    public final in0 b;
    public ImageView c;
    public ImageView d;
    public xj2 e;
    public nvb f;
    public float h;
    public int n;
    public lm0 r;

    public iw1(Context context) {
        super(context);
        n63 n63Var = n63.h;
        this.a = new in0(0, this, n63Var, 320L, false);
        this.b = new in0(1, this, n63Var, 320L, true);
        this.h = 1.0f;
    }

    public static iw1 c(nm0 nm0Var, rr1 rr1Var, nvb nvbVar, Context context) {
        int i = svb.Ll;
        int w0 = svb.w0(i, nvbVar);
        iw1 iw1Var = new iw1(context);
        iw1Var.f = nvbVar;
        iw1Var.setBlurredBackgroundDrawable(nm0Var.c(iw1Var, rr1Var, false));
        iw1Var.setIconColor(w0);
        int M = ul.M(22.0f);
        int r1 = svb.r1(0.15f, w0);
        int M2 = ul.M(6.0f);
        kg0 W = svb.W(M, r1, M2, M2, M2, M2);
        mwb K = qwb.K(0.15f, i);
        iw1Var.setBackground(W);
        qwb.j(iw1Var, W, null, K, nvbVar);
        return iw1Var;
    }

    public static iw1 d(Context context, nm0 nm0Var, dm0 dm0Var, nvb nvbVar, int i, int i2) {
        int i3 = svb.Ll;
        int w0 = svb.w0(i3, nvbVar);
        iw1 iw1Var = new iw1(context);
        iw1Var.f = nvbVar;
        iw1Var.setBlurredBackgroundDrawable(nm0Var.c(iw1Var, dm0Var, false));
        iw1Var.f(i, i2);
        iw1Var.setIconColor(w0);
        int M = ul.M(22.0f);
        int r1 = svb.r1(0.15f, w0);
        int M2 = ul.M(6.0f);
        kg0 W = svb.W(M, r1, M2, M2, M2, M2);
        mwb K = qwb.K(0.15f, i3);
        iw1Var.setBackground(W);
        qwb.j(iw1Var, W, null, K, nvbVar);
        return iw1Var;
    }

    public final void a() {
        int i;
        float f = 1.0f - this.a.e;
        float T1 = ul.T1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(T1);
            this.c.setScaleX(ul.T1(0.4f, 1.0f, f));
            this.c.setScaleY(ul.T1(0.4f, 1.0f, f) * this.h);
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
        float T1 = ul.T1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(T1);
            this.d.setScaleX(ul.T1(0.4f, 1.0f, f));
            this.d.setScaleY(ul.T1(0.4f, 1.0f, f));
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
            addView(this.c, n0f.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            a();
            b();
        }
        if (i == 1) {
            a();
            b();
        }
    }

    public void setBlurredBackgroundDrawable(lm0 lm0Var) {
        this.r = lm0Var;
        lm0Var.r(ul.M(6.0f));
        this.r.s(ul.M(22.0f));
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
            cm1.l();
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
        lm0 lm0Var = this.r;
        if (lm0Var != null) {
            lm0Var.updateColors();
            invalidate();
        }
        int w0 = svb.w0(svb.Ll, this.f);
        if (this.c != null && w0 != this.n) {
            setIconColor(w0);
        }
        int M = ul.M(22.0f);
        int r1 = svb.r1(0.15f, w0);
        if (getBackground() instanceof RippleDrawable) {
            svb.H1(getBackground(), r1, true);
            return;
        }
        int M2 = ul.M(6.0f);
        setBackground(svb.W(M, r1, M2, M2, M2, M2));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void J(float f, int i) {
    }
}
