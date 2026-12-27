package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
public final class kxe extends dp9 {
    public za a;
    public za c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final pxe j;
    public final x82 b = new x82(this);
    public final mre i = new mre(this, (byte) 11);

    public kxe(pxe pxeVar) {
        this.j = pxeVar;
    }

    public static int d(xh6 xh6Var, int i) {
        View m = xh6Var.m(i);
        if (m != null) {
            return new int[]{0, ap9.y(m) - xh6Var.E()}[1];
        }
        if (i < xh6Var.K0()) {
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
            ap9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof xh6))) {
                x6b x6bVar = new x6b(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= an.M(600.0f)) {
                    pxe pxeVar = this.j;
                    if (pxeVar.B0()) {
                        if (i2 > 0) {
                            i4 = 1;
                        } else {
                            i4 = -1;
                        }
                        cee z0 = pxeVar.z0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || z0 == null || !z0.canScrollVertically(-1))) {
                            int[] h = h(layoutManager);
                            if (i4 > 0) {
                                int length = h.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    i3 = h[i5];
                                    if (d((xh6) layoutManager, i3) > an.M(2.0f)) {
                                        break;
                                    }
                                }
                            } else {
                                for (int length2 = h.length - 1; length2 >= 0; length2--) {
                                    if (d((xh6) layoutManager, h[length2]) < (-an.M(2.0f))) {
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
                    x6bVar.a = i3;
                    layoutManager.v0(x6bVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(za zaVar) {
        za zaVar2 = this.c;
        if (zaVar2 != null) {
            zaVar2.removeCallbacks(this.i);
        }
        this.c = zaVar;
        za zaVar3 = this.a;
        if (zaVar3 != zaVar) {
            x82 x82Var = this.b;
            if (zaVar3 != null) {
                zaVar3.w0(x82Var);
                this.a.setOnFlingListener(null);
            }
            this.a = zaVar;
            if (zaVar != null) {
                if (zaVar.getOnFlingListener() == null) {
                    this.a.l(x82Var);
                    this.a.setOnFlingListener(this);
                    new Scroller(this.a.getContext(), new DecelerateInterpolator());
                    g();
                    return;
                }
                dld.b("An instance of OnFlingListener already set.");
            }
        }
    }

    public final void c() {
        this.e = false;
        this.f = false;
        this.d = false;
        za zaVar = this.c;
        if (zaVar != null) {
            zaVar.removeCallbacks(this.i);
        }
    }

    public final View e(ap9 ap9Var) {
        za zaVar;
        pxe pxeVar;
        cee z0;
        int abs;
        View view = null;
        if (!this.e && (zaVar = this.c) != null && zaVar.getScrollState() == 0 && (((z0 = (pxeVar = this.j).z0()) == null || z0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (pxeVar.B0()) {
                int i = Integer.MAX_VALUE;
                for (int i2 : h(ap9Var)) {
                    View m = ap9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, ap9.y(m) - ap9Var.E()}[1])) < i) {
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
        ap9 layoutManager;
        View e;
        za zaVar = this.a;
        if (zaVar != null && (layoutManager = zaVar.getLayoutManager()) != null && (e = e(layoutManager)) != null) {
            int[] iArr = {0, ap9.y(e) - layoutManager.E()};
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.a.C0(i, iArr[1], null);
        }
    }

    public final int[] h(ap9 ap9Var) {
        za zaVar;
        int A = ap9Var.A() - 1;
        pxe pxeVar = this.j;
        int i = -1;
        if (pxeVar.g0 && pxeVar.f0 != null && (zaVar = this.c) != null && zaVar.j3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.j3.H.size()) {
                    lce G = this.c.j3.G(i2);
                    if (G != null && G.c == pxeVar.f0) {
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
