package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public class b41 {
    public static b41 x;
    public int a;
    public int b;
    public o21 c;
    public l1b d;
    public final f31 e;
    public final r21 f;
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
    public x21 q;
    public e31 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public b41(e eVar, FrameLayout frameLayout, f31 f31Var, int i) {
        this.i = new q21(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = f31Var;
        this.o = !(f31Var instanceof g31);
        this.f = new r21(this, f31Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, x21 x21Var) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, x21Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        b41 b41Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View childAt = frameLayout.getChildAt(i);
                if (childAt instanceof f31) {
                    b41Var = ((f31) childAt).bulletin;
                    break;
                }
                i++;
            } else {
                b41Var = null;
                break;
            }
        }
        if (b41Var != null) {
            b41Var.c(0L, pk7.e1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        b41 b41Var = x;
        if (b41Var != null) {
            b41Var.b();
        }
    }

    public static b41 f(FrameLayout frameLayout, f31 f31Var, int i) {
        if (frameLayout == null) {
            return new b41();
        }
        return new b41(null, frameLayout, f31Var, i);
    }

    public static b41 g(e eVar, f31 f31Var, int i) {
        if (eVar == null) {
            return new b41();
        }
        if (eVar instanceof zv1) {
            ro4 ro4Var = f31.IN_OUT_OFFSET_Y;
            f31Var.e(-2, 1);
        } else if (eVar instanceof om3) {
            ro4 ro4Var2 = f31.IN_OUT_OFFSET_Y;
            f31Var.e(-1, 0);
        }
        return new b41(eVar, eVar.getBulletinLayoutContainer(), f31Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, null);
        }
    }

    public final void b() {
        c(0L, pk7.e1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        f31 f31Var = this.e;
        if (f31Var != null && this.m) {
            this.m = false;
            if (x == this) {
                x = null;
            }
            WeakHashMap weakHashMap = cvc.a;
            if (f31Var.isLaidOut() || this.u) {
                f31Var.removeCallbacks(this.i);
                if (z) {
                    f31Var.transitionRunningExit = true;
                    f31Var.delegate = this.q;
                    f31Var.invalidate();
                    if (j >= 0 && !this.l) {
                        ?? obj = new Object();
                        obj.a = j;
                        this.r = obj;
                    } else if (f31Var != null && this.r == null) {
                        this.r = f31Var.createTransition();
                    }
                    e31 e31Var = this.r;
                    Objects.requireNonNull(f31Var);
                    e31Var.m(f31Var, new p21(f31Var, (byte) 0), new q21(this, (byte) 0), new dx(this, (byte) 2));
                    return;
                }
            }
            x21 x21Var = this.q;
            if (x21Var != null && !f31Var.top) {
                x21Var.b(0.0f);
                this.q.c(this);
            }
            f31Var.onExitTransitionStart();
            f31Var.onExitTransitionEnd();
            f31Var.onHide();
            if (this.h != null) {
                bm.g3(new q21(this, (byte) 1));
            }
            f31Var.onDetach();
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        f31 f31Var;
        if (z && this.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n != z2 && (f31Var = this.e) != null) {
            this.n = z2;
            Runnable runnable = this.i;
            if (z2) {
                int i = this.j;
                if (i >= 0) {
                    f31Var.postDelayed(runnable, i);
                    return;
                }
                return;
            }
            f31Var.removeCallbacks(runnable);
        }
    }

    public b41 j() {
        k(false);
        return this;
    }

    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (!this.m && (frameLayout = this.h) != 0) {
            this.m = true;
            f31 f31Var = this.e;
            f31Var.setTop(z);
            CharSequence accessibilityText = f31Var.getAccessibilityText();
            if (accessibilityText != null) {
                bm.k2(accessibilityText);
            }
            ViewParent parent = f31Var.getParent();
            r21 r21Var = this.f;
            if (parent == r21Var) {
                b41 b41Var = x;
                if (b41Var != null) {
                    b41Var.b();
                }
                x = this;
                f31Var.onAttach(this);
                ?? r2 = new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9;
                        b41 b41Var2 = b41.this;
                        x21 x21Var = b41Var2.q;
                        if ((x21Var == null || x21Var.a()) && !z) {
                            x21 x21Var2 = b41Var2.q;
                            if (x21Var2 != null) {
                                i9 = x21Var2.e(b41Var2.a);
                            } else {
                                i9 = 0;
                            }
                            int i10 = b41Var2.p;
                            if (i10 != i9) {
                                l1b l1bVar = b41Var2.d;
                                if (l1bVar != null && l1bVar.f) {
                                    l1bVar.m.i = i9;
                                } else {
                                    l1b l1bVar2 = new l1b(new to4(i10));
                                    m1b m1bVar = new m1b();
                                    m1bVar.i = i9;
                                    m1bVar.b(900.0f);
                                    m1bVar.a(1.0f);
                                    l1bVar2.m = m1bVar;
                                    b41Var2.d = l1bVar2;
                                    l1bVar2.b(new p20(b41Var2, (byte) 1));
                                    b41Var2.d.a(new mx0(b41Var2, (byte) 1));
                                }
                                b41Var2.d.h();
                            }
                        }
                    }
                };
                this.c = r2;
                frameLayout.addOnLayoutChangeListener(r2);
                f31Var.addOnLayoutChangeListener(new s21(this, z));
                if (!this.u) {
                    f31Var.addOnAttachStateChangeListener(new id(this, (byte) 4));
                }
                frameLayout.addView(r21Var);
                return;
            }
            cub.b("Layout has incorrect parent");
        }
    }

    public final void l() {
        f31 f31Var = this.e;
        if (f31Var != null) {
            f31Var.updatePosition();
        }
    }

    public b41() {
        this.i = new q21(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
