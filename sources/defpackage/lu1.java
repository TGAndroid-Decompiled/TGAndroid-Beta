package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lu1 extends fg9 {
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
    public final yv1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public lu1(yv1 yv1Var, Context context) {
        boolean z;
        this.U = yv1Var;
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
        k2d k2dVar = yv1Var.f;
        if (k2dVar != null && k2dVar.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    public final void F(boolean z) {
        yv1 yv1Var = this.U;
        if (faf.w(yv1Var.f)) {
            if (z) {
                yv1Var.Dd = true;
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

    public final void H(dc7 dc7Var) {
        yv1 yv1Var = this.U;
        int childCount = yv1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yv1Var.E0.getChildAt(i);
            if (childAt instanceof pd2) {
                pd2 pd2Var = (pd2) childAt;
                if (pd2Var.getMessageObject() == dc7Var) {
                    pd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        yv1 yv1Var = this.U;
        if (faf.x(yv1Var.f) && yv1Var.b() == 0 && !yv1Var.Dd && yv1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        yv1 yv1Var = this.U;
        ArrayList arrayList = yv1Var.R6;
        if (z21.a) {
            ug4.b("notify data set changed fragmentOpened=" + yv1Var.l6);
        }
        if (z && yv1Var.l6) {
            lh9 itemAnimator = yv1Var.E0.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        } else {
            yv1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            dc7 dc7Var = (dc7) arrayList.get(size);
            if (dc7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = dc7Var.k;
                if (message != null) {
                    aec aecVar = message.action;
                    if ((aecVar instanceof qhc) || (aecVar instanceof gec)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = yv1Var.Z6;
        if ((zArr[0] && (yv1Var.i7 == 0 || zArr[1])) || z2) {
            z3 = ((e) yv1Var).fragmentBeginToShow;
            yv1Var.e5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        dc7 messageObject;
        String str;
        if (z21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            y69.r(str, sb);
        }
        yv1 yv1Var = this.U;
        z2 = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (!z2) {
            es1Var.setItemAnimator(null);
        } else {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        }
        if (z && yv1Var.F0 != null) {
            lh9 itemAnimator2 = yv1Var.E0.getItemAnimator();
            gs1 gs1Var2 = yv1Var.F0;
            if (itemAnimator2 == gs1Var2) {
                ci9 N = yv1Var.E0.N(i);
                if (N == null) {
                    gs1Var2.getClass();
                } else {
                    gs1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof pd2) && (messageObject = ((pd2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        yv1 yv1Var = this.U;
        ArrayList arrayList = yv1Var.R6;
        if (yv1Var.G0 != null && !this.P && !this.R) {
            int i3 = 0;
            if (!yv1Var.W4 && yv1Var.i8 != null) {
                int childCount = yv1Var.E0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = yv1Var.E0.getChildAt(i4);
                    if (childAt instanceof pd2) {
                        dc7 messageObject = ((pd2) childAt).getMessageObject();
                        dc7 dc7Var = yv1Var.i8;
                        if (messageObject == dc7Var) {
                            if (arrayList.indexOf(dc7Var) >= 0) {
                                i2 = arrayList.indexOf(yv1Var.i8) + this.N;
                                i3 = yv1Var.r7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                yv1Var.G0.g1(i2, i3);
            }
        }
    }

    public final pd2 M(dc7 dc7Var, boolean z, boolean z2) {
        ArrayList arrayList;
        yv1 yv1Var = this.U;
        if (z) {
            int childCount = yv1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = yv1Var.E0.getChildAt(i);
                if (childAt instanceof pd2) {
                    pd2 pd2Var = (pd2) childAt;
                    if (pd2Var.getMessageObject() == dc7Var && TextUtils.equals(pd2Var.F5, pd2Var.W5.k.post_author)) {
                        pd2Var.P3(dc7Var, pd2Var.getCurrentMessagesGroup(), pd2Var.X2(), pd2Var.Y2(), pd2Var.O2(), pd2Var.S2());
                        return pd2Var;
                    }
                }
                i++;
                dc7Var = dc7Var;
            }
        }
        dc7 dc7Var2 = dc7Var;
        if (this.P) {
            arrayList = this.Q;
        } else if (this.R) {
            arrayList = this.T;
        } else {
            arrayList = yv1Var.R6;
        }
        int indexOf = arrayList.indexOf(dc7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = yv1.ae;
            yv1.ae = i2 + 1;
            dc7Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.N + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu1.N():void");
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
        yv1 yv1Var = this.U;
        sp6 sp6Var = yv1Var.C8;
        if (yv1Var.j6.get(yv1Var.w4, 0) != 0) {
            k2d k2dVar = yv1Var.f;
            if (k2dVar == null || !k2dVar.bot || yv1Var.k4 != 0 || ((sp6Var.m() <= 0 || (((wsb) sp6Var.f(yv1Var.f.id)).description == null && ((wsb) sp6Var.f(yv1Var.f.id)).description_photo == null && ((wsb) sp6Var.f(yv1Var.f.id)).description_document == null)) && !faf.B(yv1Var.f) && !faf.w(yv1Var.f))) {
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
        yv1 yv1Var = this.U;
        if (yv1Var.j6.get(yv1Var.w4, 0) == 0 || i != this.y) {
            if (this.P) {
                arrayList = this.Q;
            } else if (this.R) {
                arrayList = this.T;
            } else {
                arrayList = yv1Var.R6;
            }
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                return ((dc7) arrayList.get(i - i2)).m1;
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
        yv1 yv1Var = this.U;
        if (yv1Var.j6.get(yv1Var.w4, 0) != 0 && i == this.y) {
            vb2 vb2Var = vb2.a;
            return 3;
        } else if (i != this.s && i != this.w) {
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                if (this.P) {
                    arrayList = this.Q;
                } else if (this.R) {
                    arrayList = this.T;
                } else {
                    arrayList = yv1Var.R6;
                }
                return vb2.c((dc7) arrayList.get(i - i2)).ordinal();
            } else if (i == this.x) {
                vb2 vb2Var2 = vb2.a;
                return 3;
            } else if (i == this.H) {
                vb2 vb2Var3 = vb2.a;
                return 6;
            } else if (i != this.L && i != this.K) {
                if (i == this.M) {
                    vb2 vb2Var4 = vb2.a;
                    return 8;
                }
                vb2 vb2Var5 = vb2.a;
                return 4;
            } else {
                vb2 vb2Var6 = vb2.a;
                return 7;
            }
        } else {
            vb2 vb2Var7 = vb2.a;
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
        if (z21.a) {
            ug4.b("notify item changed " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        if (z && !yv1Var.g1) {
            lh9 itemAnimator = yv1Var.E0.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        } else {
            yv1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item inserted " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item moved" + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item range changed " + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        yv1 yv1Var = this.U;
        ArrayList arrayList = yv1Var.R6;
        if (z21.a) {
            ug4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            dc7 dc7Var = (dc7) arrayList.get(i3 - i4);
            dc7 dc7Var2 = (dc7) arrayList.get((i3 - this.N) - 1);
            if ((yv1Var.e != null && dc7Var.d1() == dc7Var2.d1()) || (yv1Var.f != null && dc7Var.c4() == dc7Var2.c4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item range removed" + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (z21.a) {
            ug4.b("notify item removed " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        es1 es1Var = yv1Var.E0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            lh9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = yv1Var.F0;
            if (itemAnimator != gs1Var) {
                yv1Var.E0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.ci9 r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu1.t(ci9, int):void");
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        pd2 pd2Var;
        int i2;
        int i3;
        hu1 hu1Var;
        int i4;
        vg2 vg2Var;
        int i5;
        vb2 vb2Var = vb2.P[i];
        vb2 vb2Var2 = vb2.a;
        yv1 yv1Var = this.U;
        if (vb2Var == vb2Var2) {
            i5 = ((e) yv1Var).currentAccount;
            pd2 pd2Var2 = new pd2(this.h, i5, true, yv1Var.lb, yv1Var.Na);
            pd2Var2.setResourcesProvider(yv1Var.Na);
            kv1 kv1Var = yv1Var.Fd;
            if (kv1Var == null) {
                kv1Var = new kv1(yv1Var);
                yv1Var.Fd = kv1Var;
            }
            pd2Var2.setDelegate(kv1Var);
            pd2Var2.Jc = yv1Var.Zc;
            pd2Var = pd2Var2;
            if (yv1Var.h == null) {
                pd2Var2.setAllowAssistant(true);
                pd2Var = pd2Var2;
            }
        } else {
            boolean b = vb2Var.b();
            Context context = this.h;
            if (b) {
                pm1 z = pm1.z(context, vb2Var, true, yv1Var.Na);
                z.setAlwaysVisibleToUser(true);
                z.setInvalidateColors(true);
                z.setDelegate(new fu1(this));
                pd2Var = z;
            } else {
                if (vb2Var == vb2.c) {
                    vg2 vg2Var2 = new vg2(context, yv1Var.Na);
                    vg2Var = vg2Var2;
                    if (!apa.B0) {
                        ane.X(vg2Var2.getTextView(), yle.qf, yv1Var.Na);
                        ane.x(vg2Var2.getBackgroundLayout(), vg2Var2.getBackgroundLayout().getBackground(), yle.rf, yv1Var.Na, PorterDuff.Mode.MULTIPLY);
                        vg2Var = vg2Var2;
                    }
                } else {
                    if (vb2Var == vb2.d) {
                        i4 = ((e) yv1Var).currentAccount;
                        ?? gu1Var = new gu1(this, context, i4, yv1Var.Na);
                        gu1Var.setDelegate(new md1(this, (byte) 12));
                        hu1Var = gu1Var;
                    } else if (vb2Var == vb2.e) {
                        vg2Var = new sc2(context, yv1Var.Na);
                    } else if (vb2Var == vb2.h) {
                        i3 = ((e) yv1Var).currentAccount;
                        vg2Var = new baf(i3, yv1Var.Na, context);
                    } else if (vb2Var == vb2.n) {
                        vg2Var = new pm1(yv1Var.Na, context, false);
                    } else if (vb2Var == vb2.r) {
                        i2 = ((e) yv1Var).currentAccount;
                        hu1Var = new hu1(this, context, i2, yv1Var.Na);
                    } else if (vb2Var == vb2.s) {
                        ?? xd2Var = new xd2(context, yv1Var.Na);
                        kv1 kv1Var2 = yv1Var.Fd;
                        if (kv1Var2 == null) {
                            kv1Var2 = new kv1(yv1Var);
                            yv1Var.Fd = kv1Var2;
                        }
                        xd2Var.setDelegate(kv1Var2);
                        vg2Var = xd2Var;
                    } else {
                        pd2Var = null;
                    }
                    pd2Var = hu1Var;
                }
                pd2Var = vg2Var;
            }
        }
        return zt6.i(pd2Var, pd2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.ci9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu1.y(ci9):void");
    }
}
