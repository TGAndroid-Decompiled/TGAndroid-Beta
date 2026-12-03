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
public final class dw1 extends FrameLayout implements sa4, otb {
    public final cn0 a;
    public final cn0 b;
    public ImageView c;
    public ImageView d;
    public sj2 e;
    public rtb f;
    public float h;
    public int n;
    public gm0 r;

    public dw1(Context context) {
        super(context);
        j63 j63Var = j63.h;
        this.a = new cn0(0, this, j63Var, 320L, false);
        this.b = new cn0(1, this, j63Var, 320L, true);
        this.h = 1.0f;
    }

    public static dw1 c(im0 im0Var, lr1 lr1Var, rtb rtbVar, Context context) {
        int i = wtb.Nl;
        int v0 = wtb.v0(i, rtbVar);
        dw1 dw1Var = new dw1(context);
        dw1Var.f = rtbVar;
        dw1Var.setBlurredBackgroundDrawable(im0Var.c(dw1Var, lr1Var, false));
        dw1Var.setIconColor(v0);
        int M = ol.M(22.0f);
        int p1 = wtb.p1(0.15f, v0);
        int M2 = ol.M(6.0f);
        eg0 W = wtb.W(M, p1, M2, M2, M2, M2);
        qub K = uub.K(0.15f, i);
        dw1Var.setBackground(W);
        uub.j(dw1Var, W, null, K, rtbVar);
        return dw1Var;
    }

    public static dw1 d(Context context, im0 im0Var, yl0 yl0Var, rtb rtbVar, int i, int i2) {
        int i3 = wtb.Nl;
        int v0 = wtb.v0(i3, rtbVar);
        dw1 dw1Var = new dw1(context);
        dw1Var.f = rtbVar;
        dw1Var.setBlurredBackgroundDrawable(im0Var.c(dw1Var, yl0Var, false));
        dw1Var.f(i, i2);
        dw1Var.setIconColor(v0);
        int M = ol.M(22.0f);
        int p1 = wtb.p1(0.15f, v0);
        int M2 = ol.M(6.0f);
        eg0 W = wtb.W(M, p1, M2, M2, M2, M2);
        qub K = uub.K(0.15f, i3);
        dw1Var.setBackground(W);
        uub.j(dw1Var, W, null, K, rtbVar);
        return dw1Var;
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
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
        float S1 = ol.S1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(S1);
            this.c.setScaleX(ol.S1(0.4f, 1.0f, f));
            this.c.setScaleY(ol.S1(0.4f, 1.0f, f) * this.h);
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
        float S1 = ol.S1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(S1);
            this.d.setScaleX(ol.S1(0.4f, 1.0f, f));
            this.d.setScaleY(ol.S1(0.4f, 1.0f, f));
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
            addView(this.c, sye.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(gm0 gm0Var) {
        this.r = gm0Var;
        gm0Var.r(ol.M(6.0f));
        this.r.s(ol.M(22.0f));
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
            wl1.l();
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
        gm0 gm0Var = this.r;
        if (gm0Var != null) {
            gm0Var.updateColors();
            invalidate();
        }
        int v0 = wtb.v0(wtb.Nl, this.f);
        if (this.c != null && v0 != this.n) {
            setIconColor(v0);
        }
        int M = ol.M(22.0f);
        int p1 = wtb.p1(0.15f, v0);
        if (getBackground() instanceof RippleDrawable) {
            wtb.F1(getBackground(), p1, true);
            return;
        }
        int M2 = ol.M(6.0f);
        setBackground(wtb.W(M, p1, M2, M2, M2, M2));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G(float f, int i) {
    }
}
