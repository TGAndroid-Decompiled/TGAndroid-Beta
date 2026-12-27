package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public class q51 {
    public static q51 x;
    public int a;
    public int b;
    public d41 c;
    public z8b d;
    public final u41 e;
    public final g41 f;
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
    public m41 q;
    public t41 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public q51(e eVar, FrameLayout frameLayout, u41 u41Var, int i) {
        this.i = new f41(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = u41Var;
        this.o = !(u41Var instanceof v41);
        this.f = new g41(this, u41Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, m41 m41Var) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, m41Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        q51 q51Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View childAt = frameLayout.getChildAt(i);
                if (childAt instanceof u41) {
                    q51Var = ((u41) childAt).bulletin;
                    break;
                }
                i++;
            } else {
                q51Var = null;
                break;
            }
        }
        if (q51Var != null) {
            q51Var.c(0L, kq7.g1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        q51 q51Var = x;
        if (q51Var != null) {
            q51Var.b();
        }
    }

    public static q51 f(FrameLayout frameLayout, u41 u41Var, int i) {
        if (frameLayout == null) {
            return new q51();
        }
        return new q51(null, frameLayout, u41Var, i);
    }

    public static q51 g(e eVar, u41 u41Var, int i) {
        if (eVar == null) {
            return new q51();
        }
        if (eVar instanceof rx1) {
            kt4 kt4Var = u41.IN_OUT_OFFSET_Y;
            u41Var.e(-2, 1);
        } else if (eVar instanceof zp3) {
            kt4 kt4Var2 = u41.IN_OUT_OFFSET_Y;
            u41Var.e(-1, 0);
        }
        return new q51(eVar, eVar.getBulletinLayoutContainer(), u41Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, null);
        }
    }

    public final void b() {
        c(0L, kq7.g1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        u41 u41Var = this.e;
        if (u41Var != null && this.m) {
            this.m = false;
            if (x == this) {
                x = null;
            }
            WeakHashMap weakHashMap = sne.a;
            if (u41Var.isLaidOut() || this.u) {
                u41Var.removeCallbacks(this.i);
                if (z) {
                    u41Var.transitionRunningExit = true;
                    u41Var.delegate = this.q;
                    u41Var.invalidate();
                    if (j >= 0 && !this.l) {
                        ?? obj = new Object();
                        obj.a = j;
                        this.r = obj;
                    } else if (u41Var != null && this.r == null) {
                        this.r = u41Var.createTransition();
                    }
                    t41 t41Var = this.r;
                    Objects.requireNonNull(u41Var);
                    t41Var.m(u41Var, new e41(u41Var, (byte) 0), new f41(this, (byte) 0), new ey(this, (byte) 2));
                    return;
                }
            }
            m41 m41Var = this.q;
            if (m41Var != null && !u41Var.top) {
                m41Var.b(0.0f);
                this.q.c(this);
            }
            u41Var.onExitTransitionStart();
            u41Var.onExitTransitionEnd();
            u41Var.onHide();
            if (this.h != null) {
                an.h3(new f41(this, (byte) 1));
            }
            u41Var.onDetach();
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        u41 u41Var;
        if (z && this.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n != z2 && (u41Var = this.e) != null) {
            this.n = z2;
            Runnable runnable = this.i;
            if (z2) {
                int i = this.j;
                if (i >= 0) {
                    u41Var.postDelayed(runnable, i);
                    return;
                }
                return;
            }
            u41Var.removeCallbacks(runnable);
        }
    }

    public q51 j() {
        k(false);
        return this;
    }

    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (!this.m && (frameLayout = this.h) != 0) {
            this.m = true;
            u41 u41Var = this.e;
            u41Var.setTop(z);
            CharSequence accessibilityText = u41Var.getAccessibilityText();
            if (accessibilityText != null) {
                an.k2(accessibilityText);
            }
            ViewParent parent = u41Var.getParent();
            g41 g41Var = this.f;
            if (parent == g41Var) {
                q51 q51Var = x;
                if (q51Var != null) {
                    q51Var.b();
                }
                x = this;
                u41Var.onAttach(this);
                ?? r2 = new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9;
                        q51 q51Var2 = q51.this;
                        m41 m41Var = q51Var2.q;
                        if ((m41Var == null || m41Var.a()) && !z) {
                            m41 m41Var2 = q51Var2.q;
                            if (m41Var2 != null) {
                                i9 = m41Var2.e(q51Var2.a);
                            } else {
                                i9 = 0;
                            }
                            int i10 = q51Var2.p;
                            if (i10 != i9) {
                                z8b z8bVar = q51Var2.d;
                                if (z8bVar != null && z8bVar.f) {
                                    z8bVar.m.i = i9;
                                } else {
                                    z8b z8bVar2 = new z8b(new mt4(i10));
                                    a9b a9bVar = new a9b();
                                    a9bVar.i = i9;
                                    a9bVar.b(900.0f);
                                    a9bVar.a(1.0f);
                                    z8bVar2.m = a9bVar;
                                    q51Var2.d = z8bVar2;
                                    z8bVar2.b(new y30(q51Var2, (byte) 1));
                                    q51Var2.d.a(new yy0(q51Var2, (byte) 1));
                                }
                                q51Var2.d.h();
                            }
                        }
                    }
                };
                this.c = r2;
                frameLayout.addOnLayoutChangeListener(r2);
                u41Var.addOnLayoutChangeListener(new h41(this, z));
                if (!this.u) {
                    u41Var.addOnAttachStateChangeListener(new ke(this, (byte) 4));
                }
                frameLayout.addView(g41Var);
                return;
            }
            dld.b("Layout has incorrect parent");
        }
    }

    public final void l() {
        u41 u41Var = this.e;
        if (u41Var != null) {
            u41Var.updatePosition();
        }
    }

    public q51() {
        this.i = new f41(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
