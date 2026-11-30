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
public final class ty extends oy0 implements fx4 {
    public final long S1;
    public final acc T1;
    public final ie0 U1;
    public final ub V1;
    public final my2 W1;
    public final ny X1;
    public final st Y1;
    public final st Z1;
    public final st a2;
    public final oh5 b2;
    public final in c2;
    public final ry d2;
    public final ry[] e2;
    public final FrameLayout f2;
    public cx4 g2;
    public final sy h2;
    public Runnable i2;
    public long j2;
    public long k2;
    public boolean l2;
    public final gn2[] m2;
    public hm n2;
    public final fm0 o2;
    public final fm0 p2;
    public final gn2[] q2;
    public boolean r2;
    public jdc s2;
    public boolean t2;
    public boolean u2;

    public ty(Context context, trb trbVar, sy syVar, cx4 cx4Var) {
        super(context, null, false, false, 2, trbVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.e2 = new ry[3];
        this.l2 = true;
        this.m2 = new gn2[1];
        hy hyVar = new hy(this);
        v43 v43Var = v43.h;
        this.o2 = new fm0(0, hyVar, v43Var, 380L, false);
        this.p2 = new fm0(0, new hy(this), v43Var, 380L, false);
        this.q2 = new gn2[1];
        this.g2 = cx4Var;
        this.h2 = syVar;
        long j2 = cx4Var.b;
        this.S1 = j2;
        this.L1 = true;
        this.u1 = 0.2f;
        cx4 l = gx4.c(this.a).l(j2, this);
        this.W1 = new my2(new hy(this));
        this.F1 = false;
        this.E1 = hl.M(12.0f);
        J();
        ez.Z0(this.o1, context, trbVar, l.d);
        TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(wec.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.T1 = acc.j(-1, linearLayout);
        ny nyVar = new ny(this, context, trbVar);
        this.X1 = nyVar;
        nyVar.P = true;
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
        ny nyVar2 = this.X1;
        nyVar2.f0 = iArr2;
        linearLayout.addView(nyVar2, rwe.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        st stVar = new st(context, trbVar, (byte) 1);
        this.Y1 = stVar;
        int M = hl.M(12.0f);
        int i6 = xrb.a7;
        int v0 = xrb.v0(i6, this.J0);
        int k = fn2.k(xrb.v0(xrb.i6, this.J0), xrb.v0(i6, this.J0));
        hf0 i0 = xrb.i0(M, M, M, M, v0, k, k);
        rsb M2 = vsb.M(i6);
        stVar.setBackground(i0);
        vsb.j(stVar, i0, M2, null, trbVar);
        stVar.setOnClickListener(new iy(this, (byte) 2));
        ((TextView) stVar.c).setText(xd6.M0(2131750328, null));
        st stVar2 = new st(context, trbVar, (byte) 1);
        this.Z1 = stVar2;
        ShapeDrawable b0 = xrb.b0(hl.M(12.0f), xrb.v0(i6, this.J0));
        rsb M3 = vsb.M(i6);
        stVar2.setBackground(b0);
        vsb.j(stVar2, b0, M3, null, trbVar);
        ((TextView) stVar2.c).setText(xd6.M0(2131750326, null));
        st stVar3 = new st(context, trbVar, (byte) 1);
        this.a2 = stVar3;
        ShapeDrawable b02 = xrb.b0(hl.M(12.0f), xrb.v0(i6, this.J0));
        rsb M4 = vsb.M(i6);
        stVar3.setBackground(b02);
        vsb.j(stVar3, b02, M4, null, trbVar);
        ((TextView) stVar3.c).setText(xd6.M0(2131750329, null));
        linearLayout2.addView(stVar, rwe.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), rwe.l(0.0f, 10, -1));
        linearLayout2.addView(stVar2, rwe.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), rwe.l(0.0f, 10, -1));
        linearLayout2.addView(stVar3, rwe.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, rwe.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            v86 v86Var = new v86(context, trbVar);
            v86Var.setGravity(17);
            v86Var.setTextSize(1, 16.0f);
            int i7 = xrb.J6;
            vsb.X(v86Var, i7, trbVar);
            vsb.G(v86Var, i7, trbVar);
            v86Var.setOnClickListener(new c0(this, new boolean[1], trbVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new hm(l.c, v86Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            v86Var.setText(TextUtils.concat(hl.F2(xd6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, hl.M(2.6666667f), hl.M(1.0f))));
            c3f.b(v86Var, 0.02f, 1.5f);
            linearLayout.addView(v86Var, rwe.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = xrb.L6;
        oh5 oh5Var = new oh5(context, i8, 21, 0, 0, false, true, trbVar);
        this.b2 = oh5Var;
        linearLayout.addView(oh5Var, rwe.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        in inVar = new in(context, false, false, false);
        this.c2 = inVar;
        inVar.setTextSize(hl.M(12.5f));
        inVar.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        inVar.setSizeableBackground(xrb.Z(0, 0, 9, 9));
        inVar.setHideBackgroundIfEmpty(true);
        oh5Var.setOnWidthUpdateListener(new c1(this, (byte) 27));
        oh5Var.addView(inVar, rwe.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        ry ryVar = new ry(context, trbVar);
        this.d2 = ryVar;
        in inVar2 = ryVar.b;
        vsb.q(inVar2);
        inVar2.setTextColor(xrb.v0(i8, this.J0));
        ryVar.b(X1);
        linearLayout.addView(ryVar, rwe.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        oh5 oh5Var2 = new oh5(context, i8, 21, 15, 0, false, false, trbVar);
        oh5Var2.setText(xd6.M0(2131750273, null));
        linearLayout.addView(oh5Var2, rwe.o(-1, -2));
        int i9 = 0;
        while (true) {
            ry[] ryVarArr = this.e2;
            if (i9 >= ryVarArr.length) {
                break;
            }
            ryVarArr[i9] = new ry(context, trbVar);
            int i10 = i9 + 1;
            this.e2[i9].a(i10, true, false);
            this.e2[i9].setBackground(xrb.L0(false));
            ry ryVar2 = this.e2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            ryVar2.f = z;
            ryVar2.setOnClickListener(new x00((byte) 1));
            linearLayout.addView(this.e2[i9], rwe.o(-1, -2));
            i9 = i10;
        }
        ub ubVar = new ub(context, true, trbVar, (byte) 1);
        this.V1 = ubVar;
        ubVar.f();
        FrameLayout.LayoutParams d = rwe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.u0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(ubVar, d);
        ra9 ra9Var = this.n1;
        int i13 = this.u0;
        ra9Var.setPadding(i13, 0, i13, hl.M(64.0f));
        this.n1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        ny nyVar3 = this.X1;
        if (i14 > 0) {
            nyVar3.setValue((int) j4);
        } else {
            nyVar3.setValue((int) l.e());
        }
        j1(false);
        this.n1.setOverScrollMode(2);
        ie0 ie0Var = new ie0(this.a, trbVar, context);
        this.U1 = ie0Var;
        ie0Var.setScaleX(0.6f);
        ie0Var.setScaleY(0.6f);
        ie0Var.setAlpha(0.0f);
        ie0Var.setEnabled(false);
        ie0Var.setClickable(false);
        this.c.addView(ie0Var, rwe.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        c3f.a(ie0Var);
        ie0Var.setOnClickListener(new ky(context, trbVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        this.c.addView(frameLayout, rwe.e(-1, 100, 48));
        f1();
        this.s2.O(false);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.J0);
        this.s2 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131750297, null);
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
            ie0 ie0Var = this.U1;
            if (ie0Var != null) {
                ie0Var.setEnabled(z);
                ie0Var.setClickable(z);
                ViewPropertyAnimator animate = ie0Var.animate();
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
                tn8.s(scaleY, f3, 180L);
            }
        }
    }

    public final void a1() {
        ny nyVar = this.X1;
        int value = nyVar.getValue();
        if (nyVar.getProgress() > 0.99f) {
            nyVar.g(xd6.M0(2131750275, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.g2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            nyVar.g(xd6.M0(2131750270, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                nyVar.g("+".concat(xd6.E(j3, ',')));
            } else {
                nyVar.g(null);
            }
        } else {
            nyVar.g(null);
        }
    }

    public final void b1(int i) {
        this.X1.f(gi5.b(this.a, i, 3), gi5.b(this.a, i, 4), true);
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
        if (e1b.v(this.a, false).e && e1b.v(this.a, false).n(null, false, false).amount < j3) {
            new x2b(getContext(), this.J0, j3, 14, null, null, 0L).show();
            return;
        }
        this.u2 = true;
        this.V1.setLoading(true);
        gx4.c(this.a).k(this.S1, this.h2, i, new jy(this, j2, (byte) 0));
    }

    public final void d1() {
        FrameLayout frameLayout;
        Drawable drawable = this.s0;
        if (drawable != null && this.b != null && (frameLayout = this.f2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + hl.M(10.0f)));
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
            ubVar.i(xd6.M0(2131747550, null), z, true);
            ubVar.setOnClickListener(new iy(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        gn2[] gn2VarArr = this.q2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            ubVar.i(h3b.Y0(false, xd6.a0(null, null, 2131750291, xd6.E(value - j, ',')), gn2VarArr), z, true);
        } else {
            ubVar.i(h3b.Y0(false, xd6.a0(null, null, 2131750292, xd6.E(value, ',')), gn2VarArr), z, true);
        }
        ubVar.setOnClickListener(new iy(this, (byte) 1));
    }

    public final void f1() {
        int f = fn2.f(this.o2.e, fn2.f(this.p2.e, xrb.v0(xrb.L6, this.J0), xrb.v0(xrb.q7, this.J0)), xrb.v0(xrb.lk, this.J0));
        this.b2.setTextColor(f);
        in inVar = this.c2;
        inVar.setTextColor(f);
        this.d2.b.setTextColor(f);
        if (xrb.F1(inVar.getSizeableBackground(), xrb.p1(0.15f, f), false)) {
            inVar.invalidate();
        }
    }

    public final void g1(long j, boolean z) {
        String i0;
        in inVar = (in) this.Z1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = hl.k0(i2);
        } else {
            i0 = hl.i0(i2, true);
        }
        inVar.c(i0, z, true);
    }

    public final void h1(boolean z) {
        int i;
        long value = this.X1.getValue();
        cx4 cx4Var = this.g2;
        int i2 = cx4Var.i;
        int c = cx4Var.c(ConnectionsManager.getInstance(cx4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.g2.e.bid_amount);
        ry ryVar = this.d2;
        ryVar.d.c(h3b.a1(false, "⭐️".concat(xd6.E((int) max, ',')), 0.78f, ryVar.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        ryVar.a(c, false, z);
        cx4 cx4Var2 = this.g2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cx4Var2.f;
        in inVar = this.c2;
        if (tL_starGiftAuctionState != null && c > 0 && cx4Var2.d.title != null && cx4Var2.d() == 1) {
            cx4 cx4Var3 = this.g2;
            cx4Var3.getClass();
            if (!cx4Var3.g(ConnectionsManager.getInstance(wec.t0).getCurrentTime())) {
                cx4 cx4Var4 = this.g2;
                if (cx4Var4.f.last_gift_num + c <= cx4Var4.d.availability_total) {
                    inVar.setText(this.g2.d.title + " #" + xd6.E(i, ','));
                    return;
                }
            }
        }
        inVar.setText(null);
    }

    public final void i1(boolean z) {
        boolean z2;
        int d = this.g2.d();
        int i = (this.X1.getValue() > this.g2.e.bid_amount ? 1 : (this.X1.getValue() == this.g2.e.bid_amount ? 0 : -1));
        oh5 oh5Var = this.b2;
        boolean z3 = false;
        if (i > 0) {
            oh5Var.c(xd6.M0(2131750324, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                oh5Var.c(xd6.M0(2131750322, null), z);
            } else if (d == 3) {
                oh5Var.c(xd6.M0(2131750322, null), z);
            } else if (d == 1) {
                oh5Var.c(xd6.M0(2131750321, null), z);
                z2 = false;
                z3 = true;
            } else {
                oh5Var.c(xd6.M0(2131750324, null), z);
            }
            this.o2.a(z3, z);
            this.p2.a(z2, z);
        }
        z2 = false;
        this.o2.a(z3, z);
        this.p2.a(z2, z);
    }

    public final void j1(boolean z) {
        String p0;
        e Q;
        int i;
        in inVar = (in) this.Y1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.g2.e();
        if (e < 1000000) {
            p0 = xd6.E(e, ',');
        } else {
            p0 = hl.p0((int) e, 1000000);
        }
        sb.append(p0);
        inVar.c(h3b.a1(false, sb.toString(), 0.78f, this.m2), z, true);
        if (this.g2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.g2.g(currentTime);
            cx4 cx4Var = this.g2;
            my2 my2Var = this.W1;
            if (g) {
                long max = Math.max(0, cx4Var.f.start_date - currentTime);
                my2Var.a(max);
                g1(max, z);
            } else {
                long max2 = Math.max(0, cx4Var.f.next_round_at - currentTime);
                my2Var.a(max2);
                g1(max2, z);
            }
            hm hmVar = this.n2;
            st stVar = this.a2;
            if (hmVar == null && this.g2.d.sticker != null) {
                this.n2 = new hm(this.g2.d.sticker.id, ((in) stVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.n2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.n2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) xd6.E(this.g2.f.gifts_left, ','));
            ((in) stVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.Z1.c;
            cx4 cx4Var2 = this.g2;
            cx4Var2.getClass();
            if (cx4Var2.g(ConnectionsManager.getInstance(wec.t0).getCurrentTime())) {
                i = 2131750325;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.g2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750327;
                } else {
                    i = 2131750326;
                }
            }
            textView.setText(xd6.M0(i, null));
            ry[] ryVarArr = this.e2;
            int min = Math.min(ryVarArr.length, this.g2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.g2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = ef7.s1(this.a).X1(l);
                    if (X1 != null) {
                        ryVarArr[i2].b(X1);
                    }
                    ry ryVar = ryVarArr[i2];
                    ryVar.d.c(h3b.a1(false, "⭐️".concat(xd6.E((int) this.g2.b(i3), ',')), 0.78f, ryVar.e), z, true);
                    ryVarArr[i2].setOnClickListener(new ly(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        cx4 cx4Var3 = this.g2;
        ny nyVar = this.X1;
        nyVar.setStarsTop(cx4Var3.b(cx4Var3.d.gifts_per_round) + 1);
        nyVar.setTopText(xd6.G(this.g2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        h1(z);
        i1(z);
        e1(z);
        a1();
        long n = ig3.n(this.g2.e.peer);
        long j = this.g2.e.acquired_count;
        if (this.k2 < j && !this.l2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.j2;
            if (j2 != 0) {
                cv1 fa = cv1.fa(j2);
                fa.whenFullyVisible(new my(fa, (byte) 0));
                Q.presentFragment(fa);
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
        w21.h(this.c);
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
            ed4.g(e, true);
        }
    }

    @Override
    public final void w() {
        this.r2 = true;
        Z0();
        w21.a(this.c, new oy((byte) 0));
    }
}
