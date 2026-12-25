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
public final class ew1 extends xm9 {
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
    public final wx1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public ew1(wx1 wx1Var, Context context) {
        boolean z;
        this.U = wx1Var;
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
        TLRPC.User user = wx1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    public final void F(boolean z) {
        wx1 wx1Var = this.U;
        if (lvc.w(wx1Var.f)) {
            if (z) {
                wx1Var.Cd = true;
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
        return this.U.Q6;
    }

    public final void H(qh7 qh7Var) {
        wx1 wx1Var = this.U;
        int childCount = wx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = wx1Var.E0.getChildAt(i);
            if (childAt instanceof dg2) {
                dg2 dg2Var = (dg2) childAt;
                if (dg2Var.getMessageObject() == qh7Var) {
                    dg2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        wx1 wx1Var = this.U;
        if (lvc.x(wx1Var.f) && wx1Var.c() == 0 && !wx1Var.Cd && wx1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        wx1 wx1Var = this.U;
        ArrayList arrayList = wx1Var.Q6;
        if (e41.a) {
            rk4.b("notify data set changed fragmentOpened=" + wx1Var.k6);
        }
        if (z && wx1Var.k6) {
            eo9 itemAnimator = wx1Var.E0.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        } else {
            wx1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            rk4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            qh7 qh7Var = (qh7) arrayList.get(size);
            if (qh7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = qh7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = wx1Var.Y6;
        if ((zArr[0] && (wx1Var.h7 == 0 || zArr[1])) || z2) {
            z3 = ((e) wx1Var).fragmentBeginToShow;
            wx1Var.d5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        qh7 messageObject;
        String str;
        if (e41.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            hd9.r(str, sb);
        }
        wx1 wx1Var = this.U;
        z2 = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (!z2) {
            tt1Var.setItemAnimator(null);
        } else {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        }
        if (z && wx1Var.F0 != null) {
            eo9 itemAnimator2 = wx1Var.E0.getItemAnimator();
            vt1 vt1Var2 = wx1Var.F0;
            if (itemAnimator2 == vt1Var2) {
                vo9 N = wx1Var.E0.N(i);
                if (N == null) {
                    vt1Var2.getClass();
                } else {
                    vt1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof dg2) && (messageObject = ((dg2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        wx1 wx1Var = this.U;
        ArrayList arrayList = wx1Var.Q6;
        if (wx1Var.G0 != null && !this.P && !this.R) {
            int i3 = 0;
            if (!wx1Var.V4 && wx1Var.h8 != null) {
                int childCount = wx1Var.E0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = wx1Var.E0.getChildAt(i4);
                    if (childAt instanceof dg2) {
                        qh7 messageObject = ((dg2) childAt).getMessageObject();
                        qh7 qh7Var = wx1Var.h8;
                        if (messageObject == qh7Var) {
                            if (arrayList.indexOf(qh7Var) >= 0) {
                                i2 = arrayList.indexOf(wx1Var.h8) + this.N;
                                i3 = wx1Var.o7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                wx1Var.G0.g1(i2, i3);
            }
        }
    }

    public final dg2 M(qh7 qh7Var, boolean z, boolean z2) {
        ArrayList arrayList;
        wx1 wx1Var = this.U;
        if (z) {
            int childCount = wx1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = wx1Var.E0.getChildAt(i);
                if (childAt instanceof dg2) {
                    dg2 dg2Var = (dg2) childAt;
                    if (dg2Var.getMessageObject() == qh7Var && TextUtils.equals(dg2Var.F5, dg2Var.W5.k.post_author)) {
                        dg2Var.M3(qh7Var, dg2Var.getCurrentMessagesGroup(), dg2Var.U2(), dg2Var.V2(), dg2Var.L2(), dg2Var.P2());
                        return dg2Var;
                    }
                }
                i++;
                qh7Var = qh7Var;
            }
        }
        qh7 qh7Var2 = qh7Var;
        if (this.P) {
            arrayList = this.Q;
        } else if (this.R) {
            arrayList = this.T;
        } else {
            arrayList = wx1Var.Q6;
        }
        int indexOf = arrayList.indexOf(qh7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = wx1.Zd;
            wx1.Zd = i2 + 1;
            qh7Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.N + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.N():void");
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
        wx1 wx1Var = this.U;
        jv6 jv6Var = wx1Var.B8;
        if (wx1Var.i6.get(wx1Var.w4, 0) != 0) {
            TLRPC.User user = wx1Var.f;
            if (user == null || !user.bot || wx1Var.k4 != 0 || ((jv6Var.m() <= 0 || (((TL_bots.BotInfo) jv6Var.f(wx1Var.f.id)).description == null && ((TL_bots.BotInfo) jv6Var.f(wx1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) jv6Var.f(wx1Var.f.id)).description_document == null)) && !lvc.B(wx1Var.f) && !lvc.w(wx1Var.f))) {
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
        wx1 wx1Var = this.U;
        if (wx1Var.i6.get(wx1Var.w4, 0) == 0 || i != this.y) {
            if (this.P) {
                arrayList = this.Q;
            } else if (this.R) {
                arrayList = this.T;
            } else {
                arrayList = wx1Var.Q6;
            }
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                return ((qh7) arrayList.get(i - i2)).m1;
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
        wx1 wx1Var = this.U;
        if (wx1Var.i6.get(wx1Var.w4, 0) != 0 && i == this.y) {
            ee2 ee2Var = ee2.a;
            return 3;
        } else if (i != this.s && i != this.w) {
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                if (this.P) {
                    arrayList = this.Q;
                } else if (this.R) {
                    arrayList = this.T;
                } else {
                    arrayList = wx1Var.Q6;
                }
                return ee2.c((qh7) arrayList.get(i - i2)).ordinal();
            } else if (i == this.x) {
                ee2 ee2Var2 = ee2.a;
                return 3;
            } else if (i == this.H) {
                ee2 ee2Var3 = ee2.a;
                return 6;
            } else if (i != this.L && i != this.K) {
                if (i == this.M) {
                    ee2 ee2Var4 = ee2.a;
                    return 8;
                }
                ee2 ee2Var5 = ee2.a;
                return 4;
            } else {
                ee2 ee2Var6 = ee2.a;
                return 7;
            }
        } else {
            ee2 ee2Var7 = ee2.a;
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
        if (e41.a) {
            rk4.b("notify item changed " + i);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        if (z && !wx1Var.g1) {
            eo9 itemAnimator = wx1Var.E0.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        } else {
            wx1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item inserted " + i);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (!z) {
            tt1Var.setItemAnimator(null);
        } else {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item moved" + i + ":" + i2);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (!z) {
            tt1Var.setItemAnimator(null);
        } else {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item range changed " + i + ":" + i2);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (!z) {
            tt1Var.setItemAnimator(null);
        } else {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        wx1 wx1Var = this.U;
        ArrayList arrayList = wx1Var.Q6;
        if (e41.a) {
            rk4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (!z) {
            tt1Var.setItemAnimator(null);
        } else {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            qh7 qh7Var = (qh7) arrayList.get(i3 - i4);
            qh7 qh7Var2 = (qh7) arrayList.get((i3 - this.N) - 1);
            if ((wx1Var.e != null && qh7Var.d1() == qh7Var2.d1()) || (wx1Var.f != null && qh7Var.a4() == qh7Var2.a4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item range removed" + i + ":" + i2);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (!z) {
            tt1Var.setItemAnimator(null);
        } else {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (e41.a) {
            rk4.b("notify item removed " + i);
        }
        wx1 wx1Var = this.U;
        z = ((e) wx1Var).fragmentBeginToShow;
        tt1 tt1Var = wx1Var.E0;
        if (!z) {
            tt1Var.setItemAnimator(null);
        } else {
            eo9 itemAnimator = tt1Var.getItemAnimator();
            vt1 vt1Var = wx1Var.F0;
            if (itemAnimator != vt1Var) {
                wx1Var.E0.setItemAnimator(vt1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.vo9 r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        dg2 dg2Var;
        int i2;
        int i3;
        aw1 aw1Var;
        int i4;
        oj2 oj2Var;
        int i5;
        ee2 ee2Var = ee2.P[i];
        ee2 ee2Var2 = ee2.a;
        wx1 wx1Var = this.U;
        if (ee2Var == ee2Var2) {
            i5 = ((e) wx1Var).currentAccount;
            dg2 dg2Var2 = new dg2(this.h, i5, true, wx1Var.kb, wx1Var.Ma);
            dg2Var2.setResourcesProvider(wx1Var.Ma);
            gx1 gx1Var = wx1Var.Ed;
            if (gx1Var == null) {
                gx1Var = new gx1(wx1Var);
                wx1Var.Ed = gx1Var;
            }
            dg2Var2.setDelegate(gx1Var);
            dg2Var2.vc = wx1Var.Yc;
            dg2Var = dg2Var2;
            if (wx1Var.h == null) {
                dg2Var2.setAllowAssistant(true);
                dg2Var = dg2Var2;
            }
        } else {
            boolean b = ee2Var.b();
            Context context = this.h;
            if (b) {
                do1 z = do1.z(context, ee2Var, true, wx1Var.Ma);
                z.setAlwaysVisibleToUser(true);
                z.setInvalidateColors(true);
                z.setDelegate(new yv1(this));
                dg2Var = z;
            } else {
                if (ee2Var == ee2.c) {
                    oj2 oj2Var2 = new oj2(context, wx1Var.Ma);
                    oj2Var = oj2Var2;
                    if (!xwa.B0) {
                        f8c.X(oj2Var2.getTextView(), d7c.qf, wx1Var.Ma);
                        f8c.x(oj2Var2.getBackgroundLayout(), oj2Var2.getBackgroundLayout().getBackground(), d7c.rf, wx1Var.Ma, PorterDuff.Mode.MULTIPLY);
                        oj2Var = oj2Var2;
                    }
                } else {
                    if (ee2Var == ee2.d) {
                        i4 = ((e) wx1Var).currentAccount;
                        ?? zv1Var = new zv1(this, context, i4, wx1Var.Ma);
                        zv1Var.setDelegate(new ye1(this, (byte) 12));
                        aw1Var = zv1Var;
                    } else if (ee2Var == ee2.e) {
                        oj2Var = new gf2(context, wx1Var.Ma);
                    } else if (ee2Var == ee2.h) {
                        i3 = ((e) wx1Var).currentAccount;
                        oj2Var = new gvc(i3, wx1Var.Ma, context);
                    } else if (ee2Var == ee2.n) {
                        oj2Var = new do1(wx1Var.Ma, context, false);
                    } else if (ee2Var == ee2.r) {
                        i2 = ((e) wx1Var).currentAccount;
                        aw1Var = new aw1(this, context, i2, wx1Var.Ma);
                    } else if (ee2Var == ee2.s) {
                        ?? lg2Var = new lg2(context, wx1Var.Ma);
                        gx1 gx1Var2 = wx1Var.Ed;
                        if (gx1Var2 == null) {
                            gx1Var2 = new gx1(wx1Var);
                            wx1Var.Ed = gx1Var2;
                        }
                        lg2Var.setDelegate(gx1Var2);
                        oj2Var = lg2Var;
                    } else {
                        dg2Var = null;
                    }
                    dg2Var = aw1Var;
                }
                dg2Var = oj2Var;
            }
        }
        return jz6.h(dg2Var, dg2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.vo9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew1.y(vo9):void");
    }
}
