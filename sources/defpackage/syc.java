package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
public final class syc extends se9 {
    public ya a;
    public ya c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final wyc j;
    public final d72 b = new d72(this);
    public final unc i = new unc(this, (byte) 19);

    public syc(wyc wycVar) {
        this.j = wycVar;
    }

    public static int d(l96 l96Var, int i) {
        View m = l96Var.m(i);
        if (m != null) {
            return new int[]{0, pe9.y(m) - l96Var.E()}[1];
        }
        if (i < l96Var.K0()) {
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
            pe9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof l96))) {
                hva hvaVar = new hva(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= ul.M(600.0f)) {
                    wyc wycVar = this.j;
                    if (wycVar.t0()) {
                        if (i2 > 0) {
                            i4 = 1;
                        } else {
                            i4 = -1;
                        }
                        mhc r0 = wycVar.r0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || r0 == null || !r0.canScrollVertically(-1))) {
                            int[] h = h(layoutManager);
                            if (i4 > 0) {
                                int length = h.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    i3 = h[i5];
                                    if (d((l96) layoutManager, i3) > ul.M(2.0f)) {
                                        break;
                                    }
                                }
                            } else {
                                for (int length2 = h.length - 1; length2 >= 0; length2--) {
                                    if (d((l96) layoutManager, h[length2]) < (-ul.M(2.0f))) {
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
                    hvaVar.a = i3;
                    layoutManager.v0(hvaVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(ya yaVar) {
        ya yaVar2 = this.c;
        if (yaVar2 != null) {
            yaVar2.removeCallbacks(this.i);
        }
        this.c = yaVar;
        ya yaVar3 = this.a;
        if (yaVar3 != yaVar) {
            d72 d72Var = this.b;
            if (yaVar3 != null) {
                yaVar3.u0(d72Var);
                this.a.setOnFlingListener(null);
            }
            this.a = yaVar;
            if (yaVar != null) {
                if (yaVar.getOnFlingListener() == null) {
                    this.a.j(d72Var);
                    this.a.setOnFlingListener(this);
                    new Scroller(this.a.getContext(), new DecelerateInterpolator());
                    g();
                    return;
                }
                fpb.c("An instance of OnFlingListener already set.");
            }
        }
    }

    public final void c() {
        this.e = false;
        this.f = false;
        this.d = false;
        ya yaVar = this.c;
        if (yaVar != null) {
            yaVar.removeCallbacks(this.i);
        }
    }

    public final View e(pe9 pe9Var) {
        ya yaVar;
        wyc wycVar;
        mhc r0;
        int abs;
        View view = null;
        if (!this.e && (yaVar = this.c) != null && yaVar.getScrollState() == 0 && (((r0 = (wycVar = this.j).r0()) == null || r0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (wycVar.t0()) {
                int i = Integer.MAX_VALUE;
                for (int i2 : h(pe9Var)) {
                    View m = pe9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, pe9.y(m) - pe9Var.E()}[1])) < i) {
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
        pe9 layoutManager;
        View e;
        ya yaVar = this.a;
        if (yaVar != null && (layoutManager = yaVar.getLayoutManager()) != null && (e = e(layoutManager)) != null) {
            int[] iArr = {0, pe9.y(e) - layoutManager.E()};
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.a.A0(i, iArr[1], null);
        }
    }

    public final int[] h(pe9 pe9Var) {
        ya yaVar;
        int A = pe9Var.A() - 1;
        wyc wycVar = this.j;
        int i = -1;
        if (wycVar.d0 && wycVar.c0 != null && (yaVar = this.c) != null && yaVar.h3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.h3.E.size()) {
                    yfc G = this.c.h3.G(i2);
                    if (G != null && G.c == wycVar.c0) {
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
