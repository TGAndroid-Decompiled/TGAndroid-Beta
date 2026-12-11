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
public final class gt4 extends FrameLayout implements za4, bwb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final on0 a;
    public final on0 b;
    public final ca9 c;
    public final RadialProgressView d;
    public final ewb e;
    public ArrayList f;
    public final boolean h;
    public final s45 n;
    public final rm0 r;
    public final tc1 s;
    public pg0 w;
    public int x;
    public boolean y;

    public gt4(ewb ewbVar, Context context, boolean z) {
        super(context);
        r63 r63Var = r63.h;
        this.a = new on0(0, this, r63Var, 380L, true);
        this.b = new on0(1, this, r63Var, 380L, false);
        this.e = ewbVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, b1f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(am.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, b1f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        n7f.a(this);
        if (!z) {
            setOutlineProvider(gqc.a);
            setTranslationZ(am.O(0.5f));
        } else {
            tc1 tc1Var = new tc1(jwb.h5, null);
            this.s = tc1Var;
            s45 s45Var = new s45();
            this.n = s45Var;
            rm0 rm0Var = new rm0(s45Var, s45Var, s45Var);
            this.r = rm0Var;
            rm0Var.q(tc1Var);
            float O = am.O(0.4f);
            float O2 = am.O(0.4f);
            qm0 qm0Var = rm0Var.T;
            qm0Var.i = O;
            qm0Var.j = O2;
            rm0Var.R = null;
            zr8.r(rm0Var, am.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (jh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return b1f.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (jh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return b1f.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(am.U1(0.4f, 1.0f, f));
        view.setScaleY(am.U1(0.4f, 1.0f, f));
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

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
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
            setAdditionalTranslationY((1.0f - f) * am.M(f3));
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
        ca9 ca9Var = this.c;
        if (ca9Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            ewb ewbVar = this.e;
            if (z2) {
                int i = jwb.v8;
                int w0 = jwb.w0(i, ewbVar);
                if (w0 != this.x || !this.y) {
                    this.x = w0;
                    this.y = true;
                    ca9Var.setColorFilter(w0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(jwb.w0(i, ewbVar));
                s45 s45Var = this.n;
                if (s45Var != null) {
                    s45Var.a(jwb.x0(null, jwb.d6, false));
                }
                tc1 tc1Var = this.s;
                if (tc1Var != null) {
                    tc1Var.d();
                }
                rm0 rm0Var = this.r;
                if (rm0Var != null) {
                    rm0Var.updateColors();
                }
                invalidate();
                int M = am.M(18.0f);
                int w02 = jwb.w0(jwb.i6, ewbVar);
                if (z) {
                    if (w02 != this.F) {
                        this.F = w02;
                        jwb.H1(this.w, w02, true);
                        return;
                    }
                    return;
                }
                this.F = w02;
                int M2 = am.M(6.0f);
                pg0 W = jwb.W(M, w02, M2, M2, M2, M2);
                this.w = W;
                setBackground(W);
                return;
            }
            int i2 = jwb.O9;
            int w03 = jwb.w0(i2, ewbVar);
            if (w03 != this.x || !this.y) {
                this.x = w03;
                this.y = true;
                ca9Var.setColorFilter(w03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(jwb.w0(i2, ewbVar));
            int w04 = jwb.w0(jwb.Di, ewbVar);
            int w05 = jwb.w0(jwb.Fi, ewbVar);
            if (z) {
                if (w04 != this.E || w05 != this.F) {
                    this.E = w04;
                    this.F = w05;
                    jwb.H1(this.w, w04, false);
                    jwb.H1(this.w, w05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.E = w04;
            this.F = w05;
            pg0 h0 = jwb.h0(am.M(48.0f), w04, w05);
            this.w = h0;
            setBackground(h0);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void I(float f, int i) {
    }

    public gt4(Context context, ewb ewbVar) {
        this(ewbVar, context, false);
    }
}
