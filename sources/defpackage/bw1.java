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
public final class bw1 extends FrameLayout implements lc4, rle {
    public final fo0 a;
    public final fo0 b;
    public ImageView c;
    public ImageView d;
    public yj2 e;
    public ule f;
    public float h;
    public int n;
    public in0 r;

    public bw1(Context context) {
        super(context);
        i63 i63Var = i63.h;
        this.a = new fo0(0, this, i63Var, 320L, false);
        this.b = new fo0(1, this, i63Var, 320L, true);
        this.h = 1.0f;
    }

    public static bw1 c(kn0 kn0Var, ur1 ur1Var, ule uleVar, Context context) {
        int i = yle.Fl;
        int u0 = yle.u0(i, uleVar);
        bw1 bw1Var = new bw1(context);
        bw1Var.f = uleVar;
        bw1Var.setBlurredBackgroundDrawable(kn0Var.c(bw1Var, ur1Var, false));
        bw1Var.setIconColor(u0);
        int M = nm.M(22.0f);
        int q1 = yle.q1(0.15f, u0);
        int M2 = nm.M(6.0f);
        qw9 U = yle.U(M, q1, M2, M2, M2, M2);
        wme K = ane.K(0.15f, i);
        bw1Var.setBackground(U);
        ane.j(bw1Var, U, null, K, uleVar);
        return bw1Var;
    }

    public static bw1 d(Context context, kn0 kn0Var, an0 an0Var, ule uleVar, int i, int i2) {
        int i3 = yle.Fl;
        int u0 = yle.u0(i3, uleVar);
        bw1 bw1Var = new bw1(context);
        bw1Var.f = uleVar;
        bw1Var.setBlurredBackgroundDrawable(kn0Var.c(bw1Var, an0Var, false));
        bw1Var.f(i, i2);
        bw1Var.setIconColor(u0);
        int M = nm.M(22.0f);
        int q1 = yle.q1(0.15f, u0);
        int M2 = nm.M(6.0f);
        qw9 U = yle.U(M, q1, M2, M2, M2, M2);
        wme K = ane.K(0.15f, i3);
        bw1Var.setBackground(U);
        ane.j(bw1Var, U, null, K, uleVar);
        return bw1Var;
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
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
        float V1 = nm.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.c.setScaleX(nm.V1(0.4f, 1.0f, f));
            this.c.setScaleY(nm.V1(0.4f, 1.0f, f) * this.h);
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
        float V1 = nm.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.d.setScaleX(nm.V1(0.4f, 1.0f, f));
            this.d.setScaleY(nm.V1(0.4f, 1.0f, f));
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
            addView(this.c, euh.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(in0 in0Var) {
        this.r = in0Var;
        in0Var.r(nm.M(6.0f));
        this.r.s(nm.M(22.0f));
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
            aw1.j();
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
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.updateColors();
            invalidate();
        }
        int u0 = yle.u0(yle.Fl, this.f);
        if (this.c != null && u0 != this.n) {
            setIconColor(u0);
        }
        int M = nm.M(22.0f);
        int q1 = yle.q1(0.15f, u0);
        if (getBackground() instanceof RippleDrawable) {
            yle.G1(getBackground(), q1, true);
            return;
        }
        int M2 = nm.M(6.0f);
        setBackground(yle.U(M, q1, M2, M2, M2, M2));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void V(float f, int i) {
    }
}
