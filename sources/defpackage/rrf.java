package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
public final class rrf extends qh9 {
    public xa a;
    public xa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final wrf j;
    public final y62 b = new y62(this);
    public final zff i = new zff(this, (byte) 22);

    public rrf(wrf wrfVar) {
        this.j = wrfVar;
    }

    public static int d(xb6 xb6Var, int i) {
        View m = xb6Var.m(i);
        if (m != null) {
            return new int[]{0, nh9.y(m) - xb6Var.E()}[1];
        }
        if (i < xb6Var.K0()) {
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
            nh9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof xb6))) {
                qxa qxaVar = new qxa(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= nm.M(600.0f)) {
                    wrf wrfVar = this.j;
                    if (wrfVar.B0()) {
                        if (i2 > 0) {
                            i4 = 1;
                        } else {
                            i4 = -1;
                        }
                        l8f z0 = wrfVar.z0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || z0 == null || !z0.canScrollVertically(-1))) {
                            int[] h = h(layoutManager);
                            if (i4 > 0) {
                                int length = h.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    i3 = h[i5];
                                    if (d((xb6) layoutManager, i3) > nm.M(2.0f)) {
                                        break;
                                    }
                                }
                            } else {
                                for (int length2 = h.length - 1; length2 >= 0; length2--) {
                                    if (d((xb6) layoutManager, h[length2]) < (-nm.M(2.0f))) {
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
                    qxaVar.a = i3;
                    layoutManager.v0(qxaVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(xa xaVar) {
        xa xaVar2 = this.c;
        if (xaVar2 != null) {
            xaVar2.removeCallbacks(this.i);
        }
        this.c = xaVar;
        xa xaVar3 = this.a;
        if (xaVar3 != xaVar) {
            y62 y62Var = this.b;
            if (xaVar3 != null) {
                xaVar3.w0(y62Var);
                this.a.setOnFlingListener(null);
            }
            this.a = xaVar;
            if (xaVar != null) {
                if (xaVar.getOnFlingListener() == null) {
                    this.a.l(y62Var);
                    this.a.setOnFlingListener(this);
                    new Scroller(this.a.getContext(), new DecelerateInterpolator());
                    g();
                    return;
                }
                rfe.b("An instance of OnFlingListener already set.");
            }
        }
    }

    public final void c() {
        this.e = false;
        this.f = false;
        this.d = false;
        xa xaVar = this.c;
        if (xaVar != null) {
            xaVar.removeCallbacks(this.i);
        }
    }

    public final View e(nh9 nh9Var) {
        xa xaVar;
        wrf wrfVar;
        l8f z0;
        int abs;
        View view = null;
        if (!this.e && (xaVar = this.c) != null && xaVar.getScrollState() == 0 && (((z0 = (wrfVar = this.j).z0()) == null || z0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (wrfVar.B0()) {
                int i = Integer.MAX_VALUE;
                for (int i2 : h(nh9Var)) {
                    View m = nh9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, nh9.y(m) - nh9Var.E()}[1])) < i) {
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
        nh9 layoutManager;
        View e;
        xa xaVar = this.a;
        if (xaVar != null && (layoutManager = xaVar.getLayoutManager()) != null && (e = e(layoutManager)) != null) {
            int[] iArr = {0, nh9.y(e) - layoutManager.E()};
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.a.C0(i, iArr[1], null);
        }
    }

    public final int[] h(nh9 nh9Var) {
        xa xaVar;
        int A = nh9Var.A() - 1;
        wrf wrfVar = this.j;
        int i = -1;
        if (wrfVar.g0 && wrfVar.f0 != null && (xaVar = this.c) != null && xaVar.j3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.j3.H.size()) {
                    v6f G = this.c.j3.G(i2);
                    if (G != null && G.c == wrfVar.f0) {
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
