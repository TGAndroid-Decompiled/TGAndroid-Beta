package defpackage;

import android.graphics.Canvas;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class rp0 extends sz0 implements ss7 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final iqb V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public eo0 a2;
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
    public uh2 l2;
    public int m2;
    public ro0 n2;
    public final upc o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final ip0 s2;

    public rp0(e eVar, long j, upc upcVar) {
        super(eVar, false);
        List asList;
        List asList2;
        this.R1 = new ArrayList();
        if (fp0.j()) {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50);
        } else {
            asList = Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        }
        this.S1 = asList;
        if (fp0.j()) {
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
        int i = gp0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = n48.w;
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
        this.s2 = new ip0(this, (byte) 0);
        this.o2 = upcVar;
        this.t1 = 0.15f;
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        this.v0 = 0;
        S0();
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).rightMargin = 0;
        if (upcVar instanceof wpc) {
            int i4 = gp0.w;
            this.b2 = 3;
        }
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.m1.setItemAnimator(ad3Var);
        rb9 rb9Var = this.m1;
        int i5 = this.v0;
        rb9Var.setPadding(i5, 0, i5, pm.M(68.0f));
        this.m1.setOnScrollListener(new Object());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = O0;
        eo0 eo0Var = this.a2;
        ArrayList arrayList = this.R1;
        rb9 rb9Var2 = this.m1;
        jp0 jp0Var = new jp0(this);
        jp0 jp0Var2 = new jp0(this);
        jp0 jp0Var3 = new jp0(this);
        eo0Var.e = arrayList;
        eo0Var.w = O0;
        eo0Var.f = rb9Var2;
        eo0Var.h = jp0Var;
        eo0Var.n = jp0Var2;
        eo0Var.s = jp0Var3;
        b1(false, false);
        p8 p8Var = new p8(getContext(), this.K0);
        this.k2 = p8Var;
        p8Var.setOnClickListener(new pp0(this, upcVar, j, eVar));
        a1(false);
        this.b.addView(p8Var, g2i.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        fp0.l(this.a, O0, new kp0(this, (byte) 0));
        ws7.f(this.a).b(this, ws7.D3);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        eo0 eo0Var = new eo0(this.K0);
        this.a2 = eo0Var;
        return eo0Var;
    }

    @Override
    public final CharSequence E0() {
        int i = this.c2;
        int i2 = gp0.w;
        if (i == 1) {
            return rf6.M0(2131749369, null);
        }
        return rf6.a0("BoostingStartGiveaway", null, 2131753148, new Object[0]);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        this.m2 = i;
    }

    public final ArrayList U0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        byc X0 = X0(j);
        if (X0 != null) {
            for (int i = 0; i < X0.winners.size(); i++) {
                cyc cycVar = X0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(cycVar.users))) {
                    arrayList.add(Integer.valueOf(cycVar.users));
                    arrayList2.add(Long.valueOf(cycVar.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int V0() {
        int i = this.b2;
        int i2 = gp0.w;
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
        int i2 = gp0.w;
        if (i == 2) {
            V0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = fp0.h();
        } else {
            byc X0 = X0(this.j2);
            if (X0 != null) {
                return X0.yearly_boosts;
            }
            V0 = V0();
            h = fp0.h();
        }
        return h * V0;
    }

    public final byc X0(long j) {
        ArrayList s = l0b.v(this.a, false).s();
        if (s != null) {
            for (int i = 0; i < s.size(); i++) {
                byc bycVar = (byc) s.get(i);
                if (bycVar != null && bycVar.stars == j) {
                    return bycVar;
                }
            }
            return null;
        }
        return null;
    }

    public final List Y0() {
        int i = this.b2;
        int i2 = gp0.w;
        if (i == 2) {
            return this.S1;
        }
        ArrayList arrayList = new ArrayList();
        byc X0 = X0(this.j2);
        if (X0 != null) {
            for (int i3 = 0; i3 < X0.winners.size(); i3++) {
                cyc cycVar = X0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(cycVar.users))) {
                    arrayList.add(Integer.valueOf(cycVar.users));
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
            upc upcVar = this.o2;
            if (upcVar instanceof wpc) {
                p8Var.a(upcVar.quantity, z);
                return;
            }
            p8Var.a(fp0.h() * upcVar.quantity, z);
            return;
        }
        int i = this.c2;
        int i2 = gp0.w;
        if (i == 0) {
            p8Var.a(W0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = fp0.h() * arrayList.size();
        if (arrayList.size() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        p8Var.e = true;
        k61 k61Var = p8Var.a;
        k61Var.k();
        k61Var.setShowZero(true);
        k61Var.setEnabled(z2);
        k61Var.c(h, z);
        k61Var.i(rf6.M0(2131749369, null), z, true);
        bwe.h(ave.b5, p8Var.c, p8Var.b);
    }

    public final void b1(boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rp0.b1(boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rb9 rb9Var;
        if (i == ws7.D3 && (rb9Var = this.m1) != null && rb9Var.K) {
            b1(true, true);
        }
    }

    @Override
    public final void dismiss() {
        ro0 ro0Var = this.n2;
        if (ro0Var != null) {
            ro0Var.run();
        }
        ws7.f(this.a).n(this, ws7.D3);
    }
}
