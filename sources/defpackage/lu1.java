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
public final class lu1 extends ob9 {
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
    public final cw1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public lu1(cw1 cw1Var, Context context) {
        boolean z;
        this.R = cw1Var;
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
        TLRPC.User user = cw1Var.f;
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
        cw1 cw1Var = this.R;
        if (mhc.w(cw1Var.f)) {
            if (z) {
                cw1Var.md = true;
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

    public final void H(u87 u87Var) {
        cw1 cw1Var = this.R;
        int childCount = cw1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = cw1Var.A0.getChildAt(i);
            if (childAt instanceof md2) {
                md2 md2Var = (md2) childAt;
                if (md2Var.getMessageObject() == u87Var) {
                    md2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        cw1 cw1Var = this.R;
        if (mhc.x(cw1Var.f) && cw1Var.c() == 0 && !cw1Var.md && cw1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        cw1 cw1Var = this.R;
        ArrayList arrayList = cw1Var.M6;
        if (e21.a) {
            ve4.b("notify data set changed fragmentOpened=" + cw1Var.g6);
        }
        if (z && cw1Var.g6) {
            xc9 itemAnimator = cw1Var.A0.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        } else {
            cw1Var.A0.setItemAnimator(null);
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
            u87 u87Var = (u87) arrayList.get(size);
            if (u87Var.l0) {
                size--;
            } else {
                TLRPC.Message message = u87Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = cw1Var.U6;
        if ((zArr[0] && (cw1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) cw1Var).fragmentBeginToShow;
            cw1Var.X4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        u87 messageObject;
        String str;
        if (e21.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            ep9.r(str, sb);
        }
        cw1 cw1Var = this.R;
        z2 = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (!z2) {
            xr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        }
        if (z && cw1Var.B0 != null) {
            xc9 itemAnimator2 = cw1Var.A0.getItemAnimator();
            zr1 zr1Var2 = cw1Var.B0;
            if (itemAnimator2 == zr1Var2) {
                pd9 L = cw1Var.A0.L(i);
                if (L == null) {
                    zr1Var2.getClass();
                } else {
                    zr1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof md2) && (messageObject = ((md2) view).getMessageObject()) != null) {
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
        cw1 cw1Var = this.R;
        ArrayList arrayList = cw1Var.M6;
        if (cw1Var.C0 != null && !this.M && !this.O) {
            int i3 = 0;
            if (!cw1Var.R4 && cw1Var.c8 != null) {
                int childCount = cw1Var.A0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = cw1Var.A0.getChildAt(i4);
                    if (childAt instanceof md2) {
                        u87 messageObject = ((md2) childAt).getMessageObject();
                        u87 u87Var = cw1Var.c8;
                        if (messageObject == u87Var) {
                            if (arrayList.indexOf(u87Var) >= 0) {
                                i2 = arrayList.indexOf(cw1Var.c8) + this.K;
                                i3 = cw1Var.h7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                cw1Var.C0.g1(i2, i3);
            }
        }
    }

    public final md2 M(u87 u87Var, boolean z, boolean z2) {
        ArrayList arrayList;
        cw1 cw1Var = this.R;
        if (z) {
            int childCount = cw1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = cw1Var.A0.getChildAt(i);
                if (childAt instanceof md2) {
                    md2 md2Var = (md2) childAt;
                    if (md2Var.getMessageObject() == u87Var && TextUtils.equals(md2Var.C5, md2Var.T5.k.post_author)) {
                        md2Var.z3(u87Var, md2Var.getCurrentMessagesGroup(), md2Var.K2(), md2Var.L2(), md2Var.C2(), md2Var.G2());
                        return md2Var;
                    }
                }
                i++;
                u87Var = u87Var;
            }
        }
        u87 u87Var2 = u87Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = cw1Var.M6;
        }
        int indexOf = arrayList.indexOf(u87Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = cw1.Jd;
            cw1.Jd = i2 + 1;
            u87Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.K + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu1.N():void");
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
        cw1 cw1Var = this.R;
        bm6 bm6Var = cw1Var.w8;
        if (cw1Var.e6.get(cw1Var.s4, 0) != 0) {
            TLRPC.User user = cw1Var.f;
            if (user == null || !user.bot || cw1Var.g4 != 0 || ((bm6Var.m() <= 0 || (((TL_bots.BotInfo) bm6Var.f(cw1Var.f.id)).description == null && ((TL_bots.BotInfo) bm6Var.f(cw1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) bm6Var.f(cw1Var.f.id)).description_document == null)) && !mhc.B(cw1Var.f) && !mhc.w(cw1Var.f))) {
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
        cw1 cw1Var = this.R;
        if (cw1Var.e6.get(cw1Var.s4, 0) == 0 || i != this.y) {
            if (this.M) {
                arrayList = this.N;
            } else if (this.O) {
                arrayList = this.Q;
            } else {
                arrayList = cw1Var.M6;
            }
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                return ((u87) arrayList.get(i - i2)).m1;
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
        cw1 cw1Var = this.R;
        if (cw1Var.e6.get(cw1Var.s4, 0) == 0 || i != this.y) {
            if (i != this.s && i != this.w) {
                int i2 = this.K;
                if (i >= i2 && i < this.L) {
                    if (this.M) {
                        arrayList = this.N;
                    } else if (this.O) {
                        arrayList = this.Q;
                    } else {
                        arrayList = cw1Var.M6;
                    }
                    return ((u87) arrayList.get(i - i2)).U;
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
        if (e21.a) {
            ve4.b("notify item changed " + i);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        if (z && !cw1Var.c1) {
            xc9 itemAnimator = cw1Var.A0.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        } else {
            cw1Var.A0.setItemAnimator(null);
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
        if (e21.a) {
            ve4.b("notify item inserted " + i);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (!z) {
            xr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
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
        if (e21.a) {
            ve4.b("notify item moved" + i + ":" + i2);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (!z) {
            xr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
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
        if (e21.a) {
            ve4.b("notify item range changed " + i + ":" + i2);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (!z) {
            xr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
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
        cw1 cw1Var = this.R;
        ArrayList arrayList = cw1Var.M6;
        if (e21.a) {
            ve4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (!z) {
            xr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            u87 u87Var = (u87) arrayList.get(i3 - i4);
            u87 u87Var2 = (u87) arrayList.get((i3 - this.K) - 1);
            if ((cw1Var.e != null && u87Var.a1() == u87Var2.a1()) || (cw1Var.f != null && u87Var.P3() == u87Var2.P3())) {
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
        if (e21.a) {
            ve4.b("notify item range removed" + i + ":" + i2);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (!z) {
            xr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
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
        if (e21.a) {
            ve4.b("notify item removed " + i);
        }
        cw1 cw1Var = this.R;
        z = ((e) cw1Var).fragmentBeginToShow;
        xr1 xr1Var = cw1Var.A0;
        if (!z) {
            xr1Var.setItemAnimator(null);
        } else {
            xc9 itemAnimator = xr1Var.getItemAnimator();
            zr1 zr1Var = cw1Var.B0;
            if (itemAnimator != zr1Var) {
                cw1Var.A0.setItemAnimator(zr1Var);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu1.t(pd9, int):void");
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        md2 md2Var;
        int i2;
        int i3;
        iu1 iu1Var;
        int i4;
        sg2 sg2Var;
        int i5;
        cw1 cw1Var = this.R;
        if (i == 0) {
            i5 = ((e) cw1Var).currentAccount;
            md2 md2Var2 = new md2(this.h, i5, true, cw1Var.bb, cw1Var.Da);
            md2Var2.setResourcesProvider(cw1Var.Da);
            mv1 mv1Var = cw1Var.od;
            if (mv1Var == null) {
                mv1Var = new mv1(cw1Var);
                cw1Var.od = mv1Var;
            }
            md2Var2.setDelegate(mv1Var);
            md2Var2.nc = cw1Var.Ic;
            md2Var = md2Var2;
            if (cw1Var.h == null) {
                md2Var2.setAllowAssistant(true);
                md2Var = md2Var2;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                fm1 fm1Var = new fm1(cw1Var.Da, context, true);
                fm1Var.setInvalidateColors(true);
                fm1Var.setDelegate(new gu1(this));
                md2Var = fm1Var;
            } else {
                if (i == 2) {
                    sg2 sg2Var2 = new sg2(context, cw1Var.Da);
                    sg2Var = sg2Var2;
                    if (!cw1Var.T7()) {
                        uub.X(sg2Var2.getTextView(), wtb.wf, cw1Var.Da);
                        uub.x(sg2Var2.getBackgroundLayout(), sg2Var2.getBackgroundLayout().getBackground(), wtb.xf, cw1Var.Da, PorterDuff.Mode.MULTIPLY);
                        sg2Var = sg2Var2;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) cw1Var).currentAccount;
                        ?? hu1Var = new hu1(this, context, i4, cw1Var.Da);
                        hu1Var.setDelegate(new se1(this, (byte) 11));
                        iu1Var = hu1Var;
                    } else if (i == 4) {
                        sg2Var = new rc2(context, cw1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) cw1Var).currentAccount;
                        sg2Var = new ghc(i3, cw1Var.Da, context);
                    } else if (i == 7) {
                        sg2Var = new fm1(cw1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) cw1Var).currentAccount;
                        iu1Var = new iu1(this, context, i2, cw1Var.Da);
                    } else if (i == 10) {
                        ?? ud2Var = new ud2(context, cw1Var.Da);
                        mv1 mv1Var2 = cw1Var.od;
                        if (mv1Var2 == null) {
                            mv1Var2 = new mv1(cw1Var);
                            cw1Var.od = mv1Var2;
                        }
                        ud2Var.setDelegate(mv1Var2);
                        sg2Var = ud2Var;
                    } else {
                        md2Var = null;
                    }
                    md2Var = iu1Var;
                }
                md2Var = sg2Var;
            }
        }
        return x07.h(md2Var, md2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.pd9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu1.y(pd9):void");
    }
}
