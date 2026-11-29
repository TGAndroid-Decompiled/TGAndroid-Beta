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
public final class ap0 extends nz0 implements kp7 {
    public final ArrayList S1;
    public final List T1;
    public final List U1;
    public final List V1;
    public final TLRPC.Chat W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public kn0 b2;
    public int c2;
    public int d2;
    public int e2;
    public boolean f2;
    public int g2;
    public long h2;
    public int i2;
    public int j2;
    public long k2;
    public final n8 l2;
    public si2 m2;
    public int n2;
    public zn0 o2;
    public final TL_stories.PrepaidGiveaway p2;
    public String q2;
    public boolean r2;
    public boolean s2;
    public final ro0 t2;

    public ap0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        List asList;
        List asList2;
        this.S1 = new ArrayList();
        if (oo0.j()) {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.T1 = asList;
        if (oo0.j()) {
            asList2 = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList2 = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.U1 = asList2;
        this.V1 = Arrays.asList(750, 10000, 50000);
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        this.a2 = new ArrayList();
        int i = po0.w;
        this.c2 = 2;
        this.d2 = 0;
        int i2 = t08.w;
        this.e2 = 0;
        this.g2 = 12;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(new Date().getTime() + 259200000);
        calendar.set(14, 0);
        calendar.set(13, 0);
        int i3 = calendar.get(12);
        while (i3 % 5 != 0) {
            i3++;
        }
        calendar.set(12, i3);
        this.h2 = calendar.getTimeInMillis();
        this.i2 = 2;
        this.j2 = 2;
        this.q2 = "";
        this.s2 = true;
        this.t2 = new ro0(this, (byte) 0);
        this.p2 = prepaidGiveaway;
        this.u1 = 0.15f;
        this.v0 = false;
        this.w0 = false;
        this.T0 = false;
        this.u0 = 0;
        X0();
        ((ViewGroup.MarginLayoutParams) this.o1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.o1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = po0.w;
            this.c2 = 3;
        }
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.n1.setItemAnimator(hd3Var);
        u99 u99Var = this.n1;
        int i5 = this.u0;
        u99Var.setPadding(i5, 0, i5, hm.L(68.0f));
        this.n1.setOnScrollListener(new Object());
        this.n1.setOnItemClickListener(new l0(this, eVar, (byte) 1));
        TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-j));
        this.W1 = N0;
        kn0 kn0Var = this.b2;
        ArrayList arrayList = this.S1;
        u99 u99Var2 = this.n1;
        so0 so0Var = new so0(this);
        so0 so0Var2 = new so0(this);
        so0 so0Var3 = new so0(this);
        kn0Var.e = arrayList;
        kn0Var.w = N0;
        kn0Var.f = u99Var2;
        kn0Var.h = so0Var;
        kn0Var.n = so0Var2;
        kn0Var.s = so0Var3;
        g1(false, false);
        n8 n8Var = new n8(getContext(), this.J0);
        this.l2 = n8Var;
        n8Var.setOnClickListener(new yo0(this, prepaidGiveaway, j, eVar));
        f1(false);
        this.b.addView(n8Var, dve.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        oo0.l(this.a, N0, new to0(this, (byte) 5));
        op7.f(this.a).b(this, op7.y3);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        kn0 kn0Var = new kn0(this.J0);
        this.b2 = kn0Var;
        return kn0Var;
    }

    @Override
    public final CharSequence K0() {
        int i = this.d2;
        int i2 = po0.w;
        if (i == 1) {
            return nd6.M0(2131749437, null);
        }
        return nd6.a0("BoostingStartGiveaway", null, 2131753154, new Object[0]);
    }

    @Override
    public final void N0(Canvas canvas, int i) {
        this.n2 = i;
    }

    public final ArrayList Z0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption c1 = c1(j);
        if (c1 != null) {
            for (int i = 0; i < c1.winners.size(); i++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = c1.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                    arrayList2.add(Long.valueOf(tL_starsGiveawayWinnersOption.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int a1() {
        int i = this.c2;
        int i2 = po0.w;
        if (i == 2) {
            return ((Integer) this.T1.get(this.i2)).intValue();
        }
        List d1 = d1();
        int i3 = this.j2;
        if (i3 < 0 || i3 >= d1.size()) {
            this.j2 = 0;
        }
        if (this.j2 >= d1.size()) {
            return 0;
        }
        return ((Integer) d1.get(this.j2)).intValue();
    }

    public final int b1() {
        int a1;
        int h;
        int i = this.c2;
        int i2 = po0.w;
        if (i == 2) {
            a1 = ((Integer) this.T1.get(this.i2)).intValue();
            h = oo0.h();
        } else {
            TL_stars.TL_starsGiveawayOption c1 = c1(this.k2);
            if (c1 != null) {
                return c1.yearly_boosts;
            }
            a1 = a1();
            h = oo0.h();
        }
        return h * a1;
    }

    public final TL_stars.TL_starsGiveawayOption c1(long j) {
        ArrayList s = e0b.v(this.a, false).s();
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

    public final List d1() {
        int i = this.c2;
        int i2 = po0.w;
        if (i == 2) {
            return this.T1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption c1 = c1(this.k2);
        if (c1 != null) {
            for (int i3 = 0; i3 < c1.winners.size(); i3++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = c1.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                }
            }
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        u99 u99Var;
        if (i == op7.y3 && (u99Var = this.n1) != null && u99Var.H) {
            g1(true, true);
        }
    }

    @Override
    public final void dismiss() {
        zn0 zn0Var = this.o2;
        if (zn0Var != null) {
            zn0Var.run();
        }
        op7.f(this.a).n(this, op7.y3);
    }

    public final boolean e1() {
        if (this.p2 != null) {
            return true;
        }
        return false;
    }

    public final void f1(boolean z) {
        boolean z2;
        boolean e1 = e1();
        n8 n8Var = this.l2;
        if (e1) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.p2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                n8Var.a(prepaidGiveaway.quantity, z);
                return;
            }
            n8Var.a(oo0.h() * prepaidGiveaway.quantity, z);
            return;
        }
        int i = this.d2;
        int i2 = po0.w;
        if (i == 0) {
            n8Var.a(b1(), z);
            return;
        }
        ArrayList arrayList = this.Y1;
        int h = oo0.h() * arrayList.size();
        if (arrayList.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        n8Var.e = true;
        c61 c61Var = n8Var.a;
        c61Var.k();
        c61Var.setShowZero(true);
        c61Var.setEnabled(z2);
        c61Var.c(h, z);
        c61Var.i(nd6.M0(2131749437, null), z, true);
        asb.h(brb.h5, n8Var.c, n8Var.b);
    }

    public final void g1(boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap0.g1(boolean, boolean):void");
    }
}
