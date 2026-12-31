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
public final class ds4 extends FrameLayout implements ka4, tue {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final zn0 a;
    public final zn0 b;
    public final d79 c;
    public final RadialProgressView d;
    public final wue e;
    public ArrayList f;
    public final boolean h;
    public final g45 n;
    public final cn0 r;
    public final kc1 s;
    public rq9 w;
    public int x;
    public boolean y;

    public ds4(wue wueVar, Context context, boolean z) {
        super(context);
        t43 t43Var = t43.h;
        this.a = new zn0(0, this, t43Var, 380L, true);
        this.b = new zn0(1, this, t43Var, 380L, false);
        this.e = wueVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, g2i.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(pm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, g2i.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        u8i.a(this);
        if (!z) {
            setOutlineProvider(yqf.a);
            setTranslationZ(pm.O(0.5f));
        } else {
            kc1 kc1Var = new kc1(ave.b5, null);
            this.s = kc1Var;
            g45 g45Var = new g45();
            this.n = g45Var;
            cn0 cn0Var = new cn0(g45Var, g45Var, g45Var);
            this.r = cn0Var;
            cn0Var.q(kc1Var);
            float O = pm.O(0.4f);
            float O2 = pm.O(0.4f);
            bn0 bn0Var = cn0Var.V;
            bn0Var.i = O;
            bn0Var.j = O2;
            cn0Var.T = null;
            qp8.s(cn0Var, pm.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (rf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return g2i.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (rf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return g2i.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(pm.V1(0.4f, 1.0f, f));
        view.setScaleY(pm.V1(0.4f, 1.0f, f));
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
    public final void Q(int i, float f, float f2, la4 la4Var) {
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
            setAdditionalTranslationY((1.0f - f) * pm.M(f3));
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
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.draw(canvas);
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
        cn0 cn0Var = this.r;
        if (cn0Var != null) {
            cn0Var.setBounds(0, 0, i, i2);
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
        d79 d79Var = this.c;
        if (d79Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            wue wueVar = this.e;
            if (z2) {
                int i = ave.p8;
                int u0 = ave.u0(i, wueVar);
                if (u0 != this.x || !this.y) {
                    this.x = u0;
                    this.y = true;
                    d79Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(ave.u0(i, wueVar));
                g45 g45Var = this.n;
                if (g45Var != null) {
                    g45Var.a(ave.v0(null, ave.X5, false));
                }
                kc1 kc1Var = this.s;
                if (kc1Var != null) {
                    kc1Var.d();
                }
                cn0 cn0Var = this.r;
                if (cn0Var != null) {
                    cn0Var.updateColors();
                }
                invalidate();
                int M = pm.M(18.0f);
                int u02 = ave.u0(ave.c6, wueVar);
                if (z) {
                    if (u02 != this.I) {
                        this.I = u02;
                        ave.G1(this.w, u02, true);
                        return;
                    }
                    return;
                }
                this.I = u02;
                int M2 = pm.M(6.0f);
                rq9 U = ave.U(M, u02, M2, M2, M2, M2);
                this.w = U;
                setBackground(U);
                return;
            }
            int i2 = ave.I9;
            int u03 = ave.u0(i2, wueVar);
            if (u03 != this.x || !this.y) {
                this.x = u03;
                this.y = true;
                d79Var.setColorFilter(u03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(ave.u0(i2, wueVar));
            int u04 = ave.u0(ave.xi, wueVar);
            int u05 = ave.u0(ave.zi, wueVar);
            if (z) {
                if (u04 != this.H || u05 != this.I) {
                    this.H = u04;
                    this.I = u05;
                    ave.G1(this.w, u04, false);
                    ave.G1(this.w, u05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.H = u04;
            this.I = u05;
            rq9 g0 = ave.g0(pm.M(48.0f), u04, u05);
            this.w = g0;
            setBackground(g0);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G0(float f, int i) {
    }

    public ds4(Context context, wue wueVar) {
        this(wueVar, context, false);
    }
}
