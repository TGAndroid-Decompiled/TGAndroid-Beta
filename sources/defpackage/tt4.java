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
public final class tt4 extends FrameLayout implements nb4, oxb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final on0 a;
    public final on0 b;
    public final db9 c;
    public final RadialProgressView d;
    public final rxb e;
    public ArrayList f;
    public final boolean h;
    public final g55 n;
    public final rm0 r;
    public final wc1 s;
    public tv9 w;
    public int x;
    public boolean y;

    public tt4(rxb rxbVar, Context context, boolean z) {
        super(context);
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, true);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.e = rxbVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, x2f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, x2f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        h9f.a(this);
        if (!z) {
            setOutlineProvider(zrc.a);
            setTranslationZ(bm.O(0.5f));
        } else {
            wc1 wc1Var = new wc1(vxb.b5, null);
            this.s = wc1Var;
            g55 g55Var = new g55();
            this.n = g55Var;
            rm0 rm0Var = new rm0(g55Var, g55Var, g55Var);
            this.r = rm0Var;
            rm0Var.q(wc1Var);
            float O = bm.O(0.4f);
            float O2 = bm.O(0.4f);
            qm0 qm0Var = rm0Var.T;
            qm0Var.i = O;
            qm0Var.j = O2;
            rm0Var.R = null;
            zs8.s(rm0Var, bm.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (fi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return x2f.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (fi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return x2f.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(bm.U1(0.4f, 1.0f, f));
        view.setScaleY(bm.U1(0.4f, 1.0f, f));
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    private void setAdditionalTranslationY(float f) {
        if (this.G != f) {
            this.I = true;
            super.setTranslationY(this.H + f);
            this.I = false;
            this.G = f;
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
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.draw(canvas);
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
        if (this.I) {
            return super.getTranslationY();
        }
        return this.H;
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.setBounds(0, 0, i, i2);
        }
    }

    public void setImageResource(int i) {
        this.c.setImageResource(i);
    }

    @Override
    public void setTranslationY(float f) {
        if (this.H != f) {
            this.I = true;
            super.setTranslationY(this.G + f);
            this.I = false;
            this.H = f;
        }
    }

    @Override
    public final void updateColors() {
        RadialProgressView radialProgressView;
        boolean z;
        db9 db9Var = this.c;
        if (db9Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            rxb rxbVar = this.e;
            if (z2) {
                int i = vxb.p8;
                int u0 = vxb.u0(i, rxbVar);
                if (u0 != this.x || !this.y) {
                    this.x = u0;
                    this.y = true;
                    db9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(vxb.u0(i, rxbVar));
                g55 g55Var = this.n;
                if (g55Var != null) {
                    g55Var.a(vxb.v0(null, vxb.X5, false));
                }
                wc1 wc1Var = this.s;
                if (wc1Var != null) {
                    wc1Var.d();
                }
                rm0 rm0Var = this.r;
                if (rm0Var != null) {
                    rm0Var.updateColors();
                }
                invalidate();
                int M = bm.M(18.0f);
                int u02 = vxb.u0(vxb.c6, rxbVar);
                if (z) {
                    if (u02 != this.F) {
                        this.F = u02;
                        vxb.F1(this.w, u02, true);
                        return;
                    }
                    return;
                }
                this.F = u02;
                int M2 = bm.M(6.0f);
                tv9 T = vxb.T(M, u02, M2, M2, M2, M2);
                this.w = T;
                setBackground(T);
                return;
            }
            int i2 = vxb.I9;
            int u03 = vxb.u0(i2, rxbVar);
            if (u03 != this.x || !this.y) {
                this.x = u03;
                this.y = true;
                db9Var.setColorFilter(u03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(vxb.u0(i2, rxbVar));
            int u04 = vxb.u0(vxb.xi, rxbVar);
            int u05 = vxb.u0(vxb.zi, rxbVar);
            if (z) {
                if (u04 != this.E || u05 != this.F) {
                    this.E = u04;
                    this.F = u05;
                    vxb.F1(this.w, u04, false);
                    vxb.F1(this.w, u05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.E = u04;
            this.F = u05;
            tv9 f0 = vxb.f0(bm.M(48.0f), u04, u05);
            this.w = f0;
            setBackground(f0);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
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
            setAdditionalTranslationY((1.0f - f) * bm.M(f3));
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
    public final void F(float f, int i) {
    }

    public tt4(Context context, rxb rxbVar) {
        this(rxbVar, context, false);
    }
}
