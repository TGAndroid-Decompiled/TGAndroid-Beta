package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
public final class dzc extends nf9 {
    public ya a;
    public ya c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final hzc j;
    public final e72 b = new e72(this);
    public final jnc i = new jnc(this, (byte) 23);

    public dzc(hzc hzcVar) {
        this.j = hzcVar;
    }

    public static int d(pa6 pa6Var, int i) {
        View m = pa6Var.m(i);
        if (m != null) {
            return new int[]{0, kf9.y(m) - pa6Var.E()}[1];
        }
        if (i < pa6Var.K0()) {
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
            kf9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof pa6))) {
                xva xvaVar = new xva(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= am.M(600.0f)) {
                    hzc hzcVar = this.j;
                    if (hzcVar.u0()) {
                        if (i2 > 0) {
                            i4 = 1;
                        } else {
                            i4 = -1;
                        }
                        whc s0 = hzcVar.s0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || s0 == null || !s0.canScrollVertically(-1))) {
                            int[] h = h(layoutManager);
                            if (i4 > 0) {
                                int length = h.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    i3 = h[i5];
                                    if (d((pa6) layoutManager, i3) > am.M(2.0f)) {
                                        break;
                                    }
                                }
                            } else {
                                for (int length2 = h.length - 1; length2 >= 0; length2--) {
                                    if (d((pa6) layoutManager, h[length2]) < (-am.M(2.0f))) {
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
                    xvaVar.a = i3;
                    layoutManager.v0(xvaVar);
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
            e72 e72Var = this.b;
            if (yaVar3 != null) {
                yaVar3.u0(e72Var);
                this.a.setOnFlingListener(null);
            }
            this.a = yaVar;
            if (yaVar != null) {
                if (yaVar.getOnFlingListener() == null) {
                    this.a.j(e72Var);
                    this.a.setOnFlingListener(this);
                    new Scroller(this.a.getContext(), new DecelerateInterpolator());
                    g();
                    return;
                }
                xpb.d("An instance of OnFlingListener already set.");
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

    public final View e(kf9 kf9Var) {
        ya yaVar;
        hzc hzcVar;
        whc s0;
        int abs;
        View view = null;
        if (!this.e && (yaVar = this.c) != null && yaVar.getScrollState() == 0 && (((s0 = (hzcVar = this.j).s0()) == null || s0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (hzcVar.u0()) {
                int i = Integer.MAX_VALUE;
                for (int i2 : h(kf9Var)) {
                    View m = kf9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, kf9.y(m) - kf9Var.E()}[1])) < i) {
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
        kf9 layoutManager;
        View e;
        ya yaVar = this.a;
        if (yaVar != null && (layoutManager = yaVar.getLayoutManager()) != null && (e = e(layoutManager)) != null) {
            int[] iArr = {0, kf9.y(e) - layoutManager.E()};
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.a.A0(i, iArr[1], null);
        }
    }

    public final int[] h(kf9 kf9Var) {
        ya yaVar;
        int A = kf9Var.A() - 1;
        hzc hzcVar = this.j;
        int i = -1;
        if (hzcVar.d0 && hzcVar.c0 != null && (yaVar = this.c) != null && yaVar.h3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.h3.E.size()) {
                    ggc G = this.c.h3.G(i2);
                    if (G != null && G.c == hzcVar.c0) {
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
