package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class j83 extends FrameLayout {
    public final n83 H;
    public boolean I;
    public final bvb a;
    public nq8 b;
    public final go c;
    public final go d;
    public final i83 e;
    public final FrameLayout f;
    public final b83 h;
    public final m83 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public j83(Context context, bvb bvbVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.H = new Object();
        this.a = bvbVar;
        i83 i83Var = new i83(this, context);
        this.e = i83Var;
        d93 d93Var = d93.h;
        this.c = new go(i83Var, 0L, 320L, d93Var);
        this.d = new go(i83Var, 0L, 320L, d93Var);
        b83 b83Var = new b83(this, context, (byte) 1);
        this.h = b83Var;
        b83Var.setListener(new kb5(this));
        addView(b83Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, tzg.e(-1, -1, 119));
        m83 m83Var = new m83(context);
        this.n = m83Var;
        m83Var.setListener(new c83(this, (byte) 1));
        frameLayout.addView(m83Var, tzg.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, tzg.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        sw2.t(textView, 1, 14.0f);
        textView.setBackground(ord.d0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(qo6.M0(2131752532, null));
        textView.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        frameLayout2.addView(textView, tzg.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final j83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j83 j83Var = this.b;
                switch (b) {
                    case 0:
                        ((yub) j83Var).J.l0(-1, false, true);
                        return;
                    case 1:
                        j83Var.h.l(true);
                        m83 m83Var2 = j83Var.n;
                        m83Var2.setRotated(false);
                        m83Var2.setMirrored(false);
                        m83Var2.b(0.0f);
                        return;
                    default:
                        nq8 nq8Var = j83Var.b;
                        if (nq8Var != null) {
                            nq8Var.M0 = new l17();
                            j83Var.h.a(j83Var.b.M0);
                            nq8 nq8Var2 = j83Var.b;
                            nq8Var2.M0.z = nq8Var2.getOrientation();
                            j83Var.b.k();
                            j83Var.b.requestLayout();
                            j83Var.b.E0.requestLayout();
                            j83Var.b.E0.invalidate();
                            j83Var.b.E0.post(new xc2(j83Var, (byte) 25));
                        }
                        ((yub) j83Var).J.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(an.o());
        textView2.setBackground(ord.d0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(qo6.M0(2131751619, null));
        textView2.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        frameLayout2.addView(textView2, tzg.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final j83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j83 j83Var = this.b;
                switch (b) {
                    case 0:
                        ((yub) j83Var).J.l0(-1, false, true);
                        return;
                    case 1:
                        j83Var.h.l(true);
                        m83 m83Var2 = j83Var.n;
                        m83Var2.setRotated(false);
                        m83Var2.setMirrored(false);
                        m83Var2.b(0.0f);
                        return;
                    default:
                        nq8 nq8Var = j83Var.b;
                        if (nq8Var != null) {
                            nq8Var.M0 = new l17();
                            j83Var.h.a(j83Var.b.M0);
                            nq8 nq8Var2 = j83Var.b;
                            nq8Var2.M0.z = nq8Var2.getOrientation();
                            j83Var.b.k();
                            j83Var.b.requestLayout();
                            j83Var.b.E0.requestLayout();
                            j83Var.b.E0.invalidate();
                            j83Var.b.E0.post(new xc2(j83Var, (byte) 25));
                        }
                        ((yub) j83Var).J.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(an.o());
        textView3.setBackground(ord.d0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(qo6.M0(2131744138, null));
        textView3.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        frameLayout2.addView(textView3, tzg.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final j83 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j83 j83Var = this.b;
                switch (b) {
                    case 0:
                        ((yub) j83Var).J.l0(-1, false, true);
                        return;
                    case 1:
                        j83Var.h.l(true);
                        m83 m83Var2 = j83Var.n;
                        m83Var2.setRotated(false);
                        m83Var2.setMirrored(false);
                        m83Var2.b(0.0f);
                        return;
                    default:
                        nq8 nq8Var = j83Var.b;
                        if (nq8Var != null) {
                            nq8Var.M0 = new l17();
                            j83Var.h.a(j83Var.b.M0);
                            nq8 nq8Var2 = j83Var.b;
                            nq8Var2.M0.z = nq8Var2.getOrientation();
                            j83Var.b.k();
                            j83Var.b.requestLayout();
                            j83Var.b.E0.requestLayout();
                            j83Var.b.E0.invalidate();
                            j83Var.b.E0.post(new xc2(j83Var, (byte) 25));
                        }
                        ((yub) j83Var).J.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        nq8 nq8Var = this.b;
        if (nq8Var == null) {
            return 1;
        }
        if (nq8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        nq8 nq8Var = this.b;
        if (nq8Var == null) {
            return 1;
        }
        if (nq8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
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
        b83 b83Var = this.h;
        b83Var.setTopPadding(an.M(52.0f));
        b83Var.setBottomPadding(an.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(nq8 nq8Var) {
        if (nq8Var == null) {
            return;
        }
        this.b = nq8Var;
        setVisibility(0);
        this.I = false;
        b83 b83Var = this.h;
        boolean z = true;
        b83Var.N = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        nq8Var.getLocationOnScreen(this.y);
        l17 l17Var = nq8Var.M0;
        if (l17Var == null) {
            l17Var = null;
        }
        b83Var.p(nq8Var.getOrientation(), this.H, l17Var);
        float rotation = b83Var.getRotation();
        m83 m83Var = this.n;
        m83Var.setRotation(rotation);
        go goVar = this.c;
        if (l17Var != null) {
            m83Var.b(l17Var.d);
            if (l17Var.k == 0) {
                z = false;
            }
            m83Var.setRotated(z);
            m83Var.setMirrored(l17Var.l);
            goVar.g(l17Var.l, false);
        } else {
            m83Var.b(0.0f);
            m83Var.setRotated(false);
            m83Var.setMirrored(false);
            goVar.getClass();
            goVar.f(false, 0.0f);
        }
        b83Var.r(false);
        i83 i83Var = this.e;
        i83Var.setVisibility(0);
        i83Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        b83 b83Var = this.h;
        CropAreaView cropAreaView = b83Var.a;
        CropAreaView cropAreaView2 = b83Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
