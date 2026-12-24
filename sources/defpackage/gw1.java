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
public final class gw1 extends xn9 {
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
    public final yx1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public gw1(yx1 yx1Var, Context context) {
        boolean z;
        this.U = yx1Var;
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
        TLRPC.User user = yx1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    public final void F(boolean z) {
        yx1 yx1Var = this.U;
        if (uwc.w(yx1Var.f)) {
            if (z) {
                yx1Var.Cd = true;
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

    public final void H(fi7 fi7Var) {
        yx1 yx1Var = this.U;
        int childCount = yx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = yx1Var.E0.getChildAt(i);
            if (childAt instanceof eg2) {
                eg2 eg2Var = (eg2) childAt;
                if (eg2Var.getMessageObject() == fi7Var) {
                    eg2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        yx1 yx1Var = this.U;
        if (uwc.x(yx1Var.f) && yx1Var.c() == 0 && !yx1Var.Cd && yx1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        yx1 yx1Var = this.U;
        ArrayList arrayList = yx1Var.Q6;
        if (g41.a) {
            tk4.b("notify data set changed fragmentOpened=" + yx1Var.k6);
        }
        if (z && yx1Var.k6) {
            ep9 itemAnimator = yx1Var.E0.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        } else {
            yx1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            fi7 fi7Var = (fi7) arrayList.get(size);
            if (fi7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = fi7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = yx1Var.Y6;
        if ((zArr[0] && (yx1Var.h7 == 0 || zArr[1])) || z2) {
            z3 = ((e) yx1Var).fragmentBeginToShow;
            yx1Var.d5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        fi7 messageObject;
        String str;
        if (g41.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            dg9.s(str, sb);
        }
        yx1 yx1Var = this.U;
        z2 = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (!z2) {
            vt1Var.setItemAnimator(null);
        } else {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        }
        if (z && yx1Var.F0 != null) {
            ep9 itemAnimator2 = yx1Var.E0.getItemAnimator();
            xt1 xt1Var2 = yx1Var.F0;
            if (itemAnimator2 == xt1Var2) {
                vp9 N = yx1Var.E0.N(i);
                if (N == null) {
                    xt1Var2.getClass();
                } else {
                    xt1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof eg2) && (messageObject = ((eg2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        yx1 yx1Var = this.U;
        ArrayList arrayList = yx1Var.Q6;
        if (yx1Var.G0 != null && !this.P && !this.R) {
            int i3 = 0;
            if (!yx1Var.V4 && yx1Var.h8 != null) {
                int childCount = yx1Var.E0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = yx1Var.E0.getChildAt(i4);
                    if (childAt instanceof eg2) {
                        fi7 messageObject = ((eg2) childAt).getMessageObject();
                        fi7 fi7Var = yx1Var.h8;
                        if (messageObject == fi7Var) {
                            if (arrayList.indexOf(fi7Var) >= 0) {
                                i2 = arrayList.indexOf(yx1Var.h8) + this.N;
                                i3 = yx1Var.o7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                yx1Var.G0.g1(i2, i3);
            }
        }
    }

    public final eg2 M(fi7 fi7Var, boolean z, boolean z2) {
        ArrayList arrayList;
        yx1 yx1Var = this.U;
        if (z) {
            int childCount = yx1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = yx1Var.E0.getChildAt(i);
                if (childAt instanceof eg2) {
                    eg2 eg2Var = (eg2) childAt;
                    if (eg2Var.getMessageObject() == fi7Var && TextUtils.equals(eg2Var.F5, eg2Var.W5.k.post_author)) {
                        eg2Var.M3(fi7Var, eg2Var.getCurrentMessagesGroup(), eg2Var.U2(), eg2Var.V2(), eg2Var.L2(), eg2Var.P2());
                        return eg2Var;
                    }
                }
                i++;
                fi7Var = fi7Var;
            }
        }
        fi7 fi7Var2 = fi7Var;
        if (this.P) {
            arrayList = this.Q;
        } else if (this.R) {
            arrayList = this.T;
        } else {
            arrayList = yx1Var.Q6;
        }
        int indexOf = arrayList.indexOf(fi7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = yx1.Zd;
            yx1.Zd = i2 + 1;
            fi7Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.N + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.N():void");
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
        yx1 yx1Var = this.U;
        mv6 mv6Var = yx1Var.B8;
        if (yx1Var.i6.get(yx1Var.w4, 0) != 0) {
            TLRPC.User user = yx1Var.f;
            if (user == null || !user.bot || yx1Var.k4 != 0 || ((mv6Var.m() <= 0 || (((TL_bots.BotInfo) mv6Var.f(yx1Var.f.id)).description == null && ((TL_bots.BotInfo) mv6Var.f(yx1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) mv6Var.f(yx1Var.f.id)).description_document == null)) && !uwc.B(yx1Var.f) && !uwc.w(yx1Var.f))) {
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
        yx1 yx1Var = this.U;
        if (yx1Var.i6.get(yx1Var.w4, 0) == 0 || i != this.y) {
            if (this.P) {
                arrayList = this.Q;
            } else if (this.R) {
                arrayList = this.T;
            } else {
                arrayList = yx1Var.Q6;
            }
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                return ((fi7) arrayList.get(i - i2)).m1;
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
        yx1 yx1Var = this.U;
        if (yx1Var.i6.get(yx1Var.w4, 0) != 0 && i == this.y) {
            fe2 fe2Var = fe2.a;
            return 3;
        } else if (i != this.s && i != this.w) {
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                if (this.P) {
                    arrayList = this.Q;
                } else if (this.R) {
                    arrayList = this.T;
                } else {
                    arrayList = yx1Var.Q6;
                }
                return fe2.c((fi7) arrayList.get(i - i2)).ordinal();
            } else if (i == this.x) {
                fe2 fe2Var2 = fe2.a;
                return 3;
            } else if (i == this.H) {
                fe2 fe2Var3 = fe2.a;
                return 6;
            } else if (i != this.L && i != this.K) {
                if (i == this.M) {
                    fe2 fe2Var4 = fe2.a;
                    return 8;
                }
                fe2 fe2Var5 = fe2.a;
                return 4;
            } else {
                fe2 fe2Var6 = fe2.a;
                return 7;
            }
        } else {
            fe2 fe2Var7 = fe2.a;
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
        if (g41.a) {
            tk4.b("notify item changed " + i);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        if (z && !yx1Var.g1) {
            ep9 itemAnimator = yx1Var.E0.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        } else {
            yx1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item inserted " + i);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (!z) {
            vt1Var.setItemAnimator(null);
        } else {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item moved" + i + ":" + i2);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (!z) {
            vt1Var.setItemAnimator(null);
        } else {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item range changed " + i + ":" + i2);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (!z) {
            vt1Var.setItemAnimator(null);
        } else {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        yx1 yx1Var = this.U;
        ArrayList arrayList = yx1Var.Q6;
        if (g41.a) {
            tk4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (!z) {
            vt1Var.setItemAnimator(null);
        } else {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            fi7 fi7Var = (fi7) arrayList.get(i3 - i4);
            fi7 fi7Var2 = (fi7) arrayList.get((i3 - this.N) - 1);
            if ((yx1Var.e != null && fi7Var.d1() == fi7Var2.d1()) || (yx1Var.f != null && fi7Var.a4() == fi7Var2.a4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item range removed" + i + ":" + i2);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (!z) {
            vt1Var.setItemAnimator(null);
        } else {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (g41.a) {
            tk4.b("notify item removed " + i);
        }
        yx1 yx1Var = this.U;
        z = ((e) yx1Var).fragmentBeginToShow;
        vt1 vt1Var = yx1Var.E0;
        if (!z) {
            vt1Var.setItemAnimator(null);
        } else {
            ep9 itemAnimator = vt1Var.getItemAnimator();
            xt1 xt1Var = yx1Var.F0;
            if (itemAnimator != xt1Var) {
                yx1Var.E0.setItemAnimator(xt1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.vp9 r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        eg2 eg2Var;
        int i2;
        int i3;
        cw1 cw1Var;
        int i4;
        qj2 qj2Var;
        int i5;
        fe2 fe2Var = fe2.P[i];
        fe2 fe2Var2 = fe2.a;
        yx1 yx1Var = this.U;
        if (fe2Var == fe2Var2) {
            i5 = ((e) yx1Var).currentAccount;
            eg2 eg2Var2 = new eg2(this.h, i5, true, yx1Var.kb, yx1Var.Ma);
            eg2Var2.setResourcesProvider(yx1Var.Ma);
            ix1 ix1Var = yx1Var.Ed;
            if (ix1Var == null) {
                ix1Var = new ix1(yx1Var);
                yx1Var.Ed = ix1Var;
            }
            eg2Var2.setDelegate(ix1Var);
            eg2Var2.vc = yx1Var.Yc;
            eg2Var = eg2Var2;
            if (yx1Var.h == null) {
                eg2Var2.setAllowAssistant(true);
                eg2Var = eg2Var2;
            }
        } else {
            boolean b = fe2Var.b();
            Context context = this.h;
            if (b) {
                fo1 z = fo1.z(context, fe2Var, true, yx1Var.Ma);
                z.setAlwaysVisibleToUser(true);
                z.setInvalidateColors(true);
                z.setDelegate(new aw1(this));
                eg2Var = z;
            } else {
                if (fe2Var == fe2.c) {
                    qj2 qj2Var2 = new qj2(context, yx1Var.Ma);
                    qj2Var = qj2Var2;
                    if (!yxa.B0) {
                        n9c.X(qj2Var2.getTextView(), l8c.qf, yx1Var.Ma);
                        n9c.x(qj2Var2.getBackgroundLayout(), qj2Var2.getBackgroundLayout().getBackground(), l8c.rf, yx1Var.Ma, PorterDuff.Mode.MULTIPLY);
                        qj2Var = qj2Var2;
                    }
                } else {
                    if (fe2Var == fe2.d) {
                        i4 = ((e) yx1Var).currentAccount;
                        ?? bw1Var = new bw1(this, context, i4, yx1Var.Ma);
                        bw1Var.setDelegate(new af1(this, (byte) 12));
                        cw1Var = bw1Var;
                    } else if (fe2Var == fe2.e) {
                        qj2Var = new hf2(context, yx1Var.Ma);
                    } else if (fe2Var == fe2.h) {
                        i3 = ((e) yx1Var).currentAccount;
                        qj2Var = new pwc(i3, yx1Var.Ma, context);
                    } else if (fe2Var == fe2.n) {
                        qj2Var = new fo1(yx1Var.Ma, context, false);
                    } else if (fe2Var == fe2.r) {
                        i2 = ((e) yx1Var).currentAccount;
                        cw1Var = new cw1(this, context, i2, yx1Var.Ma);
                    } else if (fe2Var == fe2.s) {
                        ?? ng2Var = new ng2(context, yx1Var.Ma);
                        ix1 ix1Var2 = yx1Var.Ed;
                        if (ix1Var2 == null) {
                            ix1Var2 = new ix1(yx1Var);
                            yx1Var.Ed = ix1Var2;
                        }
                        ng2Var.setDelegate(ix1Var2);
                        qj2Var = ng2Var;
                    } else {
                        eg2Var = null;
                    }
                    eg2Var = cw1Var;
                }
                eg2Var = qj2Var;
            }
        }
        return yz6.g(eg2Var, eg2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.vp9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw1.y(vp9):void");
    }
}
