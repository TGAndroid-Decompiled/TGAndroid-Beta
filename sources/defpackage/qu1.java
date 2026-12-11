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
public final class qu1 extends ae9 {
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
    public final hw1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public qu1(hw1 hw1Var, Context context) {
        boolean z;
        this.R = hw1Var;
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
        TLRPC.User user = hw1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    public final void F(boolean z) {
        hw1 hw1Var = this.R;
        if (rjc.w(hw1Var.f)) {
            if (z) {
                hw1Var.vd = true;
            }
            if (this.J >= 0 && !I()) {
                super.r(this.J);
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

    public final void H(ca7 ca7Var) {
        hw1 hw1Var = this.R;
        int childCount = hw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = hw1Var.A0.getChildAt(i);
            if (childAt instanceof td2) {
                td2 td2Var = (td2) childAt;
                if (td2Var.getMessageObject() == ca7Var) {
                    td2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        hw1 hw1Var = this.R;
        if (rjc.x(hw1Var.f) && hw1Var.c() == 0 && !hw1Var.vd && hw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        hw1 hw1Var = this.R;
        ArrayList arrayList = hw1Var.M6;
        if (o21.a) {
            lf4.b("notify data set changed fragmentOpened=" + hw1Var.g6);
        }
        if (z && hw1Var.g6) {
            if9 itemAnimator = hw1Var.A0.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        } else {
            hw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            lf4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            ca7 ca7Var = (ca7) arrayList.get(size);
            if (ca7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = ca7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = hw1Var.U6;
        if ((zArr[0] && (hw1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) hw1Var).fragmentBeginToShow;
            hw1Var.Y4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        ca7 messageObject;
        String str;
        if (o21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            gp9.s(str, sb);
        }
        hw1 hw1Var = this.R;
        z2 = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (!z2) {
            fs1Var.setItemAnimator(null);
        } else {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        }
        if (z && hw1Var.B0 != null) {
            if9 itemAnimator2 = hw1Var.A0.getItemAnimator();
            hs1 hs1Var2 = hw1Var.B0;
            if (itemAnimator2 == hs1Var2) {
                zf9 L = hw1Var.A0.L(i);
                if (L == null) {
                    hs1Var2.getClass();
                } else {
                    hs1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof td2) && (messageObject = ((td2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.r(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        hw1 hw1Var = this.R;
        ArrayList arrayList = hw1Var.M6;
        if (hw1Var.C0 != null && !this.M && !this.O) {
            int i3 = 0;
            if (!hw1Var.R4 && hw1Var.c8 != null) {
                int childCount = hw1Var.A0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = hw1Var.A0.getChildAt(i4);
                    if (childAt instanceof td2) {
                        ca7 messageObject = ((td2) childAt).getMessageObject();
                        ca7 ca7Var = hw1Var.c8;
                        if (messageObject == ca7Var) {
                            if (arrayList.indexOf(ca7Var) >= 0) {
                                i2 = arrayList.indexOf(hw1Var.c8) + this.K;
                                i3 = hw1Var.i7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                hw1Var.C0.g1(i2, i3);
            }
        }
    }

    public final td2 M(ca7 ca7Var, boolean z, boolean z2) {
        ArrayList arrayList;
        hw1 hw1Var = this.R;
        if (z) {
            int childCount = hw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = hw1Var.A0.getChildAt(i);
                if (childAt instanceof td2) {
                    td2 td2Var = (td2) childAt;
                    if (td2Var.getMessageObject() == ca7Var && TextUtils.equals(td2Var.B5, td2Var.S5.k.post_author)) {
                        td2Var.A3(ca7Var, td2Var.getCurrentMessagesGroup(), td2Var.M2(), td2Var.N2(), td2Var.D2(), td2Var.H2());
                        return td2Var;
                    }
                }
                i++;
                ca7Var = ca7Var;
            }
        }
        ca7 ca7Var2 = ca7Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = hw1Var.M6;
        }
        int indexOf = arrayList.indexOf(ca7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = hw1.Sd;
            hw1.Sd = i2 + 1;
            ca7Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.K + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.N():void");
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
        hw1 hw1Var = this.R;
        vn6 vn6Var = hw1Var.w8;
        if (hw1Var.e6.get(hw1Var.s4, 0) != 0) {
            TLRPC.User user = hw1Var.f;
            if (user == null || !user.bot || hw1Var.g4 != 0 || ((vn6Var.m() <= 0 || (((TL_bots.BotInfo) vn6Var.f(hw1Var.f.id)).description == null && ((TL_bots.BotInfo) vn6Var.f(hw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) vn6Var.f(hw1Var.f.id)).description_document == null)) && !rjc.B(hw1Var.f) && !rjc.w(hw1Var.f))) {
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
        hw1 hw1Var = this.R;
        if (hw1Var.e6.get(hw1Var.s4, 0) == 0 || i != this.y) {
            if (this.M) {
                arrayList = this.N;
            } else if (this.O) {
                arrayList = this.Q;
            } else {
                arrayList = hw1Var.M6;
            }
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                return ((ca7) arrayList.get(i - i2)).m1;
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
        hw1 hw1Var = this.R;
        if (hw1Var.e6.get(hw1Var.s4, 0) == 0 || i != this.y) {
            if (i != this.s && i != this.w) {
                int i2 = this.K;
                if (i >= i2 && i < this.L) {
                    if (this.M) {
                        arrayList = this.N;
                    } else if (this.O) {
                        arrayList = this.Q;
                    } else {
                        arrayList = hw1Var.M6;
                    }
                    return ((ca7) arrayList.get(i - i2)).U;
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
        if (o21.a) {
            lf4.b("notify item changed " + i);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        if (z && !hw1Var.c1) {
            if9 itemAnimator = hw1Var.A0.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        } else {
            hw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item inserted " + i);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (!z) {
            fs1Var.setItemAnimator(null);
        } else {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item moved" + i + ":" + i2);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (!z) {
            fs1Var.setItemAnimator(null);
        } else {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item range changed " + i + ":" + i2);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (!z) {
            fs1Var.setItemAnimator(null);
        } else {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        hw1 hw1Var = this.R;
        ArrayList arrayList = hw1Var.M6;
        if (o21.a) {
            lf4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (!z) {
            fs1Var.setItemAnimator(null);
        } else {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            ca7 ca7Var = (ca7) arrayList.get(i3 - i4);
            ca7 ca7Var2 = (ca7) arrayList.get((i3 - this.K) - 1);
            if ((hw1Var.e != null && ca7Var.a1() == ca7Var2.a1()) || (hw1Var.f != null && ca7Var.P3() == ca7Var2.P3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item range removed" + i + ":" + i2);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (!z) {
            fs1Var.setItemAnimator(null);
        } else {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void r(int i) {
        boolean z;
        if (o21.a) {
            lf4.b("notify item removed " + i);
        }
        hw1 hw1Var = this.R;
        z = ((e) hw1Var).fragmentBeginToShow;
        fs1 fs1Var = hw1Var.A0;
        if (!z) {
            fs1Var.setItemAnimator(null);
        } else {
            if9 itemAnimator = fs1Var.getItemAnimator();
            hs1 hs1Var = hw1Var.B0;
            if (itemAnimator != hs1Var) {
                hw1Var.A0.setItemAnimator(hs1Var);
            }
        }
        N();
        try {
            super.r(i);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.zf9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        td2 td2Var;
        int i2;
        int i3;
        nu1 nu1Var;
        int i4;
        zg2 zg2Var;
        int i5;
        hw1 hw1Var = this.R;
        if (i == 0) {
            i5 = ((e) hw1Var).currentAccount;
            td2 td2Var2 = new td2(this.h, i5, true, hw1Var.fb, hw1Var.Ha);
            td2Var2.setResourcesProvider(hw1Var.Ha);
            rv1 rv1Var = hw1Var.xd;
            if (rv1Var == null) {
                rv1Var = new rv1(hw1Var);
                hw1Var.xd = rv1Var;
            }
            td2Var2.setDelegate(rv1Var);
            td2Var2.lc = hw1Var.Rc;
            td2Var = td2Var2;
            if (hw1Var.h == null) {
                td2Var2.setAllowAssistant(true);
                td2Var = td2Var2;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                mm1 mm1Var = new mm1(hw1Var.Ha, context, true);
                mm1Var.setInvalidateColors(true);
                mm1Var.setDelegate(new lu1(this));
                td2Var = mm1Var;
            } else {
                if (i == 2) {
                    zg2 zg2Var2 = new zg2(context, hw1Var.Ha);
                    zg2Var = zg2Var2;
                    if (!hw1Var.U7()) {
                        hxb.X(zg2Var2.getTextView(), jwb.wf, hw1Var.Ha);
                        hxb.x(zg2Var2.getBackgroundLayout(), zg2Var2.getBackgroundLayout().getBackground(), jwb.xf, hw1Var.Ha, PorterDuff.Mode.MULTIPLY);
                        zg2Var = zg2Var2;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) hw1Var).currentAccount;
                        ?? mu1Var = new mu1(this, context, i4, hw1Var.Ha);
                        mu1Var.setDelegate(new bf1(this, (byte) 11));
                        nu1Var = mu1Var;
                    } else if (i == 4) {
                        zg2Var = new yc2(context, hw1Var.Ha);
                    } else if (i == 6) {
                        i3 = ((e) hw1Var).currentAccount;
                        zg2Var = new mjc(i3, hw1Var.Ha, context);
                    } else if (i == 7) {
                        zg2Var = new mm1(hw1Var.Ha, context, false);
                    } else if (i == 8) {
                        i2 = ((e) hw1Var).currentAccount;
                        nu1Var = new nu1(this, context, i2, hw1Var.Ha);
                    } else if (i == 10) {
                        ?? be2Var = new be2(context, hw1Var.Ha);
                        rv1 rv1Var2 = hw1Var.xd;
                        if (rv1Var2 == null) {
                            rv1Var2 = new rv1(hw1Var);
                            hw1Var.xd = rv1Var2;
                        }
                        be2Var.setDelegate(rv1Var2);
                        zg2Var = be2Var;
                    } else {
                        td2Var = null;
                    }
                    td2Var = nu1Var;
                }
                td2Var = zg2Var;
            }
        }
        return xz6.h(td2Var, td2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.zf9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu1.y(zf9):void");
    }
}
