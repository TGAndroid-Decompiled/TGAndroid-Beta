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
public final class pu1 extends ed9 {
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
    public final gw1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public pu1(gw1 gw1Var, Context context) {
        boolean z;
        this.R = gw1Var;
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
        TLRPC.User user = gw1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    public final void F(boolean z) {
        gw1 gw1Var = this.R;
        if (ijc.w(gw1Var.f)) {
            if (z) {
                gw1Var.rd = true;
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

    public final void H(k97 k97Var) {
        gw1 gw1Var = this.R;
        int childCount = gw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gw1Var.A0.getChildAt(i);
            if (childAt instanceof qd2) {
                qd2 qd2Var = (qd2) childAt;
                if (qd2Var.getMessageObject() == k97Var) {
                    qd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        gw1 gw1Var = this.R;
        if (ijc.x(gw1Var.f) && gw1Var.c() == 0 && !gw1Var.rd && gw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        gw1 gw1Var = this.R;
        ArrayList arrayList = gw1Var.M6;
        if (j21.a) {
            if4.b("notify data set changed fragmentOpened=" + gw1Var.g6);
        }
        if (z && gw1Var.g6) {
            ne9 itemAnimator = gw1Var.A0.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        } else {
            gw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            if4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            k97 k97Var = (k97) arrayList.get(size);
            if (k97Var.l0) {
                size--;
            } else {
                TLRPC.Message message = k97Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = gw1Var.U6;
        if ((zArr[0] && (gw1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) gw1Var).fragmentBeginToShow;
            gw1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        k97 messageObject;
        String str;
        if (j21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            to9.s(str, sb);
        }
        gw1 gw1Var = this.R;
        z2 = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (!z2) {
            cs1Var.setItemAnimator(null);
        } else {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        }
        if (z && gw1Var.B0 != null) {
            ne9 itemAnimator2 = gw1Var.A0.getItemAnimator();
            es1 es1Var2 = gw1Var.B0;
            if (itemAnimator2 == es1Var2) {
                ef9 L = gw1Var.A0.L(i);
                if (L == null) {
                    es1Var2.getClass();
                } else {
                    es1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof qd2) && (messageObject = ((qd2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.r(i);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        gw1 gw1Var = this.R;
        ArrayList arrayList = gw1Var.M6;
        if (gw1Var.C0 != null && !this.M && !this.O) {
            int i3 = 0;
            if (!gw1Var.R4 && gw1Var.c8 != null) {
                int childCount = gw1Var.A0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = gw1Var.A0.getChildAt(i4);
                    if (childAt instanceof qd2) {
                        k97 messageObject = ((qd2) childAt).getMessageObject();
                        k97 k97Var = gw1Var.c8;
                        if (messageObject == k97Var) {
                            if (arrayList.indexOf(k97Var) >= 0) {
                                i2 = arrayList.indexOf(gw1Var.c8) + this.K;
                                i3 = gw1Var.h7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                gw1Var.C0.g1(i2, i3);
            }
        }
    }

    public final qd2 M(k97 k97Var, boolean z, boolean z2) {
        ArrayList arrayList;
        gw1 gw1Var = this.R;
        if (z) {
            int childCount = gw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = gw1Var.A0.getChildAt(i);
                if (childAt instanceof qd2) {
                    qd2 qd2Var = (qd2) childAt;
                    if (qd2Var.getMessageObject() == k97Var && TextUtils.equals(qd2Var.B5, qd2Var.S5.k.post_author)) {
                        qd2Var.w3(k97Var, qd2Var.getCurrentMessagesGroup(), qd2Var.I2(), qd2Var.J2(), qd2Var.A2(), qd2Var.E2());
                        return qd2Var;
                    }
                }
                i++;
                k97Var = k97Var;
            }
        }
        k97 k97Var2 = k97Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = gw1Var.M6;
        }
        int indexOf = arrayList.indexOf(k97Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = gw1.Od;
            gw1.Od = i2 + 1;
            k97Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.K + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.N():void");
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
        gw1 gw1Var = this.R;
        qm6 qm6Var = gw1Var.w8;
        if (gw1Var.e6.get(gw1Var.s4, 0) != 0) {
            TLRPC.User user = gw1Var.f;
            if (user == null || !user.bot || gw1Var.g4 != 0 || ((qm6Var.m() <= 0 || (((TL_bots.BotInfo) qm6Var.f(gw1Var.f.id)).description == null && ((TL_bots.BotInfo) qm6Var.f(gw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) qm6Var.f(gw1Var.f.id)).description_document == null)) && !ijc.B(gw1Var.f) && !ijc.w(gw1Var.f))) {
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
        gw1 gw1Var = this.R;
        if (gw1Var.e6.get(gw1Var.s4, 0) == 0 || i != this.y) {
            if (this.M) {
                arrayList = this.N;
            } else if (this.O) {
                arrayList = this.Q;
            } else {
                arrayList = gw1Var.M6;
            }
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                return ((k97) arrayList.get(i - i2)).m1;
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
        gw1 gw1Var = this.R;
        if (gw1Var.e6.get(gw1Var.s4, 0) == 0 || i != this.y) {
            if (i != this.s && i != this.w) {
                int i2 = this.K;
                if (i >= i2 && i < this.L) {
                    if (this.M) {
                        arrayList = this.N;
                    } else if (this.O) {
                        arrayList = this.Q;
                    } else {
                        arrayList = gw1Var.M6;
                    }
                    return ((k97) arrayList.get(i - i2)).U;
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
        if (j21.a) {
            if4.b("notify item changed " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        if (z && !gw1Var.c1) {
            ne9 itemAnimator = gw1Var.A0.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        } else {
            gw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (j21.a) {
            if4.b("notify item inserted " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (j21.a) {
            if4.b("notify item moved" + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (j21.a) {
            if4.b("notify item range changed " + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        gw1 gw1Var = this.R;
        ArrayList arrayList = gw1Var.M6;
        if (j21.a) {
            if4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            k97 k97Var = (k97) arrayList.get(i3 - i4);
            k97 k97Var2 = (k97) arrayList.get((i3 - this.K) - 1);
            if ((gw1Var.e != null && k97Var.a1() == k97Var2.a1()) || (gw1Var.f != null && k97Var.P3() == k97Var2.P3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (j21.a) {
            if4.b("notify item range removed" + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void r(int i) {
        boolean z;
        if (j21.a) {
            if4.b("notify item removed " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        cs1 cs1Var = gw1Var.A0;
        if (!z) {
            cs1Var.setItemAnimator(null);
        } else {
            ne9 itemAnimator = cs1Var.getItemAnimator();
            es1 es1Var = gw1Var.B0;
            if (itemAnimator != es1Var) {
                gw1Var.A0.setItemAnimator(es1Var);
            }
        }
        N();
        try {
            super.r(i);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.ef9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        qd2 qd2Var;
        int i2;
        int i3;
        mu1 mu1Var;
        int i4;
        wg2 wg2Var;
        int i5;
        gw1 gw1Var = this.R;
        if (i == 0) {
            i5 = ((e) gw1Var).currentAccount;
            qd2 qd2Var2 = new qd2(this.h, i5, true, gw1Var.bb, gw1Var.Da);
            qd2Var2.setResourcesProvider(gw1Var.Da);
            qv1 qv1Var = gw1Var.td;
            if (qv1Var == null) {
                qv1Var = new qv1(gw1Var);
                gw1Var.td = qv1Var;
            }
            qd2Var2.setDelegate(qv1Var);
            qd2Var2.lc = gw1Var.Nc;
            qd2Var = qd2Var2;
            if (gw1Var.h == null) {
                qd2Var2.setAllowAssistant(true);
                qd2Var = qd2Var2;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                km1 km1Var = new km1(gw1Var.Da, context, true);
                km1Var.setInvalidateColors(true);
                km1Var.setDelegate(new ku1(this));
                qd2Var = km1Var;
            } else {
                if (i == 2) {
                    wg2 wg2Var2 = new wg2(context, gw1Var.Da);
                    wg2Var = wg2Var2;
                    if (!gw1Var.T7()) {
                        qwb.X(wg2Var2.getTextView(), svb.wf, gw1Var.Da);
                        qwb.x(wg2Var2.getBackgroundLayout(), wg2Var2.getBackgroundLayout().getBackground(), svb.xf, gw1Var.Da, PorterDuff.Mode.MULTIPLY);
                        wg2Var = wg2Var2;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) gw1Var).currentAccount;
                        ?? lu1Var = new lu1(this, context, i4, gw1Var.Da);
                        lu1Var.setDelegate(new gf1(this, (byte) 10));
                        mu1Var = lu1Var;
                    } else if (i == 4) {
                        wg2Var = new vc2(context, gw1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) gw1Var).currentAccount;
                        wg2Var = new cjc(i3, gw1Var.Da, context);
                    } else if (i == 7) {
                        wg2Var = new km1(gw1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) gw1Var).currentAccount;
                        mu1Var = new mu1(this, context, i2, gw1Var.Da);
                    } else if (i == 10) {
                        ?? yd2Var = new yd2(context, gw1Var.Da);
                        qv1 qv1Var2 = gw1Var.td;
                        if (qv1Var2 == null) {
                            qv1Var2 = new qv1(gw1Var);
                            gw1Var.td = qv1Var2;
                        }
                        yd2Var.setDelegate(qv1Var2);
                        wg2Var = yd2Var;
                    } else {
                        qd2Var = null;
                    }
                    qd2Var = mu1Var;
                }
                qd2Var = wg2Var;
            }
        }
        return ez6.h(qd2Var, qd2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.ef9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.y(ef9):void");
    }
}
