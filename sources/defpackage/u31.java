package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public class u31 {
    public static u31 x;
    public int a;
    public int b;
    public h21 c;
    public axa d;
    public final y21 e;
    public final k21 f;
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
    public q21 q;
    public x21 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public u31(e eVar, FrameLayout frameLayout, y21 y21Var, int i) {
        this.i = new j21(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = y21Var;
        this.o = !(y21Var instanceof z21);
        this.f = new k21(this, y21Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, q21 q21Var) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, q21Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        u31 u31Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View childAt = frameLayout.getChildAt(i);
                if (childAt instanceof y21) {
                    u31Var = ((y21) childAt).bulletin;
                    break;
                }
                i++;
            } else {
                u31Var = null;
                break;
            }
        }
        if (u31Var != null) {
            u31Var.c(0L, kh7.e1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        u31 u31Var = x;
        if (u31Var != null) {
            u31Var.b();
        }
    }

    public static u31 f(FrameLayout frameLayout, y21 y21Var, int i) {
        if (frameLayout == null) {
            return new u31();
        }
        return new u31(null, frameLayout, y21Var, i);
    }

    public static u31 g(e eVar, y21 y21Var, int i) {
        if (eVar == null) {
            return new u31();
        }
        if (eVar instanceof bw1) {
            xn4 xn4Var = y21.IN_OUT_OFFSET_Y;
            y21Var.e(-2, 1);
        } else if (eVar instanceof rl3) {
            xn4 xn4Var2 = y21.IN_OUT_OFFSET_Y;
            y21Var.e(-1, 0);
        }
        return new u31(eVar, eVar.getBulletinLayoutContainer(), y21Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, null);
        }
    }

    public final void b() {
        c(0L, kh7.e1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        y21 y21Var = this.e;
        if (y21Var != null && this.m) {
            this.m = false;
            if (x == this) {
                x = null;
            }
            WeakHashMap weakHashMap = zoc.a;
            if (y21Var.isLaidOut() || this.u) {
                y21Var.removeCallbacks(this.i);
                if (z) {
                    y21Var.transitionRunningExit = true;
                    y21Var.delegate = this.q;
                    y21Var.invalidate();
                    if (j >= 0 && !this.l) {
                        ?? obj = new Object();
                        obj.a = j;
                        this.r = obj;
                    } else if (y21Var != null && this.r == null) {
                        this.r = y21Var.createTransition();
                    }
                    x21 x21Var = this.r;
                    Objects.requireNonNull(y21Var);
                    x21Var.D(y21Var, new i21(y21Var, (byte) 0), new j21(this, (byte) 0), new tw(this, (byte) 2));
                    return;
                }
            }
            q21 q21Var = this.q;
            if (q21Var != null && !y21Var.top) {
                q21Var.b(0.0f);
                this.q.c(this);
            }
            y21Var.onExitTransitionStart();
            y21Var.onExitTransitionEnd();
            y21Var.onHide();
            if (this.h != null) {
                pl.e3(new j21(this, (byte) 1));
            }
            y21Var.onDetach();
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        y21 y21Var;
        if (z && this.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n != z2 && (y21Var = this.e) != null) {
            this.n = z2;
            Runnable runnable = this.i;
            if (z2) {
                int i = this.j;
                if (i >= 0) {
                    y21Var.postDelayed(runnable, i);
                    return;
                }
                return;
            }
            y21Var.removeCallbacks(runnable);
        }
    }

    public u31 j() {
        k(false);
        return this;
    }

    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (!this.m && (frameLayout = this.h) != 0) {
            this.m = true;
            y21 y21Var = this.e;
            y21Var.setTop(z);
            CharSequence accessibilityText = y21Var.getAccessibilityText();
            if (accessibilityText != null) {
                pl.i2(accessibilityText);
            }
            ViewParent parent = y21Var.getParent();
            k21 k21Var = this.f;
            if (parent == k21Var) {
                u31 u31Var = x;
                if (u31Var != null) {
                    u31Var.b();
                }
                x = this;
                y21Var.onAttach(this);
                ?? r2 = new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9;
                        u31 u31Var2 = u31.this;
                        q21 q21Var = u31Var2.q;
                        if ((q21Var == null || q21Var.a()) && !z) {
                            q21 q21Var2 = u31Var2.q;
                            if (q21Var2 != null) {
                                i9 = q21Var2.e(u31Var2.a);
                            } else {
                                i9 = 0;
                            }
                            int i10 = u31Var2.p;
                            if (i10 != i9) {
                                axa axaVar = u31Var2.d;
                                if (axaVar != null && axaVar.f) {
                                    axaVar.m.i = i9;
                                } else {
                                    axa axaVar2 = new axa(new zn4(i10));
                                    bxa bxaVar = new bxa();
                                    bxaVar.i = i9;
                                    bxaVar.b(900.0f);
                                    bxaVar.a(1.0f);
                                    axaVar2.m = bxaVar;
                                    u31Var2.d = axaVar2;
                                    axaVar2.b(new g20(u31Var2, (byte) 1));
                                    u31Var2.d.a(new gx0(u31Var2, (byte) 1));
                                }
                                u31Var2.d.h();
                            }
                        }
                    }
                };
                this.c = r2;
                frameLayout.addOnLayoutChangeListener(r2);
                y21Var.addOnLayoutChangeListener(new l21(this, z));
                if (!this.u) {
                    y21Var.addOnAttachStateChangeListener(new fd(this, (byte) 4));
                }
                frameLayout.addView(k21Var);
                return;
            }
            xob.c("Layout has incorrect parent");
        }
    }

    public final void l() {
        y21 y21Var = this.e;
        if (y21Var != null) {
            y21Var.updatePosition();
        }
    }

    public u31() {
        this.i = new j21(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
