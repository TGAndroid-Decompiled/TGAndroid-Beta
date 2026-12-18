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
public final class iv1 extends dm9 {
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
    public final zw1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public iv1(zw1 zw1Var, Context context) {
        boolean z;
        this.U = zw1Var;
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
        TLRPC.User user = zw1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    public final void F(boolean z) {
        zw1 zw1Var = this.U;
        if (muc.w(zw1Var.f)) {
            if (z) {
                zw1Var.yd = true;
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
        return this.U.P6;
    }

    public final void H(ug7 ug7Var) {
        zw1 zw1Var = this.U;
        int childCount = zw1Var.D0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zw1Var.D0.getChildAt(i);
            if (childAt instanceof bf2) {
                bf2 bf2Var = (bf2) childAt;
                if (bf2Var.getMessageObject() == ug7Var) {
                    bf2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        zw1 zw1Var = this.U;
        if (muc.x(zw1Var.f) && zw1Var.c() == 0 && !zw1Var.yd && zw1Var.j4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        zw1 zw1Var = this.U;
        ArrayList arrayList = zw1Var.P6;
        if (g31.a) {
            pj4.b("notify data set changed fragmentOpened=" + zw1Var.j6);
        }
        if (z && zw1Var.j6) {
            ln9 itemAnimator = zw1Var.D0.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        } else {
            zw1Var.D0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            ug7 ug7Var = (ug7) arrayList.get(size);
            if (ug7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = ug7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = zw1Var.X6;
        if ((zArr[0] && (zw1Var.g7 == 0 || zArr[1])) || z2) {
            z3 = ((e) zw1Var).fragmentBeginToShow;
            zw1Var.d5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        ug7 messageObject;
        String str;
        if (g31.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            le9.s(str, sb);
        }
        zw1 zw1Var = this.U;
        z2 = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (!z2) {
            xs1Var.setItemAnimator(null);
        } else {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        }
        if (z && zw1Var.E0 != null) {
            ln9 itemAnimator2 = zw1Var.D0.getItemAnimator();
            zs1 zs1Var2 = zw1Var.E0;
            if (itemAnimator2 == zs1Var2) {
                co9 N = zw1Var.D0.N(i);
                if (N == null) {
                    zs1Var2.getClass();
                } else {
                    zs1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof bf2) && (messageObject = ((bf2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        zw1 zw1Var = this.U;
        ArrayList arrayList = zw1Var.P6;
        if (zw1Var.F0 != null && !this.P && !this.R) {
            int i3 = 0;
            if (!zw1Var.U4 && zw1Var.f8 != null) {
                int childCount = zw1Var.D0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = zw1Var.D0.getChildAt(i4);
                    if (childAt instanceof bf2) {
                        ug7 messageObject = ((bf2) childAt).getMessageObject();
                        ug7 ug7Var = zw1Var.f8;
                        if (messageObject == ug7Var) {
                            if (arrayList.indexOf(ug7Var) >= 0) {
                                i2 = arrayList.indexOf(zw1Var.f8) + this.N;
                                i3 = zw1Var.n7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                zw1Var.F0.g1(i2, i3);
            }
        }
    }

    public final bf2 M(ug7 ug7Var, boolean z, boolean z2) {
        ArrayList arrayList;
        zw1 zw1Var = this.U;
        if (z) {
            int childCount = zw1Var.D0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = zw1Var.D0.getChildAt(i);
                if (childAt instanceof bf2) {
                    bf2 bf2Var = (bf2) childAt;
                    if (bf2Var.getMessageObject() == ug7Var && TextUtils.equals(bf2Var.F5, bf2Var.W5.k.post_author)) {
                        bf2Var.D3(ug7Var, bf2Var.getCurrentMessagesGroup(), bf2Var.M2(), bf2Var.N2(), bf2Var.D2(), bf2Var.H2());
                        return bf2Var;
                    }
                }
                i++;
                ug7Var = ug7Var;
            }
        }
        ug7 ug7Var2 = ug7Var;
        if (this.P) {
            arrayList = this.Q;
        } else if (this.R) {
            arrayList = this.T;
        } else {
            arrayList = zw1Var.P6;
        }
        int indexOf = arrayList.indexOf(ug7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = zw1.Vd;
            zw1.Vd = i2 + 1;
            ug7Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.N + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv1.N():void");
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
        zw1 zw1Var = this.U;
        cu6 cu6Var = zw1Var.z8;
        if (zw1Var.h6.get(zw1Var.v4, 0) != 0) {
            TLRPC.User user = zw1Var.f;
            if (user == null || !user.bot || zw1Var.j4 != 0 || ((cu6Var.m() <= 0 || (((TL_bots.BotInfo) cu6Var.f(zw1Var.f.id)).description == null && ((TL_bots.BotInfo) cu6Var.f(zw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) cu6Var.f(zw1Var.f.id)).description_document == null)) && !muc.B(zw1Var.f) && !muc.w(zw1Var.f))) {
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
        zw1 zw1Var = this.U;
        if (zw1Var.h6.get(zw1Var.v4, 0) == 0 || i != this.y) {
            if (this.P) {
                arrayList = this.Q;
            } else if (this.R) {
                arrayList = this.T;
            } else {
                arrayList = zw1Var.P6;
            }
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                return ((ug7) arrayList.get(i - i2)).m1;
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
        zw1 zw1Var = this.U;
        if (zw1Var.h6.get(zw1Var.v4, 0) != 0 && i == this.y) {
            ed2 ed2Var = ed2.a;
            return 3;
        } else if (i != this.s && i != this.w) {
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                if (this.P) {
                    arrayList = this.Q;
                } else if (this.R) {
                    arrayList = this.T;
                } else {
                    arrayList = zw1Var.P6;
                }
                return ed2.c((ug7) arrayList.get(i - i2)).ordinal();
            } else if (i == this.x) {
                ed2 ed2Var2 = ed2.a;
                return 3;
            } else if (i == this.H) {
                ed2 ed2Var3 = ed2.a;
                return 6;
            } else if (i != this.L && i != this.K) {
                if (i == this.M) {
                    ed2 ed2Var4 = ed2.a;
                    return 8;
                }
                ed2 ed2Var5 = ed2.a;
                return 4;
            } else {
                ed2 ed2Var6 = ed2.a;
                return 7;
            }
        } else {
            ed2 ed2Var7 = ed2.a;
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
        if (g31.a) {
            pj4.b("notify item changed " + i);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        if (z && !zw1Var.f1) {
            ln9 itemAnimator = zw1Var.D0.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        } else {
            zw1Var.D0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item inserted " + i);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (!z) {
            xs1Var.setItemAnimator(null);
        } else {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item moved" + i + ":" + i2);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (!z) {
            xs1Var.setItemAnimator(null);
        } else {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item range changed " + i + ":" + i2);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (!z) {
            xs1Var.setItemAnimator(null);
        } else {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        zw1 zw1Var = this.U;
        ArrayList arrayList = zw1Var.P6;
        if (g31.a) {
            pj4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (!z) {
            xs1Var.setItemAnimator(null);
        } else {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            ug7 ug7Var = (ug7) arrayList.get(i3 - i4);
            ug7 ug7Var2 = (ug7) arrayList.get((i3 - this.N) - 1);
            if ((zw1Var.e != null && ug7Var.a1() == ug7Var2.a1()) || (zw1Var.f != null && ug7Var.T3() == ug7Var2.T3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item range removed" + i + ":" + i2);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (!z) {
            xs1Var.setItemAnimator(null);
        } else {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (g31.a) {
            pj4.b("notify item removed " + i);
        }
        zw1 zw1Var = this.U;
        z = ((e) zw1Var).fragmentBeginToShow;
        xs1 xs1Var = zw1Var.D0;
        if (!z) {
            xs1Var.setItemAnimator(null);
        } else {
            ln9 itemAnimator = xs1Var.getItemAnimator();
            zs1 zs1Var = zw1Var.E0;
            if (itemAnimator != zs1Var) {
                zw1Var.D0.setItemAnimator(zs1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.co9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv1.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        bf2 bf2Var;
        int i2;
        int i3;
        ev1 ev1Var;
        int i4;
        mi2 mi2Var;
        int i5;
        ed2 ed2Var = ed2.P[i];
        ed2 ed2Var2 = ed2.a;
        zw1 zw1Var = this.U;
        if (ed2Var == ed2Var2) {
            i5 = ((e) zw1Var).currentAccount;
            bf2 bf2Var2 = new bf2(this.h, i5, true, zw1Var.ib, zw1Var.Ka);
            bf2Var2.setResourcesProvider(zw1Var.Ka);
            jw1 jw1Var = zw1Var.Ad;
            if (jw1Var == null) {
                jw1Var = new jw1(zw1Var);
                zw1Var.Ad = jw1Var;
            }
            bf2Var2.setDelegate(jw1Var);
            bf2Var2.vc = zw1Var.Uc;
            bf2Var = bf2Var2;
            if (zw1Var.h == null) {
                bf2Var2.setAllowAssistant(true);
                bf2Var = bf2Var2;
            }
        } else {
            boolean b = ed2Var.b();
            Context context = this.h;
            if (b) {
                hn1 A = hn1.A(context, ed2Var, true, zw1Var.Ka);
                A.setAlwaysVisibleToUser(true);
                A.setInvalidateColors(true);
                A.setDelegate(new cv1(this));
                bf2Var = A;
            } else {
                if (ed2Var == ed2.c) {
                    mi2 mi2Var2 = new mi2(context, zw1Var.Ka);
                    mi2Var = mi2Var2;
                    if (!zw1Var.X7()) {
                        m7c.X(mi2Var2.getTextView(), j6c.qf, zw1Var.Ka);
                        m7c.x(mi2Var2.getBackgroundLayout(), mi2Var2.getBackgroundLayout().getBackground(), j6c.rf, zw1Var.Ka, PorterDuff.Mode.MULTIPLY);
                        mi2Var = mi2Var2;
                    }
                } else {
                    if (ed2Var == ed2.d) {
                        i4 = ((e) zw1Var).currentAccount;
                        ?? dv1Var = new dv1(this, context, i4, zw1Var.Ka);
                        dv1Var.setDelegate(new wf1(this, (byte) 10));
                        ev1Var = dv1Var;
                    } else if (ed2Var == ed2.e) {
                        mi2Var = new ge2(context, zw1Var.Ka);
                    } else if (ed2Var == ed2.h) {
                        i3 = ((e) zw1Var).currentAccount;
                        mi2Var = new huc(i3, zw1Var.Ka, context);
                    } else if (ed2Var == ed2.n) {
                        mi2Var = new hn1(zw1Var.Ka, context, false);
                    } else if (ed2Var == ed2.r) {
                        i2 = ((e) zw1Var).currentAccount;
                        ev1Var = new ev1(this, context, i2, zw1Var.Ka);
                    } else if (ed2Var == ed2.s) {
                        ?? jf2Var = new jf2(context, zw1Var.Ka);
                        jw1 jw1Var2 = zw1Var.Ad;
                        if (jw1Var2 == null) {
                            jw1Var2 = new jw1(zw1Var);
                            zw1Var.Ad = jw1Var2;
                        }
                        jf2Var.setDelegate(jw1Var2);
                        mi2Var = jf2Var;
                    } else {
                        bf2Var = null;
                    }
                    bf2Var = ev1Var;
                }
                bf2Var = mi2Var;
            }
        }
        return ny6.g(bf2Var, bf2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.co9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv1.y(co9):void");
    }
}
