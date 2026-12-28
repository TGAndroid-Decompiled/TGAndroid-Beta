package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ku1 extends ne9 {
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

    public ku1(yv1 yv1Var, Context context) {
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
        qzc qzcVar = yv1Var.f;
        if (qzcVar != null && qzcVar.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return false;
    }

    public final void F(boolean z) {
        yv1 yv1Var = this.U;
        if (n6f.w(yv1Var.f)) {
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

    public final void H(xa7 xa7Var) {
        yv1 yv1Var = this.U;
        int childCount = yv1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yv1Var.E0.getChildAt(i);
            if (childAt instanceof od2) {
                od2 od2Var = (od2) childAt;
                if (od2Var.getMessageObject() == xa7Var) {
                    od2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        yv1 yv1Var = this.U;
        if (n6f.x(yv1Var.f) && yv1Var.b() == 0 && !yv1Var.Dd && yv1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        yv1 yv1Var = this.U;
        ArrayList arrayList = yv1Var.R6;
        if (y21.a) {
            tg4.b("notify data set changed fragmentOpened=" + yv1Var.l6);
        }
        if (z && yv1Var.l6) {
            tf9 itemAnimator = yv1Var.E0.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        } else {
            yv1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            tg4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            xa7 xa7Var = (xa7) arrayList.get(size);
            if (xa7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = xa7Var.k;
                if (message != null) {
                    ibc ibcVar = message.action;
                    if ((ibcVar instanceof yec) || (ibcVar instanceof obc)) {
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
        xa7 messageObject;
        String str;
        if (y21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            g59.r(str, sb);
        }
        yv1 yv1Var = this.U;
        z2 = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (!z2) {
            cs1Var.setItemAnimator(null);
        } else {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        }
        if (z && yv1Var.F0 != null) {
            tf9 itemAnimator2 = yv1Var.E0.getItemAnimator();
            es1 es1Var2 = yv1Var.F0;
            if (itemAnimator2 == es1Var2) {
                kg9 N = yv1Var.E0.N(i);
                if (N == null) {
                    es1Var2.getClass();
                } else {
                    es1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof od2) && (messageObject = ((od2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            tg4.g(e, true);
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
                    if (childAt instanceof od2) {
                        xa7 messageObject = ((od2) childAt).getMessageObject();
                        xa7 xa7Var = yv1Var.i8;
                        if (messageObject == xa7Var) {
                            if (arrayList.indexOf(xa7Var) >= 0) {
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

    public final od2 M(xa7 xa7Var, boolean z, boolean z2) {
        ArrayList arrayList;
        yv1 yv1Var = this.U;
        if (z) {
            int childCount = yv1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = yv1Var.E0.getChildAt(i);
                if (childAt instanceof od2) {
                    od2 od2Var = (od2) childAt;
                    if (od2Var.getMessageObject() == xa7Var && TextUtils.equals(od2Var.F5, od2Var.W5.k.post_author)) {
                        od2Var.N3(xa7Var, od2Var.getCurrentMessagesGroup(), od2Var.V2(), od2Var.W2(), od2Var.M2(), od2Var.Q2());
                        return od2Var;
                    }
                }
                i++;
                xa7Var = xa7Var;
            }
        }
        xa7 xa7Var2 = xa7Var;
        if (this.P) {
            arrayList = this.Q;
        } else if (this.R) {
            arrayList = this.T;
        } else {
            arrayList = yv1Var.R6;
        }
        int indexOf = arrayList.indexOf(xa7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = yv1.ae;
            yv1.ae = i2 + 1;
            xa7Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.N + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku1.N():void");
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
        xo6 xo6Var = yv1Var.C8;
        if (yv1Var.j6.get(yv1Var.w4, 0) != 0) {
            qzc qzcVar = yv1Var.f;
            if (qzcVar == null || !qzcVar.bot || yv1Var.k4 != 0 || ((xo6Var.m() <= 0 || (((oqb) xo6Var.f(yv1Var.f.id)).description == null && ((oqb) xo6Var.f(yv1Var.f.id)).description_photo == null && ((oqb) xo6Var.f(yv1Var.f.id)).description_document == null)) && !n6f.B(yv1Var.f) && !n6f.w(yv1Var.f))) {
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
                return ((xa7) arrayList.get(i - i2)).m1;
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
            ub2 ub2Var = ub2.a;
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
                return ub2.c((xa7) arrayList.get(i - i2)).ordinal();
            } else if (i == this.x) {
                ub2 ub2Var2 = ub2.a;
                return 3;
            } else if (i == this.H) {
                ub2 ub2Var3 = ub2.a;
                return 6;
            } else if (i != this.L && i != this.K) {
                if (i == this.M) {
                    ub2 ub2Var4 = ub2.a;
                    return 8;
                }
                ub2 ub2Var5 = ub2.a;
                return 4;
            } else {
                ub2 ub2Var6 = ub2.a;
                return 7;
            }
        } else {
            ub2 ub2Var7 = ub2.a;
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
        if (y21.a) {
            tg4.b("notify item changed " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        if (z && !yv1Var.g1) {
            tf9 itemAnimator = yv1Var.E0.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        } else {
            yv1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item inserted " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item moved" + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item range changed " + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        yv1 yv1Var = this.U;
        ArrayList arrayList = yv1Var.R6;
        if (y21.a) {
            tg4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            xa7 xa7Var = (xa7) arrayList.get(i3 - i4);
            xa7 xa7Var2 = (xa7) arrayList.get((i3 - this.N) - 1);
            if ((yv1Var.e != null && xa7Var.d1() == xa7Var2.d1()) || (yv1Var.f != null && xa7Var.b4() == xa7Var2.b4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item range removed" + i + ":" + i2);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (y21.a) {
            tg4.b("notify item removed " + i);
        }
        yv1 yv1Var = this.U;
        z = ((e) yv1Var).fragmentBeginToShow;
        cs1 cs1Var = yv1Var.E0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            tf9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = yv1Var.F0;
            if (itemAnimator != es1Var) {
                yv1Var.E0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.kg9 r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku1.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        od2 od2Var;
        int i2;
        int i3;
        gu1 gu1Var;
        int i4;
        ug2 ug2Var;
        int i5;
        ub2 ub2Var = ub2.P[i];
        ub2 ub2Var2 = ub2.a;
        yv1 yv1Var = this.U;
        if (ub2Var == ub2Var2) {
            i5 = ((e) yv1Var).currentAccount;
            od2 od2Var2 = new od2(this.h, i5, true, yv1Var.lb, yv1Var.Na);
            od2Var2.setResourcesProvider(yv1Var.Na);
            kv1 kv1Var = yv1Var.Fd;
            if (kv1Var == null) {
                kv1Var = new kv1(yv1Var);
                yv1Var.Fd = kv1Var;
            }
            od2Var2.setDelegate(kv1Var);
            od2Var2.vc = yv1Var.Zc;
            od2Var = od2Var2;
            if (yv1Var.h == null) {
                od2Var2.setAllowAssistant(true);
                od2Var = od2Var2;
            }
        } else {
            boolean b = ub2Var.b();
            Context context = this.h;
            if (b) {
                om1 z = om1.z(context, ub2Var, true, yv1Var.Na);
                z.setAlwaysVisibleToUser(true);
                z.setInvalidateColors(true);
                z.setDelegate(new eu1(this));
                od2Var = z;
            } else {
                if (ub2Var == ub2.c) {
                    ug2 ug2Var2 = new ug2(context, yv1Var.Na);
                    ug2Var = ug2Var2;
                    if (!fna.B0) {
                        cke.X(ug2Var2.getTextView(), aje.qf, yv1Var.Na);
                        cke.x(ug2Var2.getBackgroundLayout(), ug2Var2.getBackgroundLayout().getBackground(), aje.rf, yv1Var.Na, PorterDuff.Mode.MULTIPLY);
                        ug2Var = ug2Var2;
                    }
                } else {
                    if (ub2Var == ub2.d) {
                        i4 = ((e) yv1Var).currentAccount;
                        ?? fu1Var = new fu1(this, context, i4, yv1Var.Na);
                        fu1Var.setDelegate(new ld1(this, (byte) 12));
                        gu1Var = fu1Var;
                    } else if (ub2Var == ub2.e) {
                        ug2Var = new rc2(context, yv1Var.Na);
                    } else if (ub2Var == ub2.h) {
                        i3 = ((e) yv1Var).currentAccount;
                        ug2Var = new j6f(i3, yv1Var.Na, context);
                    } else if (ub2Var == ub2.n) {
                        ug2Var = new om1(yv1Var.Na, context, false);
                    } else if (ub2Var == ub2.r) {
                        i2 = ((e) yv1Var).currentAccount;
                        gu1Var = new gu1(this, context, i2, yv1Var.Na);
                    } else if (ub2Var == ub2.s) {
                        ?? wd2Var = new wd2(context, yv1Var.Na);
                        kv1 kv1Var2 = yv1Var.Fd;
                        if (kv1Var2 == null) {
                            kv1Var2 = new kv1(yv1Var);
                            yv1Var.Fd = kv1Var2;
                        }
                        wd2Var.setDelegate(kv1Var2);
                        ug2Var = wd2Var;
                    } else {
                        od2Var = null;
                    }
                    od2Var = gu1Var;
                }
                od2Var = ug2Var;
            }
        }
        return ss6.i(od2Var, od2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.kg9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku1.y(kg9):void");
    }
}
