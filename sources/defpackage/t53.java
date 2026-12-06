package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class t53 extends FrameLayout {
    public final x53 E;
    public boolean F;
    public final zib a;
    public lg8 b;
    public final zm c;
    public final zm d;
    public final s53 e;
    public final FrameLayout f;
    public final l53 h;
    public final w53 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public t53(Context context, zib zibVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new Object();
        this.a = zibVar;
        s53 s53Var = new s53(this, context);
        this.e = s53Var;
        n63 n63Var = n63.h;
        this.c = new zm(s53Var, 0L, 320L, n63Var);
        this.d = new zm(s53Var, 0L, 320L, n63Var);
        l53 l53Var = new l53(this, context, (byte) 1);
        this.h = l53Var;
        l53Var.setListener(new v35(this, (byte) 21));
        addView(l53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, n0f.e(-1, -1, 119));
        w53 w53Var = new w53(context);
        this.n = w53Var;
        w53Var.setListener(new m53(this, (byte) 1));
        frameLayout.addView(w53Var, n0f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, n0f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        gu2.s(textView, 1, 14.0f);
        textView.setBackground(svb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(fg6.M0(2131752563, null));
        textView.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        frameLayout2.addView(textView, n0f.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final t53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                t53 t53Var = this.b;
                switch (b) {
                    case 0:
                        ((wib) t53Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        t53Var.h.l(true);
                        w53 w53Var2 = t53Var.n;
                        w53Var2.setRotated(false);
                        w53Var2.setMirrored(false);
                        w53Var2.b(0.0f);
                        return;
                    default:
                        lg8 lg8Var = t53Var.b;
                        if (lg8Var != null) {
                            lg8Var.J0 = new us6();
                            t53Var.h.a(t53Var.b.J0);
                            lg8 lg8Var2 = t53Var.b;
                            lg8Var2.J0.z = lg8Var2.getOrientation();
                            t53Var.b.k();
                            t53Var.b.requestLayout();
                            t53Var.b.B0.requestLayout();
                            t53Var.b.B0.invalidate();
                            t53Var.b.B0.post(new ge2(t53Var, (byte) 23));
                        }
                        ((wib) t53Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        textView2.setBackground(svb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(fg6.M0(2131751654, null));
        textView2.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        frameLayout2.addView(textView2, n0f.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final t53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                t53 t53Var = this.b;
                switch (b) {
                    case 0:
                        ((wib) t53Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        t53Var.h.l(true);
                        w53 w53Var2 = t53Var.n;
                        w53Var2.setRotated(false);
                        w53Var2.setMirrored(false);
                        w53Var2.b(0.0f);
                        return;
                    default:
                        lg8 lg8Var = t53Var.b;
                        if (lg8Var != null) {
                            lg8Var.J0 = new us6();
                            t53Var.h.a(t53Var.b.J0);
                            lg8 lg8Var2 = t53Var.b;
                            lg8Var2.J0.z = lg8Var2.getOrientation();
                            t53Var.b.k();
                            t53Var.b.requestLayout();
                            t53Var.b.B0.requestLayout();
                            t53Var.b.B0.invalidate();
                            t53Var.b.B0.post(new ge2(t53Var, (byte) 23));
                        }
                        ((wib) t53Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ul.o());
        textView3.setBackground(svb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(fg6.M0(2131744284, null));
        textView3.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        frameLayout2.addView(textView3, n0f.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final t53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                t53 t53Var = this.b;
                switch (b) {
                    case 0:
                        ((wib) t53Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        t53Var.h.l(true);
                        w53 w53Var2 = t53Var.n;
                        w53Var2.setRotated(false);
                        w53Var2.setMirrored(false);
                        w53Var2.b(0.0f);
                        return;
                    default:
                        lg8 lg8Var = t53Var.b;
                        if (lg8Var != null) {
                            lg8Var.J0 = new us6();
                            t53Var.h.a(t53Var.b.J0);
                            lg8 lg8Var2 = t53Var.b;
                            lg8Var2.J0.z = lg8Var2.getOrientation();
                            t53Var.b.k();
                            t53Var.b.requestLayout();
                            t53Var.b.B0.requestLayout();
                            t53Var.b.B0.invalidate();
                            t53Var.b.B0.post(new ge2(t53Var, (byte) 23));
                        }
                        ((wib) t53Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        lg8 lg8Var = this.b;
        if (lg8Var == null) {
            return 1;
        }
        if (lg8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        lg8 lg8Var = this.b;
        if (lg8Var == null) {
            return 1;
        }
        if (lg8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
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
        l53 l53Var = this.h;
        l53Var.setTopPadding(ul.M(52.0f));
        l53Var.setBottomPadding(ul.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(lg8 lg8Var) {
        if (lg8Var == null) {
            return;
        }
        this.b = lg8Var;
        setVisibility(0);
        this.F = false;
        l53 l53Var = this.h;
        boolean z = true;
        l53Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        lg8Var.getLocationOnScreen(this.y);
        us6 us6Var = lg8Var.J0;
        if (us6Var == null) {
            us6Var = null;
        }
        l53Var.p(lg8Var.getOrientation(), this.E, us6Var);
        float rotation = l53Var.getRotation();
        w53 w53Var = this.n;
        w53Var.setRotation(rotation);
        zm zmVar = this.c;
        if (us6Var != null) {
            w53Var.b(us6Var.d);
            if (us6Var.k == 0) {
                z = false;
            }
            w53Var.setRotated(z);
            w53Var.setMirrored(us6Var.l);
            zmVar.f(us6Var.l, false);
        } else {
            w53Var.b(0.0f);
            w53Var.setRotated(false);
            w53Var.setMirrored(false);
            zmVar.getClass();
            zmVar.e(false, 0.0f);
        }
        l53Var.r(false);
        s53 s53Var = this.e;
        s53Var.setVisibility(0);
        s53Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        l53 l53Var = this.h;
        CropAreaView cropAreaView = l53Var.a;
        CropAreaView cropAreaView2 = l53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
