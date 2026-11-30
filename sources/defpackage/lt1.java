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
public final class lt1 extends o89 {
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
    public final boolean D(na9 na9Var) {
        return false;
    }

    public final void F(boolean z) {
        cv1 cv1Var = this.R;
        if (cec.w(cv1Var.f)) {
            if (z) {
                cv1Var.jd = true;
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

    public final void H(y57 y57Var) {
        cv1 cv1Var = this.R;
        int childCount = cv1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = cv1Var.A0.getChildAt(i);
            if (childAt instanceof ec2) {
                ec2 ec2Var = (ec2) childAt;
                if (ec2Var.getMessageObject() == y57Var) {
                    ec2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        cv1 cv1Var = this.R;
        if (cec.x(cv1Var.f) && cv1Var.c() == 0 && !cv1Var.jd && cv1Var.g4 == 0) {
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
            yc4.b("notify data set changed fragmentOpened=" + cv1Var.g6);
        }
        if (z && cv1Var.g6) {
            w99 itemAnimator = cv1Var.A0.getItemAnimator();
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
            yc4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            y57 y57Var = (y57) arrayList.get(size);
            if (y57Var.l0) {
                size--;
            } else {
                TLRPC.Message message = y57Var.k;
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
        y57 messageObject;
        String str;
        if (g11.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            ck9.s(str, sb);
        }
        cv1 cv1Var = this.R;
        z2 = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z2) {
            yq1Var.setItemAnimator(null);
        } else {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        if (z && cv1Var.B0 != null) {
            w99 itemAnimator2 = cv1Var.A0.getItemAnimator();
            ar1 ar1Var2 = cv1Var.B0;
            if (itemAnimator2 == ar1Var2) {
                na9 L = cv1Var.A0.L(i);
                if (L == null) {
                    ar1Var2.getClass();
                } else {
                    ar1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof ec2) && (messageObject = ((ec2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        cv1 cv1Var = this.R;
        ArrayList arrayList = cv1Var.M6;
        if (cv1Var.C0 != null && !this.M && !this.O) {
            int i3 = 0;
            if (!cv1Var.R4 && cv1Var.b8 != null) {
                int childCount = cv1Var.A0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = cv1Var.A0.getChildAt(i4);
                    if (childAt instanceof ec2) {
                        y57 messageObject = ((ec2) childAt).getMessageObject();
                        y57 y57Var = cv1Var.b8;
                        if (messageObject == y57Var) {
                            if (arrayList.indexOf(y57Var) >= 0) {
                                i2 = arrayList.indexOf(cv1Var.b8) + this.K;
                                i3 = cv1Var.h7(childAt);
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

    public final ec2 M(y57 y57Var, boolean z, boolean z2) {
        ArrayList arrayList;
        cv1 cv1Var = this.R;
        if (z) {
            int childCount = cv1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = cv1Var.A0.getChildAt(i);
                if (childAt instanceof ec2) {
                    ec2 ec2Var = (ec2) childAt;
                    if (ec2Var.getMessageObject() == y57Var && TextUtils.equals(ec2Var.z5, ec2Var.Q5.k.post_author)) {
                        ec2Var.z3(y57Var, ec2Var.getCurrentMessagesGroup(), ec2Var.K2(), ec2Var.L2(), ec2Var.C2(), ec2Var.G2());
                        return ec2Var;
                    }
                }
                i++;
                y57Var = y57Var;
            }
        }
        y57 y57Var2 = y57Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = cv1Var.M6;
        }
        int indexOf = arrayList.indexOf(y57Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = cv1.Dd;
            cv1.Dd = i2 + 1;
            y57Var2.m1 = i2;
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
        ej6 ej6Var = cv1Var.v8;
        if (cv1Var.e6.get(cv1Var.s4, 0) != 0) {
            TLRPC.User user = cv1Var.f;
            if (user == null || !user.bot || cv1Var.g4 != 0 || ((ej6Var.m() <= 0 || (((TL_bots.BotInfo) ej6Var.f(cv1Var.f.id)).description == null && ((TL_bots.BotInfo) ej6Var.f(cv1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) ej6Var.f(cv1Var.f.id)).description_document == null)) && !cec.B(cv1Var.f) && !cec.w(cv1Var.f))) {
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
                return ((y57) arrayList.get(i - i2)).m1;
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
                    return ((y57) arrayList.get(i - i2)).U;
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
            yc4.b("notify item changed " + i);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        if (z && !cv1Var.c1) {
            w99 itemAnimator = cv1Var.A0.getItemAnimator();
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
            yc4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item inserted " + i);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item moved" + i + ":" + i2);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void l(int i, int i2) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item range changed " + i + ":" + i2);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.l(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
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
            yc4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            y57 y57Var = (y57) arrayList.get(i3 - i4);
            y57 y57Var2 = (y57) arrayList.get((i3 - this.K) - 1);
            if ((cv1Var.e != null && y57Var.Z0() == y57Var2.Z0()) || (cv1Var.f != null && y57Var.O3() == y57Var2.O3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item range removed" + i + ":" + i2);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (g11.a) {
            yc4.b("notify item removed " + i);
        }
        cv1 cv1Var = this.R;
        z = ((e) cv1Var).fragmentBeginToShow;
        yq1 yq1Var = cv1Var.A0;
        if (!z) {
            yq1Var.setItemAnimator(null);
        } else {
            w99 itemAnimator = yq1Var.getItemAnimator();
            ar1 ar1Var = cv1Var.B0;
            if (itemAnimator != ar1Var) {
                cv1Var.A0.setItemAnimator(ar1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.na9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt1.t(na9, int):void");
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        ec2 ec2Var;
        int i2;
        int i3;
        it1 it1Var;
        int i4;
        kf2 kf2Var;
        int i5;
        cv1 cv1Var = this.R;
        if (i == 0) {
            i5 = ((e) cv1Var).currentAccount;
            ec2 ec2Var2 = new ec2(this.h, i5, true, cv1Var.ab, cv1Var.Ca);
            ec2Var2.setResourcesProvider(cv1Var.Ca);
            mu1 mu1Var = cv1Var.ld;
            if (mu1Var == null) {
                mu1Var = new mu1(cv1Var);
                cv1Var.ld = mu1Var;
            }
            ec2Var2.setDelegate(mu1Var);
            ec2Var2.kc = cv1Var.Fc;
            ec2Var = ec2Var2;
            if (cv1Var.h == null) {
                ec2Var2.setAllowAssistant(true);
                ec2Var = ec2Var2;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                fl1 fl1Var = new fl1(cv1Var.Ca, context, true);
                fl1Var.setInvalidateColors(true);
                fl1Var.setDelegate(new gt1(this));
                ec2Var = fl1Var;
            } else {
                if (i == 2) {
                    kf2 kf2Var2 = new kf2(context, cv1Var.Ca);
                    kf2Var = kf2Var2;
                    if (!cv1Var.T7()) {
                        nrb.X(kf2Var2.getTextView(), pqb.wf, cv1Var.Ca);
                        nrb.x(kf2Var2.getBackgroundLayout(), kf2Var2.getBackgroundLayout().getBackground(), pqb.xf, cv1Var.Ca, PorterDuff.Mode.MULTIPLY);
                        kf2Var = kf2Var2;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) cv1Var).currentAccount;
                        ?? ht1Var = new ht1(this, context, i4, cv1Var.Ca);
                        ht1Var.setDelegate(new td1(this, (byte) 11));
                        it1Var = ht1Var;
                    } else if (i == 4) {
                        kf2Var = new jb2(context, cv1Var.Ca);
                    } else if (i == 6) {
                        i3 = ((e) cv1Var).currentAccount;
                        kf2Var = new xdc(i3, cv1Var.Ca, context);
                    } else if (i == 7) {
                        kf2Var = new fl1(cv1Var.Ca, context, false);
                    } else if (i == 8) {
                        i2 = ((e) cv1Var).currentAccount;
                        it1Var = new it1(this, context, i2, cv1Var.Ca);
                    } else if (i == 10) {
                        ?? mc2Var = new mc2(context, cv1Var.Ca);
                        mu1 mu1Var2 = cv1Var.ld;
                        if (mu1Var2 == null) {
                            mu1Var2 = new mu1(cv1Var);
                            cv1Var.ld = mu1Var2;
                        }
                        mc2Var.setDelegate(mu1Var2);
                        kf2Var = mc2Var;
                    } else {
                        ec2Var = null;
                    }
                    ec2Var = it1Var;
                }
                ec2Var = kf2Var;
            }
        }
        return uv6.h(ec2Var, ec2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.na9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lt1.y(na9):void");
    }
}
