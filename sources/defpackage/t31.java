package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public class t31 {
    public static t31 x;
    public int a;
    public int b;
    public g21 c;
    public mva d;
    public final x21 e;
    public final j21 f;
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
    public p21 q;
    public w21 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public t31(e eVar, FrameLayout frameLayout, x21 x21Var, int i) {
        this.i = new i21(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = x21Var;
        this.o = !(x21Var instanceof y21);
        this.f = new j21(this, x21Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, p21 p21Var) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, p21Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        t31 t31Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View childAt = frameLayout.getChildAt(i);
                if (childAt instanceof x21) {
                    t31Var = ((x21) childAt).bulletin;
                    break;
                }
                i++;
            } else {
                t31Var = null;
                break;
            }
        }
        if (t31Var != null) {
            t31Var.c(0L, yg7.e1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        t31 t31Var = x;
        if (t31Var != null) {
            t31Var.b();
        }
    }

    public static t31 f(FrameLayout frameLayout, x21 x21Var, int i) {
        if (frameLayout == null) {
            return new t31();
        }
        return new t31(null, frameLayout, x21Var, i);
    }

    public static t31 g(e eVar, x21 x21Var, int i) {
        if (eVar == null) {
            return new t31();
        }
        if (eVar instanceof bw1) {
            mn4 mn4Var = x21.IN_OUT_OFFSET_Y;
            x21Var.e(-2, 1);
        } else if (eVar instanceof rl3) {
            mn4 mn4Var2 = x21.IN_OUT_OFFSET_Y;
            x21Var.e(-1, 0);
        }
        return new t31(eVar, eVar.getBulletinLayoutContainer(), x21Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, null);
        }
    }

    public final void b() {
        c(0L, yg7.e1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        x21 x21Var = this.e;
        if (x21Var != null && this.m) {
            this.m = false;
            if (x == this) {
                x = null;
            }
            WeakHashMap weakHashMap = jnc.a;
            if (x21Var.isLaidOut() || this.u) {
                x21Var.removeCallbacks(this.i);
                if (z) {
                    x21Var.transitionRunningExit = true;
                    x21Var.delegate = this.q;
                    x21Var.invalidate();
                    if (j >= 0 && !this.l) {
                        ?? obj = new Object();
                        obj.a = j;
                        this.r = obj;
                    } else if (x21Var != null && this.r == null) {
                        this.r = x21Var.createTransition();
                    }
                    w21 w21Var = this.r;
                    Objects.requireNonNull(x21Var);
                    w21Var.q(x21Var, new h21(x21Var, (byte) 0), new i21(this, (byte) 0), new sw(this, (byte) 2));
                    return;
                }
            }
            p21 p21Var = this.q;
            if (p21Var != null && !x21Var.top) {
                p21Var.b(0.0f);
                this.q.c(this);
            }
            x21Var.onExitTransitionStart();
            x21Var.onExitTransitionEnd();
            x21Var.onHide();
            if (this.h != null) {
                ol.d3(new i21(this, (byte) 1));
            }
            x21Var.onDetach();
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        x21 x21Var;
        if (z && this.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n != z2 && (x21Var = this.e) != null) {
            this.n = z2;
            Runnable runnable = this.i;
            if (z2) {
                int i = this.j;
                if (i >= 0) {
                    x21Var.postDelayed(runnable, i);
                    return;
                }
                return;
            }
            x21Var.removeCallbacks(runnable);
        }
    }

    public t31 j() {
        k(false);
        return this;
    }

    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (!this.m && (frameLayout = this.h) != 0) {
            this.m = true;
            x21 x21Var = this.e;
            x21Var.setTop(z);
            CharSequence accessibilityText = x21Var.getAccessibilityText();
            if (accessibilityText != null) {
                ol.h2(accessibilityText);
            }
            ViewParent parent = x21Var.getParent();
            j21 j21Var = this.f;
            if (parent == j21Var) {
                t31 t31Var = x;
                if (t31Var != null) {
                    t31Var.b();
                }
                x = this;
                x21Var.onAttach(this);
                ?? r2 = new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9;
                        t31 t31Var2 = t31.this;
                        p21 p21Var = t31Var2.q;
                        if ((p21Var == null || p21Var.a()) && !z) {
                            p21 p21Var2 = t31Var2.q;
                            if (p21Var2 != null) {
                                i9 = p21Var2.e(t31Var2.a);
                            } else {
                                i9 = 0;
                            }
                            int i10 = t31Var2.p;
                            if (i10 != i9) {
                                mva mvaVar = t31Var2.d;
                                if (mvaVar != null && mvaVar.f) {
                                    mvaVar.m.i = i9;
                                } else {
                                    mva mvaVar2 = new mva(new on4(i10));
                                    nva nvaVar = new nva();
                                    nvaVar.i = i9;
                                    nvaVar.b(900.0f);
                                    nvaVar.a(1.0f);
                                    mvaVar2.m = nvaVar;
                                    t31Var2.d = mvaVar2;
                                    mvaVar2.b(new f20(t31Var2, (byte) 1));
                                    t31Var2.d.a(new fx0(t31Var2, (byte) 1));
                                }
                                t31Var2.d.h();
                            }
                        }
                    }
                };
                this.c = r2;
                frameLayout.addOnLayoutChangeListener(r2);
                x21Var.addOnLayoutChangeListener(new k21(this, z));
                if (!this.u) {
                    x21Var.addOnAttachStateChangeListener(new ed(this, (byte) 4));
                }
                frameLayout.addView(j21Var);
                return;
            }
            jnb.g("Layout has incorrect parent");
        }
    }

    public final void l() {
        x21 x21Var = this.e;
        if (x21Var != null) {
            x21Var.updatePosition();
        }
    }

    public t31() {
        this.i = new i21(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
