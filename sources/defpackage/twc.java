package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
public final class twc extends cd9 {
    public wa a;
    public wa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final xwc j;
    public final y62 b = new y62(this);
    public final hqc i = new hqc(this, (byte) 13);

    public twc(xwc xwcVar) {
        this.j = xwcVar;
    }

    public static int d(u86 u86Var, int i) {
        View m = u86Var.m(i);
        if (m != null) {
            return new int[]{0, zc9.y(m) - u86Var.E()}[1];
        }
        if (i < u86Var.K0()) {
            return -1073741824;
        }
        return 1073741823;
    }

    @Override
    public final boolean a(int i, int i2) {
        int minFlingVelocity;
        int i3;
        int i4;
        boolean z = this.f;
        if (z) {
            if (z) {
                this.d = true;
            }
            zc9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof u86))) {
                lta ltaVar = new lta(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= ol.M(600.0f)) {
                    xwc xwcVar = this.j;
                    if (xwcVar.t0()) {
                        if (i2 > 0) {
                            i4 = 1;
                        } else {
                            i4 = -1;
                        }
                        pfc r0 = xwcVar.r0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || r0 == null || !r0.canScrollVertically(-1))) {
                            int[] h = h(layoutManager);
                            if (i4 > 0) {
                                int length = h.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    i3 = h[i5];
                                    if (d((u86) layoutManager, i3) > ol.M(2.0f)) {
                                        break;
                                    }
                                }
                            } else {
                                for (int length2 = h.length - 1; length2 >= 0; length2--) {
                                    if (d((u86) layoutManager, h[length2]) < (-ol.M(2.0f))) {
                                        i3 = h[length2];
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                i3 = -1;
                if (i3 != -1) {
                    ltaVar.a = i3;
                    layoutManager.v0(ltaVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(wa waVar) {
        wa waVar2 = this.c;
        if (waVar2 != null) {
            waVar2.removeCallbacks(this.i);
        }
        this.c = waVar;
        wa waVar3 = this.a;
        if (waVar3 != waVar) {
            y62 y62Var = this.b;
            if (waVar3 != null) {
                waVar3.u0(y62Var);
                this.a.setOnFlingListener(null);
            }
            this.a = waVar;
            if (waVar != null) {
                if (waVar.getOnFlingListener() == null) {
                    this.a.j(y62Var);
                    this.a.setOnFlingListener(this);
                    new Scroller(this.a.getContext(), new DecelerateInterpolator());
                    g();
                    return;
                }
                jnb.g("An instance of OnFlingListener already set.");
            }
        }
    }

    public final void c() {
        this.e = false;
        this.f = false;
        this.d = false;
        wa waVar = this.c;
        if (waVar != null) {
            waVar.removeCallbacks(this.i);
        }
    }

    public final View e(zc9 zc9Var) {
        wa waVar;
        xwc xwcVar;
        pfc r0;
        int abs;
        View view = null;
        if (!this.e && (waVar = this.c) != null && waVar.getScrollState() == 0 && (((r0 = (xwcVar = this.j).r0()) == null || r0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (xwcVar.t0()) {
                int i = Integer.MAX_VALUE;
                for (int i2 : h(zc9Var)) {
                    View m = zc9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, zc9.y(m) - zc9Var.E()}[1])) < i) {
                        view = m;
                        i = abs;
                    }
                }
            }
        }
        return view;
    }

    public final void f(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            c();
            this.e = true;
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
        } else if (actionMasked == 3) {
            c();
        } else if (actionMasked == 2 || actionMasked == 1) {
            float abs = Math.abs(motionEvent.getX() - this.g);
            float abs2 = Math.abs(motionEvent.getY() - this.h);
            if (abs2 > ViewConfiguration.get(this.c.getContext()).getScaledTouchSlop() && abs2 > abs * 1.5f) {
                z = true;
            } else {
                z = false;
            }
            this.f = z;
            if (!z) {
                this.d = false;
            }
            if (actionMasked == 1) {
                this.e = false;
            }
        }
    }

    public final void g() {
        zc9 layoutManager;
        View e;
        wa waVar = this.a;
        if (waVar != null && (layoutManager = waVar.getLayoutManager()) != null && (e = e(layoutManager)) != null) {
            int[] iArr = {0, zc9.y(e) - layoutManager.E()};
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.a.A0(i, iArr[1], null);
        }
    }

    public final int[] h(zc9 zc9Var) {
        wa waVar;
        int A = zc9Var.A() - 1;
        xwc xwcVar = this.j;
        int i = -1;
        if (xwcVar.d0 && xwcVar.c0 != null && (waVar = this.c) != null && waVar.g3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.g3.E.size()) {
                    bec G = this.c.g3.G(i2);
                    if (G != null && G.c == xwcVar.c0) {
                        i = i2;
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
        }
        if (i > 0 && i < A) {
            return new int[]{0, i, A};
        }
        return new int[]{0, A};
    }
}
