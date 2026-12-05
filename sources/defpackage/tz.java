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
public final class tz extends mz0 implements fz4 {
    public final long O1;
    public final rfc P1;
    public final gf0 Q1;
    public final ub R1;
    public final yz2 S1;
    public final nz T1;
    public final fu U1;
    public final fu V1;
    public final fu W1;
    public final pj5 X1;
    public final vn Y1;
    public final rz Z1;
    public final rz[] a2;
    public final FrameLayout b2;
    public cz4 c2;
    public final sz d2;
    public Runnable e2;
    public long f2;
    public long g2;
    public boolean h2;
    public final no2[] i2;
    public pm j2;
    public final dn0 k2;
    public final dn0 l2;
    public final no2[] m2;
    public boolean n2;
    public ahc o2;
    public boolean p2;
    public boolean q2;

    public tz(Context context, hvb hvbVar, sz szVar, cz4 cz4Var) {
        super(context, null, false, false, 2, hvbVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.a2 = new rz[3];
        this.h2 = true;
        this.i2 = new no2[1];
        hz hzVar = new hz(this);
        j63 j63Var = j63.h;
        this.k2 = new dn0(0, hzVar, j63Var, 380L, false);
        this.l2 = new dn0(0, new hz(this), j63Var, 380L, false);
        this.m2 = new no2[1];
        this.c2 = cz4Var;
        this.d2 = szVar;
        long j2 = cz4Var.b;
        this.O1 = j2;
        this.H1 = true;
        this.q1 = 0.2f;
        cz4 l = gz4.c(this.a).l(j2, this);
        this.S1 = new yz2(new hz(this));
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        F();
        e00.T0(this.k1, context, hvbVar, l.d);
        TLRPC.User X1 = kh7.s1(this.a).X1(Long.valueOf(nic.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.P1 = rfc.j(-1, linearLayout);
        nz nzVar = new nz(this, context, hvbVar);
        this.T1 = nzVar;
        nzVar.P = true;
        this.c2.e();
        cz4 cz4Var2 = this.c2;
        long j3 = cz4Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cz4Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = cz4Var2.f.bid_levels.get(0).amount;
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
        nz nzVar2 = this.T1;
        nzVar2.f0 = iArr2;
        linearLayout.addView(nzVar2, j0f.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        fu fuVar = new fu(context, hvbVar, (byte) 1);
        this.U1 = fuVar;
        int M = pl.M(12.0f);
        int i6 = lvb.a7;
        int v0 = lvb.v0(i6, this.H0);
        int k = mo2.k(lvb.v0(lvb.i6, this.H0), lvb.v0(i6, this.H0));
        fg0 i0 = lvb.i0(M, M, M, M, v0, k, k);
        fwb M2 = jwb.M(i6);
        fuVar.setBackground(i0);
        jwb.j(fuVar, i0, M2, null, hvbVar);
        fuVar.setOnClickListener(new iz(this, (byte) 2));
        ((TextView) fuVar.c).setText(ag6.M0(2131750328, null));
        fu fuVar2 = new fu(context, hvbVar, (byte) 1);
        this.V1 = fuVar2;
        ShapeDrawable b0 = lvb.b0(pl.M(12.0f), lvb.v0(i6, this.H0));
        fwb M3 = jwb.M(i6);
        fuVar2.setBackground(b0);
        jwb.j(fuVar2, b0, M3, null, hvbVar);
        ((TextView) fuVar2.c).setText(ag6.M0(2131750326, null));
        fu fuVar3 = new fu(context, hvbVar, (byte) 1);
        this.W1 = fuVar3;
        ShapeDrawable b02 = lvb.b0(pl.M(12.0f), lvb.v0(i6, this.H0));
        fwb M4 = jwb.M(i6);
        fuVar3.setBackground(b02);
        jwb.j(fuVar3, b02, M4, null, hvbVar);
        ((TextView) fuVar3.c).setText(ag6.M0(2131750329, null));
        linearLayout2.addView(fuVar, j0f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), j0f.l(0.0f, 10, -1));
        linearLayout2.addView(fuVar2, j0f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), j0f.l(0.0f, 10, -1));
        linearLayout2.addView(fuVar3, j0f.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, j0f.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            ya6 ya6Var = new ya6(context, hvbVar);
            ya6Var.setGravity(17);
            ya6Var.setTextSize(1, 16.0f);
            int i7 = lvb.J6;
            jwb.X(ya6Var, i7, hvbVar);
            jwb.G(ya6Var, i7, hvbVar);
            ya6Var.setOnClickListener(new c0(this, new boolean[1], hvbVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new pm(l.c, ya6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            ya6Var.setText(TextUtils.concat(pl.G2(ag6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, pl.M(2.6666667f), pl.M(1.0f))));
            x6f.b(ya6Var, 0.02f, 1.5f);
            linearLayout.addView(ya6Var, j0f.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = lvb.L6;
        pj5 pj5Var = new pj5(context, i8, 21, 0, 0, false, true, hvbVar);
        this.X1 = pj5Var;
        linearLayout.addView(pj5Var, j0f.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        vn vnVar = new vn(context, false, false, false);
        this.Y1 = vnVar;
        vnVar.setTextSize(pl.M(12.5f));
        vnVar.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        vnVar.setSizeableBackground(lvb.Z(0, 0, 9, 9));
        vnVar.setHideBackgroundIfEmpty(true);
        pj5Var.setOnWidthUpdateListener(new c1(this, (byte) 29));
        pj5Var.addView(vnVar, j0f.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        rz rzVar = new rz(context, hvbVar);
        this.Z1 = rzVar;
        vn vnVar2 = rzVar.b;
        jwb.q(vnVar2);
        vnVar2.setTextColor(lvb.v0(i8, this.H0));
        rzVar.b(X1);
        linearLayout.addView(rzVar, j0f.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        pj5 pj5Var2 = new pj5(context, i8, 21, 15, 0, false, false, hvbVar);
        pj5Var2.setText(ag6.M0(2131750273, null));
        linearLayout.addView(pj5Var2, j0f.o(-1, -2));
        int i9 = 0;
        while (true) {
            rz[] rzVarArr = this.a2;
            if (i9 >= rzVarArr.length) {
                break;
            }
            rzVarArr[i9] = new rz(context, hvbVar);
            int i10 = i9 + 1;
            this.a2[i9].a(i10, true, false);
            this.a2[i9].setBackground(lvb.L0(false));
            rz rzVar2 = this.a2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            rzVar2.f = z;
            rzVar2.setOnClickListener(new w10((byte) 1));
            linearLayout.addView(this.a2[i9], j0f.o(-1, -2));
            i9 = i10;
        }
        ub ubVar = new ub(context, true, hvbVar, (byte) 1);
        this.R1 = ubVar;
        ubVar.f();
        FrameLayout.LayoutParams d = j0f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.s0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(ubVar, d);
        td9 td9Var = this.j1;
        int i13 = this.s0;
        td9Var.setPadding(i13, 0, i13, pl.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        nz nzVar3 = this.T1;
        if (i14 > 0) {
            nzVar3.setValue((int) j4);
        } else {
            nzVar3.setValue((int) l.e());
        }
        d1(false);
        this.j1.setOverScrollMode(2);
        gf0 gf0Var = new gf0(this.a, hvbVar, context);
        this.Q1 = gf0Var;
        gf0Var.setScaleX(0.6f);
        gf0Var.setScaleY(0.6f);
        gf0Var.setAlpha(0.0f);
        gf0Var.setEnabled(false);
        gf0Var.setClickable(false);
        this.c.addView(gf0Var, j0f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        x6f.a(gf0Var);
        gf0Var.setOnClickListener(new kz(context, hvbVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b2 = frameLayout;
        this.c.addView(frameLayout, j0f.e(-1, 100, 48));
        Z0();
        this.o2.O(false);
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.H0);
        this.o2 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131750297, null);
    }

    public final void T0() {
        boolean z;
        float f;
        if (this.n2 && !this.I) {
            z = true;
        } else {
            z = false;
        }
        if (this.p2 != z) {
            this.p2 = z;
            gf0 gf0Var = this.Q1;
            if (gf0Var != null) {
                gf0Var.setEnabled(z);
                gf0Var.setClickable(z);
                ViewPropertyAnimator animate = gf0Var.animate();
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
                xq8.s(scaleY, f3, 180L);
            }
        }
    }

    public final void U0() {
        nz nzVar = this.T1;
        int value = nzVar.getValue();
        if (nzVar.getProgress() > 0.99f) {
            nzVar.g(ag6.M0(2131750275, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            nzVar.g(ag6.M0(2131750270, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                nzVar.g("+".concat(ag6.E(j3, ',')));
            } else {
                nzVar.g(null);
            }
        } else {
            nzVar.g(null);
        }
    }

    public final void V0(int i) {
        this.T1.f(hk5.b(this.a, i, 3), hk5.b(this.a, i, 4), true);
        b1(this.n2);
        c1(this.n2);
        Y0(this.n2);
        U0();
    }

    public final void W0(int i) {
        long j;
        if (this.q2) {
            return;
        }
        long j2 = this.c2.e.bid_amount;
        if (j2 > 0) {
            j = i - j2;
        } else {
            j = i;
        }
        long j3 = j;
        if (o4b.v(this.a, false).e && o4b.v(this.a, false).n(null, false, false).amount < j3) {
            new h6b(getContext(), this.H0, j3, 14, null, null, 0L).show();
            return;
        }
        this.q2 = true;
        this.R1.setLoading(true);
        gz4.c(this.a).k(this.O1, this.d2, i, new jz(this, j2, (byte) 0));
    }

    public final void X0() {
        FrameLayout frameLayout;
        Drawable drawable = this.q0;
        if (drawable != null && this.b != null && (frameLayout = this.b2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + pl.M(10.0f)));
        }
    }

    public final void Y0(boolean z) {
        long value = this.T1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        ub ubVar = this.R1;
        if (i == 0) {
            ubVar.i(ag6.M0(2131747505, null), z, true);
            ubVar.setOnClickListener(new iz(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        no2[] no2VarArr = this.m2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            ubVar.i(t6b.Z0(false, ag6.a0(null, null, 2131750291, ag6.E(value - j, ',')), no2VarArr), z, true);
        } else {
            ubVar.i(t6b.Z0(false, ag6.a0(null, null, 2131750292, ag6.E(value, ',')), no2VarArr), z, true);
        }
        ubVar.setOnClickListener(new iz(this, (byte) 1));
    }

    public final void Z0() {
        int f = mo2.f(this.k2.e, mo2.f(this.l2.e, lvb.v0(lvb.L6, this.H0), lvb.v0(lvb.q7, this.H0)), lvb.v0(lvb.lk, this.H0));
        this.X1.setTextColor(f);
        vn vnVar = this.Y1;
        vnVar.setTextColor(f);
        this.Z1.b.setTextColor(f);
        if (lvb.F1(vnVar.getSizeableBackground(), lvb.p1(0.15f, f), false)) {
            vnVar.invalidate();
        }
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    public final void a1(long j, boolean z) {
        String i0;
        vn vnVar = (vn) this.V1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = pl.k0(i2);
        } else {
            i0 = pl.i0(i2, true);
        }
        vnVar.c(i0, z, true);
    }

    public final void b1(boolean z) {
        int i;
        long value = this.T1.getValue();
        cz4 cz4Var = this.c2;
        int i2 = cz4Var.i;
        int c = cz4Var.c(ConnectionsManager.getInstance(cz4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.c2.e.bid_amount);
        rz rzVar = this.Z1;
        rzVar.d.c(t6b.b1(false, "⭐️".concat(ag6.E((int) max, ',')), 0.78f, rzVar.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        rzVar.a(c, false, z);
        cz4 cz4Var2 = this.c2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cz4Var2.f;
        vn vnVar = this.Y1;
        if (tL_starGiftAuctionState != null && c > 0 && cz4Var2.d.title != null && cz4Var2.d() == 1) {
            cz4 cz4Var3 = this.c2;
            cz4Var3.getClass();
            if (!cz4Var3.g(ConnectionsManager.getInstance(nic.t0).getCurrentTime())) {
                cz4 cz4Var4 = this.c2;
                if (cz4Var4.f.last_gift_num + c <= cz4Var4.d.availability_total) {
                    vnVar.setText(this.c2.d.title + " #" + ag6.E(i, ','));
                    return;
                }
            }
        }
        vnVar.setText(null);
    }

    public final void c1(boolean z) {
        boolean z2;
        int d = this.c2.d();
        int i = (this.T1.getValue() > this.c2.e.bid_amount ? 1 : (this.T1.getValue() == this.c2.e.bid_amount ? 0 : -1));
        pj5 pj5Var = this.X1;
        boolean z3 = false;
        if (i > 0) {
            pj5Var.c(ag6.M0(2131750324, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                pj5Var.c(ag6.M0(2131750322, null), z);
            } else if (d == 3) {
                pj5Var.c(ag6.M0(2131750322, null), z);
            } else if (d == 1) {
                pj5Var.c(ag6.M0(2131750321, null), z);
                z2 = false;
                z3 = true;
            } else {
                pj5Var.c(ag6.M0(2131750324, null), z);
            }
            this.k2.a(z3, z);
            this.l2.a(z2, z);
        }
        z2 = false;
        this.k2.a(z3, z);
        this.l2.a(z2, z);
    }

    public final void d1(boolean z) {
        String p0;
        e Q;
        int i;
        vn vnVar = (vn) this.U1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.c2.e();
        if (e < 1000000) {
            p0 = ag6.E(e, ',');
        } else {
            p0 = pl.p0((int) e, 1000000);
        }
        sb.append(p0);
        vnVar.c(t6b.b1(false, sb.toString(), 0.78f, this.i2), z, true);
        if (this.c2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.c2.g(currentTime);
            cz4 cz4Var = this.c2;
            yz2 yz2Var = this.S1;
            if (g) {
                long max = Math.max(0, cz4Var.f.start_date - currentTime);
                yz2Var.a(max);
                a1(max, z);
            } else {
                long max2 = Math.max(0, cz4Var.f.next_round_at - currentTime);
                yz2Var.a(max2);
                a1(max2, z);
            }
            pm pmVar = this.j2;
            fu fuVar = this.W1;
            if (pmVar == null && this.c2.d.sticker != null) {
                this.j2 = new pm(this.c2.d.sticker.id, ((vn) fuVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.j2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.j2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) ag6.E(this.c2.f.gifts_left, ','));
            ((vn) fuVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.V1.c;
            cz4 cz4Var2 = this.c2;
            cz4Var2.getClass();
            if (cz4Var2.g(ConnectionsManager.getInstance(nic.t0).getCurrentTime())) {
                i = 2131750325;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.c2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750327;
                } else {
                    i = 2131750326;
                }
            }
            textView.setText(ag6.M0(i, null));
            rz[] rzVarArr = this.a2;
            int min = Math.min(rzVarArr.length, this.c2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.c2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = kh7.s1(this.a).X1(l);
                    if (X1 != null) {
                        rzVarArr[i2].b(X1);
                    }
                    rz rzVar = rzVarArr[i2];
                    rzVar.d.c(t6b.b1(false, "⭐️".concat(ag6.E((int) this.c2.b(i3), ',')), 0.78f, rzVar.e), z, true);
                    rzVarArr[i2].setOnClickListener(new lz(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        cz4 cz4Var3 = this.c2;
        nz nzVar = this.T1;
        nzVar.setStarsTop(cz4Var3.b(cz4Var3.d.gifts_per_round) + 1);
        nzVar.setTopText(ag6.G(this.c2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        b1(z);
        c1(z);
        Y0(z);
        U0();
        long n = uh3.n(this.c2.e.peer);
        long j = this.c2.e.acquired_count;
        if (this.g2 < j && !this.h2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.f2;
            if (j2 != 0) {
                bw1 ga = bw1.ga(j2);
                ga.whenFullyVisible(new mz(ga, (byte) 0));
                Q.presentFragment(ga);
                Runnable runnable = this.e2;
                if (runnable != null) {
                    runnable.run();
                }
                dismiss();
            }
        }
        if (n != 0) {
            this.f2 = n;
        }
        this.g2 = j;
        this.h2 = false;
    }

    @Override
    public final void dismiss() {
        gz4.c(this.a).n(this.O1, this);
        this.S1.b();
        super.dismiss();
    }

    @Override
    public final void g0() {
        this.n2 = false;
        T0();
        u31.h(this.c);
    }

    @Override
    public final void i0() {
        this.n2 = true;
        T0();
        u31.a(this.c, new oz((byte) 0));
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            if (this.X1 != null && this.Y1 != null && this.Z1 != null) {
                Z0();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void q(cz4 cz4Var) {
        this.c2 = cz4Var;
        d1(this.n2);
    }
}
