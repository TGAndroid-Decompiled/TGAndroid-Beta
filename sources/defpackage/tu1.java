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
public final class tu1 extends je9 {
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
    public final kw1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public tu1(kw1 kw1Var, Context context) {
        boolean z;
        this.R = kw1Var;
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
        TLRPC.User user = kw1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    public final void F(boolean z) {
        kw1 kw1Var = this.R;
        if (bkc.w(kw1Var.f)) {
            if (z) {
                kw1Var.rd = true;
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

    public final void H(pa7 pa7Var) {
        kw1 kw1Var = this.R;
        int childCount = kw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = kw1Var.A0.getChildAt(i);
            if (childAt instanceof vd2) {
                vd2 vd2Var = (vd2) childAt;
                if (vd2Var.getMessageObject() == pa7Var) {
                    vd2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        kw1 kw1Var = this.R;
        if (bkc.x(kw1Var.f) && kw1Var.c() == 0 && !kw1Var.rd && kw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        kw1 kw1Var = this.R;
        ArrayList arrayList = kw1Var.M6;
        if (o21.a) {
            mf4.b("notify data set changed fragmentOpened=" + kw1Var.g6);
        }
        if (z && kw1Var.g6) {
            rf9 itemAnimator = kw1Var.A0.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        } else {
            kw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            pa7 pa7Var = (pa7) arrayList.get(size);
            if (pa7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = pa7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = kw1Var.U6;
        if ((zArr[0] && (kw1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) kw1Var).fragmentBeginToShow;
            kw1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        pa7 messageObject;
        String str;
        if (o21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            op9.s(str, sb);
        }
        kw1 kw1Var = this.R;
        z2 = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (!z2) {
            hs1Var.setItemAnimator(null);
        } else {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        }
        if (z && kw1Var.B0 != null) {
            rf9 itemAnimator2 = kw1Var.A0.getItemAnimator();
            js1 js1Var2 = kw1Var.B0;
            if (itemAnimator2 == js1Var2) {
                ig9 L = kw1Var.A0.L(i);
                if (L == null) {
                    js1Var2.getClass();
                } else {
                    js1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof vd2) && (messageObject = ((vd2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        kw1 kw1Var = this.R;
        ArrayList arrayList = kw1Var.M6;
        if (kw1Var.C0 != null && !this.M && !this.O) {
            int i3 = 0;
            if (!kw1Var.R4 && kw1Var.c8 != null) {
                int childCount = kw1Var.A0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = kw1Var.A0.getChildAt(i4);
                    if (childAt instanceof vd2) {
                        pa7 messageObject = ((vd2) childAt).getMessageObject();
                        pa7 pa7Var = kw1Var.c8;
                        if (messageObject == pa7Var) {
                            if (arrayList.indexOf(pa7Var) >= 0) {
                                i2 = arrayList.indexOf(kw1Var.c8) + this.K;
                                i3 = kw1Var.h7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                kw1Var.C0.g1(i2, i3);
            }
        }
    }

    public final vd2 M(pa7 pa7Var, boolean z, boolean z2) {
        ArrayList arrayList;
        kw1 kw1Var = this.R;
        if (z) {
            int childCount = kw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = kw1Var.A0.getChildAt(i);
                if (childAt instanceof vd2) {
                    vd2 vd2Var = (vd2) childAt;
                    if (vd2Var.getMessageObject() == pa7Var && TextUtils.equals(vd2Var.B5, vd2Var.S5.k.post_author)) {
                        vd2Var.w3(pa7Var, vd2Var.getCurrentMessagesGroup(), vd2Var.I2(), vd2Var.J2(), vd2Var.A2(), vd2Var.E2());
                        return vd2Var;
                    }
                }
                i++;
                pa7Var = pa7Var;
            }
        }
        pa7 pa7Var2 = pa7Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = kw1Var.M6;
        }
        int indexOf = arrayList.indexOf(pa7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = kw1.Od;
            kw1.Od = i2 + 1;
            pa7Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.K + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu1.N():void");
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
        kw1 kw1Var = this.R;
        wn6 wn6Var = kw1Var.w8;
        if (kw1Var.e6.get(kw1Var.s4, 0) != 0) {
            TLRPC.User user = kw1Var.f;
            if (user == null || !user.bot || kw1Var.g4 != 0 || ((wn6Var.m() <= 0 || (((TL_bots.BotInfo) wn6Var.f(kw1Var.f.id)).description == null && ((TL_bots.BotInfo) wn6Var.f(kw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) wn6Var.f(kw1Var.f.id)).description_document == null)) && !bkc.B(kw1Var.f) && !bkc.w(kw1Var.f))) {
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
        kw1 kw1Var = this.R;
        if (kw1Var.e6.get(kw1Var.s4, 0) == 0 || i != this.y) {
            if (this.M) {
                arrayList = this.N;
            } else if (this.O) {
                arrayList = this.Q;
            } else {
                arrayList = kw1Var.M6;
            }
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                return ((pa7) arrayList.get(i - i2)).m1;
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
        kw1 kw1Var = this.R;
        if (kw1Var.e6.get(kw1Var.s4, 0) == 0 || i != this.y) {
            if (i != this.s && i != this.w) {
                int i2 = this.K;
                if (i >= i2 && i < this.L) {
                    if (this.M) {
                        arrayList = this.N;
                    } else if (this.O) {
                        arrayList = this.Q;
                    } else {
                        arrayList = kw1Var.M6;
                    }
                    return ((pa7) arrayList.get(i - i2)).U;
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
            mf4.b("notify item changed " + i);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        if (z && !kw1Var.c1) {
            rf9 itemAnimator = kw1Var.A0.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        } else {
            kw1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item inserted " + i);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (!z) {
            hs1Var.setItemAnimator(null);
        } else {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item moved" + i + ":" + i2);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (!z) {
            hs1Var.setItemAnimator(null);
        } else {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item range changed " + i + ":" + i2);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (!z) {
            hs1Var.setItemAnimator(null);
        } else {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        kw1 kw1Var = this.R;
        ArrayList arrayList = kw1Var.M6;
        if (o21.a) {
            mf4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (!z) {
            hs1Var.setItemAnimator(null);
        } else {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            pa7 pa7Var = (pa7) arrayList.get(i3 - i4);
            pa7 pa7Var2 = (pa7) arrayList.get((i3 - this.K) - 1);
            if ((kw1Var.e != null && pa7Var.a1() == pa7Var2.a1()) || (kw1Var.f != null && pa7Var.P3() == pa7Var2.P3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item range removed" + i + ":" + i2);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (!z) {
            hs1Var.setItemAnimator(null);
        } else {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (o21.a) {
            mf4.b("notify item removed " + i);
        }
        kw1 kw1Var = this.R;
        z = ((e) kw1Var).fragmentBeginToShow;
        hs1 hs1Var = kw1Var.A0;
        if (!z) {
            hs1Var.setItemAnimator(null);
        } else {
            rf9 itemAnimator = hs1Var.getItemAnimator();
            js1 js1Var = kw1Var.B0;
            if (itemAnimator != js1Var) {
                kw1Var.A0.setItemAnimator(js1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.ig9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu1.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        vd2 vd2Var;
        int i2;
        int i3;
        qu1 qu1Var;
        int i4;
        ah2 ah2Var;
        int i5;
        kw1 kw1Var = this.R;
        if (i == 0) {
            i5 = ((e) kw1Var).currentAccount;
            vd2 vd2Var2 = new vd2(this.h, i5, true, kw1Var.bb, kw1Var.Da);
            vd2Var2.setResourcesProvider(kw1Var.Da);
            uv1 uv1Var = kw1Var.td;
            if (uv1Var == null) {
                uv1Var = new uv1(kw1Var);
                kw1Var.td = uv1Var;
            }
            vd2Var2.setDelegate(uv1Var);
            vd2Var2.lc = kw1Var.Nc;
            vd2Var = vd2Var2;
            if (kw1Var.h == null) {
                vd2Var2.setAllowAssistant(true);
                vd2Var = vd2Var2;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                pm1 pm1Var = new pm1(kw1Var.Da, context, true);
                pm1Var.setInvalidateColors(true);
                pm1Var.setDelegate(new ou1(this));
                vd2Var = pm1Var;
            } else {
                if (i == 2) {
                    ah2 ah2Var2 = new ah2(context, kw1Var.Da);
                    ah2Var = ah2Var2;
                    if (!kw1Var.T7()) {
                        lxb.X(ah2Var2.getTextView(), nwb.wf, kw1Var.Da);
                        lxb.x(ah2Var2.getBackgroundLayout(), ah2Var2.getBackgroundLayout().getBackground(), nwb.xf, kw1Var.Da, PorterDuff.Mode.MULTIPLY);
                        ah2Var = ah2Var2;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) kw1Var).currentAccount;
                        ?? pu1Var = new pu1(this, context, i4, kw1Var.Da);
                        pu1Var.setDelegate(new cf1(this, (byte) 11));
                        qu1Var = pu1Var;
                    } else if (i == 4) {
                        ah2Var = new ad2(context, kw1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) kw1Var).currentAccount;
                        ah2Var = new wjc(i3, kw1Var.Da, context);
                    } else if (i == 7) {
                        ah2Var = new pm1(kw1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) kw1Var).currentAccount;
                        qu1Var = new qu1(this, context, i2, kw1Var.Da);
                    } else if (i == 10) {
                        ?? de2Var = new de2(context, kw1Var.Da);
                        uv1 uv1Var2 = kw1Var.td;
                        if (uv1Var2 == null) {
                            uv1Var2 = new uv1(kw1Var);
                            kw1Var.td = uv1Var2;
                        }
                        de2Var.setDelegate(uv1Var2);
                        ah2Var = de2Var;
                    } else {
                        vd2Var = null;
                    }
                    vd2Var = qu1Var;
                }
                vd2Var = ah2Var;
            }
        }
        return j07.h(vd2Var, vd2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.ig9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu1.y(ig9):void");
    }
}
