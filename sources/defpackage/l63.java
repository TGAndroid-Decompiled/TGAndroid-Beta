package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class l63 extends FrameLayout {
    public final p63 E;
    public boolean F;
    public final jlb a;
    public li8 b;
    public final gn c;
    public final gn d;
    public final k63 e;
    public final FrameLayout f;
    public final d63 h;
    public final o63 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public l63(Context context, jlb jlbVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new Object();
        this.a = jlbVar;
        k63 k63Var = new k63(this, context);
        this.e = k63Var;
        f73 f73Var = f73.h;
        this.c = new gn(k63Var, 0L, 320L, f73Var);
        this.d = new gn(k63Var, 0L, 320L, f73Var);
        d63 d63Var = new d63(this, context, (byte) 1);
        this.h = d63Var;
        d63Var.setListener(new akd(this));
        addView(d63Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, h3f.e(-1, -1, 119));
        o63 o63Var = new o63(context);
        this.n = o63Var;
        o63Var.setListener(new e63(this, (byte) 1));
        frameLayout.addView(o63Var, h3f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, h3f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        zu2.r(textView, 1, 14.0f);
        textView.setBackground(cyb.c0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(hi6.M0(2131752564, null));
        textView.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView, h3f.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final l63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l63 l63Var = this.b;
                switch (b) {
                    case 0:
                        ((glb) l63Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        l63Var.h.l(true);
                        o63 o63Var2 = l63Var.n;
                        o63Var2.setRotated(false);
                        o63Var2.setMirrored(false);
                        o63Var2.b(0.0f);
                        return;
                    default:
                        li8 li8Var = l63Var.b;
                        if (li8Var != null) {
                            li8Var.J0 = new ku6();
                            l63Var.h.a(l63Var.b.J0);
                            li8 li8Var2 = l63Var.b;
                            li8Var2.J0.z = li8Var2.getOrientation();
                            l63Var.b.k();
                            l63Var.b.requestLayout();
                            l63Var.b.B0.requestLayout();
                            l63Var.b.B0.invalidate();
                            l63Var.b.B0.post(new pe2(l63Var, (byte) 23));
                        }
                        ((glb) l63Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setBackground(cyb.c0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(hi6.M0(2131751655, null));
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView2, h3f.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final l63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l63 l63Var = this.b;
                switch (b) {
                    case 0:
                        ((glb) l63Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        l63Var.h.l(true);
                        o63 o63Var2 = l63Var.n;
                        o63Var2.setRotated(false);
                        o63Var2.setMirrored(false);
                        o63Var2.b(0.0f);
                        return;
                    default:
                        li8 li8Var = l63Var.b;
                        if (li8Var != null) {
                            li8Var.J0 = new ku6();
                            l63Var.h.a(l63Var.b.J0);
                            li8 li8Var2 = l63Var.b;
                            li8Var2.J0.z = li8Var2.getOrientation();
                            l63Var.b.k();
                            l63Var.b.requestLayout();
                            l63Var.b.B0.requestLayout();
                            l63Var.b.B0.invalidate();
                            l63Var.b.B0.post(new pe2(l63Var, (byte) 23));
                        }
                        ((glb) l63Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setBackground(cyb.c0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(hi6.M0(2131744245, null));
        textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView3, h3f.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final l63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                l63 l63Var = this.b;
                switch (b) {
                    case 0:
                        ((glb) l63Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        l63Var.h.l(true);
                        o63 o63Var2 = l63Var.n;
                        o63Var2.setRotated(false);
                        o63Var2.setMirrored(false);
                        o63Var2.b(0.0f);
                        return;
                    default:
                        li8 li8Var = l63Var.b;
                        if (li8Var != null) {
                            li8Var.J0 = new ku6();
                            l63Var.h.a(l63Var.b.J0);
                            li8 li8Var2 = l63Var.b;
                            li8Var2.J0.z = li8Var2.getOrientation();
                            l63Var.b.k();
                            l63Var.b.requestLayout();
                            l63Var.b.B0.requestLayout();
                            l63Var.b.B0.invalidate();
                            l63Var.b.B0.post(new pe2(l63Var, (byte) 23));
                        }
                        ((glb) l63Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        li8 li8Var = this.b;
        if (li8Var == null) {
            return 1;
        }
        if (li8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        li8 li8Var = this.b;
        if (li8Var == null) {
            return 1;
        }
        if (li8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentWidth();
        }
        return this.b.getContentHeight();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getAppearProgress() {
        return this.s;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d63 d63Var = this.h;
        d63Var.setTopPadding(bm.M(52.0f));
        d63Var.setBottomPadding(bm.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(li8 li8Var) {
        if (li8Var == null) {
            return;
        }
        this.b = li8Var;
        setVisibility(0);
        this.F = false;
        d63 d63Var = this.h;
        boolean z = true;
        d63Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        li8Var.getLocationOnScreen(this.y);
        ku6 ku6Var = li8Var.J0;
        if (ku6Var == null) {
            ku6Var = null;
        }
        d63Var.p(li8Var.getOrientation(), this.E, ku6Var);
        float rotation = d63Var.getRotation();
        o63 o63Var = this.n;
        o63Var.setRotation(rotation);
        gn gnVar = this.c;
        if (ku6Var != null) {
            o63Var.b(ku6Var.d);
            if (ku6Var.k == 0) {
                z = false;
            }
            o63Var.setRotated(z);
            o63Var.setMirrored(ku6Var.l);
            gnVar.f(ku6Var.l, false);
        } else {
            o63Var.b(0.0f);
            o63Var.setRotated(false);
            o63Var.setMirrored(false);
            gnVar.getClass();
            gnVar.e(false, 0.0f);
        }
        d63Var.r(false);
        k63 k63Var = this.e;
        k63Var.setVisibility(0);
        k63Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        d63 d63Var = this.h;
        CropAreaView cropAreaView = d63Var.a;
        CropAreaView cropAreaView2 = d63Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
