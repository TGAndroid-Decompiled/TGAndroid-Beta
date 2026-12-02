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
public final class ku1 extends ob9 {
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
    public final bw1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ku1(bw1 bw1Var, Context context) {
        boolean z;
        this.R = bw1Var;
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
        TLRPC.User user = bw1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    public final void F(boolean z) {
        bw1 bw1Var = this.R;
        if (mhc.w(bw1Var.f)) {
            if (z) {
                bw1Var.md = true;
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

    public final void H(t87 t87Var) {
        bw1 bw1Var = this.R;
        int childCount = bw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = bw1Var.A0.getChildAt(i);
            if (childAt instanceof ld2) {
                ld2 ld2Var = (ld2) childAt;
                if (ld2Var.getMessageObject() == t87Var) {
                    ld2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        bw1 bw1Var = this.R;
        if (mhc.x(bw1Var.f) && bw1Var.c() == 0 && !bw1Var.md && bw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        bw1 bw1Var = this.R;
        ArrayList arrayList = bw1Var.M6;
        if (d21.a) {
            ve4.b("notify data set changed fragmentOpened=" + bw1Var.g6);
        }
        if (z && bw1Var.g6) {
            xc9 itemAnimator = bw1Var.A0.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            bw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            t87 t87Var = (t87) arrayList.get(size);
            if (t87Var.l0) {
                size--;
            } else {
                TLRPC.Message message = t87Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = bw1Var.U6;
        if ((zArr[0] && (bw1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) bw1Var).fragmentBeginToShow;
            bw1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        t87 messageObject;
        String str;
        if (d21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            dn9.s(str, sb);
        }
        bw1 bw1Var = this.R;
        z2 = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (!z2) {
            wr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        }
        if (z && bw1Var.B0 != null) {
            xc9 itemAnimator2 = bw1Var.A0.getItemAnimator();
            yr1 yr1Var2 = bw1Var.B0;
            if (itemAnimator2 == yr1Var2) {
                pd9 L = bw1Var.A0.L(i);
                if (L == null) {
                    yr1Var2.getClass();
                } else {
                    yr1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof ld2) && (messageObject = ((ld2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        bw1 bw1Var = this.R;
        ArrayList arrayList = bw1Var.M6;
        if (bw1Var.C0 != null && !this.M && !this.O) {
            int i3 = 0;
            if (!bw1Var.R4 && bw1Var.c8 != null) {
                int childCount = bw1Var.A0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = bw1Var.A0.getChildAt(i4);
                    if (childAt instanceof ld2) {
                        t87 messageObject = ((ld2) childAt).getMessageObject();
                        t87 t87Var = bw1Var.c8;
                        if (messageObject == t87Var) {
                            if (arrayList.indexOf(t87Var) >= 0) {
                                i2 = arrayList.indexOf(bw1Var.c8) + this.K;
                                i3 = bw1Var.h7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                bw1Var.C0.g1(i2, i3);
            }
        }
    }

    public final ld2 M(t87 t87Var, boolean z, boolean z2) {
        ArrayList arrayList;
        bw1 bw1Var = this.R;
        if (z) {
            int childCount = bw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = bw1Var.A0.getChildAt(i);
                if (childAt instanceof ld2) {
                    ld2 ld2Var = (ld2) childAt;
                    if (ld2Var.getMessageObject() == t87Var && TextUtils.equals(ld2Var.C5, ld2Var.T5.k.post_author)) {
                        ld2Var.z3(t87Var, ld2Var.getCurrentMessagesGroup(), ld2Var.K2(), ld2Var.L2(), ld2Var.C2(), ld2Var.G2());
                        return ld2Var;
                    }
                }
                i++;
                t87Var = t87Var;
            }
        }
        t87 t87Var2 = t87Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = bw1Var.M6;
        }
        int indexOf = arrayList.indexOf(t87Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = bw1.Gd;
            bw1.Gd = i2 + 1;
            t87Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.K + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku1.N():void");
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
        bw1 bw1Var = this.R;
        am6 am6Var = bw1Var.w8;
        if (bw1Var.e6.get(bw1Var.s4, 0) != 0) {
            TLRPC.User user = bw1Var.f;
            if (user == null || !user.bot || bw1Var.g4 != 0 || ((am6Var.m() <= 0 || (((TL_bots.BotInfo) am6Var.f(bw1Var.f.id)).description == null && ((TL_bots.BotInfo) am6Var.f(bw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) am6Var.f(bw1Var.f.id)).description_document == null)) && !mhc.B(bw1Var.f) && !mhc.w(bw1Var.f))) {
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
        bw1 bw1Var = this.R;
        if (bw1Var.e6.get(bw1Var.s4, 0) == 0 || i != this.y) {
            if (this.M) {
                arrayList = this.N;
            } else if (this.O) {
                arrayList = this.Q;
            } else {
                arrayList = bw1Var.M6;
            }
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                return ((t87) arrayList.get(i - i2)).m1;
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
        bw1 bw1Var = this.R;
        if (bw1Var.e6.get(bw1Var.s4, 0) == 0 || i != this.y) {
            if (i != this.s && i != this.w) {
                int i2 = this.K;
                if (i >= i2 && i < this.L) {
                    if (this.M) {
                        arrayList = this.N;
                    } else if (this.O) {
                        arrayList = this.Q;
                    } else {
                        arrayList = bw1Var.M6;
                    }
                    return ((t87) arrayList.get(i - i2)).U;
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
        if (d21.a) {
            ve4.b("notify item changed " + i);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        if (z && !bw1Var.c1) {
            xc9 itemAnimator = bw1Var.A0.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        } else {
            bw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item inserted " + i);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item moved" + i + ":" + i2);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item range changed " + i + ":" + i2);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        bw1 bw1Var = this.R;
        ArrayList arrayList = bw1Var.M6;
        if (d21.a) {
            ve4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            t87 t87Var = (t87) arrayList.get(i3 - i4);
            t87 t87Var2 = (t87) arrayList.get((i3 - this.K) - 1);
            if ((bw1Var.e != null && t87Var.Z0() == t87Var2.Z0()) || (bw1Var.f != null && t87Var.O3() == t87Var2.O3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item range removed" + i + ":" + i2);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (d21.a) {
            ve4.b("notify item removed " + i);
        }
        bw1 bw1Var = this.R;
        z = ((e) bw1Var).fragmentBeginToShow;
        wr1 wr1Var = bw1Var.A0;
        if (!z) {
            wr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = wr1Var.getItemAnimator();
            yr1 yr1Var = bw1Var.B0;
            if (itemAnimator != yr1Var) {
                bw1Var.A0.setItemAnimator(yr1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.pd9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku1.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        ld2 ld2Var;
        int i2;
        int i3;
        hu1 hu1Var;
        int i4;
        rg2 rg2Var;
        int i5;
        bw1 bw1Var = this.R;
        if (i == 0) {
            i5 = ((e) bw1Var).currentAccount;
            ld2 ld2Var2 = new ld2(this.h, i5, true, bw1Var.bb, bw1Var.Da);
            ld2Var2.setResourcesProvider(bw1Var.Da);
            lv1 lv1Var = bw1Var.od;
            if (lv1Var == null) {
                lv1Var = new lv1(bw1Var);
                bw1Var.od = lv1Var;
            }
            ld2Var2.setDelegate(lv1Var);
            ld2Var2.nc = bw1Var.Ic;
            ld2Var = ld2Var2;
            if (bw1Var.h == null) {
                ld2Var2.setAllowAssistant(true);
                ld2Var = ld2Var2;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                em1 em1Var = new em1(bw1Var.Da, context, true);
                em1Var.setInvalidateColors(true);
                em1Var.setDelegate(new fu1(this));
                ld2Var = em1Var;
            } else {
                if (i == 2) {
                    rg2 rg2Var2 = new rg2(context, bw1Var.Da);
                    rg2Var = rg2Var2;
                    if (!bw1Var.T7()) {
                        vub.X(rg2Var2.getTextView(), xtb.wf, bw1Var.Da);
                        vub.x(rg2Var2.getBackgroundLayout(), rg2Var2.getBackgroundLayout().getBackground(), xtb.xf, bw1Var.Da, PorterDuff.Mode.MULTIPLY);
                        rg2Var = rg2Var2;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) bw1Var).currentAccount;
                        ?? gu1Var = new gu1(this, context, i4, bw1Var.Da);
                        gu1Var.setDelegate(new re1(this, (byte) 11));
                        hu1Var = gu1Var;
                    } else if (i == 4) {
                        rg2Var = new qc2(context, bw1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) bw1Var).currentAccount;
                        rg2Var = new ghc(i3, bw1Var.Da, context);
                    } else if (i == 7) {
                        rg2Var = new em1(bw1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) bw1Var).currentAccount;
                        hu1Var = new hu1(this, context, i2, bw1Var.Da);
                    } else if (i == 10) {
                        ?? td2Var = new td2(context, bw1Var.Da);
                        lv1 lv1Var2 = bw1Var.od;
                        if (lv1Var2 == null) {
                            lv1Var2 = new lv1(bw1Var);
                            bw1Var.od = lv1Var2;
                        }
                        td2Var.setDelegate(lv1Var2);
                        rg2Var = td2Var;
                    } else {
                        ld2Var = null;
                    }
                    ld2Var = hu1Var;
                }
                ld2Var = rg2Var;
            }
        }
        return ny6.h(ld2Var, ld2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.pd9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku1.y(pd9):void");
    }
}
