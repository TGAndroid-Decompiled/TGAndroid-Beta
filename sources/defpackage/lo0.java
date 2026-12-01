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
public final class lo0 extends zy0 implements jr7 {
    public final ArrayList O1;
    public final List P1;
    public final List Q1;
    public final List R1;
    public final TLRPC.Chat S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public vm0 X1;
    public int Y1;
    public int Z1;
    public int a2;
    public boolean b2;
    public int c2;
    public long d2;
    public int e2;
    public int f2;
    public long g2;
    public final n8 h2;
    public u07 i2;
    public int j2;
    public kn0 k2;
    public final TL_stories.PrepaidGiveaway l2;
    public String m2;
    public boolean n2;
    public boolean o2;
    public final co0 p2;

    public lo0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        List asList;
        List asList2;
        this.O1 = new ArrayList();
        if (zn0.j()) {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.P1 = asList;
        if (zn0.j()) {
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
        int i = ao0.w;
        this.Y1 = 2;
        this.Z1 = 0;
        int i2 = s28.w;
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
        this.p2 = new co0(this, (byte) 0);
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
            int i4 = ao0.w;
            this.Y1 = 3;
        }
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.j1.setItemAnimator(fd3Var);
        tb9 tb9Var = this.j1;
        int i5 = this.s0;
        tb9Var.setPadding(i5, 0, i5, gl.M(68.0f));
        this.j1.setOnScrollListener(new Object());
        this.j1.setOnItemClickListener(new l0(this, eVar, (byte) 1));
        TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = M0;
        vm0 vm0Var = this.X1;
        ArrayList arrayList = this.O1;
        tb9 tb9Var2 = this.j1;
        do0 do0Var = new do0(this);
        do0 do0Var2 = new do0(this);
        do0 do0Var3 = new do0(this);
        vm0Var.e = arrayList;
        vm0Var.w = M0;
        vm0Var.f = tb9Var2;
        vm0Var.h = do0Var;
        vm0Var.n = do0Var2;
        vm0Var.s = do0Var3;
        a1(false, false);
        n8 n8Var = new n8(getContext(), this.H0);
        this.h2 = n8Var;
        n8Var.setOnClickListener(new jo0(this, prepaidGiveaway, j, eVar));
        Z0(false);
        this.b.addView(n8Var, uxe.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        zn0.l(this.a, M0, new eo0(this, (byte) 5));
        nr7.f(this.a).b(this, nr7.y3);
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        vm0 vm0Var = new vm0(this.H0);
        this.X1 = vm0Var;
        return vm0Var;
    }

    @Override
    public final CharSequence E0() {
        int i = this.Z1;
        int i2 = ao0.w;
        if (i == 1) {
            return ve6.M0(2131749461, null);
        }
        return ve6.a0("BoostingStartGiveaway", null, 2131753178, new Object[0]);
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
        int i2 = ao0.w;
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
        int i2 = ao0.w;
        if (i == 2) {
            U0 = ((Integer) this.P1.get(this.e2)).intValue();
            h = zn0.h();
        } else {
            TL_stars.TL_starsGiveawayOption W0 = W0(this.g2);
            if (W0 != null) {
                return W0.yearly_boosts;
            }
            U0 = U0();
            h = zn0.h();
        }
        return h * U0;
    }

    public final TL_stars.TL_starsGiveawayOption W0(long j) {
        ArrayList s = i2b.v(this.a, false).s();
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
        int i2 = ao0.w;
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
        n8 n8Var = this.h2;
        if (Y0) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.l2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                n8Var.a(prepaidGiveaway.quantity, z);
                return;
            }
            n8Var.a(zn0.h() * prepaidGiveaway.quantity, z);
            return;
        }
        int i = this.Z1;
        int i2 = ao0.w;
        if (i == 0) {
            n8Var.a(V0(), z);
            return;
        }
        ArrayList arrayList = this.U1;
        int h = zn0.h() * arrayList.size();
        if (arrayList.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        n8Var.e = true;
        o51 o51Var = n8Var.a;
        o51Var.k();
        o51Var.setShowZero(true);
        o51Var.setEnabled(z2);
        o51Var.c(h, z);
        o51Var.i(ve6.M0(2131749461, null), z, true);
        aub.h(ctb.h5, n8Var.c, n8Var.b);
    }

    public final void a1(boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lo0.a1(boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tb9 tb9Var;
        if (i == nr7.y3 && (tb9Var = this.j1) != null && tb9Var.H) {
            a1(true, true);
        }
    }

    @Override
    public final void dismiss() {
        kn0 kn0Var = this.k2;
        if (kn0Var != null) {
            kn0Var.run();
        }
        nr7.f(this.a).n(this, nr7.y3);
    }
}
