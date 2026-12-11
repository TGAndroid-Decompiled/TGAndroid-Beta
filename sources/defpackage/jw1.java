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
public final class jw1 extends FrameLayout implements za4, bwb {
    public final on0 a;
    public final on0 b;
    public ImageView c;
    public ImageView d;
    public bk2 e;
    public ewb f;
    public float h;
    public int n;
    public rm0 r;

    public jw1(Context context) {
        super(context);
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 320L, false);
        this.b = new on0(1, this, r63Var, 320L, true);
        this.h = 1.0f;
    }

    public static jw1 c(tm0 tm0Var, ur1 ur1Var, ewb ewbVar, Context context) {
        int i = jwb.Ll;
        int w0 = jwb.w0(i, ewbVar);
        jw1 jw1Var = new jw1(context);
        jw1Var.f = ewbVar;
        jw1Var.setBlurredBackgroundDrawable(tm0Var.c(jw1Var, ur1Var, false));
        jw1Var.setIconColor(w0);
        int M = am.M(22.0f);
        int r1 = jwb.r1(0.15f, w0);
        int M2 = am.M(6.0f);
        pg0 W = jwb.W(M, r1, M2, M2, M2, M2);
        dxb K = hxb.K(0.15f, i);
        jw1Var.setBackground(W);
        hxb.j(jw1Var, W, null, K, ewbVar);
        return jw1Var;
    }

    public static jw1 d(Context context, tm0 tm0Var, jm0 jm0Var, ewb ewbVar, int i, int i2) {
        int i3 = jwb.Ll;
        int w0 = jwb.w0(i3, ewbVar);
        jw1 jw1Var = new jw1(context);
        jw1Var.f = ewbVar;
        jw1Var.setBlurredBackgroundDrawable(tm0Var.c(jw1Var, jm0Var, false));
        jw1Var.f(i, i2);
        jw1Var.setIconColor(w0);
        int M = am.M(22.0f);
        int r1 = jwb.r1(0.15f, w0);
        int M2 = am.M(6.0f);
        pg0 W = jwb.W(M, r1, M2, M2, M2, M2);
        dxb K = hxb.K(0.15f, i3);
        jw1Var.setBackground(W);
        hxb.j(jw1Var, W, null, K, ewbVar);
        return jw1Var;
    }

    public final void a() {
        int i;
        float f = 1.0f - this.a.e;
        float U1 = am.U1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(U1);
            this.c.setScaleX(am.U1(0.4f, 1.0f, f));
            this.c.setScaleY(am.U1(0.4f, 1.0f, f) * this.h);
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
        float U1 = am.U1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(U1);
            this.d.setScaleX(am.U1(0.4f, 1.0f, f));
            this.d.setScaleY(am.U1(0.4f, 1.0f, f));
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
            addView(this.c, b1f.e(i2, i2, 17));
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
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            a();
            b();
        }
        if (i == 1) {
            a();
            b();
        }
    }

    public void setBlurredBackgroundDrawable(rm0 rm0Var) {
        this.r = rm0Var;
        rm0Var.r(am.M(6.0f));
        this.r.s(am.M(22.0f));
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
            em1.l();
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
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.updateColors();
            invalidate();
        }
        int w0 = jwb.w0(jwb.Ll, this.f);
        if (this.c != null && w0 != this.n) {
            setIconColor(w0);
        }
        int M = am.M(22.0f);
        int r1 = jwb.r1(0.15f, w0);
        if (getBackground() instanceof RippleDrawable) {
            jwb.H1(getBackground(), r1, true);
            return;
        }
        int M2 = am.M(6.0f);
        setBackground(jwb.W(M, r1, M2, M2, M2, M2));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void I(float f, int i) {
    }
}
