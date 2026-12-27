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
public final class qy4 extends FrameLayout implements ag4, hrd {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final bp0 a;
    public final bp0 b;
    public final tj9 c;
    public final RadialProgressView d;
    public final krd e;
    public ArrayList f;
    public final boolean h;
    public final bb5 n;
    public final eo0 r;
    public final ge1 s;
    public e4a w;
    public int x;
    public boolean y;

    public qy4(krd krdVar, Context context, boolean z) {
        super(context);
        d93 d93Var = d93.h;
        this.a = new bp0(0, this, d93Var, 380L, true);
        this.b = new bp0(1, this, d93Var, 380L, false);
        this.e = krdVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, tzg.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(an.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, tzg.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        m6h.a(this);
        if (!z) {
            setOutlineProvider(joe.a);
            setTranslationZ(an.O(0.5f));
        } else {
            ge1 ge1Var = new ge1(ord.b5, null);
            this.s = ge1Var;
            bb5 bb5Var = new bb5();
            this.n = bb5Var;
            eo0 eo0Var = new eo0(bb5Var, bb5Var, bb5Var);
            this.r = eo0Var;
            eo0Var.q(ge1Var);
            float O = an.O(0.4f);
            float O2 = an.O(0.4f);
            do0 do0Var = eo0Var.V;
            do0Var.i = O;
            do0Var.j = O2;
            eo0Var.T = null;
            g19.s(eo0Var, an.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (qo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return tzg.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (qo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return tzg.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(an.V1(0.4f, 1.0f, f));
        view.setScaleY(an.V1(0.4f, 1.0f, f));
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
    public final void P(int i, float f, float f2, bg4 bg4Var) {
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
            setAdditionalTranslationY((1.0f - f) * an.M(f3));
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
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.draw(canvas);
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
        eo0 eo0Var = this.r;
        if (eo0Var != null) {
            eo0Var.setBounds(0, 0, i, i2);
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
        tj9 tj9Var = this.c;
        if (tj9Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            krd krdVar = this.e;
            if (z2) {
                int i = ord.p8;
                int u0 = ord.u0(i, krdVar);
                if (u0 != this.x || !this.y) {
                    this.x = u0;
                    this.y = true;
                    tj9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(ord.u0(i, krdVar));
                bb5 bb5Var = this.n;
                if (bb5Var != null) {
                    bb5Var.a(ord.v0(null, ord.X5, false));
                }
                ge1 ge1Var = this.s;
                if (ge1Var != null) {
                    ge1Var.d();
                }
                eo0 eo0Var = this.r;
                if (eo0Var != null) {
                    eo0Var.updateColors();
                }
                invalidate();
                int M = an.M(18.0f);
                int u02 = ord.u0(ord.c6, krdVar);
                if (z) {
                    if (u02 != this.I) {
                        this.I = u02;
                        ord.G1(this.w, u02, true);
                        return;
                    }
                    return;
                }
                this.I = u02;
                int M2 = an.M(6.0f);
                e4a U = ord.U(M, u02, M2, M2, M2, M2);
                this.w = U;
                setBackground(U);
                return;
            }
            int i2 = ord.I9;
            int u03 = ord.u0(i2, krdVar);
            if (u03 != this.x || !this.y) {
                this.x = u03;
                this.y = true;
                tj9Var.setColorFilter(u03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(ord.u0(i2, krdVar));
            int u04 = ord.u0(ord.xi, krdVar);
            int u05 = ord.u0(ord.zi, krdVar);
            if (z) {
                if (u04 != this.H || u05 != this.I) {
                    this.H = u04;
                    this.I = u05;
                    ord.G1(this.w, u04, false);
                    ord.G1(this.w, u05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.H = u04;
            this.I = u05;
            e4a g0 = ord.g0(an.M(48.0f), u04, u05);
            this.w = g0;
            setBackground(g0);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void e0(float f, int i) {
    }

    public qy4(Context context, krd krdVar) {
        this(krdVar, context, false);
    }
}
