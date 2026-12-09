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
public final class mw1 extends FrameLayout implements ab4, fwb {
    public final nn0 a;
    public final nn0 b;
    public ImageView c;
    public ImageView d;
    public bk2 e;
    public iwb f;
    public float h;
    public int n;
    public qm0 r;

    public mw1(Context context) {
        super(context);
        t63 t63Var = t63.h;
        this.a = new nn0(0, this, t63Var, 320L, false);
        this.b = new nn0(1, this, t63Var, 320L, true);
        this.h = 1.0f;
    }

    public static mw1 c(sm0 sm0Var, wr1 wr1Var, iwb iwbVar, Context context) {
        int i = nwb.Ll;
        int w0 = nwb.w0(i, iwbVar);
        mw1 mw1Var = new mw1(context);
        mw1Var.f = iwbVar;
        mw1Var.setBlurredBackgroundDrawable(sm0Var.c(mw1Var, wr1Var, false));
        mw1Var.setIconColor(w0);
        int M = bm.M(22.0f);
        int r1 = nwb.r1(0.15f, w0);
        int M2 = bm.M(6.0f);
        pg0 W = nwb.W(M, r1, M2, M2, M2, M2);
        hxb K = lxb.K(0.15f, i);
        mw1Var.setBackground(W);
        lxb.j(mw1Var, W, null, K, iwbVar);
        return mw1Var;
    }

    public static mw1 d(Context context, sm0 sm0Var, im0 im0Var, iwb iwbVar, int i, int i2) {
        int i3 = nwb.Ll;
        int w0 = nwb.w0(i3, iwbVar);
        mw1 mw1Var = new mw1(context);
        mw1Var.f = iwbVar;
        mw1Var.setBlurredBackgroundDrawable(sm0Var.c(mw1Var, im0Var, false));
        mw1Var.f(i, i2);
        mw1Var.setIconColor(w0);
        int M = bm.M(22.0f);
        int r1 = nwb.r1(0.15f, w0);
        int M2 = bm.M(6.0f);
        pg0 W = nwb.W(M, r1, M2, M2, M2, M2);
        hxb K = lxb.K(0.15f, i3);
        mw1Var.setBackground(W);
        lxb.j(mw1Var, W, null, K, iwbVar);
        return mw1Var;
    }

    public final void a() {
        int i;
        float f = 1.0f - this.a.e;
        float U1 = bm.U1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(U1);
            this.c.setScaleX(bm.U1(0.4f, 1.0f, f));
            this.c.setScaleY(bm.U1(0.4f, 1.0f, f) * this.h);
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
        float U1 = bm.U1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(U1);
            this.d.setScaleX(bm.U1(0.4f, 1.0f, f));
            this.d.setScaleY(bm.U1(0.4f, 1.0f, f));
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
            addView(this.c, k1f.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(qm0 qm0Var) {
        this.r = qm0Var;
        qm0Var.r(bm.M(6.0f));
        this.r.s(bm.M(22.0f));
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
            hm1.l();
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
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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
    public final void updateColors() {
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.updateColors();
            invalidate();
        }
        int w0 = nwb.w0(nwb.Ll, this.f);
        if (this.c != null && w0 != this.n) {
            setIconColor(w0);
        }
        int M = bm.M(22.0f);
        int r1 = nwb.r1(0.15f, w0);
        if (getBackground() instanceof RippleDrawable) {
            nwb.H1(getBackground(), r1, true);
            return;
        }
        int M2 = bm.M(6.0f);
        setBackground(nwb.W(M, r1, M2, M2, M2, M2));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }
}
