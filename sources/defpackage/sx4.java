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
public final class sx4 extends FrameLayout implements df4, c6c {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final fo0 a;
    public final fo0 b;
    public final ei9 c;
    public final RadialProgressView d;
    public final f6c e;
    public ArrayList f;
    public final boolean h;
    public final y95 n;
    public final hn0 r;
    public final nd1 s;
    public w2a w;
    public int x;
    public boolean y;

    public sx4(f6c f6cVar, Context context, boolean z) {
        super(context);
        i83 i83Var = i83.h;
        this.a = new fo0(0, this, i83Var, 380L, true);
        this.b = new fo0(1, this, i83Var, 380L, false);
        this.e = f6cVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, zdf.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(cm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, zdf.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        nkf.a(this);
        if (!z) {
            setOutlineProvider(t2d.a);
            setTranslationZ(cm.O(0.5f));
        } else {
            nd1 nd1Var = new nd1(j6c.b5, null);
            this.s = nd1Var;
            y95 y95Var = new y95();
            this.n = y95Var;
            hn0 hn0Var = new hn0(y95Var, y95Var, y95Var);
            this.r = hn0Var;
            hn0Var.q(nd1Var);
            float O = cm.O(0.4f);
            float O2 = cm.O(0.4f);
            gn0 gn0Var = hn0Var.W;
            gn0Var.i = O;
            gn0Var.j = O2;
            hn0Var.U = null;
            wz8.s(hn0Var, cm.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (on6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return zdf.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (on6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return zdf.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(cm.U1(0.4f, 1.0f, f));
        view.setScaleY(cm.U1(0.4f, 1.0f, f));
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
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
            setAdditionalTranslationY((1.0f - f) * cm.M(f3));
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
        hn0 hn0Var = this.r;
        if (hn0Var != null) {
            hn0Var.draw(canvas);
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
        hn0 hn0Var = this.r;
        if (hn0Var != null) {
            hn0Var.setBounds(0, 0, i, i2);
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
        ei9 ei9Var = this.c;
        if (ei9Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            f6c f6cVar = this.e;
            if (z2) {
                int i = j6c.p8;
                int u0 = j6c.u0(i, f6cVar);
                if (u0 != this.x || !this.y) {
                    this.x = u0;
                    this.y = true;
                    ei9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(j6c.u0(i, f6cVar));
                y95 y95Var = this.n;
                if (y95Var != null) {
                    y95Var.a(j6c.v0(null, j6c.X5, false));
                }
                nd1 nd1Var = this.s;
                if (nd1Var != null) {
                    nd1Var.d();
                }
                hn0 hn0Var = this.r;
                if (hn0Var != null) {
                    hn0Var.updateColors();
                }
                invalidate();
                int M = cm.M(18.0f);
                int u02 = j6c.u0(j6c.c6, f6cVar);
                if (z) {
                    if (u02 != this.I) {
                        this.I = u02;
                        j6c.F1(this.w, u02, true);
                        return;
                    }
                    return;
                }
                this.I = u02;
                int M2 = cm.M(6.0f);
                w2a T = j6c.T(M, u02, M2, M2, M2, M2);
                this.w = T;
                setBackground(T);
                return;
            }
            int i2 = j6c.I9;
            int u03 = j6c.u0(i2, f6cVar);
            if (u03 != this.x || !this.y) {
                this.x = u03;
                this.y = true;
                ei9Var.setColorFilter(u03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(j6c.u0(i2, f6cVar));
            int u04 = j6c.u0(j6c.xi, f6cVar);
            int u05 = j6c.u0(j6c.zi, f6cVar);
            if (z) {
                if (u04 != this.H || u05 != this.I) {
                    this.H = u04;
                    this.I = u05;
                    j6c.F1(this.w, u04, false);
                    j6c.F1(this.w, u05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.H = u04;
            this.I = u05;
            w2a f0 = j6c.f0(cm.M(48.0f), u04, u05);
            this.w = f0;
            setBackground(f0);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void z0(float f, int i) {
    }

    public sx4(Context context, f6c f6cVar) {
        this(f6cVar, context, false);
    }
}
