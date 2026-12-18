package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
public final class rbd extends qn9 {
    public za a;
    public za c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final vbd j;
    public final h82 b = new h82(this);
    public final m6d i = new m6d(this, (byte) 8);

    public rbd(vbd vbdVar) {
        this.j = vbdVar;
    }

    public static int d(ug6 ug6Var, int i) {
        View m = ug6Var.m(i);
        if (m != null) {
            return new int[]{0, nn9.y(m) - ug6Var.E()}[1];
        }
        if (i < ug6Var.K0()) {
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
            nn9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof ug6))) {
                i5b i5bVar = new i5b(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= cm.M(600.0f)) {
                    vbd vbdVar = this.j;
                    if (vbdVar.B0()) {
                        if (i2 > 0) {
                            i4 = 1;
                        } else {
                            i4 = -1;
                        }
                        qsc y0 = vbdVar.y0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || y0 == null || !y0.canScrollVertically(-1))) {
                            int[] h = h(layoutManager);
                            if (i4 > 0) {
                                int length = h.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    i3 = h[i5];
                                    if (d((ug6) layoutManager, i3) > cm.M(2.0f)) {
                                        break;
                                    }
                                }
                            } else {
                                for (int length2 = h.length - 1; length2 >= 0; length2--) {
                                    if (d((ug6) layoutManager, h[length2]) < (-cm.M(2.0f))) {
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
                    i5bVar.a = i3;
                    layoutManager.v0(i5bVar);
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
            h82 h82Var = this.b;
            if (zaVar3 != null) {
                zaVar3.w0(h82Var);
                this.a.setOnFlingListener(null);
            }
            this.a = zaVar;
            if (zaVar != null) {
                if (zaVar.getOnFlingListener() == null) {
                    this.a.l(h82Var);
                    this.a.setOnFlingListener(this);
                    new Scroller(this.a.getContext(), new DecelerateInterpolator());
                    g();
                    return;
                }
                wzb.b("An instance of OnFlingListener already set.");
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

    public final View e(nn9 nn9Var) {
        za zaVar;
        vbd vbdVar;
        qsc y0;
        int abs;
        View view = null;
        if (!this.e && (zaVar = this.c) != null && zaVar.getScrollState() == 0 && (((y0 = (vbdVar = this.j).y0()) == null || y0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (vbdVar.B0()) {
                int i = Integer.MAX_VALUE;
                for (int i2 : h(nn9Var)) {
                    View m = nn9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, nn9.y(m) - nn9Var.E()}[1])) < i) {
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
        nn9 layoutManager;
        View e;
        za zaVar = this.a;
        if (zaVar != null && (layoutManager = zaVar.getLayoutManager()) != null && (e = e(layoutManager)) != null) {
            int[] iArr = {0, nn9.y(e) - layoutManager.E()};
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.a.C0(i, iArr[1], null);
        }
    }

    public final int[] h(nn9 nn9Var) {
        za zaVar;
        int A = nn9Var.A() - 1;
        vbd vbdVar = this.j;
        int i = -1;
        if (vbdVar.g0 && vbdVar.f0 != null && (zaVar = this.c) != null && zaVar.k3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.k3.H.size()) {
                    zqc G = this.c.k3.G(i2);
                    if (G != null && G.c == vbdVar.f0) {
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
