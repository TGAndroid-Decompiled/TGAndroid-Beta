package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class uy4 extends FrameLayout implements fg4, w6c {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final ep0 a;
    public final ep0 b;
    public final yi9 c;
    public final RadialProgressView d;
    public final z6c e;
    public ArrayList f;
    public final boolean h;
    public final fb5 n;
    public final ho0 r;
    public final ke1 s;
    public k3a w;
    public int x;
    public boolean y;

    public uy4(z6c z6cVar, Context context, boolean z) {
        super(context);
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 380L, true);
        this.b = new ep0(1, this, k93Var, 380L, false);
        this.e = z6cVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, eff.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(cn.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, eff.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        slf.a(this);
        if (!z) {
            setOutlineProvider(s3d.a);
            setTranslationZ(cn.O(0.5f));
        } else {
            ke1 ke1Var = new ke1(d7c.b5, null);
            this.s = ke1Var;
            fb5 fb5Var = new fb5();
            this.n = fb5Var;
            ho0 ho0Var = new ho0(fb5Var, fb5Var, fb5Var);
            this.r = ho0Var;
            ho0Var.q(ke1Var);
            float O = cn.O(0.4f);
            float O2 = cn.O(0.4f);
            go0 go0Var = ho0Var.V;
            go0Var.i = O;
            go0Var.j = O2;
            ho0Var.T = null;
            k09.s(ho0Var, cn.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (uo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return eff.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (uo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return eff.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(cn.V1(0.4f, 1.0f, f));
        view.setScaleY(cn.V1(0.4f, 1.0f, f));
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    private void setAdditionalTranslationY(float f) {
        if (this.J != f) {
            this.L = true;
            super.setTranslationY(this.K + f);
            this.L = false;
            this.J = f;
        }
    }

    public final void a(View view) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(view);
        d(view, 1.0f - this.b.e);
    }

    @Override
    public final void draw(Canvas canvas) {
        ho0 ho0Var = this.r;
        if (ho0Var != null) {
            ho0Var.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public boolean getButtonVisible() {
        return this.a.f;
    }

    public boolean getProgressVisible() {
        return this.b.f;
    }

    @Override
    public float getTranslationY() {
        if (this.L) {
            return super.getTranslationY();
        }
        return this.K;
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ho0 ho0Var = this.r;
        if (ho0Var != null) {
            ho0Var.setBounds(0, 0, i, i2);
        }
    }

    public void setImageResource(int i) {
        this.c.setImageResource(i);
    }

    @Override
    public void setTranslationY(float f) {
        if (this.K != f) {
            this.L = true;
            super.setTranslationY(this.J + f);
            this.L = false;
            this.K = f;
        }
    }

    @Override
    public final void updateColors() {
        RadialProgressView radialProgressView;
        boolean z;
        yi9 yi9Var = this.c;
        if (yi9Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            z6c z6cVar = this.e;
            if (z2) {
                int i = d7c.p8;
                int u0 = d7c.u0(i, z6cVar);
                if (u0 != this.x || !this.y) {
                    this.x = u0;
                    this.y = true;
                    yi9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(d7c.u0(i, z6cVar));
                fb5 fb5Var = this.n;
                if (fb5Var != null) {
                    fb5Var.a(d7c.v0(null, d7c.X5, false));
                }
                ke1 ke1Var = this.s;
                if (ke1Var != null) {
                    ke1Var.d();
                }
                ho0 ho0Var = this.r;
                if (ho0Var != null) {
                    ho0Var.updateColors();
                }
                invalidate();
                int M = cn.M(18.0f);
                int u02 = d7c.u0(d7c.c6, z6cVar);
                if (z) {
                    if (u02 != this.I) {
                        this.I = u02;
                        d7c.G1(this.w, u02, true);
                        return;
                    }
                    return;
                }
                this.I = u02;
                int M2 = cn.M(6.0f);
                k3a U = d7c.U(M, u02, M2, M2, M2, M2);
                this.w = U;
                setBackground(U);
                return;
            }
            int i2 = d7c.I9;
            int u03 = d7c.u0(i2, z6cVar);
            if (u03 != this.x || !this.y) {
                this.x = u03;
                this.y = true;
                yi9Var.setColorFilter(u03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(d7c.u0(i2, z6cVar));
            int u04 = d7c.u0(d7c.xi, z6cVar);
            int u05 = d7c.u0(d7c.zi, z6cVar);
            if (z) {
                if (u04 != this.H || u05 != this.I) {
                    this.H = u04;
                    this.I = u05;
                    d7c.G1(this.w, u04, false);
                    d7c.G1(this.w, u05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.H = u04;
            this.I = u05;
            k3a g0 = d7c.g0(cn.M(48.0f), u04, u05);
            this.w = g0;
            setBackground(g0);
        }
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        float f3;
        int i2 = 0;
        boolean z = false;
        if (i == 0) {
            d(this, f);
            if (f >= 0.99f) {
                z = true;
            }
            setClickable(z);
            if (this.h) {
                f3 = 64.0f;
            } else {
                f3 = 40.0f;
            }
            setAdditionalTranslationY((1.0f - f) * cn.M(f3));
        } else if (i == 1) {
            d(this.d, f);
            float f4 = 1.0f - f;
            d(this.c, f4);
            ArrayList arrayList = this.f;
            if (arrayList != null) {
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    d((View) obj, f4);
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void u0(float f, int i) {
    }

    public uy4(Context context, z6c z6cVar) {
        this(z6cVar, context, false);
    }
}
