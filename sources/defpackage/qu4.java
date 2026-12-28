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
public final class qu4 extends FrameLayout implements kc4, tie {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final fo0 a;
    public final fo0 b;
    public final sa9 c;
    public final RadialProgressView d;
    public final wie e;
    public ArrayList f;
    public final boolean h;
    public final z65 n;
    public final in0 r;
    public final yc1 s;
    public wu9 w;
    public int x;
    public boolean y;

    public qu4(wie wieVar, Context context, boolean z) {
        super(context);
        h63 h63Var = h63.h;
        this.a = new fo0(0, this, h63Var, 380L, true);
        this.b = new fo0(1, this, h63Var, 380L, false);
        this.e = wieVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, nqh.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(nm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, nqh.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        cxh.a(this);
        if (!z) {
            setOutlineProvider(xef.a);
            setTranslationZ(nm.O(0.5f));
        } else {
            yc1 yc1Var = new yc1(aje.b5, null);
            this.s = yc1Var;
            z65 z65Var = new z65();
            this.n = z65Var;
            in0 in0Var = new in0(z65Var, z65Var, z65Var);
            this.r = in0Var;
            in0Var.q(yc1Var);
            float O = nm.O(0.4f);
            float O2 = nm.O(0.4f);
            hn0 hn0Var = in0Var.V;
            hn0Var.i = O;
            hn0Var.j = O2;
            in0Var.T = null;
            vs8.s(in0Var, nm.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return nqh.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return nqh.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(nm.V1(0.4f, 1.0f, f));
        view.setScaleY(nm.V1(0.4f, 1.0f, f));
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

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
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
            setAdditionalTranslationY((1.0f - f) * nm.M(f3));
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
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.draw(canvas);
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
        in0 in0Var = this.r;
        if (in0Var != null) {
            in0Var.setBounds(0, 0, i, i2);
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
        sa9 sa9Var = this.c;
        if (sa9Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            wie wieVar = this.e;
            if (z2) {
                int i = aje.p8;
                int u0 = aje.u0(i, wieVar);
                if (u0 != this.x || !this.y) {
                    this.x = u0;
                    this.y = true;
                    sa9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(aje.u0(i, wieVar));
                z65 z65Var = this.n;
                if (z65Var != null) {
                    z65Var.a(aje.v0(null, aje.X5, false));
                }
                yc1 yc1Var = this.s;
                if (yc1Var != null) {
                    yc1Var.d();
                }
                in0 in0Var = this.r;
                if (in0Var != null) {
                    in0Var.updateColors();
                }
                invalidate();
                int M = nm.M(18.0f);
                int u02 = aje.u0(aje.c6, wieVar);
                if (z) {
                    if (u02 != this.I) {
                        this.I = u02;
                        aje.G1(this.w, u02, true);
                        return;
                    }
                    return;
                }
                this.I = u02;
                int M2 = nm.M(6.0f);
                wu9 U = aje.U(M, u02, M2, M2, M2, M2);
                this.w = U;
                setBackground(U);
                return;
            }
            int i2 = aje.I9;
            int u03 = aje.u0(i2, wieVar);
            if (u03 != this.x || !this.y) {
                this.x = u03;
                this.y = true;
                sa9Var.setColorFilter(u03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(aje.u0(i2, wieVar));
            int u04 = aje.u0(aje.xi, wieVar);
            int u05 = aje.u0(aje.zi, wieVar);
            if (z) {
                if (u04 != this.H || u05 != this.I) {
                    this.H = u04;
                    this.I = u05;
                    aje.G1(this.w, u04, false);
                    aje.G1(this.w, u05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.H = u04;
            this.I = u05;
            wu9 g0 = aje.g0(nm.M(48.0f), u04, u05);
            this.w = g0;
            setBackground(g0);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void a0(float f, int i) {
    }

    public qu4(Context context, wie wieVar) {
        this(wieVar, context, false);
    }
}
