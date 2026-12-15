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
public final class e00 extends wz0 implements e05 {
    public final long O1;
    public final iic P1;
    public final rf0 Q1;
    public final xb R1;
    public final s03 S1;
    public final yz T1;
    public final n7a U1;
    public final n7a V1;
    public final n7a W1;
    public final wl5 X1;
    public final jo Y1;
    public final c00 Z1;
    public final c00[] a2;
    public final FrameLayout b2;
    public b05 c2;
    public final d00 d2;
    public Runnable e2;
    public long f2;
    public long g2;
    public boolean h2;
    public final ip2[] i2;
    public bn j2;
    public final on0 k2;
    public final on0 l2;
    public final ip2[] m2;
    public boolean n2;
    public tjc o2;
    public boolean p2;
    public boolean q2;

    public e00(Context context, ayb aybVar, d00 d00Var, b05 b05Var) {
        super(context, null, false, false, 2, aybVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.a2 = new c00[3];
        this.h2 = true;
        this.i2 = new ip2[1];
        rz rzVar = new rz(this);
        f73 f73Var = f73.h;
        this.k2 = new on0(0, rzVar, f73Var, 380L, false);
        this.l2 = new on0(0, new rz(this), f73Var, 380L, false);
        this.m2 = new ip2[1];
        this.c2 = b05Var;
        this.d2 = d00Var;
        long j2 = b05Var.b;
        this.O1 = j2;
        this.H1 = true;
        this.q1 = 0.2f;
        b05 l = f05.c(this.a).l(j2, this);
        this.S1 = new s03(new rz(this));
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        G();
        p00.T0(this.k1, context, aybVar, l.d);
        TLRPC.User X1 = mj7.s1(this.a).X1(Long.valueOf(glc.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.P1 = iic.j(-1, linearLayout);
        yz yzVar = new yz(this, context, aybVar);
        this.T1 = yzVar;
        yzVar.P = true;
        this.c2.e();
        b05 b05Var2 = this.c2;
        long j3 = b05Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = b05Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = b05Var2.f.bid_levels.get(0).amount;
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
        yz yzVar2 = this.T1;
        yzVar2.f0 = iArr2;
        linearLayout.addView(yzVar2, j3f.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        n7a n7aVar = new n7a(context, aybVar, (byte) 2);
        this.U1 = n7aVar;
        int M = bm.M(12.0f);
        int i6 = eyb.U6;
        int u0 = eyb.u0(i6, this.H0);
        int k = hp2.k(eyb.u0(eyb.c6, this.H0), eyb.u0(i6, this.H0));
        xv9 g0 = eyb.g0(M, M, M, M, u0, k, k);
        czb M2 = gzb.M(i6);
        n7aVar.setBackground(g0);
        gzb.j(n7aVar, g0, M2, null, aybVar);
        n7aVar.setOnClickListener(new sz(this, (byte) 2));
        ((TextView) n7aVar.c).setText(ii6.M0(2131750326, null));
        n7a n7aVar2 = new n7a(context, aybVar, (byte) 2);
        this.V1 = n7aVar2;
        ShapeDrawable Y = eyb.Y(bm.M(12.0f), eyb.u0(i6, this.H0));
        czb M3 = gzb.M(i6);
        n7aVar2.setBackground(Y);
        gzb.j(n7aVar2, Y, M3, null, aybVar);
        ((TextView) n7aVar2.c).setText(ii6.M0(2131750324, null));
        n7a n7aVar3 = new n7a(context, aybVar, (byte) 2);
        this.W1 = n7aVar3;
        ShapeDrawable Y2 = eyb.Y(bm.M(12.0f), eyb.u0(i6, this.H0));
        czb M4 = gzb.M(i6);
        n7aVar3.setBackground(Y2);
        gzb.j(n7aVar3, Y2, M4, null, aybVar);
        ((TextView) n7aVar3.c).setText(ii6.M0(2131750327, null));
        linearLayout2.addView(n7aVar, j3f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), j3f.l(0.0f, 10, -1));
        linearLayout2.addView(n7aVar2, j3f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), j3f.l(0.0f, 10, -1));
        linearLayout2.addView(n7aVar3, j3f.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, j3f.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            gd6 gd6Var = new gd6(context, aybVar);
            gd6Var.setGravity(17);
            gd6Var.setTextSize(1, 16.0f);
            int i7 = eyb.D6;
            gzb.X(gd6Var, i7, aybVar);
            gzb.G(gd6Var, i7, aybVar);
            gd6Var.setOnClickListener(new c0(this, new boolean[1], aybVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new bn(l.c, gd6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            gd6Var.setText(TextUtils.concat(bm.H2(ii6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, bm.M(2.6666667f), bm.M(1.0f))));
            t9f.b(gd6Var, 0.02f, 1.5f);
            linearLayout.addView(gd6Var, j3f.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = eyb.F6;
        wl5 wl5Var = new wl5(context, i8, 21, 0, 0, false, true, aybVar);
        this.X1 = wl5Var;
        linearLayout.addView(wl5Var, j3f.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        jo joVar = new jo(context, false, false, false);
        this.Y1 = joVar;
        joVar.setTextSize(bm.M(12.5f));
        joVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        joVar.setSizeableBackground(eyb.W(0, 0, 9, 9));
        joVar.setHideBackgroundIfEmpty(true);
        wl5Var.setOnWidthUpdateListener(new uz(this, (byte) 0));
        wl5Var.addView(joVar, j3f.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        c00 c00Var = new c00(context, aybVar);
        this.Z1 = c00Var;
        jo joVar2 = c00Var.b;
        gzb.q(joVar2);
        joVar2.setTextColor(eyb.u0(i8, this.H0));
        c00Var.b(X1);
        linearLayout.addView(c00Var, j3f.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        wl5 wl5Var2 = new wl5(context, i8, 21, 15, 0, false, false, aybVar);
        wl5Var2.setText(ii6.M0(2131750271, null));
        linearLayout.addView(wl5Var2, j3f.o(-1, -2));
        int i9 = 0;
        while (true) {
            c00[] c00VarArr = this.a2;
            if (i9 >= c00VarArr.length) {
                break;
            }
            c00VarArr[i9] = new c00(context, aybVar);
            int i10 = i9 + 1;
            this.a2[i9].a(i10, true, false);
            this.a2[i9].setBackground(eyb.K0(false));
            c00 c00Var2 = this.a2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            c00Var2.f = z;
            c00Var2.setOnClickListener(new f20((byte) 1));
            linearLayout.addView(this.a2[i9], j3f.o(-1, -2));
            i9 = i10;
        }
        xb xbVar = new xb(context, true, aybVar, (byte) 1);
        this.R1 = xbVar;
        xbVar.f();
        FrameLayout.LayoutParams d = j3f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.s0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(xbVar, d);
        eg9 eg9Var = this.j1;
        int i13 = this.s0;
        eg9Var.setPadding(i13, 0, i13, bm.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        yz yzVar3 = this.T1;
        if (i14 > 0) {
            yzVar3.setValue((int) j4);
        } else {
            yzVar3.setValue((int) l.e());
        }
        d1(false);
        this.j1.setOverScrollMode(2);
        rf0 rf0Var = new rf0(this.a, aybVar, context);
        this.Q1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        rf0Var.setEnabled(false);
        rf0Var.setClickable(false);
        this.c.addView(rf0Var, j3f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        t9f.a(rf0Var);
        rf0Var.setOnClickListener(new vz(context, aybVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b2 = frameLayout;
        this.c.addView(frameLayout, j3f.e(-1, 100, 48));
        Z0();
        this.o2.O(false);
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.H0);
        this.o2 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ii6.M0(2131750295, null);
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
            rf0 rf0Var = this.Q1;
            if (rf0Var != null) {
                rf0Var.setEnabled(z);
                rf0Var.setClickable(z);
                ViewPropertyAnimator animate = rf0Var.animate();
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
                dt8.t(scaleY, f3, 180L);
            }
        }
    }

    public final void U0() {
        yz yzVar = this.T1;
        int value = yzVar.getValue();
        if (yzVar.getProgress() > 0.99f) {
            yzVar.g(ii6.M0(2131750273, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            yzVar.g(ii6.M0(2131750268, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                yzVar.g("+".concat(ii6.E(j3, ',')));
            } else {
                yzVar.g(null);
            }
        } else {
            yzVar.g(null);
        }
    }

    public final void V0(int i) {
        this.T1.f(om5.b(this.a, i, 3), om5.b(this.a, i, 4), true);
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
        if (e7b.v(this.a, false).e && e7b.v(this.a, false).n(null, false, false).amount < j3) {
            new z8b(getContext(), this.H0, j3, 14, null, null, 0L).show();
            return;
        }
        this.q2 = true;
        this.R1.setLoading(true);
        f05.c(this.a).k(this.O1, this.d2, i, new tz(this, j2, (byte) 0));
    }

    public final void X0() {
        FrameLayout frameLayout;
        Drawable drawable = this.q0;
        if (drawable != null && this.b != null && (frameLayout = this.b2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + bm.M(10.0f)));
        }
    }

    public final void Y0(boolean z) {
        long value = this.T1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        xb xbVar = this.R1;
        if (i == 0) {
            xbVar.i(ii6.M0(2131747473, null), z, true);
            xbVar.setOnClickListener(new sz(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        ip2[] ip2VarArr = this.m2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            xbVar.i(k9b.a1(false, ii6.a0(null, null, 2131750289, ii6.E(value - j, ',')), ip2VarArr), z, true);
        } else {
            xbVar.i(k9b.a1(false, ii6.a0(null, null, 2131750290, ii6.E(value, ',')), ip2VarArr), z, true);
        }
        xbVar.setOnClickListener(new sz(this, (byte) 1));
    }

    public final void Z0() {
        int f = hp2.f(this.k2.e, hp2.f(this.l2.e, eyb.u0(eyb.F6, this.H0), eyb.u0(eyb.k7, this.H0)), eyb.u0(eyb.dk, this.H0));
        this.X1.setTextColor(f);
        jo joVar = this.Y1;
        joVar.setTextColor(f);
        this.Z1.b.setTextColor(f);
        if (eyb.F1(joVar.getSizeableBackground(), eyb.p1(0.15f, f), false)) {
            joVar.invalidate();
        }
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    public final void a1(long j, boolean z) {
        String i0;
        jo joVar = (jo) this.V1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = bm.k0(i2);
        } else {
            i0 = bm.i0(i2, true);
        }
        joVar.c(i0, z, true);
    }

    public final void b1(boolean z) {
        int i;
        long value = this.T1.getValue();
        b05 b05Var = this.c2;
        int i2 = b05Var.i;
        int c = b05Var.c(ConnectionsManager.getInstance(b05Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.c2.e.bid_amount);
        c00 c00Var = this.Z1;
        c00Var.d.c(k9b.c1(false, "⭐️".concat(ii6.E((int) max, ',')), 0.78f, c00Var.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        c00Var.a(c, false, z);
        b05 b05Var2 = this.c2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = b05Var2.f;
        jo joVar = this.Y1;
        if (tL_starGiftAuctionState != null && c > 0 && b05Var2.d.title != null && b05Var2.d() == 1) {
            b05 b05Var3 = this.c2;
            b05Var3.getClass();
            if (!b05Var3.g(ConnectionsManager.getInstance(glc.t0).getCurrentTime())) {
                b05 b05Var4 = this.c2;
                if (b05Var4.f.last_gift_num + c <= b05Var4.d.availability_total) {
                    joVar.setText(this.c2.d.title + " #" + ii6.E(i, ','));
                    return;
                }
            }
        }
        joVar.setText(null);
    }

    public final void c1(boolean z) {
        boolean z2;
        int d = this.c2.d();
        int i = (this.T1.getValue() > this.c2.e.bid_amount ? 1 : (this.T1.getValue() == this.c2.e.bid_amount ? 0 : -1));
        wl5 wl5Var = this.X1;
        boolean z3 = false;
        if (i > 0) {
            wl5Var.c(ii6.M0(2131750322, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                wl5Var.c(ii6.M0(2131750320, null), z);
            } else if (d == 3) {
                wl5Var.c(ii6.M0(2131750320, null), z);
            } else if (d == 1) {
                wl5Var.c(ii6.M0(2131750319, null), z);
                z2 = false;
                z3 = true;
            } else {
                wl5Var.c(ii6.M0(2131750322, null), z);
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
        jo joVar = (jo) this.U1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.c2.e();
        if (e < 1000000) {
            p0 = ii6.E(e, ',');
        } else {
            p0 = bm.p0((int) e, 1000000);
        }
        sb.append(p0);
        joVar.c(k9b.c1(false, sb.toString(), 0.78f, this.i2), z, true);
        if (this.c2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.c2.g(currentTime);
            b05 b05Var = this.c2;
            s03 s03Var = this.S1;
            if (g) {
                long max = Math.max(0, b05Var.f.start_date - currentTime);
                s03Var.a(max);
                a1(max, z);
            } else {
                long max2 = Math.max(0, b05Var.f.next_round_at - currentTime);
                s03Var.a(max2);
                a1(max2, z);
            }
            bn bnVar = this.j2;
            n7a n7aVar = this.W1;
            if (bnVar == null && this.c2.d.sticker != null) {
                this.j2 = new bn(this.c2.d.sticker.id, ((jo) n7aVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.j2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.j2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) ii6.E(this.c2.f.gifts_left, ','));
            ((jo) n7aVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.V1.c;
            b05 b05Var2 = this.c2;
            b05Var2.getClass();
            if (b05Var2.g(ConnectionsManager.getInstance(glc.t0).getCurrentTime())) {
                i = 2131750323;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.c2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750325;
                } else {
                    i = 2131750324;
                }
            }
            textView.setText(ii6.M0(i, null));
            c00[] c00VarArr = this.a2;
            int min = Math.min(c00VarArr.length, this.c2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.c2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = mj7.s1(this.a).X1(l);
                    if (X1 != null) {
                        c00VarArr[i2].b(X1);
                    }
                    c00 c00Var = c00VarArr[i2];
                    c00Var.d.c(k9b.c1(false, "⭐️".concat(ii6.E((int) this.c2.b(i3), ',')), 0.78f, c00Var.e), z, true);
                    c00VarArr[i2].setOnClickListener(new wz(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        b05 b05Var3 = this.c2;
        yz yzVar = this.T1;
        yzVar.setStarsTop(b05Var3.b(b05Var3.d.gifts_per_round) + 1);
        yzVar.setTopText(ii6.G(this.c2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        b1(z);
        c1(z);
        Y0(z);
        U0();
        long n = si3.n(this.c2.e.peer);
        long j = this.c2.e.acquired_count;
        if (this.g2 < j && !this.h2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.f2;
            if (j2 != 0) {
                gw1 da = gw1.da(j2);
                da.whenFullyVisible(new xz(da, (byte) 0));
                Q.presentFragment(da);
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
        f05.c(this.a).n(this.O1, this);
        this.S1.b();
        super.dismiss();
    }

    @Override
    public final void g0() {
        this.n2 = false;
        T0();
        e41.h(this.c);
    }

    @Override
    public final void i0() {
        this.n2 = true;
        T0();
        e41.a(this.c, new zz((byte) 0));
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            if (this.X1 != null && this.Y1 != null && this.Z1 != null) {
                Z0();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void q(b05 b05Var) {
        this.c2 = b05Var;
        d1(this.n2);
    }
}
