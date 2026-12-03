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
public final class ss4 extends FrameLayout implements ta4, ptb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final dn0 a;
    public final dn0 b;
    public final o79 c;
    public final RadialProgressView d;
    public final stb e;
    public ArrayList f;
    public final boolean h;
    public final z25 n;
    public final hm0 r;
    public final jc1 s;
    public fg0 w;
    public int x;
    public boolean y;

    public ss4(stb stbVar, Context context, boolean z) {
        super(context);
        k63 k63Var = k63.h;
        this.a = new dn0(0, this, k63Var, 380L, true);
        this.b = new dn0(1, this, k63Var, 380L, false);
        this.e = stbVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, sye.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(pl.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, sye.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        d5f.a(this);
        if (!z) {
            setOutlineProvider(aoc.a);
            setTranslationZ(pl.O(0.5f));
        } else {
            jc1 jc1Var = new jc1(wtb.h5, null);
            this.s = jc1Var;
            z25 z25Var = new z25();
            this.n = z25Var;
            hm0 hm0Var = new hm0(z25Var, z25Var, z25Var);
            this.r = hm0Var;
            hm0Var.q(jc1Var);
            float O = pl.O(0.4f);
            float O2 = pl.O(0.4f);
            gm0 gm0Var = hm0Var.S;
            gm0Var.i = O;
            gm0Var.j = O2;
            hm0Var.Q = null;
            op8.r(hm0Var, pl.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (qf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return sye.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (qf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return sye.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(pl.T1(0.4f, 1.0f, f));
        view.setScaleY(pl.T1(0.4f, 1.0f, f));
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

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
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
            setAdditionalTranslationY((1.0f - f) * pl.M(f3));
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
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.b.a(z, z2);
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
        hm0 hm0Var = this.r;
        if (hm0Var != null) {
            hm0Var.setBounds(0, 0, i, i2);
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
        o79 o79Var = this.c;
        if (o79Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            stb stbVar = this.e;
            if (z2) {
                int i = wtb.v8;
                int v0 = wtb.v0(i, stbVar);
                if (v0 != this.x || !this.y) {
                    this.x = v0;
                    this.y = true;
                    o79Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(wtb.v0(i, stbVar));
                z25 z25Var = this.n;
                if (z25Var != null) {
                    z25Var.a(wtb.w0(null, wtb.d6, false));
                }
                jc1 jc1Var = this.s;
                if (jc1Var != null) {
                    jc1Var.d();
                }
                hm0 hm0Var = this.r;
                if (hm0Var != null) {
                    hm0Var.updateColors();
                }
                invalidate();
                int M = pl.M(18.0f);
                int v02 = wtb.v0(wtb.i6, stbVar);
                if (z) {
                    if (v02 != this.F) {
                        this.F = v02;
                        wtb.F1(this.w, v02, true);
                        return;
                    }
                    return;
                }
                this.F = v02;
                int M2 = pl.M(6.0f);
                fg0 W = wtb.W(M, v02, M2, M2, M2, M2);
                this.w = W;
                setBackground(W);
                return;
            }
            int i2 = wtb.O9;
            int v03 = wtb.v0(i2, stbVar);
            if (v03 != this.x || !this.y) {
                this.x = v03;
                this.y = true;
                o79Var.setColorFilter(v03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(wtb.v0(i2, stbVar));
            int v04 = wtb.v0(wtb.Fi, stbVar);
            int v05 = wtb.v0(wtb.Hi, stbVar);
            if (z) {
                if (v04 != this.E || v05 != this.F) {
                    this.E = v04;
                    this.F = v05;
                    wtb.F1(this.w, v04, false);
                    wtb.F1(this.w, v05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.E = v04;
            this.F = v05;
            fg0 h0 = wtb.h0(pl.M(48.0f), v04, v05);
            this.w = h0;
            setBackground(h0);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void G(float f, int i) {
    }

    public ss4(Context context, stb stbVar) {
        this(stbVar, context, false);
    }
}
