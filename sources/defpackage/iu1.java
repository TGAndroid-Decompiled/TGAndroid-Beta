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
public final class iu1 extends v89 {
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
    public final zv1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public iu1(zv1 zv1Var, Context context) {
        boolean z;
        this.R = zv1Var;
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
        TLRPC.User user = zv1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return false;
    }

    public final void F(boolean z) {
        zv1 zv1Var = this.R;
        if (nec.w(zv1Var.f)) {
            if (z) {
                zv1Var.ld = true;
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

    public final void H(s67 s67Var) {
        zv1 zv1Var = this.R;
        int childCount = zv1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zv1Var.A0.getChildAt(i);
            if (childAt instanceof bd2) {
                bd2 bd2Var = (bd2) childAt;
                if (bd2Var.getMessageObject() == s67Var) {
                    bd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        zv1 zv1Var = this.R;
        if (nec.x(zv1Var.f) && zv1Var.c() == 0 && !zv1Var.ld && zv1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.M6;
        if (f21.a) {
            fd4.b("notify data set changed fragmentOpened=" + zv1Var.g6);
        }
        if (z && zv1Var.g6) {
            fa9 itemAnimator = zv1Var.A0.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            zv1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            s67 s67Var = (s67) arrayList.get(size);
            if (s67Var.l0) {
                size--;
            } else {
                TLRPC.Message message = s67Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = zv1Var.U6;
        if ((zArr[0] && (zv1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) zv1Var).fragmentBeginToShow;
            zv1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        s67 messageObject;
        String str;
        if (f21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            mk9.s(str, sb);
        }
        zv1 zv1Var = this.R;
        z2 = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (!z2) {
            wr1Var.setItemAnimator(null);
        } else {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        }
        if (z && zv1Var.B0 != null) {
            fa9 itemAnimator2 = zv1Var.A0.getItemAnimator();
            yr1 yr1Var2 = zv1Var.B0;
            if (itemAnimator2 == yr1Var2) {
                xa9 L = zv1Var.A0.L(i);
                if (L == null) {
                    yr1Var2.getClass();
                } else {
                    yr1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof bd2) && (messageObject = ((bd2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.M6;
        if (zv1Var.C0 != null && !this.M && !this.O) {
            int i3 = 0;
            if (!zv1Var.R4 && zv1Var.b8 != null) {
                int childCount = zv1Var.A0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = zv1Var.A0.getChildAt(i4);
                    if (childAt instanceof bd2) {
                        s67 messageObject = ((bd2) childAt).getMessageObject();
                        s67 s67Var = zv1Var.b8;
                        if (messageObject == s67Var) {
                            if (arrayList.indexOf(s67Var) >= 0) {
                                i2 = arrayList.indexOf(zv1Var.b8) + this.K;
                                i3 = zv1Var.i7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                zv1Var.C0.g1(i2, i3);
            }
        }
    }

    public final bd2 M(s67 s67Var, boolean z, boolean z2) {
        ArrayList arrayList;
        zv1 zv1Var = this.R;
        if (z) {
            int childCount = zv1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = zv1Var.A0.getChildAt(i);
                if (childAt instanceof bd2) {
                    bd2 bd2Var = (bd2) childAt;
                    if (bd2Var.getMessageObject() == s67Var && TextUtils.equals(bd2Var.z5, bd2Var.Q5.k.post_author)) {
                        bd2Var.z3(s67Var, bd2Var.getCurrentMessagesGroup(), bd2Var.K2(), bd2Var.L2(), bd2Var.C2(), bd2Var.G2());
                        return bd2Var;
                    }
                }
                i++;
                s67Var = s67Var;
            }
        }
        s67 s67Var2 = s67Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = zv1Var.M6;
        }
        int indexOf = arrayList.indexOf(s67Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = zv1.Fd;
            zv1.Fd = i2 + 1;
            s67Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.K + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.N():void");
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
        zv1 zv1Var = this.R;
        zj6 zj6Var = zv1Var.v8;
        if (zv1Var.e6.get(zv1Var.s4, 0) != 0) {
            TLRPC.User user = zv1Var.f;
            if (user == null || !user.bot || zv1Var.g4 != 0 || ((zj6Var.m() <= 0 || (((TL_bots.BotInfo) zj6Var.f(zv1Var.f.id)).description == null && ((TL_bots.BotInfo) zj6Var.f(zv1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) zj6Var.f(zv1Var.f.id)).description_document == null)) && !nec.B(zv1Var.f) && !nec.w(zv1Var.f))) {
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
        zv1 zv1Var = this.R;
        if (zv1Var.e6.get(zv1Var.s4, 0) == 0 || i != this.y) {
            if (this.M) {
                arrayList = this.N;
            } else if (this.O) {
                arrayList = this.Q;
            } else {
                arrayList = zv1Var.M6;
            }
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                return ((s67) arrayList.get(i - i2)).m1;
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
        zv1 zv1Var = this.R;
        if (zv1Var.e6.get(zv1Var.s4, 0) == 0 || i != this.y) {
            if (i != this.s && i != this.w) {
                int i2 = this.K;
                if (i >= i2 && i < this.L) {
                    if (this.M) {
                        arrayList = this.N;
                    } else if (this.O) {
                        arrayList = this.Q;
                    } else {
                        arrayList = zv1Var.M6;
                    }
                    return ((s67) arrayList.get(i - i2)).U;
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
        if (f21.a) {
            fd4.b("notify item changed " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        if (z && !zv1Var.c1) {
            fa9 itemAnimator = zv1Var.A0.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            zv1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item inserted " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item moved" + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void l(int i, int i2) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item range changed " + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.l(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.M6;
        if (f21.a) {
            fd4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            s67 s67Var = (s67) arrayList.get(i3 - i4);
            s67 s67Var2 = (s67) arrayList.get((i3 - this.K) - 1);
            if ((zv1Var.e != null && s67Var.Z0() == s67Var2.Z0()) || (zv1Var.f != null && s67Var.O3() == s67Var2.O3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item range removed" + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (f21.a) {
            fd4.b("notify item removed " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        wr1 wr1Var = zv1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            fa9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = zv1Var.B0;
            if (itemAnimator != yr1Var) {
                zv1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.xa9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        bd2 bd2Var;
        int i2;
        int i3;
        fu1 fu1Var;
        int i4;
        hg2 hg2Var;
        int i5;
        zv1 zv1Var = this.R;
        if (i == 0) {
            i5 = ((e) zv1Var).currentAccount;
            bd2 bd2Var2 = new bd2(this.h, i5, true, zv1Var.ab, zv1Var.Ca);
            bd2Var2.setResourcesProvider(zv1Var.Ca);
            jv1 jv1Var = zv1Var.nd;
            if (jv1Var == null) {
                jv1Var = new jv1(zv1Var);
                zv1Var.nd = jv1Var;
            }
            bd2Var2.setDelegate(jv1Var);
            bd2Var2.kc = zv1Var.Hc;
            bd2Var = bd2Var2;
            if (zv1Var.h == null) {
                bd2Var2.setAllowAssistant(true);
                bd2Var = bd2Var2;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                dm1 dm1Var = new dm1(zv1Var.Ca, context, true);
                dm1Var.setInvalidateColors(true);
                dm1Var.setDelegate(new du1(this));
                bd2Var = dm1Var;
            } else {
                if (i == 2) {
                    hg2 hg2Var2 = new hg2(context, zv1Var.Ca);
                    hg2Var = hg2Var2;
                    if (!zv1Var.U7()) {
                        asb.X(hg2Var2.getTextView(), brb.wf, zv1Var.Ca);
                        asb.x(hg2Var2.getBackgroundLayout(), hg2Var2.getBackgroundLayout().getBackground(), brb.xf, zv1Var.Ca, PorterDuff.Mode.MULTIPLY);
                        hg2Var = hg2Var2;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) zv1Var).currentAccount;
                        ?? eu1Var = new eu1(this, context, i4, zv1Var.Ca);
                        eu1Var.setDelegate(new yc1(this, (byte) 13));
                        fu1Var = eu1Var;
                    } else if (i == 4) {
                        hg2Var = new gc2(context, zv1Var.Ca);
                    } else if (i == 6) {
                        i3 = ((e) zv1Var).currentAccount;
                        hg2Var = new iec(i3, zv1Var.Ca, context);
                    } else if (i == 7) {
                        hg2Var = new dm1(zv1Var.Ca, context, false);
                    } else if (i == 8) {
                        i2 = ((e) zv1Var).currentAccount;
                        fu1Var = new fu1(this, context, i2, zv1Var.Ca);
                    } else if (i == 10) {
                        ?? jd2Var = new jd2(context, zv1Var.Ca);
                        jv1 jv1Var2 = zv1Var.nd;
                        if (jv1Var2 == null) {
                            jv1Var2 = new jv1(zv1Var);
                            zv1Var.nd = jv1Var2;
                        }
                        jd2Var.setDelegate(jv1Var2);
                        hg2Var = jd2Var;
                    } else {
                        bd2Var = null;
                    }
                    bd2Var = fu1Var;
                }
                bd2Var = hg2Var;
            }
        }
        return ow6.h(bd2Var, bd2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.xa9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.y(xa9):void");
    }
}
