package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class b43 extends FrameLayout {
    public final f43 E;
    public boolean F;
    public final ffb a;
    public cd8 b;
    public final mm c;
    public final mm d;
    public final a43 e;
    public final FrameLayout f;
    public final t33 h;
    public final e43 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public b43(Context context, ffb ffbVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new Object();
        this.a = ffbVar;
        a43 a43Var = new a43(this, context);
        this.e = a43Var;
        v43 v43Var = v43.h;
        this.c = new mm(a43Var, 0L, 320L, v43Var);
        this.d = new mm(a43Var, 0L, 320L, v43Var);
        t33 t33Var = new t33(this, context, (byte) 1);
        this.h = t33Var;
        t33Var.setListener(new rq9(this, (byte) 24));
        addView(t33Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, rwe.e(-1, -1, 119));
        e43 e43Var = new e43(context);
        this.n = e43Var;
        e43Var.setListener(new u33(this, (byte) 1));
        frameLayout.addView(e43Var, rwe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, rwe.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        ls2.s(textView, 1, 14.0f);
        textView.setBackground(xrb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(xd6.M0(2131752562, null));
        textView.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        frameLayout2.addView(textView, rwe.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final b43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b43 b43Var = this.b;
                switch (b) {
                    case 0:
                        ((cfb) b43Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        b43Var.h.l(true);
                        e43 e43Var2 = b43Var.n;
                        e43Var2.setRotated(false);
                        e43Var2.setMirrored(false);
                        e43Var2.b(0.0f);
                        return;
                    default:
                        cd8 cd8Var = b43Var.b;
                        if (cd8Var != null) {
                            cd8Var.J0 = new mq6();
                            b43Var.h.a(b43Var.b.J0);
                            cd8 cd8Var2 = b43Var.b;
                            cd8Var2.J0.z = cd8Var2.getOrientation();
                            b43Var.b.k();
                            b43Var.b.requestLayout();
                            b43Var.b.B0.requestLayout();
                            b43Var.b.B0.invalidate();
                            b43Var.b.B0.post(new fe2(b43Var, (byte) 21));
                        }
                        ((cfb) b43Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hl.o());
        textView2.setBackground(xrb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(xd6.M0(2131751653, null));
        textView2.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        frameLayout2.addView(textView2, rwe.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final b43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b43 b43Var = this.b;
                switch (b) {
                    case 0:
                        ((cfb) b43Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        b43Var.h.l(true);
                        e43 e43Var2 = b43Var.n;
                        e43Var2.setRotated(false);
                        e43Var2.setMirrored(false);
                        e43Var2.b(0.0f);
                        return;
                    default:
                        cd8 cd8Var = b43Var.b;
                        if (cd8Var != null) {
                            cd8Var.J0 = new mq6();
                            b43Var.h.a(b43Var.b.J0);
                            cd8 cd8Var2 = b43Var.b;
                            cd8Var2.J0.z = cd8Var2.getOrientation();
                            b43Var.b.k();
                            b43Var.b.requestLayout();
                            b43Var.b.B0.requestLayout();
                            b43Var.b.B0.invalidate();
                            b43Var.b.B0.post(new fe2(b43Var, (byte) 21));
                        }
                        ((cfb) b43Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(hl.o());
        textView3.setBackground(xrb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(xd6.M0(2131744334, null));
        textView3.setPadding(hl.M(12.0f), 0, hl.M(12.0f), 0);
        frameLayout2.addView(textView3, rwe.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final b43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                b43 b43Var = this.b;
                switch (b) {
                    case 0:
                        ((cfb) b43Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        b43Var.h.l(true);
                        e43 e43Var2 = b43Var.n;
                        e43Var2.setRotated(false);
                        e43Var2.setMirrored(false);
                        e43Var2.b(0.0f);
                        return;
                    default:
                        cd8 cd8Var = b43Var.b;
                        if (cd8Var != null) {
                            cd8Var.J0 = new mq6();
                            b43Var.h.a(b43Var.b.J0);
                            cd8 cd8Var2 = b43Var.b;
                            cd8Var2.J0.z = cd8Var2.getOrientation();
                            b43Var.b.k();
                            b43Var.b.requestLayout();
                            b43Var.b.B0.requestLayout();
                            b43Var.b.B0.invalidate();
                            b43Var.b.B0.post(new fe2(b43Var, (byte) 21));
                        }
                        ((cfb) b43Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        cd8 cd8Var = this.b;
        if (cd8Var == null) {
            return 1;
        }
        if (cd8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        cd8 cd8Var = this.b;
        if (cd8Var == null) {
            return 1;
        }
        if (cd8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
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
        t33 t33Var = this.h;
        t33Var.setTopPadding(hl.M(52.0f));
        t33Var.setBottomPadding(hl.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(cd8 cd8Var) {
        if (cd8Var == null) {
            return;
        }
        this.b = cd8Var;
        setVisibility(0);
        this.F = false;
        t33 t33Var = this.h;
        boolean z = true;
        t33Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        cd8Var.getLocationOnScreen(this.y);
        mq6 mq6Var = cd8Var.J0;
        if (mq6Var == null) {
            mq6Var = null;
        }
        t33Var.p(cd8Var.getOrientation(), this.E, mq6Var);
        float rotation = t33Var.getRotation();
        e43 e43Var = this.n;
        e43Var.setRotation(rotation);
        mm mmVar = this.c;
        if (mq6Var != null) {
            e43Var.b(mq6Var.d);
            if (mq6Var.k == 0) {
                z = false;
            }
            e43Var.setRotated(z);
            e43Var.setMirrored(mq6Var.l);
            mmVar.f(mq6Var.l, false);
        } else {
            e43Var.b(0.0f);
            e43Var.setRotated(false);
            e43Var.setMirrored(false);
            mmVar.getClass();
            mmVar.e(false, 0.0f);
        }
        t33Var.r(false);
        a43 a43Var = this.e;
        a43Var.setVisibility(0);
        a43Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        t33 t33Var = this.h;
        CropAreaView cropAreaView = t33Var.a;
        CropAreaView cropAreaView2 = t33Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
