package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class s83 extends FrameLayout {
    public final w83 H;
    public boolean I;
    public final ivb a;
    public sq8 b;
    public final io c;
    public final io d;
    public final r83 e;
    public final FrameLayout f;
    public final k83 h;
    public final v83 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public s83(Context context, ivb ivbVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.H = new Object();
        this.a = ivbVar;
        r83 r83Var = new r83(this, context);
        this.e = r83Var;
        m93 m93Var = m93.h;
        this.c = new io(r83Var, 0L, 320L, m93Var);
        this.d = new io(r83Var, 0L, 320L, m93Var);
        k83 k83Var = new k83(this, context, (byte) 1);
        this.h = k83Var;
        k83Var.setListener(new n4a(this, (byte) 27));
        addView(k83Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, mgf.e(-1, -1, 119));
        v83 v83Var = new v83(context);
        this.n = v83Var;
        v83Var.setListener(new l83(this, (byte) 1));
        frameLayout.addView(v83Var, mgf.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, mgf.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        ax2.t(textView, 1, 14.0f);
        textView.setBackground(l8c.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(xo6.M0(2131752532, null));
        textView.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView, mgf.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final s83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s83 s83Var = this.b;
                switch (b) {
                    case 0:
                        ((fvb) s83Var).J.l0(-1, false, true);
                        return;
                    case 1:
                        s83Var.h.l(true);
                        v83 v83Var2 = s83Var.n;
                        v83Var2.setRotated(false);
                        v83Var2.setMirrored(false);
                        v83Var2.b(0.0f);
                        return;
                    default:
                        sq8 sq8Var = s83Var.b;
                        if (sq8Var != null) {
                            sq8Var.M0 = new s17();
                            s83Var.h.a(s83Var.b.M0);
                            sq8 sq8Var2 = s83Var.b;
                            sq8Var2.M0.z = sq8Var2.getOrientation();
                            s83Var.b.k();
                            s83Var.b.requestLayout();
                            s83Var.b.E0.requestLayout();
                            s83Var.b.E0.invalidate();
                            s83Var.b.E0.post(new mg2(s83Var, (byte) 24));
                        }
                        ((fvb) s83Var).J.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cn.o());
        textView2.setBackground(l8c.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(xo6.M0(2131751619, null));
        textView2.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView2, mgf.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final s83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s83 s83Var = this.b;
                switch (b) {
                    case 0:
                        ((fvb) s83Var).J.l0(-1, false, true);
                        return;
                    case 1:
                        s83Var.h.l(true);
                        v83 v83Var2 = s83Var.n;
                        v83Var2.setRotated(false);
                        v83Var2.setMirrored(false);
                        v83Var2.b(0.0f);
                        return;
                    default:
                        sq8 sq8Var = s83Var.b;
                        if (sq8Var != null) {
                            sq8Var.M0 = new s17();
                            s83Var.h.a(s83Var.b.M0);
                            sq8 sq8Var2 = s83Var.b;
                            sq8Var2.M0.z = sq8Var2.getOrientation();
                            s83Var.b.k();
                            s83Var.b.requestLayout();
                            s83Var.b.E0.requestLayout();
                            s83Var.b.E0.invalidate();
                            s83Var.b.E0.post(new mg2(s83Var, (byte) 24));
                        }
                        ((fvb) s83Var).J.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cn.o());
        textView3.setBackground(l8c.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(xo6.M0(2131744135, null));
        textView3.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        frameLayout2.addView(textView3, mgf.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final s83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                s83 s83Var = this.b;
                switch (b) {
                    case 0:
                        ((fvb) s83Var).J.l0(-1, false, true);
                        return;
                    case 1:
                        s83Var.h.l(true);
                        v83 v83Var2 = s83Var.n;
                        v83Var2.setRotated(false);
                        v83Var2.setMirrored(false);
                        v83Var2.b(0.0f);
                        return;
                    default:
                        sq8 sq8Var = s83Var.b;
                        if (sq8Var != null) {
                            sq8Var.M0 = new s17();
                            s83Var.h.a(s83Var.b.M0);
                            sq8 sq8Var2 = s83Var.b;
                            sq8Var2.M0.z = sq8Var2.getOrientation();
                            s83Var.b.k();
                            s83Var.b.requestLayout();
                            s83Var.b.E0.requestLayout();
                            s83Var.b.E0.invalidate();
                            s83Var.b.E0.post(new mg2(s83Var, (byte) 24));
                        }
                        ((fvb) s83Var).J.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        sq8 sq8Var = this.b;
        if (sq8Var == null) {
            return 1;
        }
        if (sq8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        sq8 sq8Var = this.b;
        if (sq8Var == null) {
            return 1;
        }
        if (sq8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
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
        k83 k83Var = this.h;
        k83Var.setTopPadding(cn.M(52.0f));
        k83Var.setBottomPadding(cn.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(sq8 sq8Var) {
        if (sq8Var == null) {
            return;
        }
        this.b = sq8Var;
        setVisibility(0);
        this.I = false;
        k83 k83Var = this.h;
        boolean z = true;
        k83Var.N = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        sq8Var.getLocationOnScreen(this.y);
        s17 s17Var = sq8Var.M0;
        if (s17Var == null) {
            s17Var = null;
        }
        k83Var.p(sq8Var.getOrientation(), this.H, s17Var);
        float rotation = k83Var.getRotation();
        v83 v83Var = this.n;
        v83Var.setRotation(rotation);
        io ioVar = this.c;
        if (s17Var != null) {
            v83Var.b(s17Var.d);
            if (s17Var.k == 0) {
                z = false;
            }
            v83Var.setRotated(z);
            v83Var.setMirrored(s17Var.l);
            ioVar.g(s17Var.l, false);
        } else {
            v83Var.b(0.0f);
            v83Var.setRotated(false);
            v83Var.setMirrored(false);
            ioVar.getClass();
            ioVar.f(false, 0.0f);
        }
        k83Var.r(false);
        r83 r83Var = this.e;
        r83Var.setVisibility(0);
        r83Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        k83 k83Var = this.h;
        CropAreaView cropAreaView = k83Var.a;
        CropAreaView cropAreaView2 = k83Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
