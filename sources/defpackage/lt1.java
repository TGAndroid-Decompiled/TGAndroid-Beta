package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
public final class lt1 extends u99 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final ArrayList N;
    public boolean O;
    public boolean P;
    public final ArrayList Q;
    public final cv1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public lt1(cv1 cv1Var, Context context) {
        boolean z;
        this.R = cv1Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.s = -5;
        this.w = -5;
        this.x = -5;
        this.y = -5;
        this.E = -5;
        this.F = -5;
        this.G = -5;
        this.H = -5;
        this.I = -5;
        this.J = -5;
        this.N = new ArrayList();
        this.Q = new ArrayList();
        this.h = context;
        TLRPC.User user = cv1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    public final void F(boolean z) {
        cv1 cv1Var = this.R;
        if (jfc.w(cv1Var.f)) {
            if (z) {
                cv1Var.md = true;
            }
            if (this.J >= 0 && !I()) {
                super.s(this.J);
                N();
            }
        }
    }

    public final ArrayList G() {
        if (this.M) {
            return this.N;
        }
        if (this.O) {
            return this.Q;
        }
        return this.R.M6;
    }

    public final void H(a77 a77Var) {
        cv1 cv1Var = this.R;
        int childCount = cv1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = cv1Var.A0.getChildAt(i);
            if (childAt instanceof fc2) {
                fc2 fc2Var = (fc2) childAt;
                if (fc2Var.getMessageObject() == a77Var) {
                    fc2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        cv1 cv1Var = this.R;
        if (jfc.x(cv1Var.f) && cv1Var.c() == 0 && !cv1Var.md && cv1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        cv1 cv1Var = this.R;
        ArrayList arrayList = cv1Var.M6;
        if (g11.a) {
            ed4.b("notify data set changed fragmentOpened=" + cv1Var.g6);
        }
        if (z && cv1Var.g6) {
            cb9 itemAnimator = cv1Var.A0.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        } else {
            cv1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            a77 a77Var = (a77) arrayList.get(size);
            if (a77Var.l0) {
                size--;
            } else {
                TLRPC.Message message = a77Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = cv1Var.U6;
        if ((zArr[0] && (cv1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) cv1Var).fragmentBeginToShow;
            cv1Var.W4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        a77 messageObject;
        String str;
        if (g11.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            jl9.r(str, sb);
        }
        cv1 cv1Var = this.R;
        z2 = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z2) {
            yq1Var.setItemAnimator(null);
        } else {
            cb9 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        if (z && cv1Var.B0 != null) {
            cb9 itemAnimator2 = cv1Var.A0.getItemAnimator();
            ar1 ar1Var2 = cv1Var.B0;
            if (itemAnimator2 == ar1Var2) {
                ub9 L = cv1Var.A0.L(i);
                if (L == null) {
                    ar1Var2.getClass();
                } else {
                    ar1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof fc2) && (messageObject = ((fc2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        cv1 cv1Var = this.R;
        ArrayList arrayList = cv1Var.M6;
        if (cv1Var.C0 != null && !this.M && !this.O) {
            int i3 = 0;
            if (!cv1Var.R4 && cv1Var.c8 != null) {
                int childCount = cv1Var.A0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = cv1Var.A0.getChildAt(i4);
                    if (childAt instanceof fc2) {
                        a77 messageObject = ((fc2) childAt).getMessageObject();
                        a77 a77Var = cv1Var.c8;
                        if (messageObject == a77Var) {
                            if (arrayList.indexOf(a77Var) >= 0) {
                                i2 = arrayList.indexOf(cv1Var.c8) + this.K;
                                i3 = cv1Var.g7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                cv1Var.C0.g1(i2, i3);
            }
        }
    }

    public final fc2 M(a77 a77Var, boolean z, boolean z2) {
        ArrayList arrayList;
        cv1 cv1Var = this.R;
        if (z) {
            int childCount = cv1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = cv1Var.A0.getChildAt(i);
                if (childAt instanceof fc2) {
                    fc2 fc2Var = (fc2) childAt;
                    if (fc2Var.getMessageObject() == a77Var && TextUtils.equals(fc2Var.z5, fc2Var.Q5.k.post_author)) {
                        fc2Var.z3(a77Var, fc2Var.getCurrentMessagesGroup(), fc2Var.K2(), fc2Var.L2(), fc2Var.C2(), fc2Var.G2());
                        return fc2Var;
                    }
                }
                i++;
                a77Var = a77Var;
            }
        }
        a77 a77Var2 = a77Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = cv1Var.M6;
        }
        int indexOf = arrayList.indexOf(a77Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = cv1.Gd;
            cv1.Gd = i2 + 1;
            a77Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.K + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt1.N():void");
    }

    public final void O() {
        int i = this.r;
        int i2 = this.x;
        int i3 = this.E;
        int i4 = this.s;
        int i5 = this.w;
        int i6 = this.F;
        int i7 = this.G;
        int i8 = this.K;
        int i9 = this.L;
        int i10 = this.H;
        int i11 = this.I;
        int i12 = this.J;
        N();
        if (i == this.r && i2 == this.x && i6 == this.F && i7 == this.G && i8 == this.K && i9 == this.L && i4 == this.s && i5 == this.w && i3 == this.E && i10 == this.H && i11 == this.I && i12 == this.J) {
            return;
        }
        J(false);
    }

    @Override
    public final int b() {
        this.y = -5;
        cv1 cv1Var = this.R;
        ik6 ik6Var = cv1Var.w8;
        if (cv1Var.e6.get(cv1Var.s4, 0) != 0) {
            TLRPC.User user = cv1Var.f;
            if (user == null || !user.bot || cv1Var.g4 != 0 || ((ik6Var.m() <= 0 || (((TL_bots.BotInfo) ik6Var.f(cv1Var.f.id)).description == null && ((TL_bots.BotInfo) ik6Var.f(cv1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) ik6Var.f(cv1Var.f.id)).description_document == null)) && !jfc.B(cv1Var.f) && !jfc.w(cv1Var.f))) {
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
        cv1 cv1Var = this.R;
        if (cv1Var.e6.get(cv1Var.s4, 0) == 0 || i != this.y) {
            if (this.M) {
                arrayList = this.N;
            } else if (this.O) {
                arrayList = this.Q;
            } else {
                arrayList = cv1Var.M6;
            }
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                return ((a77) arrayList.get(i - i2)).m1;
            }
            if (i != this.x && i != this.y) {
                if (i == this.F) {
                    return 2L;
                }
                if (i == this.G) {
                    return 3L;
                }
                if (i == this.s) {
                    return 4L;
                }
                if (i == this.E) {
                    return 6L;
                }
                if (i == this.H) {
                    return 7L;
                }
                if (i == this.I) {
                    return 8L;
                }
                if (i == this.J) {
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
        cv1 cv1Var = this.R;
        if (cv1Var.e6.get(cv1Var.s4, 0) == 0 || i != this.y) {
            if (i != this.s && i != this.w) {
                int i2 = this.K;
                if (i >= i2 && i < this.L) {
                    if (this.M) {
                        arrayList = this.N;
                    } else if (this.O) {
                        arrayList = this.Q;
                    } else {
                        arrayList = cv1Var.M6;
                    }
                    return ((a77) arrayList.get(i - i2)).U;
                } else if (i == this.x) {
                    return 3;
                } else {
                    if (i == this.E) {
                        return 6;
                    }
                    if (i != this.I && i != this.H) {
                        if (i == this.J) {
                            return 8;
                        }
                        return 4;
                    }
                    return 7;
                }
            }
            return 1;
        }
        return 3;
    }

    @Override
    public final void f() {
        J(false);
    }

    @Override
    public final void g(int i) {
        boolean z;
        if (g11.a) {
            ed4.b("notify item changed " + i);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        if (z && !cv1Var.c1) {
            cb9 itemAnimator = cv1Var.A0.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        } else {
            cv1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (g11.a) {
            ed4.b("notify item inserted " + i);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            cb9 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (g11.a) {
            ed4.b("notify item moved" + i + ":" + i2);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            cb9 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void l(int i, int i2) {
        boolean z;
        if (g11.a) {
            ed4.b("notify item range changed " + i + ":" + i2);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            cb9 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.l(i, i2);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        cv1 cv1Var = this.R;
        ArrayList arrayList = cv1Var.M6;
        if (g11.a) {
            ed4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            cb9 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            a77 a77Var = (a77) arrayList.get(i3 - i4);
            a77 a77Var2 = (a77) arrayList.get((i3 - this.K) - 1);
            if ((cv1Var.e != null && a77Var.Z0() == a77Var2.Z0()) || (cv1Var.f != null && a77Var.O3() == a77Var2.O3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (g11.a) {
            ed4.b("notify item range removed" + i + ":" + i2);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            cb9 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (g11.a) {
            ed4.b("notify item removed " + i);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            cb9 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.ub9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt1.t(ub9, int):void");
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        fc2 fc2Var;
        int i2;
        int i3;
        it1 it1Var;
        int i4;
        lf2 lf2Var;
        int i5;
        cv1 cv1Var = this.R;
        if (i == 0) {
            i5 = ((e) cv1Var).currentAccount;
            fc2 fc2Var2 = new fc2(this.h, i5, true, cv1Var.bb, cv1Var.Da);
            fc2Var2.setResourcesProvider(cv1Var.Da);
            mu1 mu1Var = cv1Var.od;
            if (mu1Var == null) {
                mu1Var = new mu1(cv1Var);
                cv1Var.od = mu1Var;
            }
            fc2Var2.setDelegate(mu1Var);
            fc2Var2.kc = cv1Var.Ic;
            fc2Var = fc2Var2;
            if (cv1Var.h == null) {
                fc2Var2.setAllowAssistant(true);
                fc2Var = fc2Var2;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                fl1 fl1Var = new fl1(cv1Var.Da, context, true);
                fl1Var.setInvalidateColors(true);
                fl1Var.setDelegate(new gt1(this));
                fc2Var = fl1Var;
            } else {
                if (i == 2) {
                    lf2 lf2Var2 = new lf2(context, cv1Var.Da);
                    lf2Var = lf2Var2;
                    if (!cv1Var.S7()) {
                        vsb.X(lf2Var2.getTextView(), xrb.wf, cv1Var.Da);
                        vsb.x(lf2Var2.getBackgroundLayout(), lf2Var2.getBackgroundLayout().getBackground(), xrb.xf, cv1Var.Da, PorterDuff.Mode.MULTIPLY);
                        lf2Var = lf2Var2;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) cv1Var).currentAccount;
                        ?? ht1Var = new ht1(this, context, i4, cv1Var.Da);
                        ht1Var.setDelegate(new ce1(this, (byte) 10));
                        it1Var = ht1Var;
                    } else if (i == 4) {
                        lf2Var = new kb2(context, cv1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) cv1Var).currentAccount;
                        lf2Var = new efc(i3, cv1Var.Da, context);
                    } else if (i == 7) {
                        lf2Var = new fl1(cv1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) cv1Var).currentAccount;
                        it1Var = new it1(this, context, i2, cv1Var.Da);
                    } else if (i == 10) {
                        ?? nc2Var = new nc2(context, cv1Var.Da);
                        mu1 mu1Var2 = cv1Var.od;
                        if (mu1Var2 == null) {
                            mu1Var2 = new mu1(cv1Var);
                            cv1Var.od = mu1Var2;
                        }
                        nc2Var.setDelegate(mu1Var2);
                        lf2Var = nc2Var;
                    } else {
                        fc2Var = null;
                    }
                    fc2Var = it1Var;
                }
                fc2Var = lf2Var;
            }
        }
        return uv6.h(fc2Var, fc2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.ub9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt1.y(ub9):void");
    }
}
