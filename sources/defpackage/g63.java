package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class g63 extends FrameLayout {
    public final k63 E;
    public boolean F;
    public final nnb a;
    public dk8 b;
    public final gn c;
    public final gn d;
    public final f63 e;
    public final FrameLayout f;
    public final y53 h;
    public final j63 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public g63(Context context, nnb nnbVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new Object();
        this.a = nnbVar;
        f63 f63Var = new f63(this, context);
        this.e = f63Var;
        a73 a73Var = a73.h;
        this.c = new gn(f63Var, 0L, 320L, a73Var);
        this.d = new gn(f63Var, 0L, 320L, a73Var);
        y53 y53Var = new y53(this, context, (byte) 1);
        this.h = y53Var;
        y53Var.setListener(new vx9(this, (byte) 28));
        addView(y53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, o6f.e(-1, -1, 119));
        j63 j63Var = new j63(context);
        this.n = j63Var;
        j63Var.setListener(new z53(this, (byte) 1));
        frameLayout.addView(j63Var, o6f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, o6f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        xu2.r(textView, 1, 14.0f);
        textView.setBackground(p0c.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(wi6.M0(2131752564, null));
        textView.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView, o6f.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final g63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g63 g63Var = this.b;
                switch (b) {
                    case 0:
                        ((jnb) g63Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        g63Var.h.l(true);
                        j63 j63Var2 = g63Var.n;
                        j63Var2.setRotated(false);
                        j63Var2.setMirrored(false);
                        j63Var2.b(0.0f);
                        return;
                    default:
                        dk8 dk8Var = g63Var.b;
                        if (dk8Var != null) {
                            dk8Var.J0 = new ov6();
                            g63Var.h.a(g63Var.b.J0);
                            dk8 dk8Var2 = g63Var.b;
                            dk8Var2.J0.z = dk8Var2.getOrientation();
                            g63Var.b.k();
                            g63Var.b.requestLayout();
                            g63Var.b.B0.requestLayout();
                            g63Var.b.B0.invalidate();
                            g63Var.b.B0.post(new pe2(g63Var, (byte) 23));
                        }
                        ((jnb) g63Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setBackground(p0c.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(wi6.M0(2131751652, null));
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView2, o6f.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final g63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g63 g63Var = this.b;
                switch (b) {
                    case 0:
                        ((jnb) g63Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        g63Var.h.l(true);
                        j63 j63Var2 = g63Var.n;
                        j63Var2.setRotated(false);
                        j63Var2.setMirrored(false);
                        j63Var2.b(0.0f);
                        return;
                    default:
                        dk8 dk8Var = g63Var.b;
                        if (dk8Var != null) {
                            dk8Var.J0 = new ov6();
                            g63Var.h.a(g63Var.b.J0);
                            dk8 dk8Var2 = g63Var.b;
                            dk8Var2.J0.z = dk8Var2.getOrientation();
                            g63Var.b.k();
                            g63Var.b.requestLayout();
                            g63Var.b.B0.requestLayout();
                            g63Var.b.B0.invalidate();
                            g63Var.b.B0.post(new pe2(g63Var, (byte) 23));
                        }
                        ((jnb) g63Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setBackground(p0c.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(wi6.M0(2131744166, null));
        textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView3, o6f.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final g63 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g63 g63Var = this.b;
                switch (b) {
                    case 0:
                        ((jnb) g63Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        g63Var.h.l(true);
                        j63 j63Var2 = g63Var.n;
                        j63Var2.setRotated(false);
                        j63Var2.setMirrored(false);
                        j63Var2.b(0.0f);
                        return;
                    default:
                        dk8 dk8Var = g63Var.b;
                        if (dk8Var != null) {
                            dk8Var.J0 = new ov6();
                            g63Var.h.a(g63Var.b.J0);
                            dk8 dk8Var2 = g63Var.b;
                            dk8Var2.J0.z = dk8Var2.getOrientation();
                            g63Var.b.k();
                            g63Var.b.requestLayout();
                            g63Var.b.B0.requestLayout();
                            g63Var.b.B0.invalidate();
                            g63Var.b.B0.post(new pe2(g63Var, (byte) 23));
                        }
                        ((jnb) g63Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        dk8 dk8Var = this.b;
        if (dk8Var == null) {
            return 1;
        }
        if (dk8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        dk8 dk8Var = this.b;
        if (dk8Var == null) {
            return 1;
        }
        if (dk8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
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
        y53 y53Var = this.h;
        y53Var.setTopPadding(bm.M(52.0f));
        y53Var.setBottomPadding(bm.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(dk8 dk8Var) {
        if (dk8Var == null) {
            return;
        }
        this.b = dk8Var;
        setVisibility(0);
        this.F = false;
        y53 y53Var = this.h;
        boolean z = true;
        y53Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        dk8Var.getLocationOnScreen(this.y);
        ov6 ov6Var = dk8Var.J0;
        if (ov6Var == null) {
            ov6Var = null;
        }
        y53Var.p(dk8Var.getOrientation(), this.E, ov6Var);
        float rotation = y53Var.getRotation();
        j63 j63Var = this.n;
        j63Var.setRotation(rotation);
        gn gnVar = this.c;
        if (ov6Var != null) {
            j63Var.b(ov6Var.d);
            if (ov6Var.k == 0) {
                z = false;
            }
            j63Var.setRotated(z);
            j63Var.setMirrored(ov6Var.l);
            gnVar.g(ov6Var.l, false);
        } else {
            j63Var.b(0.0f);
            j63Var.setRotated(false);
            j63Var.setMirrored(false);
            gnVar.getClass();
            gnVar.f(false, 0.0f);
        }
        y53Var.r(false);
        f63 f63Var = this.e;
        f63Var.setVisibility(0);
        f63Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        y53 y53Var = this.h;
        CropAreaView cropAreaView = y53Var.a;
        CropAreaView cropAreaView2 = y53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
