package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
public final class ue extends ye {
    public se k;
    public FrameLayout l;
    public FrameLayout m;
    public ValueAnimator n;
    public final ze o;

    public ue(ze zeVar) {
        super(zeVar);
        this.o = zeVar;
    }

    @Override
    public final void c() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            this.n = null;
            valueAnimator.cancel();
        }
    }

    @Override
    public final ValueAnimator e() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, r1, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(i63.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        return ofFloat;
    }

    @Override
    public final View f() {
        ze zeVar = this.o;
        this.k = new FrameLayout(zeVar.getContext());
        FrameLayout frameLayout = new FrameLayout(zeVar.getContext());
        this.l = frameLayout;
        this.k.addView(frameLayout, euh.c(-1.0f, -1));
        this.k.setOnClickListener(new View.OnClickListener(this) {
            public final ue b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ue ueVar = this.b;
                switch (b) {
                    case 0:
                        ze zeVar2 = ueVar.o;
                        if (zeVar2.k1 && zeVar2.l1 && zeVar2.isShowing()) {
                            zeVar2.cancel();
                            return;
                        }
                        return;
                    default:
                        ze zeVar3 = ueVar.o;
                        new b9b(zeVar3.getContext(), zeVar3.S0).show();
                        return;
                }
            }
        });
        if (zeVar.a1 == null) {
            hg0 hg0Var = new hg0(t9f.w0, zeVar.S0, zeVar.getContext());
            zeVar.a1 = hg0Var;
            u0i.a(hg0Var);
            zeVar.a1.setOnClickListener(new View.OnClickListener(this) {
                public final ue b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ue ueVar = this.b;
                    switch (b) {
                        case 0:
                            ze zeVar2 = ueVar.o;
                            if (zeVar2.k1 && zeVar2.l1 && zeVar2.isShowing()) {
                                zeVar2.cancel();
                                return;
                            }
                            return;
                        default:
                            ze zeVar3 = ueVar.o;
                            new b9b(zeVar3.getContext(), zeVar3.S0).show();
                            return;
                    }
                }
            });
        }
        nm.F2(zeVar.b1);
        nm.F2(zeVar.a1);
        FrameLayout frameLayout2 = new FrameLayout(zeVar.getContext());
        this.m = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.m.addView(zeVar.a1, euh.c(-2.0f, -2));
        this.l.addView(zeVar.b1, euh.e(-2, -2, 17));
        this.l.addView(this.m, euh.d(-2, -2.0f, 49, 0.0f, 16.0f, 0.0f, 0.0f));
        se seVar = this.k;
        l0 l0Var = new l0(this, (byte) 10);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(seVar, l0Var);
        zeVar.Z0 = this.l;
        return this.k;
    }

    @Override
    public final float h() {
        se seVar = this.k;
        if (seVar == null) {
            return 0.0f;
        }
        return (Color.alpha(seVar.a) / 255.0f) * this.k.b;
    }

    @Override
    public final View i() {
        return this.l;
    }

    @Override
    public final View j() {
        return this.m;
    }

    @Override
    public final void l(Window window, boolean z) {
        k6i c4gVar;
        boolean z2;
        if (z) {
            nm.T(window);
            ze zeVar = this.o;
            Activity X = nm.X(zeVar.getContext());
            if (X != null && X.getWindow() != null) {
                Window window2 = X.getWindow();
                v87 v87Var = new v87(window2.getDecorView());
                int i = Build.VERSION.SDK_INT;
                if (i >= 35) {
                    c4gVar = new e4g(window2, v87Var);
                } else if (i >= 30) {
                    c4gVar = new e4g(window2, v87Var);
                } else if (i >= 26) {
                    c4gVar = new c4g(window2, v87Var);
                } else {
                    c4gVar = new c4g(window2, v87Var);
                }
                int systemUiVisibility = window2.getDecorView().getSystemUiVisibility();
                boolean z3 = true;
                if (!c4gVar.c() && (systemUiVisibility & 8192) == 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                nm.s3(window, z2);
                if (!c4gVar.b() && !nm.Q0(window2)) {
                    z3 = false;
                }
                nm.n3(zeVar, z3);
            }
        }
    }

    @Override
    public final boolean m() {
        if (Build.VERSION.SDK_INT < 30 && this.o.U0) {
            return false;
        }
        return true;
    }

    @Override
    public final void n(int i) {
        ze zeVar = this.o;
        ViewGroup.LayoutParams layoutParams = zeVar.b1.getLayoutParams();
        if (layoutParams != null && layoutParams.width != i) {
            layoutParams.width = i;
            zeVar.b1.requestLayout();
        }
    }

    @Override
    public final void o(View view) {
        this.o.setContentView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override
    public final void p(WindowManager.LayoutParams layoutParams, boolean z) {
        float f;
        ze zeVar = this.o;
        float f2 = 0.0f;
        if (zeVar.Q0) {
            f = zeVar.R0;
        } else {
            f = 0.0f;
        }
        se seVar = this.k;
        seVar.a = so2.p(-16777216, (int) (255.0f * f));
        seVar.invalidate();
        layoutParams.width = -1;
        layoutParams.height = -1;
        int i = layoutParams.flags & (-3);
        layoutParams.flags = i;
        if (!z) {
            f2 = f;
        }
        layoutParams.dimAmount = f2;
        layoutParams.flags = (-2147483392) | i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            layoutParams.flags = i | (-2147417856);
        }
        nm.m(layoutParams);
        if (i2 >= 30) {
            tta.e(layoutParams);
        }
        zeVar.b1.getLayoutParams().width = zeVar.e();
        if (z) {
            this.i = true;
            layoutParams.windowAnimations = 2131755178;
        }
    }

    @Override
    public final void q() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = this.k.b;
        x0 x0Var = new x0(this, r1, (byte) 2);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat.addUpdateListener(new f0(x0Var, (byte) 6));
        ofFloat.setDuration(220L).setInterpolator(i63.g);
        this.n = ofFloat;
        ValueAnimator[] valueAnimatorArr = {ofFloat};
        ofFloat.start();
    }
}
