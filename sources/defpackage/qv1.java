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
public final class qv1 extends FrameLayout implements z94, vsb {
    public final qm0 a;
    public final qm0 b;
    public ImageView c;
    public ImageView d;
    public fj2 e;
    public ysb f;
    public float h;
    public int n;
    public ul0 r;

    public qv1(Context context) {
        super(context);
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 320L, false);
        this.b = new qm0(1, this, q53Var, 320L, true);
        this.h = 1.0f;
    }

    public static qv1 c(wl0 wl0Var, yq1 yq1Var, ysb ysbVar, Context context) {
        int i = ctb.Nl;
        int v0 = ctb.v0(i, ysbVar);
        qv1 qv1Var = new qv1(context);
        qv1Var.f = ysbVar;
        qv1Var.setBlurredBackgroundDrawable(wl0Var.c(qv1Var, yq1Var, false));
        qv1Var.setIconColor(v0);
        int M = gl.M(22.0f);
        int p1 = ctb.p1(0.15f, v0);
        int M2 = gl.M(6.0f);
        rf0 W = ctb.W(M, p1, M2, M2, M2, M2);
        wtb K = aub.K(0.15f, i);
        qv1Var.setBackground(W);
        aub.j(qv1Var, W, null, K, ysbVar);
        return qv1Var;
    }

    public static qv1 d(Context context, wl0 wl0Var, ml0 ml0Var, ysb ysbVar, int i, int i2) {
        int i3 = ctb.Nl;
        int v0 = ctb.v0(i3, ysbVar);
        qv1 qv1Var = new qv1(context);
        qv1Var.f = ysbVar;
        qv1Var.setBlurredBackgroundDrawable(wl0Var.c(qv1Var, ml0Var, false));
        qv1Var.f(i, i2);
        qv1Var.setIconColor(v0);
        int M = gl.M(22.0f);
        int p1 = ctb.p1(0.15f, v0);
        int M2 = gl.M(6.0f);
        rf0 W = ctb.W(M, p1, M2, M2, M2, M2);
        wtb K = aub.K(0.15f, i3);
        qv1Var.setBackground(W);
        aub.j(qv1Var, W, null, K, ysbVar);
        return qv1Var;
    }

    public final void a() {
        int i;
        float f = 1.0f - this.a.e;
        float S1 = gl.S1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(S1);
            this.c.setScaleX(gl.S1(0.4f, 1.0f, f));
            this.c.setScaleY(gl.S1(0.4f, 1.0f, f) * this.h);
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
        float S1 = gl.S1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(S1);
            this.d.setScaleX(gl.S1(0.4f, 1.0f, f));
            this.d.setScaleY(gl.S1(0.4f, 1.0f, f));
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
            addView(this.c, uxe.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(ul0 ul0Var) {
        this.r = ul0Var;
        ul0Var.r(gl.M(6.0f));
        this.r.s(gl.M(22.0f));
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
            jl1.l();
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
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.updateColors();
            invalidate();
        }
        int v0 = ctb.v0(ctb.Nl, this.f);
        if (this.c != null && v0 != this.n) {
            setIconColor(v0);
        }
        int M = gl.M(22.0f);
        int p1 = ctb.p1(0.15f, v0);
        if (getBackground() instanceof RippleDrawable) {
            ctb.F1(getBackground(), p1, true);
            return;
        }
        int M2 = gl.M(6.0f);
        setBackground(ctb.W(M, p1, M2, M2, M2, M2));
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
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
    public final void D(float f, int i) {
    }
}
