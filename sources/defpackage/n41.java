package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public class n41 {
    public static n41 x;
    public int a;
    public int b;
    public b31 c;
    public xxa d;
    public final s31 e;
    public final e31 f;
    public final e g;
    public final FrameLayout h;
    public final Runnable i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public k31 q;
    public r31 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public n41(e eVar, FrameLayout frameLayout, s31 s31Var, int i) {
        this.i = new d31(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = s31Var;
        this.o = !(s31Var instanceof t31);
        this.f = new e31(this, s31Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, k31 k31Var) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, k31Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        n41 n41Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View childAt = frameLayout.getChildAt(i);
                if (childAt instanceof s31) {
                    n41Var = ((s31) childAt).bulletin;
                    break;
                }
                i++;
            } else {
                n41Var = null;
                break;
            }
        }
        if (n41Var != null) {
            n41Var.c(0L, gj7.g1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        n41 n41Var = x;
        if (n41Var != null) {
            n41Var.b();
        }
    }

    public static n41 f(FrameLayout frameLayout, s31 s31Var, int i) {
        if (frameLayout == null) {
            return new n41();
        }
        return new n41(null, frameLayout, s31Var, i);
    }

    public static n41 g(e eVar, s31 s31Var, int i) {
        if (eVar == null) {
            return new n41();
        }
        if (eVar instanceof yv1) {
            mp4 mp4Var = s31.IN_OUT_OFFSET_Y;
            s31Var.e(-2, 1);
        } else if (eVar instanceof zm3) {
            mp4 mp4Var2 = s31.IN_OUT_OFFSET_Y;
            s31Var.e(-1, 0);
        }
        return new n41(eVar, eVar.getBulletinLayoutContainer(), s31Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, null);
        }
    }

    public final void b() {
        c(0L, gj7.g1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        s31 s31Var = this.e;
        if (s31Var != null && this.m) {
            this.m = false;
            if (x == this) {
                x = null;
            }
            WeakHashMap weakHashMap = fef.a;
            if (s31Var.isLaidOut() || this.u) {
                s31Var.removeCallbacks(this.i);
                if (z) {
                    s31Var.transitionRunningExit = true;
                    s31Var.delegate = this.q;
                    s31Var.invalidate();
                    if (j >= 0 && !this.l) {
                        ?? obj = new Object();
                        obj.a = j;
                        this.r = obj;
                    } else if (s31Var != null && this.r == null) {
                        this.r = s31Var.createTransition();
                    }
                    r31 r31Var = this.r;
                    Objects.requireNonNull(s31Var);
                    r31Var.I(s31Var, new c31(s31Var, (byte) 0), new d31(this, (byte) 0), new px(this, (byte) 2));
                    return;
                }
            }
            k31 k31Var = this.q;
            if (k31Var != null && !s31Var.top) {
                k31Var.b(0.0f);
                this.q.c(this);
            }
            s31Var.onExitTransitionStart();
            s31Var.onExitTransitionEnd();
            s31Var.onHide();
            if (this.h != null) {
                nm.h3(new d31(this, (byte) 1));
            }
            s31Var.onDetach();
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        s31 s31Var;
        if (z && this.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n != z2 && (s31Var = this.e) != null) {
            this.n = z2;
            Runnable runnable = this.i;
            if (z2) {
                int i = this.j;
                if (i >= 0) {
                    s31Var.postDelayed(runnable, i);
                    return;
                }
                return;
            }
            s31Var.removeCallbacks(runnable);
        }
    }

    public n41 j() {
        k(false);
        return this;
    }

    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (!this.m && (frameLayout = this.h) != 0) {
            this.m = true;
            s31 s31Var = this.e;
            s31Var.setTop(z);
            CharSequence accessibilityText = s31Var.getAccessibilityText();
            if (accessibilityText != null) {
                nm.k2(accessibilityText);
            }
            ViewParent parent = s31Var.getParent();
            e31 e31Var = this.f;
            if (parent == e31Var) {
                n41 n41Var = x;
                if (n41Var != null) {
                    n41Var.b();
                }
                x = this;
                s31Var.onAttach(this);
                ?? r2 = new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9;
                        n41 n41Var2 = n41.this;
                        k31 k31Var = n41Var2.q;
                        if ((k31Var == null || k31Var.a()) && !z) {
                            k31 k31Var2 = n41Var2.q;
                            if (k31Var2 != null) {
                                i9 = k31Var2.e(n41Var2.a);
                            } else {
                                i9 = 0;
                            }
                            int i10 = n41Var2.p;
                            if (i10 != i9) {
                                xxa xxaVar = n41Var2.d;
                                if (xxaVar != null && xxaVar.f) {
                                    xxaVar.m.i = i9;
                                } else {
                                    xxa xxaVar2 = new xxa(new op4(i10));
                                    yxa yxaVar = new yxa();
                                    yxaVar.i = i9;
                                    yxaVar.b(900.0f);
                                    yxaVar.a(1.0f);
                                    xxaVar2.m = yxaVar;
                                    n41Var2.d = xxaVar2;
                                    xxaVar2.b(new j30(n41Var2, (byte) 1));
                                    n41Var2.d.a(new yx0(n41Var2, (byte) 1));
                                }
                                n41Var2.d.h();
                            }
                        }
                    }
                };
                this.c = r2;
                frameLayout.addOnLayoutChangeListener(r2);
                s31Var.addOnLayoutChangeListener(new f31(this, z));
                if (!this.u) {
                    s31Var.addOnAttachStateChangeListener(new ge(this, (byte) 4));
                }
                frameLayout.addView(e31Var);
                return;
            }
            vce.b("Layout has incorrect parent");
        }
    }

    public final void l() {
        s31 s31Var = this.e;
        if (s31Var != null) {
            s31Var.updatePosition();
        }
    }

    public n41() {
        this.i = new d31(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
