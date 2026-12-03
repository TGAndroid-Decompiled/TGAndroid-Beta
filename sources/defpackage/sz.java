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
public final class sz extends lz0 implements vy4 {
    public final long O1;
    public final bec P1;
    public final ff0 Q1;
    public final ub R1;
    public final yz2 S1;
    public final mz T1;
    public final eu U1;
    public final eu V1;
    public final eu W1;
    public final fj5 X1;
    public final un Y1;
    public final qz Z1;
    public final qz[] a2;
    public final FrameLayout b2;
    public sy4 c2;
    public final rz d2;
    public Runnable e2;
    public long f2;
    public long g2;
    public boolean h2;
    public final mo2[] i2;
    public om j2;
    public final cn0 k2;
    public final cn0 l2;
    public final mo2[] m2;
    public boolean n2;
    public kfc o2;
    public boolean p2;
    public boolean q2;

    public sz(Context context, rtb rtbVar, rz rzVar, sy4 sy4Var) {
        super(context, null, false, false, 2, rtbVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.a2 = new qz[3];
        this.h2 = true;
        this.i2 = new mo2[1];
        gz gzVar = new gz(this);
        j63 j63Var = j63.h;
        this.k2 = new cn0(0, gzVar, j63Var, 380L, false);
        this.l2 = new cn0(0, new gz(this), j63Var, 380L, false);
        this.m2 = new mo2[1];
        this.c2 = sy4Var;
        this.d2 = rzVar;
        long j2 = sy4Var.b;
        this.O1 = j2;
        this.H1 = true;
        this.q1 = 0.2f;
        sy4 l = wy4.c(this.a).l(j2, this);
        this.S1 = new yz2(new gz(this));
        this.B1 = false;
        this.A1 = ol.M(12.0f);
        F();
        d00.T0(this.k1, context, rtbVar, l.d);
        TLRPC.User X1 = yg7.s1(this.a).X1(Long.valueOf(xgc.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.P1 = bec.j(-1, linearLayout);
        mz mzVar = new mz(this, context, rtbVar);
        this.T1 = mzVar;
        mzVar.P = true;
        this.c2.e();
        sy4 sy4Var2 = this.c2;
        long j3 = sy4Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = sy4Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = sy4Var2.f.bid_levels.get(0).amount;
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
        mz mzVar2 = this.T1;
        mzVar2.f0 = iArr2;
        linearLayout.addView(mzVar2, sye.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        eu euVar = new eu(context, rtbVar, (byte) 1);
        this.U1 = euVar;
        int M = ol.M(12.0f);
        int i6 = wtb.a7;
        int v0 = wtb.v0(i6, this.H0);
        int k = lo2.k(wtb.v0(wtb.i6, this.H0), wtb.v0(i6, this.H0));
        eg0 i0 = wtb.i0(M, M, M, M, v0, k, k);
        qub M2 = uub.M(i6);
        euVar.setBackground(i0);
        uub.j(euVar, i0, M2, null, rtbVar);
        euVar.setOnClickListener(new hz(this, (byte) 2));
        ((TextView) euVar.c).setText(of6.M0(2131750328, null));
        eu euVar2 = new eu(context, rtbVar, (byte) 1);
        this.V1 = euVar2;
        ShapeDrawable b0 = wtb.b0(ol.M(12.0f), wtb.v0(i6, this.H0));
        qub M3 = uub.M(i6);
        euVar2.setBackground(b0);
        uub.j(euVar2, b0, M3, null, rtbVar);
        ((TextView) euVar2.c).setText(of6.M0(2131750326, null));
        eu euVar3 = new eu(context, rtbVar, (byte) 1);
        this.W1 = euVar3;
        ShapeDrawable b02 = wtb.b0(ol.M(12.0f), wtb.v0(i6, this.H0));
        qub M4 = uub.M(i6);
        euVar3.setBackground(b02);
        uub.j(euVar3, b02, M4, null, rtbVar);
        ((TextView) euVar3.c).setText(of6.M0(2131750329, null));
        linearLayout2.addView(euVar, sye.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), sye.l(0.0f, 10, -1));
        linearLayout2.addView(euVar2, sye.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), sye.l(0.0f, 10, -1));
        linearLayout2.addView(euVar3, sye.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, sye.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            ma6 ma6Var = new ma6(context, rtbVar);
            ma6Var.setGravity(17);
            ma6Var.setTextSize(1, 16.0f);
            int i7 = wtb.J6;
            uub.X(ma6Var, i7, rtbVar);
            uub.G(ma6Var, i7, rtbVar);
            ma6Var.setOnClickListener(new c0(this, new boolean[1], rtbVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new om(l.c, ma6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            ma6Var.setText(TextUtils.concat(ol.F2(of6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, ol.M(2.6666667f), ol.M(1.0f))));
            d5f.b(ma6Var, 0.02f, 1.5f);
            linearLayout.addView(ma6Var, sye.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = wtb.L6;
        fj5 fj5Var = new fj5(context, i8, 21, 0, 0, false, true, rtbVar);
        this.X1 = fj5Var;
        linearLayout.addView(fj5Var, sye.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        un unVar = new un(context, false, false, false);
        this.Y1 = unVar;
        unVar.setTextSize(ol.M(12.5f));
        unVar.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        unVar.setSizeableBackground(wtb.Z(0, 0, 9, 9));
        unVar.setHideBackgroundIfEmpty(true);
        fj5Var.setOnWidthUpdateListener(new c1(this, (byte) 29));
        fj5Var.addView(unVar, sye.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        qz qzVar = new qz(context, rtbVar);
        this.Z1 = qzVar;
        un unVar2 = qzVar.b;
        uub.q(unVar2);
        unVar2.setTextColor(wtb.v0(i8, this.H0));
        qzVar.b(X1);
        linearLayout.addView(qzVar, sye.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        fj5 fj5Var2 = new fj5(context, i8, 21, 15, 0, false, false, rtbVar);
        fj5Var2.setText(of6.M0(2131750273, null));
        linearLayout.addView(fj5Var2, sye.o(-1, -2));
        int i9 = 0;
        while (true) {
            qz[] qzVarArr = this.a2;
            if (i9 >= qzVarArr.length) {
                break;
            }
            qzVarArr[i9] = new qz(context, rtbVar);
            int i10 = i9 + 1;
            this.a2[i9].a(i10, true, false);
            this.a2[i9].setBackground(wtb.L0(false));
            qz qzVar2 = this.a2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            qzVar2.f = z;
            qzVar2.setOnClickListener(new v10((byte) 1));
            linearLayout.addView(this.a2[i9], sye.o(-1, -2));
            i9 = i10;
        }
        ub ubVar = new ub(context, true, rtbVar, (byte) 1);
        this.R1 = ubVar;
        ubVar.f();
        FrameLayout.LayoutParams d = sye.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.s0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(ubVar, d);
        lc9 lc9Var = this.j1;
        int i13 = this.s0;
        lc9Var.setPadding(i13, 0, i13, ol.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        mz mzVar3 = this.T1;
        if (i14 > 0) {
            mzVar3.setValue((int) j4);
        } else {
            mzVar3.setValue((int) l.e());
        }
        d1(false);
        this.j1.setOverScrollMode(2);
        ff0 ff0Var = new ff0(this.a, rtbVar, context);
        this.Q1 = ff0Var;
        ff0Var.setScaleX(0.6f);
        ff0Var.setScaleY(0.6f);
        ff0Var.setAlpha(0.0f);
        ff0Var.setEnabled(false);
        ff0Var.setClickable(false);
        this.c.addView(ff0Var, sye.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        d5f.a(ff0Var);
        ff0Var.setOnClickListener(new jz(context, rtbVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b2 = frameLayout;
        this.c.addView(frameLayout, sye.e(-1, 100, 48));
        Z0();
        this.o2.O(false);
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        kfc kfcVar = new kfc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.H0);
        this.o2 = kfcVar;
        kfcVar.r = false;
        return kfcVar;
    }

    @Override
    public final CharSequence E0() {
        return of6.M0(2131750297, null);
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
            ff0 ff0Var = this.Q1;
            if (ff0Var != null) {
                ff0Var.setEnabled(z);
                ff0Var.setClickable(z);
                ViewPropertyAnimator animate = ff0Var.animate();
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
                np8.s(scaleY, f3, 180L);
            }
        }
    }

    public final void U0() {
        mz mzVar = this.T1;
        int value = mzVar.getValue();
        if (mzVar.getProgress() > 0.99f) {
            mzVar.g(of6.M0(2131750275, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            mzVar.g(of6.M0(2131750270, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                mzVar.g("+".concat(of6.E(j3, ',')));
            } else {
                mzVar.g(null);
            }
        } else {
            mzVar.g(null);
        }
    }

    public final void V0(int i) {
        this.T1.f(xj5.b(this.a, i, 3), xj5.b(this.a, i, 4), true);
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
        if (b3b.v(this.a, false).e && b3b.v(this.a, false).n(null, false, false).amount < j3) {
            new u4b(getContext(), this.H0, j3, 14, null, null, 0L).show();
            return;
        }
        this.q2 = true;
        this.R1.setLoading(true);
        wy4.c(this.a).k(this.O1, this.d2, i, new iz(this, j2, (byte) 0));
    }

    public final void X0() {
        FrameLayout frameLayout;
        Drawable drawable = this.q0;
        if (drawable != null && this.b != null && (frameLayout = this.b2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + ol.M(10.0f)));
        }
    }

    public final void Y0(boolean z) {
        long value = this.T1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        ub ubVar = this.R1;
        if (i == 0) {
            ubVar.i(of6.M0(2131747545, null), z, true);
            ubVar.setOnClickListener(new hz(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        mo2[] mo2VarArr = this.m2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            ubVar.i(e5b.Z0(false, of6.a0(null, null, 2131750291, of6.E(value - j, ',')), mo2VarArr), z, true);
        } else {
            ubVar.i(e5b.Z0(false, of6.a0(null, null, 2131750292, of6.E(value, ',')), mo2VarArr), z, true);
        }
        ubVar.setOnClickListener(new hz(this, (byte) 1));
    }

    public final void Z0() {
        int f = lo2.f(this.k2.e, lo2.f(this.l2.e, wtb.v0(wtb.L6, this.H0), wtb.v0(wtb.q7, this.H0)), wtb.v0(wtb.lk, this.H0));
        this.X1.setTextColor(f);
        un unVar = this.Y1;
        unVar.setTextColor(f);
        this.Z1.b.setTextColor(f);
        if (wtb.F1(unVar.getSizeableBackground(), wtb.p1(0.15f, f), false)) {
            unVar.invalidate();
        }
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    public final void a1(long j, boolean z) {
        String i0;
        un unVar = (un) this.V1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = ol.k0(i2);
        } else {
            i0 = ol.i0(i2, true);
        }
        unVar.c(i0, z, true);
    }

    public final void b1(boolean z) {
        int i;
        long value = this.T1.getValue();
        sy4 sy4Var = this.c2;
        int i2 = sy4Var.i;
        int c = sy4Var.c(ConnectionsManager.getInstance(sy4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.c2.e.bid_amount);
        qz qzVar = this.Z1;
        qzVar.d.c(e5b.b1(false, "⭐️".concat(of6.E((int) max, ',')), 0.78f, qzVar.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        qzVar.a(c, false, z);
        sy4 sy4Var2 = this.c2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = sy4Var2.f;
        un unVar = this.Y1;
        if (tL_starGiftAuctionState != null && c > 0 && sy4Var2.d.title != null && sy4Var2.d() == 1) {
            sy4 sy4Var3 = this.c2;
            sy4Var3.getClass();
            if (!sy4Var3.g(ConnectionsManager.getInstance(xgc.t0).getCurrentTime())) {
                sy4 sy4Var4 = this.c2;
                if (sy4Var4.f.last_gift_num + c <= sy4Var4.d.availability_total) {
                    unVar.setText(this.c2.d.title + " #" + of6.E(i, ','));
                    return;
                }
            }
        }
        unVar.setText(null);
    }

    public final void c1(boolean z) {
        boolean z2;
        int d = this.c2.d();
        int i = (this.T1.getValue() > this.c2.e.bid_amount ? 1 : (this.T1.getValue() == this.c2.e.bid_amount ? 0 : -1));
        fj5 fj5Var = this.X1;
        boolean z3 = false;
        if (i > 0) {
            fj5Var.c(of6.M0(2131750324, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                fj5Var.c(of6.M0(2131750322, null), z);
            } else if (d == 3) {
                fj5Var.c(of6.M0(2131750322, null), z);
            } else if (d == 1) {
                fj5Var.c(of6.M0(2131750321, null), z);
                z2 = false;
                z3 = true;
            } else {
                fj5Var.c(of6.M0(2131750324, null), z);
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
        un unVar = (un) this.U1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.c2.e();
        if (e < 1000000) {
            p0 = of6.E(e, ',');
        } else {
            p0 = ol.p0((int) e, 1000000);
        }
        sb.append(p0);
        unVar.c(e5b.b1(false, sb.toString(), 0.78f, this.i2), z, true);
        if (this.c2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.c2.g(currentTime);
            sy4 sy4Var = this.c2;
            yz2 yz2Var = this.S1;
            if (g) {
                long max = Math.max(0, sy4Var.f.start_date - currentTime);
                yz2Var.a(max);
                a1(max, z);
            } else {
                long max2 = Math.max(0, sy4Var.f.next_round_at - currentTime);
                yz2Var.a(max2);
                a1(max2, z);
            }
            om omVar = this.j2;
            eu euVar = this.W1;
            if (omVar == null && this.c2.d.sticker != null) {
                this.j2 = new om(this.c2.d.sticker.id, ((un) euVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.j2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.j2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) of6.E(this.c2.f.gifts_left, ','));
            ((un) euVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.V1.c;
            sy4 sy4Var2 = this.c2;
            sy4Var2.getClass();
            if (sy4Var2.g(ConnectionsManager.getInstance(xgc.t0).getCurrentTime())) {
                i = 2131750325;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.c2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750327;
                } else {
                    i = 2131750326;
                }
            }
            textView.setText(of6.M0(i, null));
            qz[] qzVarArr = this.a2;
            int min = Math.min(qzVarArr.length, this.c2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.c2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = yg7.s1(this.a).X1(l);
                    if (X1 != null) {
                        qzVarArr[i2].b(X1);
                    }
                    qz qzVar = qzVarArr[i2];
                    qzVar.d.c(e5b.b1(false, "⭐️".concat(of6.E((int) this.c2.b(i3), ',')), 0.78f, qzVar.e), z, true);
                    qzVarArr[i2].setOnClickListener(new kz(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        sy4 sy4Var3 = this.c2;
        mz mzVar = this.T1;
        mzVar.setStarsTop(sy4Var3.b(sy4Var3.d.gifts_per_round) + 1);
        mzVar.setTopText(of6.G(this.c2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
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
                ga.whenFullyVisible(new lz(ga, (byte) 0));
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
        wy4.c(this.a).n(this.O1, this);
        this.S1.b();
        super.dismiss();
    }

    @Override
    public final void g0() {
        this.n2 = false;
        T0();
        t31.h(this.c);
    }

    @Override
    public final void i0() {
        this.n2 = true;
        T0();
        t31.a(this.c, new nz((byte) 0));
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            if (this.X1 != null && this.Y1 != null && this.Z1 != null) {
                Z0();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void q(sy4 sy4Var) {
        this.c2 = sy4Var;
        d1(this.n2);
    }
}
