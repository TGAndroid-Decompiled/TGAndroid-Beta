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
public final class tz extends mz0 implements xy4 {
    public final long O1;
    public final cec P1;
    public final gf0 Q1;
    public final ub R1;
    public final zz2 S1;
    public final nz T1;
    public final fu U1;
    public final fu V1;
    public final fu W1;
    public final hj5 X1;
    public final vn Y1;
    public final rz Z1;
    public final rz[] a2;
    public final FrameLayout b2;
    public uy4 c2;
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
    public lfc o2;
    public boolean p2;
    public boolean q2;

    public tz(Context context, stb stbVar, sz szVar, uy4 uy4Var) {
        super(context, null, false, false, 2, stbVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.a2 = new rz[3];
        this.h2 = true;
        this.i2 = new no2[1];
        hz hzVar = new hz(this);
        k63 k63Var = k63.h;
        this.k2 = new dn0(0, hzVar, k63Var, 380L, false);
        this.l2 = new dn0(0, new hz(this), k63Var, 380L, false);
        this.m2 = new no2[1];
        this.c2 = uy4Var;
        this.d2 = szVar;
        long j2 = uy4Var.b;
        this.O1 = j2;
        this.H1 = true;
        this.q1 = 0.2f;
        uy4 l = yy4.c(this.a).l(j2, this);
        this.S1 = new zz2(new hz(this));
        this.B1 = false;
        this.A1 = pl.M(12.0f);
        F();
        e00.T0(this.k1, context, stbVar, l.d);
        TLRPC.User X1 = ah7.s1(this.a).X1(Long.valueOf(ygc.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.P1 = cec.j(-1, linearLayout);
        nz nzVar = new nz(this, context, stbVar);
        this.T1 = nzVar;
        nzVar.P = true;
        this.c2.e();
        uy4 uy4Var2 = this.c2;
        long j3 = uy4Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = uy4Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = uy4Var2.f.bid_levels.get(0).amount;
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
        linearLayout.addView(nzVar2, sye.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        fu fuVar = new fu(context, stbVar, (byte) 1);
        this.U1 = fuVar;
        int M = pl.M(12.0f);
        int i6 = wtb.a7;
        int v0 = wtb.v0(i6, this.H0);
        int k = mo2.k(wtb.v0(wtb.i6, this.H0), wtb.v0(i6, this.H0));
        fg0 i0 = wtb.i0(M, M, M, M, v0, k, k);
        qub M2 = uub.M(i6);
        fuVar.setBackground(i0);
        uub.j(fuVar, i0, M2, null, stbVar);
        fuVar.setOnClickListener(new iz(this, (byte) 2));
        ((TextView) fuVar.c).setText(qf6.M0(2131750328, null));
        fu fuVar2 = new fu(context, stbVar, (byte) 1);
        this.V1 = fuVar2;
        ShapeDrawable b0 = wtb.b0(pl.M(12.0f), wtb.v0(i6, this.H0));
        qub M3 = uub.M(i6);
        fuVar2.setBackground(b0);
        uub.j(fuVar2, b0, M3, null, stbVar);
        ((TextView) fuVar2.c).setText(qf6.M0(2131750326, null));
        fu fuVar3 = new fu(context, stbVar, (byte) 1);
        this.W1 = fuVar3;
        ShapeDrawable b02 = wtb.b0(pl.M(12.0f), wtb.v0(i6, this.H0));
        qub M4 = uub.M(i6);
        fuVar3.setBackground(b02);
        uub.j(fuVar3, b02, M4, null, stbVar);
        ((TextView) fuVar3.c).setText(qf6.M0(2131750329, null));
        linearLayout2.addView(fuVar, sye.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), sye.l(0.0f, 10, -1));
        linearLayout2.addView(fuVar2, sye.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), sye.l(0.0f, 10, -1));
        linearLayout2.addView(fuVar3, sye.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, sye.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            oa6 oa6Var = new oa6(context, stbVar);
            oa6Var.setGravity(17);
            oa6Var.setTextSize(1, 16.0f);
            int i7 = wtb.J6;
            uub.X(oa6Var, i7, stbVar);
            uub.G(oa6Var, i7, stbVar);
            oa6Var.setOnClickListener(new c0(this, new boolean[1], stbVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new pm(l.c, oa6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            oa6Var.setText(TextUtils.concat(pl.G2(qf6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, pl.M(2.6666667f), pl.M(1.0f))));
            d5f.b(oa6Var, 0.02f, 1.5f);
            linearLayout.addView(oa6Var, sye.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = wtb.L6;
        hj5 hj5Var = new hj5(context, i8, 21, 0, 0, false, true, stbVar);
        this.X1 = hj5Var;
        linearLayout.addView(hj5Var, sye.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        vn vnVar = new vn(context, false, false, false);
        this.Y1 = vnVar;
        vnVar.setTextSize(pl.M(12.5f));
        vnVar.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        vnVar.setSizeableBackground(wtb.Z(0, 0, 9, 9));
        vnVar.setHideBackgroundIfEmpty(true);
        hj5Var.setOnWidthUpdateListener(new c1(this, (byte) 29));
        hj5Var.addView(vnVar, sye.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        rz rzVar = new rz(context, stbVar);
        this.Z1 = rzVar;
        vn vnVar2 = rzVar.b;
        uub.q(vnVar2);
        vnVar2.setTextColor(wtb.v0(i8, this.H0));
        rzVar.b(X1);
        linearLayout.addView(rzVar, sye.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        hj5 hj5Var2 = new hj5(context, i8, 21, 15, 0, false, false, stbVar);
        hj5Var2.setText(qf6.M0(2131750273, null));
        linearLayout.addView(hj5Var2, sye.o(-1, -2));
        int i9 = 0;
        while (true) {
            rz[] rzVarArr = this.a2;
            if (i9 >= rzVarArr.length) {
                break;
            }
            rzVarArr[i9] = new rz(context, stbVar);
            int i10 = i9 + 1;
            this.a2[i9].a(i10, true, false);
            this.a2[i9].setBackground(wtb.L0(false));
            rz rzVar2 = this.a2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            rzVar2.f = z;
            rzVar2.setOnClickListener(new w10((byte) 1));
            linearLayout.addView(this.a2[i9], sye.o(-1, -2));
            i9 = i10;
        }
        ub ubVar = new ub(context, true, stbVar, (byte) 1);
        this.R1 = ubVar;
        ubVar.f();
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.s0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(ubVar, d);
        mc9 mc9Var = this.j1;
        int i13 = this.s0;
        mc9Var.setPadding(i13, 0, i13, pl.M(64.0f));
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
        gf0 gf0Var = new gf0(this.a, stbVar, context);
        this.Q1 = gf0Var;
        gf0Var.setScaleX(0.6f);
        gf0Var.setScaleY(0.6f);
        gf0Var.setAlpha(0.0f);
        gf0Var.setEnabled(false);
        gf0Var.setClickable(false);
        this.c.addView(gf0Var, sye.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        d5f.a(gf0Var);
        gf0Var.setOnClickListener(new kz(context, stbVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b2 = frameLayout;
        this.c.addView(frameLayout, sye.e(-1, 100, 48));
        Z0();
        this.o2.O(false);
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.H0);
        this.o2 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131750297, null);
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
                op8.s(scaleY, f3, 180L);
            }
        }
    }

    public final void U0() {
        nz nzVar = this.T1;
        int value = nzVar.getValue();
        if (nzVar.getProgress() > 0.99f) {
            nzVar.g(qf6.M0(2131750275, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            nzVar.g(qf6.M0(2131750270, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                nzVar.g("+".concat(qf6.E(j3, ',')));
            } else {
                nzVar.g(null);
            }
        } else {
            nzVar.g(null);
        }
    }

    public final void V0(int i) {
        this.T1.f(zj5.b(this.a, i, 3), zj5.b(this.a, i, 4), true);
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
        if (c3b.v(this.a, false).e && c3b.v(this.a, false).n(null, false, false).amount < j3) {
            new v4b(getContext(), this.H0, j3, 14, null, null, 0L).show();
            return;
        }
        this.q2 = true;
        this.R1.setLoading(true);
        yy4.c(this.a).k(this.O1, this.d2, i, new jz(this, j2, (byte) 0));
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
            ubVar.i(qf6.M0(2131747545, null), z, true);
            ubVar.setOnClickListener(new iz(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        no2[] no2VarArr = this.m2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            ubVar.i(f5b.Z0(false, qf6.a0(null, null, 2131750291, qf6.E(value - j, ',')), no2VarArr), z, true);
        } else {
            ubVar.i(f5b.Z0(false, qf6.a0(null, null, 2131750292, qf6.E(value, ',')), no2VarArr), z, true);
        }
        ubVar.setOnClickListener(new iz(this, (byte) 1));
    }

    public final void Z0() {
        int f = mo2.f(this.k2.e, mo2.f(this.l2.e, wtb.v0(wtb.L6, this.H0), wtb.v0(wtb.q7, this.H0)), wtb.v0(wtb.lk, this.H0));
        this.X1.setTextColor(f);
        vn vnVar = this.Y1;
        vnVar.setTextColor(f);
        this.Z1.b.setTextColor(f);
        if (wtb.F1(vnVar.getSizeableBackground(), wtb.p1(0.15f, f), false)) {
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
        uy4 uy4Var = this.c2;
        int i2 = uy4Var.i;
        int c = uy4Var.c(ConnectionsManager.getInstance(uy4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.c2.e.bid_amount);
        rz rzVar = this.Z1;
        rzVar.d.c(f5b.b1(false, "⭐️".concat(qf6.E((int) max, ',')), 0.78f, rzVar.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        rzVar.a(c, false, z);
        uy4 uy4Var2 = this.c2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = uy4Var2.f;
        vn vnVar = this.Y1;
        if (tL_starGiftAuctionState != null && c > 0 && uy4Var2.d.title != null && uy4Var2.d() == 1) {
            uy4 uy4Var3 = this.c2;
            uy4Var3.getClass();
            if (!uy4Var3.g(ConnectionsManager.getInstance(ygc.t0).getCurrentTime())) {
                uy4 uy4Var4 = this.c2;
                if (uy4Var4.f.last_gift_num + c <= uy4Var4.d.availability_total) {
                    vnVar.setText(this.c2.d.title + " #" + qf6.E(i, ','));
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
        hj5 hj5Var = this.X1;
        boolean z3 = false;
        if (i > 0) {
            hj5Var.c(qf6.M0(2131750324, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                hj5Var.c(qf6.M0(2131750322, null), z);
            } else if (d == 3) {
                hj5Var.c(qf6.M0(2131750322, null), z);
            } else if (d == 1) {
                hj5Var.c(qf6.M0(2131750321, null), z);
                z2 = false;
                z3 = true;
            } else {
                hj5Var.c(qf6.M0(2131750324, null), z);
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
            p0 = qf6.E(e, ',');
        } else {
            p0 = pl.p0((int) e, 1000000);
        }
        sb.append(p0);
        vnVar.c(f5b.b1(false, sb.toString(), 0.78f, this.i2), z, true);
        if (this.c2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.c2.g(currentTime);
            uy4 uy4Var = this.c2;
            zz2 zz2Var = this.S1;
            if (g) {
                long max = Math.max(0, uy4Var.f.start_date - currentTime);
                zz2Var.a(max);
                a1(max, z);
            } else {
                long max2 = Math.max(0, uy4Var.f.next_round_at - currentTime);
                zz2Var.a(max2);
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
            spannableStringBuilder.append((CharSequence) qf6.E(this.c2.f.gifts_left, ','));
            ((vn) fuVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.V1.c;
            uy4 uy4Var2 = this.c2;
            uy4Var2.getClass();
            if (uy4Var2.g(ConnectionsManager.getInstance(ygc.t0).getCurrentTime())) {
                i = 2131750325;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.c2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750327;
                } else {
                    i = 2131750326;
                }
            }
            textView.setText(qf6.M0(i, null));
            rz[] rzVarArr = this.a2;
            int min = Math.min(rzVarArr.length, this.c2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.c2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = ah7.s1(this.a).X1(l);
                    if (X1 != null) {
                        rzVarArr[i2].b(X1);
                    }
                    rz rzVar = rzVarArr[i2];
                    rzVar.d.c(f5b.b1(false, "⭐️".concat(qf6.E((int) this.c2.b(i3), ',')), 0.78f, rzVar.e), z, true);
                    rzVarArr[i2].setOnClickListener(new lz(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        uy4 uy4Var3 = this.c2;
        nz nzVar = this.T1;
        nzVar.setStarsTop(uy4Var3.b(uy4Var3.d.gifts_per_round) + 1);
        nzVar.setTopText(qf6.G(this.c2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        b1(z);
        c1(z);
        Y0(z);
        U0();
        long n = vh3.n(this.c2.e.peer);
        long j = this.c2.e.acquired_count;
        if (this.g2 < j && !this.h2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.f2;
            if (j2 != 0) {
                cw1 ga = cw1.ga(j2);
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
        yy4.c(this.a).n(this.O1, this);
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
            ve4.g(e, true);
        }
    }

    @Override
    public final void q(uy4 uy4Var) {
        this.c2 = uy4Var;
        d1(this.n2);
    }
}
