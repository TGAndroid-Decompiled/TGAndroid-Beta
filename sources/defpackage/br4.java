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
public final class br4 extends FrameLayout implements v94, tqb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final fn0 a;
    public final fn0 b;
    public final t49 c;
    public final RadialProgressView d;
    public final wqb e;
    public ArrayList f;
    public final boolean h;
    public final h15 n;
    public final jm0 r;
    public final kc1 s;
    public hg0 w;
    public int x;
    public boolean y;

    public br4(wqb wqbVar, Context context, boolean z) {
        super(context);
        r53 r53Var = r53.h;
        this.a = new fn0(0, this, r53Var, 380L, true);
        this.b = new fn0(1, this, r53Var, 380L, false);
        this.e = wqbVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, dve.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(hm.L(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, dve.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        s1f.a(this);
        if (!z) {
            setOutlineProvider(blc.a);
            setTranslationZ(hm.N(0.5f));
        } else {
            kc1 kc1Var = new kc1(brb.h5, null);
            this.s = kc1Var;
            h15 h15Var = new h15();
            this.n = h15Var;
            jm0 jm0Var = new jm0(h15Var, h15Var, h15Var);
            this.r = jm0Var;
            jm0Var.q(kc1Var);
            float N = hm.N(0.4f);
            float N2 = hm.N(0.4f);
            im0 im0Var = jm0Var.S;
            im0Var.i = N;
            im0Var.j = N2;
            jm0Var.Q = null;
            um8.r(jm0Var, hm.L(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (nd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return dve.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (nd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return dve.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(hm.R1(0.4f, 1.0f, f));
        view.setScaleY(hm.R1(0.4f, 1.0f, f));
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
    public final void B(int i, float f, float f2, w94 w94Var) {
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
            setAdditionalTranslationY((1.0f - f) * hm.L(f3));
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
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.draw(canvas);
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
        jm0 jm0Var = this.r;
        if (jm0Var != null) {
            jm0Var.setBounds(0, 0, i, i2);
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
        t49 t49Var = this.c;
        if (t49Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            wqb wqbVar = this.e;
            if (z2) {
                int i = brb.v8;
                int v0 = brb.v0(i, wqbVar);
                if (v0 != this.x || !this.y) {
                    this.x = v0;
                    this.y = true;
                    t49Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(brb.v0(i, wqbVar));
                h15 h15Var = this.n;
                if (h15Var != null) {
                    h15Var.a(brb.w0(null, brb.d6, false));
                }
                kc1 kc1Var = this.s;
                if (kc1Var != null) {
                    kc1Var.d();
                }
                jm0 jm0Var = this.r;
                if (jm0Var != null) {
                    jm0Var.updateColors();
                }
                invalidate();
                int L = hm.L(18.0f);
                int v02 = brb.v0(brb.i6, wqbVar);
                if (z) {
                    if (v02 != this.F) {
                        this.F = v02;
                        brb.F1(this.w, v02, true);
                        return;
                    }
                    return;
                }
                this.F = v02;
                int L2 = hm.L(6.0f);
                hg0 W = brb.W(L, v02, L2, L2, L2, L2);
                this.w = W;
                setBackground(W);
                return;
            }
            int i2 = brb.O9;
            int v03 = brb.v0(i2, wqbVar);
            if (v03 != this.x || !this.y) {
                this.x = v03;
                this.y = true;
                t49Var.setColorFilter(v03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(brb.v0(i2, wqbVar));
            int v04 = brb.v0(brb.Fi, wqbVar);
            int v05 = brb.v0(brb.Hi, wqbVar);
            if (z) {
                if (v04 != this.E || v05 != this.F) {
                    this.E = v04;
                    this.F = v05;
                    brb.F1(this.w, v04, false);
                    brb.F1(this.w, v05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.E = v04;
            this.F = v05;
            hg0 h0 = brb.h0(hm.L(48.0f), v04, v05);
            this.w = h0;
            setBackground(h0);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void X(float f, int i) {
    }

    public br4(Context context, wqb wqbVar) {
        this(wqbVar, context, false);
    }
}
