package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public class u51 {
    public static u51 x;
    public int a;
    public int b;
    public h41 c;
    public h8b d;
    public final y41 e;
    public final k41 f;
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
    public q41 q;
    public x41 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public u51(e eVar, FrameLayout frameLayout, y41 y41Var, int i) {
        this.i = new j41(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = y41Var;
        this.o = !(y41Var instanceof z41);
        this.f = new k41(this, y41Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, q41 q41Var) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, q41Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        u51 u51Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View childAt = frameLayout.getChildAt(i);
                if (childAt instanceof y41) {
                    u51Var = ((y41) childAt).bulletin;
                    break;
                }
                i++;
            } else {
                u51Var = null;
                break;
            }
        }
        if (u51Var != null) {
            u51Var.c(0L, cq7.g1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        u51 u51Var = x;
        if (u51Var != null) {
            u51Var.b();
        }
    }

    public static u51 f(FrameLayout frameLayout, y41 y41Var, int i) {
        if (frameLayout == null) {
            return new u51();
        }
        return new u51(null, frameLayout, y41Var, i);
    }

    public static u51 g(e eVar, y41 y41Var, int i) {
        if (eVar == null) {
            return new u51();
        }
        if (eVar instanceof wx1) {
            pt4 pt4Var = y41.IN_OUT_OFFSET_Y;
            y41Var.e(-2, 1);
        } else if (eVar instanceof eq3) {
            pt4 pt4Var2 = y41.IN_OUT_OFFSET_Y;
            y41Var.e(-1, 0);
        }
        return new u51(eVar, eVar.getBulletinLayoutContainer(), y41Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, null);
        }
    }

    public final void b() {
        c(0L, cq7.g1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        y41 y41Var = this.e;
        if (y41Var != null && this.m) {
            this.m = false;
            if (x == this) {
                x = null;
            }
            WeakHashMap weakHashMap = b3d.a;
            if (y41Var.isLaidOut() || this.u) {
                y41Var.removeCallbacks(this.i);
                if (z) {
                    y41Var.transitionRunningExit = true;
                    y41Var.delegate = this.q;
                    y41Var.invalidate();
                    if (j >= 0 && !this.l) {
                        ?? obj = new Object();
                        obj.a = j;
                        this.r = obj;
                    } else if (y41Var != null && this.r == null) {
                        this.r = y41Var.createTransition();
                    }
                    x41 x41Var = this.r;
                    Objects.requireNonNull(y41Var);
                    x41Var.p(y41Var, new i41(y41Var, (byte) 0), new j41(this, (byte) 0), new gy(this, (byte) 2));
                    return;
                }
            }
            q41 q41Var = this.q;
            if (q41Var != null && !y41Var.top) {
                q41Var.b(0.0f);
                this.q.c(this);
            }
            y41Var.onExitTransitionStart();
            y41Var.onExitTransitionEnd();
            y41Var.onHide();
            if (this.h != null) {
                cn.g3(new j41(this, (byte) 1));
            }
            y41Var.onDetach();
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        y41 y41Var;
        if (z && this.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n != z2 && (y41Var = this.e) != null) {
            this.n = z2;
            Runnable runnable = this.i;
            if (z2) {
                int i = this.j;
                if (i >= 0) {
                    y41Var.postDelayed(runnable, i);
                    return;
                }
                return;
            }
            y41Var.removeCallbacks(runnable);
        }
    }

    public u51 j() {
        k(false);
        return this;
    }

    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (!this.m && (frameLayout = this.h) != 0) {
            this.m = true;
            y41 y41Var = this.e;
            y41Var.setTop(z);
            CharSequence accessibilityText = y41Var.getAccessibilityText();
            if (accessibilityText != null) {
                cn.k2(accessibilityText);
            }
            ViewParent parent = y41Var.getParent();
            k41 k41Var = this.f;
            if (parent == k41Var) {
                u51 u51Var = x;
                if (u51Var != null) {
                    u51Var.b();
                }
                x = this;
                y41Var.onAttach(this);
                ?? r2 = new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9;
                        u51 u51Var2 = u51.this;
                        q41 q41Var = u51Var2.q;
                        if ((q41Var == null || q41Var.a()) && !z) {
                            q41 q41Var2 = u51Var2.q;
                            if (q41Var2 != null) {
                                i9 = q41Var2.e(u51Var2.a);
                            } else {
                                i9 = 0;
                            }
                            int i10 = u51Var2.p;
                            if (i10 != i9) {
                                h8b h8bVar = u51Var2.d;
                                if (h8bVar != null && h8bVar.f) {
                                    h8bVar.m.i = i9;
                                } else {
                                    h8b h8bVar2 = new h8b(new rt4(i10));
                                    i8b i8bVar = new i8b();
                                    i8bVar.i = i9;
                                    i8bVar.b(900.0f);
                                    i8bVar.a(1.0f);
                                    h8bVar2.m = i8bVar;
                                    u51Var2.d = h8bVar2;
                                    h8bVar2.b(new a40(u51Var2, (byte) 1));
                                    u51Var2.d.a(new cz0(u51Var2, (byte) 1));
                                }
                                u51Var2.d.h();
                            }
                        }
                    }
                };
                this.c = r2;
                frameLayout.addOnLayoutChangeListener(r2);
                y41Var.addOnLayoutChangeListener(new l41(this, z));
                if (!this.u) {
                    y41Var.addOnAttachStateChangeListener(new ke(this, (byte) 4));
                }
                frameLayout.addView(k41Var);
                return;
            }
            qac.g("Layout has incorrect parent");
        }
    }

    public final void l() {
        y41 y41Var = this.e;
        if (y41Var != null) {
            y41Var.updatePosition();
        }
    }

    public u51() {
        this.i = new j41(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
