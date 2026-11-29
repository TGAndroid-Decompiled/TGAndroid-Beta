package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public class v31 {
    public static v31 x;
    public int a;
    public int b;
    public i21 c;
    public qsa d;
    public final z21 e;
    public final l21 f;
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
    public r21 q;
    public y21 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public v31(e eVar, FrameLayout frameLayout, z21 z21Var, int i) {
        this.i = new k21(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = z21Var;
        this.o = !(z21Var instanceof a31);
        this.f = new l21(this, z21Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, r21 r21Var) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, r21Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        v31 v31Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View childAt = frameLayout.getChildAt(i);
                if (childAt instanceof z21) {
                    v31Var = ((z21) childAt).bulletin;
                    break;
                }
                i++;
            } else {
                v31Var = null;
                break;
            }
        }
        if (v31Var != null) {
            v31Var.c(0L, ye7.f1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        v31 v31Var = x;
        if (v31Var != null) {
            v31Var.b();
        }
    }

    public static v31 f(FrameLayout frameLayout, z21 z21Var, int i) {
        if (frameLayout == null) {
            return new v31();
        }
        return new v31(null, frameLayout, z21Var, i);
    }

    public static v31 g(e eVar, z21 z21Var, int i) {
        if (eVar == null) {
            return new v31();
        }
        if (eVar instanceof zv1) {
            zl4 zl4Var = z21.IN_OUT_OFFSET_Y;
            z21Var.e(-2, 1);
        } else if (eVar instanceof bl3) {
            zl4 zl4Var2 = z21.IN_OUT_OFFSET_Y;
            z21Var.e(-1, 0);
        }
        return new v31(eVar, eVar.getBulletinLayoutContainer(), z21Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, null);
        }
    }

    public final void b() {
        c(0L, ye7.f1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        z21 z21Var = this.e;
        if (z21Var != null && this.m) {
            this.m = false;
            if (x == this) {
                x = null;
            }
            WeakHashMap weakHashMap = lkc.a;
            if (z21Var.isLaidOut() || this.u) {
                z21Var.removeCallbacks(this.i);
                if (z) {
                    z21Var.transitionRunningExit = true;
                    z21Var.delegate = this.q;
                    z21Var.invalidate();
                    if (j >= 0 && !this.l) {
                        ?? obj = new Object();
                        obj.a = j;
                        this.r = obj;
                    } else if (z21Var != null && this.r == null) {
                        this.r = z21Var.createTransition();
                    }
                    y21 y21Var = this.r;
                    Objects.requireNonNull(z21Var);
                    y21Var.D(z21Var, new j21(z21Var, (byte) 0), new k21(this, (byte) 0), new gx(this, (byte) 2));
                    return;
                }
            }
            r21 r21Var = this.q;
            if (r21Var != null && !z21Var.top) {
                r21Var.b(0.0f);
                this.q.c(this);
            }
            z21Var.onExitTransitionStart();
            z21Var.onExitTransitionEnd();
            z21Var.onHide();
            if (this.h != null) {
                hm.c3(new k21(this, (byte) 1));
            }
            z21Var.onDetach();
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        z21 z21Var;
        if (z && this.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n != z2 && (z21Var = this.e) != null) {
            this.n = z2;
            Runnable runnable = this.i;
            if (z2) {
                int i = this.j;
                if (i >= 0) {
                    z21Var.postDelayed(runnable, i);
                    return;
                }
                return;
            }
            z21Var.removeCallbacks(runnable);
        }
    }

    public v31 j() {
        k(false);
        return this;
    }

    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (!this.m && (frameLayout = this.h) != 0) {
            this.m = true;
            z21 z21Var = this.e;
            z21Var.setTop(z);
            CharSequence accessibilityText = z21Var.getAccessibilityText();
            if (accessibilityText != null) {
                hm.g2(accessibilityText);
            }
            ViewParent parent = z21Var.getParent();
            l21 l21Var = this.f;
            if (parent == l21Var) {
                v31 v31Var = x;
                if (v31Var != null) {
                    v31Var.b();
                }
                x = this;
                z21Var.onAttach(this);
                ?? r2 = new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9;
                        v31 v31Var2 = v31.this;
                        r21 r21Var = v31Var2.q;
                        if ((r21Var == null || r21Var.a()) && !z) {
                            r21 r21Var2 = v31Var2.q;
                            if (r21Var2 != null) {
                                i9 = r21Var2.e(v31Var2.a);
                            } else {
                                i9 = 0;
                            }
                            int i10 = v31Var2.p;
                            if (i10 != i9) {
                                qsa qsaVar = v31Var2.d;
                                if (qsaVar != null && qsaVar.f) {
                                    qsaVar.m.i = i9;
                                } else {
                                    qsa qsaVar2 = new qsa(new bm4(i10));
                                    rsa rsaVar = new rsa();
                                    rsaVar.i = i9;
                                    rsaVar.b(900.0f);
                                    rsaVar.a(1.0f);
                                    qsaVar2.m = rsaVar;
                                    v31Var2.d = qsaVar2;
                                    qsaVar2.b(new h20(v31Var2, (byte) 1));
                                    v31Var2.d.a(new hx0(v31Var2, (byte) 1));
                                }
                                v31Var2.d.h();
                            }
                        }
                    }
                };
                this.c = r2;
                frameLayout.addOnLayoutChangeListener(r2);
                z21Var.addOnLayoutChangeListener(new m21(this, z));
                if (!this.u) {
                    z21Var.addOnAttachStateChangeListener(new xd(this, (byte) 4));
                }
                frameLayout.addView(l21Var);
                return;
            }
            okb.g("Layout has incorrect parent");
        }
    }

    public final void l() {
        z21 z21Var = this.e;
        if (z21Var != null) {
            z21Var.updatePosition();
        }
    }

    public v31() {
        this.i = new k21(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
