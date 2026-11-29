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
public final class bw1 extends FrameLayout implements v94, tqb {
    public final fn0 a;
    public final fn0 b;
    public ImageView c;
    public ImageView d;
    public kj2 e;
    public wqb f;
    public float h;
    public int n;
    public jm0 r;

    public bw1(Context context) {
        super(context);
        r53 r53Var = r53.h;
        this.a = new fn0(0, this, r53Var, 320L, false);
        this.b = new fn0(1, this, r53Var, 320L, true);
        this.h = 1.0f;
    }

    public static bw1 c(lm0 lm0Var, kr1 kr1Var, wqb wqbVar, Context context) {
        int i = brb.Nl;
        int v0 = brb.v0(i, wqbVar);
        bw1 bw1Var = new bw1(context);
        bw1Var.f = wqbVar;
        bw1Var.setBlurredBackgroundDrawable(lm0Var.c(bw1Var, kr1Var, false));
        bw1Var.setIconColor(v0);
        int L = hm.L(22.0f);
        int p1 = brb.p1(0.15f, v0);
        int L2 = hm.L(6.0f);
        hg0 W = brb.W(L, p1, L2, L2, L2, L2);
        wrb K = asb.K(0.15f, i);
        bw1Var.setBackground(W);
        asb.j(bw1Var, W, null, K, wqbVar);
        return bw1Var;
    }

    public static bw1 d(Context context, lm0 lm0Var, bm0 bm0Var, wqb wqbVar, int i, int i2) {
        int i3 = brb.Nl;
        int v0 = brb.v0(i3, wqbVar);
        bw1 bw1Var = new bw1(context);
        bw1Var.f = wqbVar;
        bw1Var.setBlurredBackgroundDrawable(lm0Var.c(bw1Var, bm0Var, false));
        bw1Var.f(i, i2);
        bw1Var.setIconColor(v0);
        int L = hm.L(22.0f);
        int p1 = brb.p1(0.15f, v0);
        int L2 = hm.L(6.0f);
        hg0 W = brb.W(L, p1, L2, L2, L2, L2);
        wrb K = asb.K(0.15f, i3);
        bw1Var.setBackground(W);
        asb.j(bw1Var, W, null, K, wqbVar);
        return bw1Var;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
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
        float R1 = hm.R1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(R1);
            this.c.setScaleX(hm.R1(0.4f, 1.0f, f));
            this.c.setScaleY(hm.R1(0.4f, 1.0f, f) * this.h);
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
        float R1 = hm.R1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(R1);
            this.d.setScaleX(hm.R1(0.4f, 1.0f, f));
            this.d.setScaleY(hm.R1(0.4f, 1.0f, f));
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
            addView(this.c, dve.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(jm0 jm0Var) {
        this.r = jm0Var;
        jm0Var.r(hm.L(6.0f));
        this.r.s(hm.L(22.0f));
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
            vl1.l();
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
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.updateColors();
            invalidate();
        }
        int v0 = brb.v0(brb.Nl, this.f);
        if (this.c != null && v0 != this.n) {
            setIconColor(v0);
        }
        int L = hm.L(22.0f);
        int p1 = brb.p1(0.15f, v0);
        if (getBackground() instanceof RippleDrawable) {
            brb.F1(getBackground(), p1, true);
            return;
        }
        int L2 = hm.L(6.0f);
        setBackground(brb.W(L, p1, L2, L2, L2, L2));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
