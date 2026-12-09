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
public final class it4 extends FrameLayout implements ab4, fwb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final nn0 a;
    public final nn0 b;
    public final la9 c;
    public final RadialProgressView d;
    public final iwb e;
    public ArrayList f;
    public final boolean h;
    public final s45 n;
    public final qm0 r;
    public final tc1 s;
    public pg0 w;
    public int x;
    public boolean y;

    public it4(iwb iwbVar, Context context, boolean z) {
        super(context);
        t63 t63Var = t63.h;
        this.a = new nn0(0, this, t63Var, 380L, true);
        this.b = new nn0(1, this, t63Var, 380L, false);
        this.e = iwbVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, k1f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, k1f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        w7f.a(this);
        if (!z) {
            setOutlineProvider(qqc.a);
            setTranslationZ(bm.O(0.5f));
        } else {
            tc1 tc1Var = new tc1(nwb.h5, null);
            this.s = tc1Var;
            s45 s45Var = new s45();
            this.n = s45Var;
            qm0 qm0Var = new qm0(s45Var, s45Var, s45Var);
            this.r = qm0Var;
            qm0Var.q(tc1Var);
            float O = bm.O(0.4f);
            float O2 = bm.O(0.4f);
            pm0 pm0Var = qm0Var.T;
            pm0Var.i = O;
            pm0Var.j = O2;
            qm0Var.R = null;
            js8.r(qm0Var, bm.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (kh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return k1f.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (kh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return k1f.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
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
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.draw(canvas);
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
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.setBounds(0, 0, i, i2);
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
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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
    public final void updateColors() {
        RadialProgressView radialProgressView;
        boolean z;
        la9 la9Var = this.c;
        if (la9Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            iwb iwbVar = this.e;
            if (z2) {
                int i = nwb.v8;
                int w0 = nwb.w0(i, iwbVar);
                if (w0 != this.x || !this.y) {
                    this.x = w0;
                    this.y = true;
                    la9Var.setColorFilter(w0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(nwb.w0(i, iwbVar));
                s45 s45Var = this.n;
                if (s45Var != null) {
                    s45Var.a(nwb.x0(null, nwb.d6, false));
                }
                tc1 tc1Var = this.s;
                if (tc1Var != null) {
                    tc1Var.d();
                }
                qm0 qm0Var = this.r;
                if (qm0Var != null) {
                    qm0Var.updateColors();
                }
                invalidate();
                int M = bm.M(18.0f);
                int w02 = nwb.w0(nwb.i6, iwbVar);
                if (z) {
                    if (w02 != this.F) {
                        this.F = w02;
                        nwb.H1(this.w, w02, true);
                        return;
                    }
                    return;
                }
                this.F = w02;
                int M2 = bm.M(6.0f);
                pg0 W = nwb.W(M, w02, M2, M2, M2, M2);
                this.w = W;
                setBackground(W);
                return;
            }
            int i2 = nwb.O9;
            int w03 = nwb.w0(i2, iwbVar);
            if (w03 != this.x || !this.y) {
                this.x = w03;
                this.y = true;
                la9Var.setColorFilter(w03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(nwb.w0(i2, iwbVar));
            int w04 = nwb.w0(nwb.Di, iwbVar);
            int w05 = nwb.w0(nwb.Fi, iwbVar);
            if (z) {
                if (w04 != this.E || w05 != this.F) {
                    this.E = w04;
                    this.F = w05;
                    nwb.H1(this.w, w04, false);
                    nwb.H1(this.w, w05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.E = w04;
            this.F = w05;
            pg0 h0 = nwb.h0(bm.M(48.0f), w04, w05);
            this.w = h0;
            setBackground(h0);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }

    public it4(Context context, iwb iwbVar) {
        this(iwbVar, context, false);
    }
}
