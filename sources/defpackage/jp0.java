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
public final class jp0 extends wz0 implements kv7 {
    public final ArrayList O1;
    public final List P1;
    public final List Q1;
    public final List R1;
    public final TLRPC.Chat S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public tn0 X1;
    public int Y1;
    public int Z1;
    public int a2;
    public boolean b2;
    public int c2;
    public long d2;
    public int e2;
    public int f2;
    public long g2;
    public final p8 h2;
    public r37 i2;
    public int j2;
    public io0 k2;
    public final TL_stories.PrepaidGiveaway l2;
    public String m2;
    public boolean n2;
    public boolean o2;
    public final ap0 p2;

    public jp0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        List asList;
        List asList2;
        this.O1 = new ArrayList();
        if (xo0.j()) {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.P1 = asList;
        if (xo0.j()) {
            asList2 = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList2 = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.Q1 = asList2;
        this.R1 = Arrays.asList(750, 10000, 50000);
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        int i = yo0.w;
        this.Y1 = 2;
        this.Z1 = 0;
        int i2 = v68.w;
        this.a2 = 0;
        this.c2 = 12;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(new Date().getTime() + 259200000);
        calendar.set(14, 0);
        calendar.set(13, 0);
        int i3 = calendar.get(12);
        while (i3 % 5 != 0) {
            i3++;
        }
        calendar.set(12, i3);
        this.d2 = calendar.getTimeInMillis();
        this.e2 = 2;
        this.f2 = 2;
        this.m2 = "";
        this.o2 = true;
        this.p2 = new ap0(this, (byte) 0);
        this.l2 = prepaidGiveaway;
        this.q1 = 0.15f;
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        this.s0 = 0;
        R0();
        ((ViewGroup.MarginLayoutParams) this.k1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.k1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = yo0.w;
            this.Y1 = 3;
        }
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        ag9 ag9Var = this.j1;
        int i5 = this.s0;
        ag9Var.setPadding(i5, 0, i5, bm.M(68.0f));
        this.j1.setOnScrollListener(new Object());
        this.j1.setOnItemClickListener(new l0(this, eVar, (byte) 1));
        TLRPC.Chat M0 = ij7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = M0;
        tn0 tn0Var = this.X1;
        ArrayList arrayList = this.O1;
        ag9 ag9Var2 = this.j1;
        bp0 bp0Var = new bp0(this);
        bp0 bp0Var2 = new bp0(this);
        bp0 bp0Var3 = new bp0(this);
        tn0Var.e = arrayList;
        tn0Var.w = M0;
        tn0Var.f = ag9Var2;
        tn0Var.h = bp0Var;
        tn0Var.n = bp0Var2;
        tn0Var.s = bp0Var3;
        a1(false, false);
        p8 p8Var = new p8(getContext(), this.H0);
        this.h2 = p8Var;
        p8Var.setOnClickListener(new hp0(this, prepaidGiveaway, j, eVar));
        Z0(false);
        this.b.addView(p8Var, x2f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        xo0.l(this.a, M0, new cp0(this, (byte) 5));
        ov7.f(this.a).b(this, ov7.A3);
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        tn0 tn0Var = new tn0(this.H0);
        this.X1 = tn0Var;
        return tn0Var;
    }

    @Override
    public final CharSequence E0() {
        int i = this.Z1;
        int i2 = yo0.w;
        if (i == 1) {
            return fi6.M0(2131749436, null);
        }
        return fi6.a0("BoostingStartGiveaway", null, 2131753180, new Object[0]);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        this.j2 = i;
    }

    public final ArrayList T0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption W0 = W0(j);
        if (W0 != null) {
            for (int i = 0; i < W0.winners.size(); i++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = W0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                    arrayList2.add(Long.valueOf(tL_starsGiveawayWinnersOption.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int U0() {
        int i = this.Y1;
        int i2 = yo0.w;
        if (i == 2) {
            return ((Integer) this.P1.get(this.e2)).intValue();
        }
        List X0 = X0();
        int i3 = this.f2;
        if (i3 < 0 || i3 >= X0.size()) {
            this.f2 = 0;
        }
        if (this.f2 >= X0.size()) {
            return 0;
        }
        return ((Integer) X0.get(this.f2)).intValue();
    }

    public final int V0() {
        int U0;
        int h;
        int i = this.Y1;
        int i2 = yo0.w;
        if (i == 2) {
            U0 = ((Integer) this.P1.get(this.e2)).intValue();
            h = xo0.h();
        } else {
            TL_stars.TL_starsGiveawayOption W0 = W0(this.g2);
            if (W0 != null) {
                return W0.yearly_boosts;
            }
            U0 = U0();
            h = xo0.h();
        }
        return h * U0;
    }

    public final TL_stars.TL_starsGiveawayOption W0(long j) {
        ArrayList s = a7b.v(this.a, false).s();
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

    public final List X0() {
        int i = this.Y1;
        int i2 = yo0.w;
        if (i == 2) {
            return this.P1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption W0 = W0(this.g2);
        if (W0 != null) {
            for (int i3 = 0; i3 < W0.winners.size(); i3++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = W0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                }
            }
        }
        return arrayList;
    }

    public final boolean Y0() {
        if (this.l2 != null) {
            return true;
        }
        return false;
    }

    public final void Z0(boolean z) {
        boolean z2;
        boolean Y0 = Y0();
        p8 p8Var = this.h2;
        if (Y0) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.l2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                p8Var.a(prepaidGiveaway.quantity, z);
                return;
            }
            p8Var.a(xo0.h() * prepaidGiveaway.quantity, z);
            return;
        }
        int i = this.Z1;
        int i2 = yo0.w;
        if (i == 0) {
            p8Var.a(V0(), z);
            return;
        }
        ArrayList arrayList = this.U1;
        int h = xo0.h() * arrayList.size();
        if (arrayList.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        p8Var.e = true;
        o61 o61Var = p8Var.a;
        o61Var.k();
        o61Var.setShowZero(true);
        o61Var.setEnabled(z2);
        o61Var.c(h, z);
        o61Var.i(fi6.M0(2131749436, null), z, true);
        xyb.h(vxb.b5, p8Var.c, p8Var.b);
    }

    public final void a1(boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp0.a1(boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ag9 ag9Var;
        if (i == ov7.A3 && (ag9Var = this.j1) != null && ag9Var.H) {
            a1(true, true);
        }
    }

    @Override
    public final void dismiss() {
        io0 io0Var = this.k2;
        if (io0Var != null) {
            io0Var.run();
        }
        ov7.f(this.a).n(this, ov7.A3);
    }
}
