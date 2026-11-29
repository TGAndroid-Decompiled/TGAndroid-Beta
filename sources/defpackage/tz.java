package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tz extends nz0 implements fx4 {
    public final long S1;
    public final ebc T1;
    public final if0 U1;
    public final ub V1;
    public final hz2 W1;
    public final nz X1;
    public final su Y1;
    public final su Z1;
    public final su a2;
    public final fh5 b2;
    public final jo c2;
    public final rz d2;
    public final rz[] e2;
    public final FrameLayout f2;
    public cx4 g2;
    public final sz h2;
    public Runnable i2;
    public long j2;
    public long k2;
    public boolean l2;
    public final do2[] m2;
    public hn n2;
    public final fn0 o2;
    public final fn0 p2;
    public final do2[] q2;
    public boolean r2;
    public ncc s2;
    public boolean t2;
    public boolean u2;

    public tz(Context context, wqb wqbVar, sz szVar, cx4 cx4Var) {
        super(context, null, false, false, 2, wqbVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.e2 = new rz[3];
        this.l2 = true;
        this.m2 = new do2[1];
        hz hzVar = new hz(this);
        r53 r53Var = r53.h;
        this.o2 = new fn0(0, hzVar, r53Var, 380L, false);
        this.p2 = new fn0(0, new hz(this), r53Var, 380L, false);
        this.q2 = new do2[1];
        this.g2 = cx4Var;
        this.h2 = szVar;
        long j2 = cx4Var.b;
        this.S1 = j2;
        this.L1 = true;
        this.u1 = 0.2f;
        cx4 l = gx4.c(this.a).l(j2, this);
        this.W1 = new hz2(new hz(this));
        this.F1 = false;
        this.E1 = hm.L(12.0f);
        J();
        e00.Z0(this.o1, context, wqbVar, l.d);
        TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(aec.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.T1 = ebc.j(-1, linearLayout);
        nz nzVar = new nz(this, context, wqbVar);
        this.X1 = nzVar;
        nzVar.P = true;
        this.g2.e();
        cx4 cx4Var2 = this.g2;
        long j3 = cx4Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = cx4Var2.f.bid_levels.get(0).amount;
        } else {
            j = 0;
        }
        if (j > 100000) {
            i = ((((int) j) * 3) / 2000) * 1000;
        } else if (j > 30000) {
            i = 100000;
        } else {
            i = 50000;
        }
        int i2 = 15;
        int[] iArr = {50, 100, 500, 1000, 2000, 5000, 7500, 10000, 25000, 50000, 100000, 500000, 1000000, 5000000, 10000000};
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z2 = false;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            int i4 = iArr[i3];
            if (i4 < 50) {
                z2 = true;
            } else {
                z2 = i4 == 50 ? false : z2;
                if (i4 > i) {
                    arrayList2.add(Integer.valueOf(i));
                    break;
                }
                arrayList2.add(Integer.valueOf(i4));
                if (iArr[i3] == i) {
                    break;
                }
            }
            i3++;
            i2 = 15;
        }
        if (z2) {
            arrayList2.add(0, 50);
        }
        if (arrayList2.size() < 2) {
            arrayList2.clear();
            arrayList2.add(1);
            arrayList2.add(10000);
        }
        int[] iArr2 = new int[arrayList2.size()];
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            iArr2[i5] = ((Integer) arrayList2.get(i5)).intValue();
        }
        nz nzVar2 = this.X1;
        nzVar2.f0 = iArr2;
        linearLayout.addView(nzVar2, dve.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        su suVar = new su(context, wqbVar, (byte) 1);
        this.Y1 = suVar;
        int L = hm.L(12.0f);
        int i6 = brb.a7;
        int v0 = brb.v0(i6, this.J0);
        int l2 = co2.l(brb.v0(brb.i6, this.J0), brb.v0(i6, this.J0));
        hg0 i0 = brb.i0(L, L, L, L, v0, l2, l2);
        wrb M = asb.M(i6);
        suVar.setBackground(i0);
        asb.j(suVar, i0, M, null, wqbVar);
        suVar.setOnClickListener(new iz(this, (byte) 2));
        ((TextView) suVar.c).setText(nd6.M0(2131750304, null));
        su suVar2 = new su(context, wqbVar, (byte) 1);
        this.Z1 = suVar2;
        ShapeDrawable b0 = brb.b0(hm.L(12.0f), brb.v0(i6, this.J0));
        wrb M2 = asb.M(i6);
        suVar2.setBackground(b0);
        asb.j(suVar2, b0, M2, null, wqbVar);
        ((TextView) suVar2.c).setText(nd6.M0(2131750302, null));
        su suVar3 = new su(context, wqbVar, (byte) 1);
        this.a2 = suVar3;
        ShapeDrawable b02 = brb.b0(hm.L(12.0f), brb.v0(i6, this.J0));
        wrb M3 = asb.M(i6);
        suVar3.setBackground(b02);
        asb.j(suVar3, b02, M3, null, wqbVar);
        ((TextView) suVar3.c).setText(nd6.M0(2131750305, null));
        linearLayout2.addView(suVar, dve.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), dve.l(0.0f, 10, -1));
        linearLayout2.addView(suVar2, dve.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), dve.l(0.0f, 10, -1));
        linearLayout2.addView(suVar3, dve.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, dve.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            n86 n86Var = new n86(context, wqbVar);
            n86Var.setGravity(17);
            n86Var.setTextSize(1, 16.0f);
            int i7 = brb.J6;
            asb.X(n86Var, i7, wqbVar);
            asb.G(n86Var, i7, wqbVar);
            n86Var.setOnClickListener(new c0(this, new boolean[1], wqbVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new hn(l.c, n86Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            n86Var.setText(TextUtils.concat(hm.E2(nd6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, hm.L(2.6666667f), hm.L(1.0f))));
            s1f.b(n86Var, 0.02f, 1.5f);
            linearLayout.addView(n86Var, dve.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = brb.L6;
        fh5 fh5Var = new fh5(context, i8, 21, 0, 0, false, true, wqbVar);
        this.b2 = fh5Var;
        linearLayout.addView(fh5Var, dve.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        jo joVar = new jo(context, false, false, false);
        this.c2 = joVar;
        joVar.setTextSize(hm.L(12.5f));
        joVar.setPadding(hm.L(8.0f), 0, hm.L(8.0f), 0);
        joVar.setSizeableBackground(brb.Z(0, 0, 9, 9));
        joVar.setHideBackgroundIfEmpty(true);
        fh5Var.setOnWidthUpdateListener(new n6d(this, (byte) 1));
        fh5Var.addView(joVar, dve.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        rz rzVar = new rz(context, wqbVar);
        this.d2 = rzVar;
        jo joVar2 = rzVar.b;
        asb.q(joVar2);
        joVar2.setTextColor(brb.v0(i8, this.J0));
        rzVar.b(Y1);
        linearLayout.addView(rzVar, dve.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        fh5 fh5Var2 = new fh5(context, i8, 21, 15, 0, false, false, wqbVar);
        fh5Var2.setText(nd6.M0(2131750249, null));
        linearLayout.addView(fh5Var2, dve.o(-1, -2));
        int i9 = 0;
        while (true) {
            rz[] rzVarArr = this.e2;
            if (i9 >= rzVarArr.length) {
                break;
            }
            rzVarArr[i9] = new rz(context, wqbVar);
            int i10 = i9 + 1;
            this.e2[i9].a(i10, true, false);
            this.e2[i9].setBackground(brb.L0(false));
            rz rzVar2 = this.e2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            rzVar2.f = z;
            rzVar2.setOnClickListener(new x10((byte) 1));
            linearLayout.addView(this.e2[i9], dve.o(-1, -2));
            i9 = i10;
        }
        ub ubVar = new ub(context, true, wqbVar, (byte) 1);
        this.V1 = ubVar;
        ubVar.f();
        FrameLayout.LayoutParams d = dve.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.u0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(ubVar, d);
        u99 u99Var = this.n1;
        int i13 = this.u0;
        u99Var.setPadding(i13, 0, i13, hm.L(64.0f));
        this.n1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        nz nzVar3 = this.X1;
        if (i14 > 0) {
            nzVar3.setValue((int) j4);
        } else {
            nzVar3.setValue((int) l.e());
        }
        j1(false);
        this.n1.setOverScrollMode(2);
        if0 if0Var = new if0(this.a, wqbVar, context);
        this.U1 = if0Var;
        if0Var.setScaleX(0.6f);
        if0Var.setScaleY(0.6f);
        if0Var.setAlpha(0.0f);
        if0Var.setEnabled(false);
        if0Var.setClickable(false);
        this.c.addView(if0Var, dve.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        s1f.a(if0Var);
        if0Var.setOnClickListener(new kz(context, wqbVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        this.c.addView(frameLayout, dve.e(-1, 100, 48));
        f1();
        this.s2.O(false);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.J0);
        this.s2 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131750273, null);
    }

    public final void Z0() {
        boolean z;
        float f;
        if (this.r2 && !this.J) {
            z = true;
        } else {
            z = false;
        }
        if (this.t2 != z) {
            this.t2 = z;
            if0 if0Var = this.U1;
            if (if0Var != null) {
                if0Var.setEnabled(z);
                if0Var.setClickable(z);
                ViewPropertyAnimator animate = if0Var.animate();
                float f2 = 0.6f;
                float f3 = 1.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.6f;
                }
                ViewPropertyAnimator scaleX = animate.scaleX(f);
                if (z) {
                    f2 = 1.0f;
                }
                ViewPropertyAnimator scaleY = scaleX.scaleY(f2);
                if (!z) {
                    f3 = 0.0f;
                }
                um8.s(scaleY, f3, 180L);
            }
        }
    }

    public final void a1() {
        nz nzVar = this.X1;
        int value = nzVar.getValue();
        if (nzVar.getProgress() > 0.99f) {
            nzVar.g(nd6.M0(2131750251, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.g2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            nzVar.g(nd6.M0(2131750246, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                nzVar.g("+".concat(nd6.E(j3, ',')));
            } else {
                nzVar.g(null);
            }
        } else {
            nzVar.g(null);
        }
    }

    public final void b1(int i) {
        this.X1.f(xh5.b(this.a, i, 3), xh5.b(this.a, i, 4), true);
        h1(this.r2);
        i1(this.r2);
        e1(this.r2);
        a1();
    }

    public final void c1(int i) {
        long j;
        if (this.u2) {
            return;
        }
        long j2 = this.g2.e.bid_amount;
        if (j2 > 0) {
            j = i - j2;
        } else {
            j = i;
        }
        long j3 = j;
        if (e0b.v(this.a, false).e && e0b.v(this.a, false).n(null, false, false).amount < j3) {
            new x1b(getContext(), this.J0, j3, 14, null, null, 0L).show();
            return;
        }
        this.u2 = true;
        this.V1.setLoading(true);
        gx4.c(this.a).k(this.S1, this.h2, i, new jz(this, j2, (byte) 0));
    }

    public final void d1() {
        FrameLayout frameLayout;
        Drawable drawable = this.s0;
        if (drawable != null && this.b != null && (frameLayout = this.f2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + hm.L(10.0f)));
        }
    }

    @Override
    public final void dismiss() {
        gx4.c(this.a).n(this.S1, this);
        this.W1.b();
        super.dismiss();
    }

    @Override
    public final void e0(float f) {
        super.e0(f);
        Z0();
    }

    public final void e1(boolean z) {
        long value = this.X1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.g2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        ub ubVar = this.V1;
        if (i == 0) {
            ubVar.i(nd6.M0(2131747526, null), z, true);
            ubVar.setOnClickListener(new iz(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        do2[] do2VarArr = this.q2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            ubVar.i(h2b.Z0(false, nd6.a0(null, null, 2131750267, nd6.E(value - j, ',')), do2VarArr), z, true);
        } else {
            ubVar.i(h2b.Z0(false, nd6.a0(null, null, 2131750268, nd6.E(value, ',')), do2VarArr), z, true);
        }
        ubVar.setOnClickListener(new iz(this, (byte) 1));
    }

    public final void f1() {
        int f = co2.f(this.o2.e, co2.f(this.p2.e, brb.v0(brb.L6, this.J0), brb.v0(brb.q7, this.J0)), brb.v0(brb.lk, this.J0));
        this.b2.setTextColor(f);
        jo joVar = this.c2;
        joVar.setTextColor(f);
        this.d2.b.setTextColor(f);
        if (brb.F1(joVar.getSizeableBackground(), brb.p1(0.15f, f), false)) {
            joVar.invalidate();
        }
    }

    public final void g1(long j, boolean z) {
        String h0;
        jo joVar = (jo) this.Z1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            h0 = hm.j0(i2);
        } else {
            h0 = hm.h0(i2, true);
        }
        joVar.c(h0, z, true);
    }

    public final void h1(boolean z) {
        int i;
        long value = this.X1.getValue();
        cx4 cx4Var = this.g2;
        int i2 = cx4Var.i;
        int c = cx4Var.c(ConnectionsManager.getInstance(cx4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.g2.e.bid_amount);
        rz rzVar = this.d2;
        rzVar.d.c(h2b.b1(false, "⭐️".concat(nd6.E((int) max, ',')), 0.78f, rzVar.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        rzVar.a(c, false, z);
        cx4 cx4Var2 = this.g2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var2.f;
        jo joVar = this.c2;
        if (tL_starGiftAuctionState != null && c > 0 && cx4Var2.d.title != null && cx4Var2.d() == 1) {
            cx4 cx4Var3 = this.g2;
            cx4Var3.getClass();
            if (!cx4Var3.g(ConnectionsManager.getInstance(aec.t0).getCurrentTime())) {
                cx4 cx4Var4 = this.g2;
                if (cx4Var4.f.last_gift_num + c <= cx4Var4.d.availability_total) {
                    joVar.setText(this.g2.d.title + " #" + nd6.E(i, ','));
                    return;
                }
            }
        }
        joVar.setText(null);
    }

    public final void i1(boolean z) {
        boolean z2;
        int d = this.g2.d();
        int i = (this.X1.getValue() > this.g2.e.bid_amount ? 1 : (this.X1.getValue() == this.g2.e.bid_amount ? 0 : -1));
        fh5 fh5Var = this.b2;
        boolean z3 = false;
        if (i > 0) {
            fh5Var.c(nd6.M0(2131750300, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                fh5Var.c(nd6.M0(2131750298, null), z);
            } else if (d == 3) {
                fh5Var.c(nd6.M0(2131750298, null), z);
            } else if (d == 1) {
                fh5Var.c(nd6.M0(2131750297, null), z);
                z2 = false;
                z3 = true;
            } else {
                fh5Var.c(nd6.M0(2131750300, null), z);
            }
            this.o2.a(z3, z);
            this.p2.a(z2, z);
        }
        z2 = false;
        this.o2.a(z3, z);
        this.p2.a(z2, z);
    }

    public final void j1(boolean z) {
        String o0;
        e Q;
        int i;
        jo joVar = (jo) this.Y1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.g2.e();
        if (e < 1000000) {
            o0 = nd6.E(e, ',');
        } else {
            o0 = hm.o0((int) e, 1000000);
        }
        sb.append(o0);
        joVar.c(h2b.b1(false, sb.toString(), 0.78f, this.m2), z, true);
        if (this.g2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.g2.g(currentTime);
            cx4 cx4Var = this.g2;
            hz2 hz2Var = this.W1;
            if (g) {
                long max = Math.max(0, cx4Var.f.start_date - currentTime);
                hz2Var.a(max);
                g1(max, z);
            } else {
                long max2 = Math.max(0, cx4Var.f.next_round_at - currentTime);
                hz2Var.a(max2);
                g1(max2, z);
            }
            hn hnVar = this.n2;
            su suVar = this.a2;
            if (hnVar == null && this.g2.d.sticker != null) {
                this.n2 = new hn(this.g2.d.sticker.id, ((jo) suVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.n2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.n2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) nd6.E(this.g2.f.gifts_left, ','));
            ((jo) suVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.Z1.c;
            cx4 cx4Var2 = this.g2;
            cx4Var2.getClass();
            if (cx4Var2.g(ConnectionsManager.getInstance(aec.t0).getCurrentTime())) {
                i = 2131750301;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.g2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750303;
                } else {
                    i = 2131750302;
                }
            }
            textView.setText(nd6.M0(i, null));
            rz[] rzVarArr = this.e2;
            int min = Math.min(rzVarArr.length, this.g2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.g2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User Y1 = ye7.t1(this.a).Y1(l);
                    if (Y1 != null) {
                        rzVarArr[i2].b(Y1);
                    }
                    rz rzVar = rzVarArr[i2];
                    rzVar.d.c(h2b.b1(false, "⭐️".concat(nd6.E((int) this.g2.b(i3), ',')), 0.78f, rzVar.e), z, true);
                    rzVarArr[i2].setOnClickListener(new lz(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        cx4 cx4Var3 = this.g2;
        nz nzVar = this.X1;
        nzVar.setStarsTop(cx4Var3.b(cx4Var3.d.gifts_per_round) + 1);
        nzVar.setTopText(nd6.G(this.g2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        h1(z);
        i1(z);
        e1(z);
        a1();
        long n = fh3.n(this.g2.e.peer);
        long j = this.g2.e.acquired_count;
        if (this.k2 < j && !this.l2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.j2;
            if (j2 != 0) {
                zv1 ha = zv1.ha(j2);
                ha.whenFullyVisible(new mz(ha, (byte) 0));
                Q.presentFragment(ha);
                Runnable runnable = this.i2;
                if (runnable != null) {
                    runnable.run();
                }
                dismiss();
            }
        }
        if (n != 0) {
            this.j2 = n;
        }
        this.k2 = j;
        this.l2 = false;
    }

    @Override
    public final void l0() {
        this.r2 = false;
        Z0();
        v31.h(this.c);
    }

    @Override
    public final void q(cx4 cx4Var) {
        this.g2 = cx4Var;
        j1(this.r2);
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            if (this.b2 != null && this.c2 != null && this.d2 != null) {
                f1();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void w() {
        this.r2 = true;
        Z0();
        v31.a(this.c, new oz((byte) 0));
    }
}
