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
public final class by1 extends FrameLayout implements hg4, e8c {
    public final fp0 a;
    public final fp0 b;
    public ImageView c;
    public ImageView d;
    public tm2 e;
    public h8c f;
    public float h;
    public int n;
    public io0 r;

    public by1(Context context) {
        super(context);
        m93 m93Var = m93.h;
        this.a = new fp0(0, this, m93Var, 320L, false);
        this.b = new fp0(1, this, m93Var, 320L, true);
        this.h = 1.0f;
    }

    public static by1 c(ko0 ko0Var, kt1 kt1Var, h8c h8cVar, Context context) {
        int i = l8c.Fl;
        int u0 = l8c.u0(i, h8cVar);
        by1 by1Var = new by1(context);
        by1Var.f = h8cVar;
        by1Var.setBlurredBackgroundDrawable(ko0Var.c(by1Var, kt1Var, false));
        by1Var.setIconColor(u0);
        int M = cn.M(22.0f);
        int q1 = l8c.q1(0.15f, u0);
        int M2 = cn.M(6.0f);
        l4a U = l8c.U(M, q1, M2, M2, M2, M2);
        j9c K = n9c.K(0.15f, i);
        by1Var.setBackground(U);
        n9c.j(by1Var, U, null, K, h8cVar);
        return by1Var;
    }

    public static by1 d(Context context, ko0 ko0Var, ao0 ao0Var, h8c h8cVar, int i, int i2) {
        int i3 = l8c.Fl;
        int u0 = l8c.u0(i3, h8cVar);
        by1 by1Var = new by1(context);
        by1Var.f = h8cVar;
        by1Var.setBlurredBackgroundDrawable(ko0Var.c(by1Var, ao0Var, false));
        by1Var.f(i, i2);
        by1Var.setIconColor(u0);
        int M = cn.M(22.0f);
        int q1 = l8c.q1(0.15f, u0);
        int M2 = cn.M(6.0f);
        l4a U = l8c.U(M, q1, M2, M2, M2, M2);
        j9c K = n9c.K(0.15f, i3);
        by1Var.setBackground(U);
        n9c.j(by1Var, U, null, K, h8cVar);
        return by1Var;
    }

    public final void a() {
        int i;
        float f = 1.0f - this.a.e;
        float V1 = cn.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.c.setScaleX(cn.V1(0.4f, 1.0f, f));
            this.c.setScaleY(cn.V1(0.4f, 1.0f, f) * this.h);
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
        float V1 = cn.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.d.setScaleX(cn.V1(0.4f, 1.0f, f));
            this.d.setScaleY(cn.V1(0.4f, 1.0f, f));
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
            addView(this.c, mgf.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(io0 io0Var) {
        this.r = io0Var;
        io0Var.r(cn.M(6.0f));
        this.r.s(cn.M(22.0f));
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
            ay1.j();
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
        io0 io0Var = this.r;
        if (io0Var != null) {
            io0Var.updateColors();
            invalidate();
        }
        int u0 = l8c.u0(l8c.Fl, this.f);
        if (this.c != null && u0 != this.n) {
            setIconColor(u0);
        }
        int M = cn.M(22.0f);
        int q1 = l8c.q1(0.15f, u0);
        if (getBackground() instanceof RippleDrawable) {
            l8c.G1(getBackground(), q1, true);
            return;
        }
        int M2 = cn.M(6.0f);
        setBackground(l8c.U(M, q1, M2, M2, M2, M2));
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            a();
            b();
        }
        if (i == 1) {
            a();
            b();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }
}
