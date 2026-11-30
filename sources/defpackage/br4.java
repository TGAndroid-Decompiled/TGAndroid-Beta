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
public final class br4 extends FrameLayout implements d94, qrb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final fm0 a;
    public final fm0 b;
    public final s59 c;
    public final RadialProgressView d;
    public final trb e;
    public ArrayList f;
    public final boolean h;
    public final g15 n;
    public final jl0 r;
    public final kb1 s;
    public hf0 w;
    public int x;
    public boolean y;

    public br4(trb trbVar, Context context, boolean z) {
        super(context);
        v43 v43Var = v43.h;
        this.a = new fm0(0, this, v43Var, 380L, true);
        this.b = new fm0(1, this, v43Var, 380L, false);
        this.e = trbVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, rwe.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(hl.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, rwe.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        c3f.a(this);
        if (!z) {
            setOutlineProvider(xlc.a);
            setTranslationZ(hl.O(0.5f));
        } else {
            kb1 kb1Var = new kb1(xrb.h5, null);
            this.s = kb1Var;
            g15 g15Var = new g15();
            this.n = g15Var;
            jl0 jl0Var = new jl0(g15Var, g15Var, g15Var);
            this.r = jl0Var;
            jl0Var.q(kb1Var);
            float O = hl.O(0.4f);
            float O2 = hl.O(0.4f);
            il0 il0Var = jl0Var.S;
            il0Var.i = O;
            il0Var.j = O2;
            jl0Var.Q = null;
            tn8.r(jl0Var, hl.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (xd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return rwe.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (xd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return rwe.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(hl.S1(0.4f, 1.0f, f));
        view.setScaleY(hl.S1(0.4f, 1.0f, f));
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
    public final void B(int i, float f, float f2, e94 e94Var) {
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
            setAdditionalTranslationY((1.0f - f) * hl.M(f3));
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
        jl0 jl0Var = this.r;
        if (jl0Var != null) {
            jl0Var.draw(canvas);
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
        jl0 jl0Var = this.r;
        if (jl0Var != null) {
            jl0Var.setBounds(0, 0, i, i2);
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
        s59 s59Var = this.c;
        if (s59Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            trb trbVar = this.e;
            if (z2) {
                int i = xrb.v8;
                int v0 = xrb.v0(i, trbVar);
                if (v0 != this.x || !this.y) {
                    this.x = v0;
                    this.y = true;
                    s59Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(xrb.v0(i, trbVar));
                g15 g15Var = this.n;
                if (g15Var != null) {
                    g15Var.a(xrb.w0(null, xrb.d6, false));
                }
                kb1 kb1Var = this.s;
                if (kb1Var != null) {
                    kb1Var.d();
                }
                jl0 jl0Var = this.r;
                if (jl0Var != null) {
                    jl0Var.updateColors();
                }
                invalidate();
                int M = hl.M(18.0f);
                int v02 = xrb.v0(xrb.i6, trbVar);
                if (z) {
                    if (v02 != this.F) {
                        this.F = v02;
                        xrb.F1(this.w, v02, true);
                        return;
                    }
                    return;
                }
                this.F = v02;
                int M2 = hl.M(6.0f);
                hf0 W = xrb.W(M, v02, M2, M2, M2, M2);
                this.w = W;
                setBackground(W);
                return;
            }
            int i2 = xrb.O9;
            int v03 = xrb.v0(i2, trbVar);
            if (v03 != this.x || !this.y) {
                this.x = v03;
                this.y = true;
                s59Var.setColorFilter(v03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(xrb.v0(i2, trbVar));
            int v04 = xrb.v0(xrb.Fi, trbVar);
            int v05 = xrb.v0(xrb.Hi, trbVar);
            if (z) {
                if (v04 != this.E || v05 != this.F) {
                    this.E = v04;
                    this.F = v05;
                    xrb.F1(this.w, v04, false);
                    xrb.F1(this.w, v05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.E = v04;
            this.F = v05;
            hf0 h0 = xrb.h0(hl.M(48.0f), v04, v05);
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

    public br4(Context context, trb trbVar) {
        this(trbVar, context, false);
    }
}
