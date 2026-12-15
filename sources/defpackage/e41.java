package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public class e41 {
    public static e41 x;
    public int a;
    public int b;
    public r21 c;
    public nza d;
    public final i31 e;
    public final u21 f;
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
    public a31 q;
    public h31 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public e41(e eVar, FrameLayout frameLayout, i31 i31Var, int i) {
        this.i = new t21(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = i31Var;
        this.o = !(i31Var instanceof j31);
        this.f = new u21(this, i31Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, a31 a31Var) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, a31Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        e41 e41Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View childAt = frameLayout.getChildAt(i);
                if (childAt instanceof i31) {
                    e41Var = ((i31) childAt).bulletin;
                    break;
                }
                i++;
            } else {
                e41Var = null;
                break;
            }
        }
        if (e41Var != null) {
            e41Var.c(0L, mj7.e1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        e41 e41Var = x;
        if (e41Var != null) {
            e41Var.b();
        }
    }

    public static e41 f(FrameLayout frameLayout, i31 i31Var, int i) {
        if (frameLayout == null) {
            return new e41();
        }
        return new e41(null, frameLayout, i31Var, i);
    }

    public static e41 g(e eVar, i31 i31Var, int i) {
        if (eVar == null) {
            return new e41();
        }
        if (eVar instanceof gw1) {
            to4 to4Var = i31.IN_OUT_OFFSET_Y;
            i31Var.e(-2, 1);
        } else if (eVar instanceof om3) {
            to4 to4Var2 = i31.IN_OUT_OFFSET_Y;
            i31Var.e(-1, 0);
        }
        return new e41(eVar, eVar.getBulletinLayoutContainer(), i31Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, null);
        }
    }

    public final void b() {
        c(0L, mj7.e1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        i31 i31Var = this.e;
        if (i31Var != null && this.m) {
            this.m = false;
            if (x == this) {
                x = null;
            }
            WeakHashMap weakHashMap = trc.a;
            if (i31Var.isLaidOut() || this.u) {
                i31Var.removeCallbacks(this.i);
                if (z) {
                    i31Var.transitionRunningExit = true;
                    i31Var.delegate = this.q;
                    i31Var.invalidate();
                    if (j >= 0 && !this.l) {
                        ?? obj = new Object();
                        obj.a = j;
                        this.r = obj;
                    } else if (i31Var != null && this.r == null) {
                        this.r = i31Var.createTransition();
                    }
                    h31 h31Var = this.r;
                    Objects.requireNonNull(i31Var);
                    h31Var.o(i31Var, new s21(i31Var, (byte) 0), new t21(this, (byte) 0), new dx(this, (byte) 2));
                    return;
                }
            }
            a31 a31Var = this.q;
            if (a31Var != null && !i31Var.top) {
                a31Var.b(0.0f);
                this.q.c(this);
            }
            i31Var.onExitTransitionStart();
            i31Var.onExitTransitionEnd();
            i31Var.onHide();
            if (this.h != null) {
                bm.f3(new t21(this, (byte) 1));
            }
            i31Var.onDetach();
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        i31 i31Var;
        if (z && this.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n != z2 && (i31Var = this.e) != null) {
            this.n = z2;
            Runnable runnable = this.i;
            if (z2) {
                int i = this.j;
                if (i >= 0) {
                    i31Var.postDelayed(runnable, i);
                    return;
                }
                return;
            }
            i31Var.removeCallbacks(runnable);
        }
    }

    public e41 j() {
        k(false);
        return this;
    }

    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (!this.m && (frameLayout = this.h) != 0) {
            this.m = true;
            i31 i31Var = this.e;
            i31Var.setTop(z);
            CharSequence accessibilityText = i31Var.getAccessibilityText();
            if (accessibilityText != null) {
                bm.j2(accessibilityText);
            }
            ViewParent parent = i31Var.getParent();
            u21 u21Var = this.f;
            if (parent == u21Var) {
                e41 e41Var = x;
                if (e41Var != null) {
                    e41Var.b();
                }
                x = this;
                i31Var.onAttach(this);
                ?? r2 = new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9;
                        e41 e41Var2 = e41.this;
                        a31 a31Var = e41Var2.q;
                        if ((a31Var == null || a31Var.a()) && !z) {
                            a31 a31Var2 = e41Var2.q;
                            if (a31Var2 != null) {
                                i9 = a31Var2.e(e41Var2.a);
                            } else {
                                i9 = 0;
                            }
                            int i10 = e41Var2.p;
                            if (i10 != i9) {
                                nza nzaVar = e41Var2.d;
                                if (nzaVar != null && nzaVar.f) {
                                    nzaVar.m.i = i9;
                                } else {
                                    nza nzaVar2 = new nza(new vo4(i10));
                                    oza ozaVar = new oza();
                                    ozaVar.i = i9;
                                    ozaVar.b(900.0f);
                                    ozaVar.a(1.0f);
                                    nzaVar2.m = ozaVar;
                                    e41Var2.d = nzaVar2;
                                    nzaVar2.b(new p20(e41Var2, (byte) 1));
                                    e41Var2.d.a(new qx0(e41Var2, (byte) 1));
                                }
                                e41Var2.d.h();
                            }
                        }
                    }
                };
                this.c = r2;
                frameLayout.addOnLayoutChangeListener(r2);
                i31Var.addOnLayoutChangeListener(new v21(this, z));
                if (!this.u) {
                    i31Var.addOnAttachStateChangeListener(new id(this, (byte) 4));
                }
                frameLayout.addView(u21Var);
                return;
            }
            trb.b("Layout has incorrect parent");
        }
    }

    public final void l() {
        i31 i31Var = this.e;
        if (i31Var != null) {
            i31Var.updatePosition();
        }
    }

    public e41() {
        this.i = new t21(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
