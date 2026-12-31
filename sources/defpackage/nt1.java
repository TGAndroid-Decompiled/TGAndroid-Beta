package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class nt1 extends ua9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final ArrayList Q;
    public boolean R;
    public boolean S;
    public final ArrayList T;
    public final wu1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public nt1(wu1 wu1Var, Context context) {
        boolean z;
        this.U = wu1Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.s = -5;
        this.w = -5;
        this.x = -5;
        this.y = -5;
        this.H = -5;
        this.I = -5;
        this.J = -5;
        this.K = -5;
        this.L = -5;
        this.M = -5;
        this.Q = new ArrayList();
        this.T = new ArrayList();
        this.h = context;
        s8d s8dVar = wu1Var.f;
        if (s8dVar != null && s8dVar.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    public final void F(boolean z) {
        wu1 wu1Var = this.U;
        if (iif.w(wu1Var.f)) {
            if (z) {
                wu1Var.Dd = true;
            }
            if (this.M >= 0 && !I()) {
                super.s(this.M);
                N();
            }
        }
    }

    public final ArrayList G() {
        if (this.P) {
            return this.Q;
        }
        if (this.R) {
            return this.T;
        }
        return this.U.R6;
    }

    public final void H(z77 z77Var) {
        wu1 wu1Var = this.U;
        int childCount = wu1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wu1Var.E0.getChildAt(i);
            if (childAt instanceof hc2) {
                hc2 hc2Var = (hc2) childAt;
                if (hc2Var.getMessageObject() == z77Var) {
                    hc2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        wu1 wu1Var = this.U;
        if (iif.x(wu1Var.f) && wu1Var.b() == 0 && !wu1Var.Dd && wu1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        wu1 wu1Var = this.U;
        ArrayList arrayList = wu1Var.R6;
        if (n21.a) {
            qe4.b("notify data set changed fragmentOpened=" + wu1Var.l6);
        }
        if (z && wu1Var.l6) {
            ac9 itemAnimator = wu1Var.E0.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        } else {
            wu1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            z77 z77Var = (z77) arrayList.get(size);
            if (z77Var.l0) {
                size--;
            } else {
                fac facVar = z77Var.k;
                if (facVar != null) {
                    gac gacVar = facVar.action;
                    if ((gacVar instanceof zdc) || (gacVar instanceof oac)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = wu1Var.Z6;
        if ((zArr[0] && (wu1Var.i7 == 0 || zArr[1])) || z2) {
            z3 = ((e) wu1Var).fragmentBeginToShow;
            wu1Var.e5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        z77 messageObject;
        String str;
        if (n21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            dd8.q(str, sb);
        }
        wu1 wu1Var = this.U;
        z2 = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (!z2) {
            jr1Var.setItemAnimator(null);
        } else {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        }
        if (z && wu1Var.F0 != null) {
            ac9 itemAnimator2 = wu1Var.E0.getItemAnimator();
            lr1 lr1Var2 = wu1Var.F0;
            if (itemAnimator2 == lr1Var2) {
                rc9 N = wu1Var.E0.N(i);
                if (N == null) {
                    lr1Var2.getClass();
                } else {
                    lr1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof hc2) && (messageObject = ((hc2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        wu1 wu1Var = this.U;
        ArrayList arrayList = wu1Var.R6;
        if (wu1Var.G0 != null && !this.P && !this.R) {
            int i3 = 0;
            if (!wu1Var.W4 && wu1Var.i8 != null) {
                int childCount = wu1Var.E0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = wu1Var.E0.getChildAt(i4);
                    if (childAt instanceof hc2) {
                        z77 messageObject = ((hc2) childAt).getMessageObject();
                        z77 z77Var = wu1Var.i8;
                        if (messageObject == z77Var) {
                            if (arrayList.indexOf(z77Var) >= 0) {
                                i2 = arrayList.indexOf(wu1Var.i8) + this.N;
                                i3 = wu1Var.r7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                wu1Var.G0.g1(i2, i3);
            }
        }
    }

    public final hc2 M(z77 z77Var, boolean z, boolean z2) {
        ArrayList arrayList;
        wu1 wu1Var = this.U;
        if (z) {
            int childCount = wu1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = wu1Var.E0.getChildAt(i);
                if (childAt instanceof hc2) {
                    hc2 hc2Var = (hc2) childAt;
                    if (hc2Var.getMessageObject() == z77Var && TextUtils.equals(hc2Var.F5, hc2Var.W5.k.post_author)) {
                        hc2Var.P3(z77Var, hc2Var.getCurrentMessagesGroup(), hc2Var.X2(), hc2Var.Y2(), hc2Var.O2(), hc2Var.S2());
                        return hc2Var;
                    }
                }
                i++;
                z77Var = z77Var;
            }
        }
        z77 z77Var2 = z77Var;
        if (this.P) {
            arrayList = this.Q;
        } else if (this.R) {
            arrayList = this.T;
        } else {
            arrayList = wu1Var.R6;
        }
        int indexOf = arrayList.indexOf(z77Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = wu1.ae;
            wu1.ae = i2 + 1;
            z77Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.N + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt1.N():void");
    }

    public final void O() {
        int i = this.r;
        int i2 = this.x;
        int i3 = this.H;
        int i4 = this.s;
        int i5 = this.w;
        int i6 = this.I;
        int i7 = this.J;
        int i8 = this.N;
        int i9 = this.O;
        int i10 = this.K;
        int i11 = this.L;
        int i12 = this.M;
        N();
        if (i == this.r && i2 == this.x && i6 == this.I && i7 == this.J && i8 == this.N && i9 == this.O && i4 == this.s && i5 == this.w && i3 == this.H && i10 == this.K && i11 == this.L && i12 == this.M) {
            return;
        }
        J(false);
    }

    @Override
    public final int b() {
        this.y = -5;
        wu1 wu1Var = this.U;
        bm6 bm6Var = wu1Var.C8;
        if (wu1Var.j6.get(wu1Var.w4, 0) != 0) {
            s8d s8dVar = wu1Var.f;
            if (s8dVar == null || !s8dVar.bot || wu1Var.k4 != 0 || ((bm6Var.m() <= 0 || (((qlb) bm6Var.f(wu1Var.f.id)).description == null && ((qlb) bm6Var.f(wu1Var.f.id)).description_photo == null && ((qlb) bm6Var.f(wu1Var.f.id)).description_document == null)) && !iif.B(wu1Var.f) && !iif.w(wu1Var.f))) {
                return 0;
            }
            this.y = 0;
            return 1;
        }
        return this.r;
    }

    @Override
    public final long c(int i) {
        ArrayList arrayList;
        wu1 wu1Var = this.U;
        if (wu1Var.j6.get(wu1Var.w4, 0) == 0 || i != this.y) {
            if (this.P) {
                arrayList = this.Q;
            } else if (this.R) {
                arrayList = this.T;
            } else {
                arrayList = wu1Var.R6;
            }
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                return ((z77) arrayList.get(i - i2)).m1;
            }
            if (i != this.x && i != this.y) {
                if (i == this.I) {
                    return 2L;
                }
                if (i == this.J) {
                    return 3L;
                }
                if (i == this.s) {
                    return 4L;
                }
                if (i == this.H) {
                    return 6L;
                }
                if (i == this.K) {
                    return 7L;
                }
                if (i == this.L) {
                    return 8L;
                }
                if (i == this.M) {
                    return 9L;
                }
                if (i == this.w) {
                    return 10L;
                }
                return 5L;
            }
            return 1L;
        }
        return 1L;
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList;
        wu1 wu1Var = this.U;
        if (wu1Var.j6.get(wu1Var.w4, 0) != 0 && i == this.y) {
            na2 na2Var = na2.a;
            return 3;
        } else if (i != this.s && i != this.w) {
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                if (this.P) {
                    arrayList = this.Q;
                } else if (this.R) {
                    arrayList = this.T;
                } else {
                    arrayList = wu1Var.R6;
                }
                return na2.c((z77) arrayList.get(i - i2)).ordinal();
            } else if (i == this.x) {
                na2 na2Var2 = na2.a;
                return 3;
            } else if (i == this.H) {
                na2 na2Var3 = na2.a;
                return 6;
            } else if (i != this.L && i != this.K) {
                if (i == this.M) {
                    na2 na2Var4 = na2.a;
                    return 8;
                }
                na2 na2Var5 = na2.a;
                return 4;
            } else {
                na2 na2Var6 = na2.a;
                return 7;
            }
        } else {
            na2 na2Var7 = na2.a;
            return 1;
        }
    }

    @Override
    public final void f() {
        J(false);
    }

    @Override
    public final void g(int i) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item changed " + i);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        if (z && !wu1Var.g1) {
            ac9 itemAnimator = wu1Var.E0.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        } else {
            wu1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item inserted " + i);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item moved" + i + ":" + i2);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item range changed " + i + ":" + i2);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        wu1 wu1Var = this.U;
        ArrayList arrayList = wu1Var.R6;
        if (n21.a) {
            qe4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            z77 z77Var = (z77) arrayList.get(i3 - i4);
            z77 z77Var2 = (z77) arrayList.get((i3 - this.N) - 1);
            if ((wu1Var.e != null && z77Var.d1() == z77Var2.d1()) || (wu1Var.f != null && z77Var.c4() == z77Var2.c4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item range removed" + i + ":" + i2);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (n21.a) {
            qe4.b("notify item removed " + i);
        }
        wu1 wu1Var = this.U;
        z = ((e) wu1Var).fragmentBeginToShow;
        jr1 jr1Var = wu1Var.E0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            ac9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = wu1Var.F0;
            if (itemAnimator != lr1Var) {
                wu1Var.E0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.rc9 r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt1.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        hc2 hc2Var;
        int i2;
        int i3;
        jt1 jt1Var;
        int i4;
        if2 if2Var;
        int i5;
        na2 na2Var = na2.P[i];
        na2 na2Var2 = na2.a;
        wu1 wu1Var = this.U;
        if (na2Var == na2Var2) {
            i5 = ((e) wu1Var).currentAccount;
            hc2 hc2Var2 = new hc2(this.h, i5, true, wu1Var.lb, wu1Var.Na);
            hc2Var2.setResourcesProvider(wu1Var.Na);
            iu1 iu1Var = wu1Var.Fd;
            if (iu1Var == null) {
                iu1Var = new iu1(wu1Var);
                wu1Var.Fd = iu1Var;
            }
            hc2Var2.setDelegate(iu1Var);
            hc2Var2.Jc = wu1Var.Zc;
            hc2Var = hc2Var2;
            if (wu1Var.h == null) {
                hc2Var2.setAllowAssistant(true);
                hc2Var = hc2Var2;
            }
        } else {
            boolean b = na2Var.b();
            Context context = this.h;
            if (b) {
                wl1 y = wl1.y(context, na2Var, true, wu1Var.Na);
                y.setAlwaysVisibleToUser(true);
                y.setInvalidateColors(true);
                y.setDelegate(new ht1(this));
                hc2Var = y;
            } else {
                if (na2Var == na2.c) {
                    if2 if2Var2 = new if2(context, wu1Var.Na);
                    if2Var = if2Var2;
                    if (!oia.B0) {
                        bwe.X(if2Var2.getTextView(), ave.qf, wu1Var.Na);
                        bwe.x(if2Var2.getBackgroundLayout(), if2Var2.getBackgroundLayout().getBackground(), ave.rf, wu1Var.Na, PorterDuff.Mode.MULTIPLY);
                        if2Var = if2Var2;
                    }
                } else {
                    if (na2Var == na2.d) {
                        i4 = ((e) wu1Var).currentAccount;
                        ?? it1Var = new it1(this, context, i4, wu1Var.Na);
                        it1Var.setDelegate(new xc1(this, (byte) 12));
                        jt1Var = it1Var;
                    } else if (na2Var == na2.e) {
                        if2Var = new kb2(context, wu1Var.Na);
                    } else if (na2Var == na2.h) {
                        i3 = ((e) wu1Var).currentAccount;
                        if2Var = new gif(i3, wu1Var.Na, context);
                    } else if (na2Var == na2.n) {
                        if2Var = new wl1(wu1Var.Na, context, false);
                    } else if (na2Var == na2.r) {
                        i2 = ((e) wu1Var).currentAccount;
                        jt1Var = new jt1(this, context, i2, wu1Var.Na);
                    } else if (na2Var == na2.s) {
                        ?? oc2Var = new oc2(context, wu1Var.Na);
                        iu1 iu1Var2 = wu1Var.Fd;
                        if (iu1Var2 == null) {
                            iu1Var2 = new iu1(wu1Var);
                            wu1Var.Fd = iu1Var2;
                        }
                        oc2Var.setDelegate(iu1Var2);
                        if2Var = oc2Var;
                    } else {
                        hc2Var = null;
                    }
                    hc2Var = jt1Var;
                }
                hc2Var = if2Var;
            }
        }
        return zo6.j(hc2Var, hc2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.rc9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt1.y(rc9):void");
    }
}
