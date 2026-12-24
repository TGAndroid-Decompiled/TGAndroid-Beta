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
public final class iu1 extends dh9 {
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
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    public final void F(boolean z) {
        zv1 zv1Var = this.R;
        if (moc.w(zv1Var.f)) {
            if (z) {
                zv1Var.xd = true;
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
        return this.R.N6;
    }

    public final void H(fc7 fc7Var) {
        zv1 zv1Var = this.R;
        int childCount = zv1Var.B0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = zv1Var.B0.getChildAt(i);
            if (childAt instanceof yd2) {
                yd2 yd2Var = (yd2) childAt;
                if (yd2Var.getMessageObject() == fc7Var) {
                    yd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        zv1 zv1Var = this.R;
        if (moc.x(zv1Var.f) && zv1Var.c() == 0 && !zv1Var.xd && zv1Var.h4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.N6;
        if (l21.a) {
            zf4.b("notify data set changed fragmentOpened=" + zv1Var.h6);
        }
        if (z && zv1Var.h6) {
            li9 itemAnimator = zv1Var.B0.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        } else {
            zv1Var.B0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            fc7 fc7Var = (fc7) arrayList.get(size);
            if (fc7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = fc7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = zv1Var.V6;
        if ((zArr[0] && (zv1Var.e7 == 0 || zArr[1])) || z2) {
            z3 = ((e) zv1Var).fragmentBeginToShow;
            zv1Var.W4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        fc7 messageObject;
        String str;
        if (l21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            nu9.s(str, sb);
        }
        zv1 zv1Var = this.R;
        z2 = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (!z2) {
            yr1Var.setItemAnimator(null);
        } else {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        }
        if (z && zv1Var.C0 != null) {
            li9 itemAnimator2 = zv1Var.B0.getItemAnimator();
            as1 as1Var2 = zv1Var.C0;
            if (itemAnimator2 == as1Var2) {
                cj9 N = zv1Var.B0.N(i);
                if (N == null) {
                    as1Var2.getClass();
                } else {
                    as1Var2.S.add(N);
                    View view = N.a;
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
            zf4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.N6;
        if (zv1Var.D0 != null && !this.M && !this.O) {
            int i3 = 0;
            if (!zv1Var.S4 && zv1Var.e8 != null) {
                int childCount = zv1Var.B0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = zv1Var.B0.getChildAt(i4);
                    if (childAt instanceof yd2) {
                        fc7 messageObject = ((yd2) childAt).getMessageObject();
                        fc7 fc7Var = zv1Var.e8;
                        if (messageObject == fc7Var) {
                            if (arrayList.indexOf(fc7Var) >= 0) {
                                i2 = arrayList.indexOf(zv1Var.e8) + this.K;
                                i3 = zv1Var.g7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                zv1Var.D0.g1(i2, i3);
            }
        }
    }

    public final yd2 M(fc7 fc7Var, boolean z, boolean z2) {
        ArrayList arrayList;
        zv1 zv1Var = this.R;
        if (z) {
            int childCount = zv1Var.B0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = zv1Var.B0.getChildAt(i);
                if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject() == fc7Var && TextUtils.equals(yd2Var.C5, yd2Var.T5.k.post_author)) {
                        yd2Var.L3(fc7Var, yd2Var.getCurrentMessagesGroup(), yd2Var.U2(), yd2Var.V2(), yd2Var.L2(), yd2Var.P2());
                        return yd2Var;
                    }
                }
                i++;
                fc7Var = fc7Var;
            }
        }
        fc7 fc7Var2 = fc7Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = zv1Var.N6;
        }
        int indexOf = arrayList.indexOf(fc7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = zv1.Ud;
            zv1.Ud = i2 + 1;
            fc7Var2.m1 = i2;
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
        kp6 kp6Var = zv1Var.y8;
        if (zv1Var.f6.get(zv1Var.t4, 0) != 0) {
            TLRPC.User user = zv1Var.f;
            if (user == null || !user.bot || zv1Var.h4 != 0 || ((kp6Var.m() <= 0 || (((TL_bots.BotInfo) kp6Var.f(zv1Var.f.id)).description == null && ((TL_bots.BotInfo) kp6Var.f(zv1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) kp6Var.f(zv1Var.f.id)).description_document == null)) && !moc.B(zv1Var.f) && !moc.w(zv1Var.f))) {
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
        if (zv1Var.f6.get(zv1Var.t4, 0) == 0 || i != this.y) {
            if (this.M) {
                arrayList = this.N;
            } else if (this.O) {
                arrayList = this.Q;
            } else {
                arrayList = zv1Var.N6;
            }
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                return ((fc7) arrayList.get(i - i2)).m1;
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
        if (zv1Var.f6.get(zv1Var.t4, 0) != 0 && i == this.y) {
            ac2 ac2Var = ac2.a;
            return 3;
        } else if (i != this.s && i != this.w) {
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                if (this.M) {
                    arrayList = this.N;
                } else if (this.O) {
                    arrayList = this.Q;
                } else {
                    arrayList = zv1Var.N6;
                }
                return ac2.c((fc7) arrayList.get(i - i2)).ordinal();
            } else if (i == this.x) {
                ac2 ac2Var2 = ac2.a;
                return 3;
            } else if (i == this.E) {
                ac2 ac2Var3 = ac2.a;
                return 6;
            } else if (i != this.I && i != this.H) {
                if (i == this.J) {
                    ac2 ac2Var4 = ac2.a;
                    return 8;
                }
                ac2 ac2Var5 = ac2.a;
                return 4;
            } else {
                ac2 ac2Var6 = ac2.a;
                return 7;
            }
        } else {
            ac2 ac2Var7 = ac2.a;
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
        if (l21.a) {
            zf4.b("notify item changed " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        if (z && !zv1Var.d1) {
            li9 itemAnimator = zv1Var.B0.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        } else {
            zv1Var.B0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item inserted " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (!z) {
            yr1Var.setItemAnimator(null);
        } else {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item moved" + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (!z) {
            yr1Var.setItemAnimator(null);
        } else {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item range changed " + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (!z) {
            yr1Var.setItemAnimator(null);
        } else {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        zv1 zv1Var = this.R;
        ArrayList arrayList = zv1Var.N6;
        if (l21.a) {
            zf4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (!z) {
            yr1Var.setItemAnimator(null);
        } else {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            fc7 fc7Var = (fc7) arrayList.get(i3 - i4);
            fc7 fc7Var2 = (fc7) arrayList.get((i3 - this.K) - 1);
            if ((zv1Var.e != null && fc7Var.d1() == fc7Var2.d1()) || (zv1Var.f != null && fc7Var.Y3() == fc7Var2.Y3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item range removed" + i + ":" + i2);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (!z) {
            yr1Var.setItemAnimator(null);
        } else {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (l21.a) {
            zf4.b("notify item removed " + i);
        }
        zv1 zv1Var = this.R;
        z = ((e) zv1Var).fragmentBeginToShow;
        yr1 yr1Var = zv1Var.B0;
        if (!z) {
            yr1Var.setItemAnimator(null);
        } else {
            li9 itemAnimator = yr1Var.getItemAnimator();
            as1 as1Var = zv1Var.C0;
            if (itemAnimator != as1Var) {
                zv1Var.B0.setItemAnimator(as1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.cj9 r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.t(cj9, int):void");
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        yd2 yd2Var;
        int i2;
        int i3;
        fu1 fu1Var;
        int i4;
        jh2 jh2Var;
        int i5;
        ac2 ac2Var = ac2.M[i];
        ac2 ac2Var2 = ac2.a;
        zv1 zv1Var = this.R;
        if (ac2Var == ac2Var2) {
            i5 = ((e) zv1Var).currentAccount;
            yd2 yd2Var2 = new yd2(this.h, i5, true, zv1Var.gb, zv1Var.Ia);
            yd2Var2.setResourcesProvider(zv1Var.Ia);
            jv1 jv1Var = zv1Var.zd;
            if (jv1Var == null) {
                jv1Var = new jv1(zv1Var);
                zv1Var.zd = jv1Var;
            }
            yd2Var2.setDelegate(jv1Var);
            yd2Var2.oc = zv1Var.Tc;
            yd2Var = yd2Var2;
            if (zv1Var.h == null) {
                yd2Var2.setAllowAssistant(true);
                yd2Var = yd2Var2;
            }
        } else {
            boolean b = ac2Var.b();
            Context context = this.h;
            if (b) {
                im1 B = im1.B(context, ac2Var, true, zv1Var.Ia);
                B.setAlwaysVisibleToUser(true);
                B.setInvalidateColors(true);
                B.setDelegate(new du1(this));
                yd2Var = B;
            } else {
                if (ac2Var == ac2.c) {
                    jh2 jh2Var2 = new jh2(context, zv1Var.Ia);
                    jh2Var = jh2Var2;
                    if (!zv1Var.R7()) {
                        r1c.X(jh2Var2.getTextView(), p0c.qf, zv1Var.Ia);
                        r1c.x(jh2Var2.getBackgroundLayout(), jh2Var2.getBackgroundLayout().getBackground(), p0c.rf, zv1Var.Ia, PorterDuff.Mode.MULTIPLY);
                        jh2Var = jh2Var2;
                    }
                } else {
                    if (ac2Var == ac2.d) {
                        i4 = ((e) zv1Var).currentAccount;
                        ?? eu1Var = new eu1(this, context, i4, zv1Var.Ia);
                        eu1Var.setDelegate(new bf1(this, (byte) 10));
                        fu1Var = eu1Var;
                    } else if (ac2Var == ac2.e) {
                        jh2Var = new cd2(context, zv1Var.Ia);
                    } else if (ac2Var == ac2.h) {
                        i3 = ((e) zv1Var).currentAccount;
                        jh2Var = new hoc(i3, zv1Var.Ia, context);
                    } else if (ac2Var == ac2.n) {
                        jh2Var = new im1(zv1Var.Ia, context, false);
                    } else if (ac2Var == ac2.r) {
                        i2 = ((e) zv1Var).currentAccount;
                        fu1Var = new fu1(this, context, i2, zv1Var.Ia);
                    } else if (ac2Var == ac2.s) {
                        ?? ge2Var = new ge2(context, zv1Var.Ia);
                        jv1 jv1Var2 = zv1Var.zd;
                        if (jv1Var2 == null) {
                            jv1Var2 = new jv1(zv1Var);
                            zv1Var.zd = jv1Var2;
                        }
                        ge2Var.setDelegate(jv1Var2);
                        jh2Var = ge2Var;
                    } else {
                        yd2Var = null;
                    }
                    yd2Var = fu1Var;
                }
                yd2Var = jh2Var;
            }
        }
        return j47.h(yd2Var, yd2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.cj9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.y(cj9):void");
    }
}
