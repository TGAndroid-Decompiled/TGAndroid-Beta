package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class q83 extends FrameLayout {
    public final u83 H;
    public boolean I;
    public final jub a;
    public sp8 b;
    public final io c;
    public final io d;
    public final p83 e;
    public final FrameLayout f;
    public final i83 h;
    public final t83 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public q83(Context context, jub jubVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.H = new Object();
        this.a = jubVar;
        p83 p83Var = new p83(this, context);
        this.e = p83Var;
        k93 k93Var = k93.h;
        this.c = new io(p83Var, 0L, 320L, k93Var);
        this.d = new io(p83Var, 0L, 320L, k93Var);
        i83 i83Var = new i83(this, context, (byte) 1);
        this.h = i83Var;
        i83Var.setListener(new m3a(this, (byte) 27));
        addView(i83Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, eff.e(-1, -1, 119));
        t83 t83Var = new t83(context);
        this.n = t83Var;
        t83Var.setListener(new j83(this, (byte) 1));
        frameLayout.addView(t83Var, eff.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, eff.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        yw2.t(textView, 1, 14.0f);
        textView.setBackground(d7c.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(uo6.M0(2131752532, null));
        textView.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView, eff.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final q83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q83 q83Var = this.b;
                switch (b) {
                    case 0:
                        ((gub) q83Var).J.l0(-1, false, true);
                        return;
                    case 1:
                        q83Var.h.l(true);
                        t83 t83Var2 = q83Var.n;
                        t83Var2.setRotated(false);
                        t83Var2.setMirrored(false);
                        t83Var2.b(0.0f);
                        return;
                    default:
                        sp8 sp8Var = q83Var.b;
                        if (sp8Var != null) {
                            sp8Var.M0 = new d17();
                            q83Var.h.a(q83Var.b.M0);
                            sp8 sp8Var2 = q83Var.b;
                            sp8Var2.M0.z = sp8Var2.getOrientation();
                            q83Var.b.k();
                            q83Var.b.requestLayout();
                            q83Var.b.E0.requestLayout();
                            q83Var.b.E0.invalidate();
                            q83Var.b.E0.post(new dd2(q83Var, (byte) 25));
                        }
                        ((gub) q83Var).J.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setBackground(d7c.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(uo6.M0(2131751619, null));
        textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView2, eff.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final q83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q83 q83Var = this.b;
                switch (b) {
                    case 0:
                        ((gub) q83Var).J.l0(-1, false, true);
                        return;
                    case 1:
                        q83Var.h.l(true);
                        t83 t83Var2 = q83Var.n;
                        t83Var2.setRotated(false);
                        t83Var2.setMirrored(false);
                        t83Var2.b(0.0f);
                        return;
                    default:
                        sp8 sp8Var = q83Var.b;
                        if (sp8Var != null) {
                            sp8Var.M0 = new d17();
                            q83Var.h.a(q83Var.b.M0);
                            sp8 sp8Var2 = q83Var.b;
                            sp8Var2.M0.z = sp8Var2.getOrientation();
                            q83Var.b.k();
                            q83Var.b.requestLayout();
                            q83Var.b.E0.requestLayout();
                            q83Var.b.E0.invalidate();
                            q83Var.b.E0.post(new dd2(q83Var, (byte) 25));
                        }
                        ((gub) q83Var).J.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.o());
        textView3.setBackground(d7c.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(uo6.M0(2131744138, null));
        textView3.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView3, eff.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final q83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q83 q83Var = this.b;
                switch (b) {
                    case 0:
                        ((gub) q83Var).J.l0(-1, false, true);
                        return;
                    case 1:
                        q83Var.h.l(true);
                        t83 t83Var2 = q83Var.n;
                        t83Var2.setRotated(false);
                        t83Var2.setMirrored(false);
                        t83Var2.b(0.0f);
                        return;
                    default:
                        sp8 sp8Var = q83Var.b;
                        if (sp8Var != null) {
                            sp8Var.M0 = new d17();
                            q83Var.h.a(q83Var.b.M0);
                            sp8 sp8Var2 = q83Var.b;
                            sp8Var2.M0.z = sp8Var2.getOrientation();
                            q83Var.b.k();
                            q83Var.b.requestLayout();
                            q83Var.b.E0.requestLayout();
                            q83Var.b.E0.invalidate();
                            q83Var.b.E0.post(new dd2(q83Var, (byte) 25));
                        }
                        ((gub) q83Var).J.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        sp8 sp8Var = this.b;
        if (sp8Var == null) {
            return 1;
        }
        if (sp8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        sp8 sp8Var = this.b;
        if (sp8Var == null) {
            return 1;
        }
        if (sp8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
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
        i83 i83Var = this.h;
        i83Var.setTopPadding(cn.M(52.0f));
        i83Var.setBottomPadding(cn.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(sp8 sp8Var) {
        if (sp8Var == null) {
            return;
        }
        this.b = sp8Var;
        setVisibility(0);
        this.I = false;
        i83 i83Var = this.h;
        boolean z = true;
        i83Var.N = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        sp8Var.getLocationOnScreen(this.y);
        d17 d17Var = sp8Var.M0;
        if (d17Var == null) {
            d17Var = null;
        }
        i83Var.p(sp8Var.getOrientation(), this.H, d17Var);
        float rotation = i83Var.getRotation();
        t83 t83Var = this.n;
        t83Var.setRotation(rotation);
        io ioVar = this.c;
        if (d17Var != null) {
            t83Var.b(d17Var.d);
            if (d17Var.k == 0) {
                z = false;
            }
            t83Var.setRotated(z);
            t83Var.setMirrored(d17Var.l);
            ioVar.g(d17Var.l, false);
        } else {
            t83Var.b(0.0f);
            t83Var.setRotated(false);
            t83Var.setMirrored(false);
            ioVar.getClass();
            ioVar.f(false, 0.0f);
        }
        i83Var.r(false);
        p83 p83Var = this.e;
        p83Var.setVisibility(0);
        p83Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        i83 i83Var = this.h;
        CropAreaView cropAreaView = i83Var.a;
        CropAreaView cropAreaView2 = i83Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
