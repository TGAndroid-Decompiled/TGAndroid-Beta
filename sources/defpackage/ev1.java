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
public final class ev1 extends FrameLayout implements d94, qrb {
    public final fm0 a;
    public final fm0 b;
    public ImageView c;
    public ImageView d;
    public mi2 e;
    public trb f;
    public float h;
    public int n;
    public jl0 r;

    public ev1(Context context) {
        super(context);
        v43 v43Var = v43.h;
        this.a = new fm0(0, this, v43Var, 320L, false);
        this.b = new fm0(1, this, v43Var, 320L, true);
        this.h = 1.0f;
    }

    public static ev1 c(ll0 ll0Var, mq1 mq1Var, trb trbVar, Context context) {
        int i = xrb.Nl;
        int v0 = xrb.v0(i, trbVar);
        ev1 ev1Var = new ev1(context);
        ev1Var.f = trbVar;
        ev1Var.setBlurredBackgroundDrawable(ll0Var.c(ev1Var, mq1Var, false));
        ev1Var.setIconColor(v0);
        int M = hl.M(22.0f);
        int p1 = xrb.p1(0.15f, v0);
        int M2 = hl.M(6.0f);
        hf0 W = xrb.W(M, p1, M2, M2, M2, M2);
        rsb K = vsb.K(0.15f, i);
        ev1Var.setBackground(W);
        vsb.j(ev1Var, W, null, K, trbVar);
        return ev1Var;
    }

    public static ev1 d(Context context, ll0 ll0Var, bl0 bl0Var, trb trbVar, int i, int i2) {
        int i3 = xrb.Nl;
        int v0 = xrb.v0(i3, trbVar);
        ev1 ev1Var = new ev1(context);
        ev1Var.f = trbVar;
        ev1Var.setBlurredBackgroundDrawable(ll0Var.c(ev1Var, bl0Var, false));
        ev1Var.f(i, i2);
        ev1Var.setIconColor(v0);
        int M = hl.M(22.0f);
        int p1 = xrb.p1(0.15f, v0);
        int M2 = hl.M(6.0f);
        hf0 W = xrb.W(M, p1, M2, M2, M2, M2);
        rsb K = vsb.K(0.15f, i3);
        ev1Var.setBackground(W);
        vsb.j(ev1Var, W, null, K, trbVar);
        return ev1Var;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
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
        float S1 = hl.S1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(S1);
            this.c.setScaleX(hl.S1(0.4f, 1.0f, f));
            this.c.setScaleY(hl.S1(0.4f, 1.0f, f) * this.h);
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
        float S1 = hl.S1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(S1);
            this.d.setScaleX(hl.S1(0.4f, 1.0f, f));
            this.d.setScaleY(hl.S1(0.4f, 1.0f, f));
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
            addView(this.c, rwe.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(jl0 jl0Var) {
        this.r = jl0Var;
        jl0Var.r(hl.M(6.0f));
        this.r.s(hl.M(22.0f));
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
            xk1.l();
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
        jl0 jl0Var = this.r;
        if (jl0Var != null) {
            jl0Var.updateColors();
            invalidate();
        }
        int v0 = xrb.v0(xrb.Nl, this.f);
        if (this.c != null && v0 != this.n) {
            setIconColor(v0);
        }
        int M = hl.M(22.0f);
        int p1 = xrb.p1(0.15f, v0);
        if (getBackground() instanceof RippleDrawable) {
            xrb.F1(getBackground(), p1, true);
            return;
        }
        int M2 = hl.M(6.0f);
        setBackground(xrb.W(M, p1, M2, M2, M2, M2));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
