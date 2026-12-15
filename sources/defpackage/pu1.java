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
public final class pu1 extends if9 {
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
    public final boolean D(hh9 hh9Var) {
        return false;
    }

    public final void F(boolean z) {
        gw1 gw1Var = this.R;
        if (wlc.w(gw1Var.f)) {
            if (z) {
                gw1Var.ud = true;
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

    public final void H(db7 db7Var) {
        gw1 gw1Var = this.R;
        int childCount = gw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gw1Var.A0.getChildAt(i);
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                if (yd2Var.getMessageObject() == db7Var) {
                    yd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        gw1 gw1Var = this.R;
        if (wlc.x(gw1Var.f) && gw1Var.c() == 0 && !gw1Var.ud && gw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        gw1 gw1Var = this.R;
        ArrayList arrayList = gw1Var.M6;
        if (o21.a) {
            cg4.b("notify data set changed fragmentOpened=" + gw1Var.g6);
        }
        if (z && gw1Var.g6) {
            qg9 itemAnimator = gw1Var.A0.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        } else {
            gw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            cg4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            db7 db7Var = (db7) arrayList.get(size);
            if (db7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = db7Var.k;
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
            gw1Var.W4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        db7 messageObject;
        String str;
        if (o21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            ss9.r(str, sb);
        }
        gw1 gw1Var = this.R;
        z2 = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (!z2) {
            es1Var.setItemAnimator(null);
        } else {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        }
        if (z && gw1Var.B0 != null) {
            qg9 itemAnimator2 = gw1Var.A0.getItemAnimator();
            gs1 gs1Var2 = gw1Var.B0;
            if (itemAnimator2 == gs1Var2) {
                hh9 M = gw1Var.A0.M(i);
                if (M == null) {
                    gs1Var2.getClass();
                } else {
                    gs1Var2.S.add(M);
                    View view = M.a;
                    if ((view instanceof yd2) && (messageObject = ((yd2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            cg4.g(e, true);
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
                    if (childAt instanceof yd2) {
                        db7 messageObject = ((yd2) childAt).getMessageObject();
                        db7 db7Var = gw1Var.c8;
                        if (messageObject == db7Var) {
                            if (arrayList.indexOf(db7Var) >= 0) {
                                i2 = arrayList.indexOf(gw1Var.c8) + this.K;
                                i3 = gw1Var.g7(childAt);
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

    public final yd2 M(db7 db7Var, boolean z, boolean z2) {
        ArrayList arrayList;
        gw1 gw1Var = this.R;
        if (z) {
            int childCount = gw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = gw1Var.A0.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject() == db7Var && TextUtils.equals(yd2Var.C5, yd2Var.T5.k.post_author)) {
                        yd2Var.B3(db7Var, yd2Var.getCurrentMessagesGroup(), yd2Var.L2(), yd2Var.M2(), yd2Var.C2(), yd2Var.G2());
                        return yd2Var;
                    }
                }
                i++;
                db7Var = db7Var;
            }
        }
        db7 db7Var2 = db7Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = gw1Var.M6;
        }
        int indexOf = arrayList.indexOf(db7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = gw1.Rd;
            gw1.Rd = i2 + 1;
            db7Var2.m1 = i2;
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
        wo6 wo6Var = gw1Var.w8;
        if (gw1Var.e6.get(gw1Var.s4, 0) != 0) {
            TLRPC.User user = gw1Var.f;
            if (user == null || !user.bot || gw1Var.g4 != 0 || ((wo6Var.m() <= 0 || (((TL_bots.BotInfo) wo6Var.f(gw1Var.f.id)).description == null && ((TL_bots.BotInfo) wo6Var.f(gw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) wo6Var.f(gw1Var.f.id)).description_document == null)) && !wlc.B(gw1Var.f) && !wlc.w(gw1Var.f))) {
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
                return ((db7) arrayList.get(i - i2)).m1;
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
        if (gw1Var.e6.get(gw1Var.s4, 0) != 0 && i == this.y) {
            bc2 bc2Var = bc2.a;
            return 3;
        } else if (i != this.s && i != this.w) {
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                if (this.M) {
                    arrayList = this.N;
                } else if (this.O) {
                    arrayList = this.Q;
                } else {
                    arrayList = gw1Var.M6;
                }
                return bc2.c((db7) arrayList.get(i - i2)).ordinal();
            } else if (i == this.x) {
                bc2 bc2Var2 = bc2.a;
                return 3;
            } else if (i == this.E) {
                bc2 bc2Var3 = bc2.a;
                return 6;
            } else if (i != this.I && i != this.H) {
                if (i == this.J) {
                    bc2 bc2Var4 = bc2.a;
                    return 8;
                }
                bc2 bc2Var5 = bc2.a;
                return 4;
            } else {
                bc2 bc2Var6 = bc2.a;
                return 7;
            }
        } else {
            bc2 bc2Var7 = bc2.a;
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
        if (o21.a) {
            cg4.b("notify item changed " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        if (z && !gw1Var.c1) {
            qg9 itemAnimator = gw1Var.A0.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        } else {
            gw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item inserted " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item moved" + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item range changed " + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        gw1 gw1Var = this.R;
        ArrayList arrayList = gw1Var.M6;
        if (o21.a) {
            cg4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            db7 db7Var = (db7) arrayList.get(i3 - i4);
            db7 db7Var2 = (db7) arrayList.get((i3 - this.K) - 1);
            if ((gw1Var.e != null && db7Var.a1() == db7Var2.a1()) || (gw1Var.f != null && db7Var.Q3() == db7Var2.Q3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item range removed" + i + ":" + i2);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (o21.a) {
            cg4.b("notify item removed " + i);
        }
        gw1 gw1Var = this.R;
        z = ((e) gw1Var).fragmentBeginToShow;
        es1 es1Var = gw1Var.A0;
        if (!z) {
            es1Var.setItemAnimator(null);
        } else {
            qg9 itemAnimator = es1Var.getItemAnimator();
            gs1 gs1Var = gw1Var.B0;
            if (itemAnimator != gs1Var) {
                gw1Var.A0.setItemAnimator(gs1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.hh9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        yd2 yd2Var;
        int i2;
        int i3;
        mu1 mu1Var;
        int i4;
        jh2 jh2Var;
        int i5;
        bc2 bc2Var = bc2.M[i];
        bc2 bc2Var2 = bc2.a;
        gw1 gw1Var = this.R;
        if (bc2Var == bc2Var2) {
            i5 = ((e) gw1Var).currentAccount;
            yd2 yd2Var2 = new yd2(this.h, i5, true, gw1Var.eb, gw1Var.Ga);
            yd2Var2.setResourcesProvider(gw1Var.Ga);
            qv1 qv1Var = gw1Var.wd;
            if (qv1Var == null) {
                qv1Var = new qv1(gw1Var);
                gw1Var.wd = qv1Var;
            }
            yd2Var2.setDelegate(qv1Var);
            yd2Var2.oc = gw1Var.Qc;
            yd2Var = yd2Var2;
            if (gw1Var.h == null) {
                yd2Var2.setAllowAssistant(true);
                yd2Var = yd2Var2;
            }
        } else {
            boolean b = bc2Var.b();
            Context context = this.h;
            if (b) {
                lm1 D = lm1.D(context, bc2Var, true, gw1Var.Ga);
                D.setAlwaysVisibleToUser(true);
                D.setInvalidateColors(true);
                D.setDelegate(new ku1(this));
                yd2Var = D;
            } else {
                if (bc2Var == bc2.c) {
                    jh2 jh2Var2 = new jh2(context, gw1Var.Ga);
                    jh2Var = jh2Var2;
                    if (!gw1Var.Q7()) {
                        izb.X(jh2Var2.getTextView(), gyb.qf, gw1Var.Ga);
                        izb.x(jh2Var2.getBackgroundLayout(), jh2Var2.getBackgroundLayout().getBackground(), gyb.rf, gw1Var.Ga, PorterDuff.Mode.MULTIPLY);
                        jh2Var = jh2Var2;
                    }
                } else {
                    if (bc2Var == bc2.d) {
                        i4 = ((e) gw1Var).currentAccount;
                        ?? lu1Var = new lu1(this, context, i4, gw1Var.Ga);
                        lu1Var.setDelegate(new ff1(this, (byte) 10));
                        mu1Var = lu1Var;
                    } else if (bc2Var == bc2.e) {
                        jh2Var = new dd2(context, gw1Var.Ga);
                    } else if (bc2Var == bc2.h) {
                        i3 = ((e) gw1Var).currentAccount;
                        jh2Var = new qlc(i3, gw1Var.Ga, context);
                    } else if (bc2Var == bc2.n) {
                        jh2Var = new lm1(gw1Var.Ga, context, false);
                    } else if (bc2Var == bc2.r) {
                        i2 = ((e) gw1Var).currentAccount;
                        mu1Var = new mu1(this, context, i2, gw1Var.Ga);
                    } else if (bc2Var == bc2.s) {
                        ?? ge2Var = new ge2(context, gw1Var.Ga);
                        qv1 qv1Var2 = gw1Var.wd;
                        if (qv1Var2 == null) {
                            qv1Var2 = new qv1(gw1Var);
                            gw1Var.wd = qv1Var2;
                        }
                        ge2Var.setDelegate(qv1Var2);
                        jh2Var = ge2Var;
                    } else {
                        yd2Var = null;
                    }
                    yd2Var = mu1Var;
                }
                yd2Var = jh2Var;
            }
        }
        return g37.h(yd2Var, yd2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.hh9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pu1.y(hh9):void");
    }
}
