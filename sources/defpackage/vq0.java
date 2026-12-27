package defpackage;

import android.graphics.Canvas;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class vq0 extends e11 implements a38 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final TLRPC.Chat V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public gp0 a2;
    public int b2;
    public int c2;
    public int d2;
    public boolean e2;
    public int f2;
    public long g2;
    public int h2;
    public int i2;
    public long j2;
    public final p8 k2;
    public sl2 l2;
    public int m2;
    public up0 n2;
    public final TL_stories.PrepaidGiveaway o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final mq0 s2;

    public vq0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        List asList;
        List asList2;
        this.R1 = new ArrayList();
        if (jq0.j()) {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.S1 = asList;
        if (jq0.j()) {
            asList2 = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList2 = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.T1 = asList2;
        this.U1 = Arrays.asList(750, 10000, 50000);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        int i = kq0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = ze8.w;
        this.d2 = 0;
        this.f2 = 12;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(new Date().getTime() + 259200000);
        calendar.set(14, 0);
        calendar.set(13, 0);
        int i3 = calendar.get(12);
        while (i3 % 5 != 0) {
            i3++;
        }
        calendar.set(12, i3);
        this.g2 = calendar.getTimeInMillis();
        this.h2 = 2;
        this.i2 = 2;
        this.p2 = "";
        this.r2 = true;
        this.s2 = new mq0(this, (byte) 0);
        this.o2 = prepaidGiveaway;
        this.t1 = 0.15f;
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        this.v0 = 0;
        S0();
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = kq0.w;
            this.b2 = 3;
        }
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.m1.setItemAnimator(lh3Var);
        oo9 oo9Var = this.m1;
        int i5 = this.v0;
        oo9Var.setPadding(i5, 0, i5, an.M(68.0f));
        this.m1.setOnScrollListener(new Object());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = O0;
        gp0 gp0Var = this.a2;
        ArrayList arrayList = this.R1;
        oo9 oo9Var2 = this.m1;
        nq0 nq0Var = new nq0(this);
        nq0 nq0Var2 = new nq0(this);
        nq0 nq0Var3 = new nq0(this);
        gp0Var.e = arrayList;
        gp0Var.w = O0;
        gp0Var.f = oo9Var2;
        gp0Var.h = nq0Var;
        gp0Var.n = nq0Var2;
        gp0Var.s = nq0Var3;
        b1(false, false);
        p8 p8Var = new p8(getContext(), this.K0);
        this.k2 = p8Var;
        p8Var.setOnClickListener(new tq0(this, prepaidGiveaway, j, eVar));
        a1(false);
        this.b.addView(p8Var, tzg.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        jq0.l(this.a, O0, new oq0(this, (byte) 5));
        e38.f(this.a).b(this, e38.D3);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        gp0 gp0Var = new gp0(this.K0);
        this.a2 = gp0Var;
        return gp0Var;
    }

    @Override
    public final CharSequence F0() {
        int i = this.c2;
        int i2 = kq0.w;
        if (i == 1) {
            return qo6.M0(2131749369, null);
        }
        return qo6.a0("BoostingStartGiveaway", null, 2131753148, new Object[0]);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        this.m2 = i;
    }

    public final ArrayList U0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption X0 = X0(j);
        if (X0 != null) {
            for (int i = 0; i < X0.winners.size(); i++) {
                h9c h9cVar = X0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(h9cVar.users))) {
                    arrayList.add(Integer.valueOf(h9cVar.users));
                    arrayList2.add(Long.valueOf(h9cVar.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int V0() {
        int i = this.b2;
        int i2 = kq0.w;
        if (i == 2) {
            return ((Integer) this.S1.get(this.h2)).intValue();
        }
        List Y0 = Y0();
        int i3 = this.i2;
        if (i3 < 0 || i3 >= Y0.size()) {
            this.i2 = 0;
        }
        if (this.i2 >= Y0.size()) {
            return 0;
        }
        return ((Integer) Y0.get(this.i2)).intValue();
    }

    public final int W0() {
        int V0;
        int h;
        int i = this.b2;
        int i2 = kq0.w;
        if (i == 2) {
            V0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = jq0.h();
        } else {
            TL_stars.TL_starsGiveawayOption X0 = X0(this.j2);
            if (X0 != null) {
                return X0.yearly_boosts;
            }
            V0 = V0();
            h = jq0.h();
        }
        return h * V0;
    }

    public final TL_stars.TL_starsGiveawayOption X0(long j) {
        ArrayList s = sgb.v(this.a, false).s();
        if (s != null) {
            for (int i = 0; i < s.size(); i++) {
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) s.get(i);
                if (tL_starsGiveawayOption != null && tL_starsGiveawayOption.stars == j) {
                    return tL_starsGiveawayOption;
                }
            }
            return null;
        }
        return null;
    }

    public final List Y0() {
        int i = this.b2;
        int i2 = kq0.w;
        if (i == 2) {
            return this.S1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption X0 = X0(this.j2);
        if (X0 != null) {
            for (int i3 = 0; i3 < X0.winners.size(); i3++) {
                h9c h9cVar = X0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(h9cVar.users))) {
                    arrayList.add(Integer.valueOf(h9cVar.users));
                }
            }
        }
        return arrayList;
    }

    public final boolean Z0() {
        if (this.o2 != null) {
            return true;
        }
        return false;
    }

    public final void a1(boolean z) {
        boolean z2;
        boolean Z0 = Z0();
        p8 p8Var = this.k2;
        if (Z0) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.o2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                p8Var.a(prepaidGiveaway.quantity, z);
                return;
            }
            p8Var.a(jq0.h() * prepaidGiveaway.quantity, z);
            return;
        }
        int i = this.c2;
        int i2 = kq0.w;
        if (i == 0) {
            p8Var.a(W0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = jq0.h() * arrayList.size();
        if (arrayList.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        p8Var.e = true;
        z71 z71Var = p8Var.a;
        z71Var.k();
        z71Var.setShowZero(true);
        z71Var.setEnabled(z2);
        z71Var.c(h, z);
        z71Var.i(qo6.M0(2131749369, null), z, true);
        qsd.h(ord.b5, p8Var.c, p8Var.b);
    }

    public final void b1(boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq0.b1(boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oo9 oo9Var;
        if (i == e38.D3 && (oo9Var = this.m1) != null && oo9Var.K) {
            b1(true, true);
        }
    }

    @Override
    public final void dismiss() {
        up0 up0Var = this.n2;
        if (up0Var != null) {
            up0Var.run();
        }
        e38.f(this.a).n(this, e38.D3);
    }
}
