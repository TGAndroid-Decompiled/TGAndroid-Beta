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
public final class cx1 extends FrameLayout implements df4, c6c {
    public final fo0 a;
    public final fo0 b;
    public ImageView c;
    public ImageView d;
    public ql2 e;
    public f6c f;
    public float h;
    public int n;
    public hn0 r;

    public cx1(Context context) {
        super(context);
        i83 i83Var = i83.h;
        this.a = new fo0(0, this, i83Var, 320L, false);
        this.b = new fo0(1, this, i83Var, 320L, true);
        this.h = 1.0f;
    }

    public static cx1 c(jn0 jn0Var, ms1 ms1Var, f6c f6cVar, Context context) {
        int i = j6c.Fl;
        int u0 = j6c.u0(i, f6cVar);
        cx1 cx1Var = new cx1(context);
        cx1Var.f = f6cVar;
        cx1Var.setBlurredBackgroundDrawable(jn0Var.c(cx1Var, ms1Var, false));
        cx1Var.setIconColor(u0);
        int M = cm.M(22.0f);
        int p1 = j6c.p1(0.15f, u0);
        int M2 = cm.M(6.0f);
        w2a T = j6c.T(M, p1, M2, M2, M2, M2);
        i7c K = m7c.K(0.15f, i);
        cx1Var.setBackground(T);
        m7c.j(cx1Var, T, null, K, f6cVar);
        return cx1Var;
    }

    public static cx1 d(Context context, jn0 jn0Var, zm0 zm0Var, f6c f6cVar, int i, int i2) {
        int i3 = j6c.Fl;
        int u0 = j6c.u0(i3, f6cVar);
        cx1 cx1Var = new cx1(context);
        cx1Var.f = f6cVar;
        cx1Var.setBlurredBackgroundDrawable(jn0Var.c(cx1Var, zm0Var, false));
        cx1Var.f(i, i2);
        cx1Var.setIconColor(u0);
        int M = cm.M(22.0f);
        int p1 = j6c.p1(0.15f, u0);
        int M2 = cm.M(6.0f);
        w2a T = j6c.T(M, p1, M2, M2, M2, M2);
        i7c K = m7c.K(0.15f, i3);
        cx1Var.setBackground(T);
        m7c.j(cx1Var, T, null, K, f6cVar);
        return cx1Var;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
        float U1 = cm.U1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(U1);
            this.c.setScaleX(cm.U1(0.4f, 1.0f, f));
            this.c.setScaleY(cm.U1(0.4f, 1.0f, f) * this.h);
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
        float U1 = cm.U1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(U1);
            this.d.setScaleX(cm.U1(0.4f, 1.0f, f));
            this.d.setScaleY(cm.U1(0.4f, 1.0f, f));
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
            addView(this.c, zdf.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(hn0 hn0Var) {
        this.r = hn0Var;
        hn0Var.r(cm.M(6.0f));
        this.r.s(cm.M(22.0f));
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
            bx1.j();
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
        hn0 hn0Var = this.r;
        if (hn0Var != null) {
            hn0Var.updateColors();
            invalidate();
        }
        int u0 = j6c.u0(j6c.Fl, this.f);
        if (this.c != null && u0 != this.n) {
            setIconColor(u0);
        }
        int M = cm.M(22.0f);
        int p1 = j6c.p1(0.15f, u0);
        if (getBackground() instanceof RippleDrawable) {
            j6c.F1(getBackground(), p1, true);
            return;
        }
        int M2 = cm.M(6.0f);
        setBackground(j6c.T(M, p1, M2, M2, M2, M2));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void z0(float f, int i) {
    }
}
