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
public final class i10 extends e11 implements g55 {
    public final long R1;
    public final lce S1;
    public final ah0 T1;
    public final xb U1;
    public final r23 V1;
    public final c10 W1;
    public final pga X1;
    public final pga Y1;
    public final pga Z1;
    public final or5 a2;
    public final ip b2;
    public final g10 c2;
    public final g10[] d2;
    public final FrameLayout e2;
    public d55 f2;
    public final h10 g2;
    public Runnable h2;
    public long i2;
    public long j2;
    public boolean k2;
    public final hr2[] l2;
    public ao m2;
    public final bp0 n2;
    public final bp0 o2;
    public final hr2[] p2;
    public boolean q2;
    public wde r2;
    public boolean s2;
    public boolean t2;

    public i10(Context context, krd krdVar, h10 h10Var, d55 d55Var) {
        super(context, null, false, false, 2, krdVar);
        long j;
        int i;
        boolean z;
        ArrayList<n1c> arrayList;
        this.d2 = new g10[3];
        this.k2 = true;
        this.l2 = new hr2[1];
        w00 w00Var = new w00(this);
        d93 d93Var = d93.h;
        this.n2 = new bp0(0, w00Var, d93Var, 380L, false);
        this.o2 = new bp0(0, new w00(this), d93Var, 380L, false);
        this.p2 = new hr2[1];
        this.f2 = d55Var;
        this.g2 = h10Var;
        long j2 = d55Var.b;
        this.R1 = j2;
        this.K1 = true;
        this.t1 = 0.2f;
        d55 l = h55.c(this.a).l(j2, this);
        this.V1 = new r23(new w00(this));
        this.E1 = false;
        this.D1 = an.M(12.0f);
        D();
        t10.U0(this.n1, context, krdVar, l.d);
        TLRPC.User b2 = kq7.w1(this.a).b2(Long.valueOf(mfe.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.S1 = lce.j(-1, linearLayout);
        c10 c10Var = new c10(this, context, krdVar);
        this.W1 = c10Var;
        c10Var.S = true;
        this.f2.e();
        d55 d55Var2 = this.f2;
        long j3 = d55Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d55Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = d55Var2.f.bid_levels.get(0).amount;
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
        c10 c10Var2 = this.W1;
        c10Var2.i0 = iArr2;
        linearLayout.addView(c10Var2, tzg.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        pga pgaVar = new pga(context, krdVar, (byte) 2);
        this.X1 = pgaVar;
        int M = an.M(12.0f);
        int i6 = ord.U6;
        int u0 = ord.u0(i6, this.K0);
        int l2 = gr2.l(ord.u0(ord.c6, this.K0), ord.u0(i6, this.K0));
        e4a h0 = ord.h0(M, M, M, M, u0, l2, l2);
        msd M2 = qsd.M(i6);
        pgaVar.setBackground(h0);
        qsd.j(pgaVar, h0, M2, null, krdVar);
        pgaVar.setOnClickListener(new x00(this, (byte) 2));
        ((TextView) pgaVar.c).setText(qo6.M0(2131750255, null));
        pga pgaVar2 = new pga(context, krdVar, (byte) 2);
        this.Y1 = pgaVar2;
        ShapeDrawable Z = ord.Z(an.M(12.0f), ord.u0(i6, this.K0));
        msd M3 = qsd.M(i6);
        pgaVar2.setBackground(Z);
        qsd.j(pgaVar2, Z, M3, null, krdVar);
        ((TextView) pgaVar2.c).setText(qo6.M0(2131750253, null));
        pga pgaVar3 = new pga(context, krdVar, (byte) 2);
        this.Z1 = pgaVar3;
        ShapeDrawable Z2 = ord.Z(an.M(12.0f), ord.u0(i6, this.K0));
        msd M4 = qsd.M(i6);
        pgaVar3.setBackground(Z2);
        qsd.j(pgaVar3, Z2, M4, null, krdVar);
        ((TextView) pgaVar3.c).setText(qo6.M0(2131750256, null));
        linearLayout2.addView(pgaVar, tzg.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), tzg.l(0.0f, 10, -1));
        linearLayout2.addView(pgaVar2, tzg.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), tzg.l(0.0f, 10, -1));
        linearLayout2.addView(pgaVar3, tzg.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, tzg.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            pj6 pj6Var = new pj6(context, krdVar);
            pj6Var.setGravity(17);
            pj6Var.setTextSize(1, 16.0f);
            int i7 = ord.D6;
            qsd.X(pj6Var, i7, krdVar);
            qsd.G(pj6Var, i7, krdVar);
            pj6Var.setOnClickListener(new b0(this, new boolean[1], krdVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new ao(l.c, pj6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            pj6Var.setText(TextUtils.concat(an.J2(qo6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, an.M(2.6666667f), an.M(1.0f))));
            m6h.b(pj6Var, 0.02f, 1.5f);
            linearLayout.addView(pj6Var, tzg.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = ord.F6;
        or5 or5Var = new or5(context, i8, 21, 0, 0, false, true, krdVar);
        this.a2 = or5Var;
        linearLayout.addView(or5Var, tzg.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        ip ipVar = new ip(context, false, false, false);
        this.b2 = ipVar;
        ipVar.setTextSize(an.M(12.5f));
        ipVar.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        ipVar.setSizeableBackground(ord.X(0, 0, 9, 9));
        ipVar.setHideBackgroundIfEmpty(true);
        or5Var.setOnWidthUpdateListener(new f00(this, (byte) 2));
        or5Var.addView(ipVar, tzg.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        g10 g10Var = new g10(context, krdVar);
        this.c2 = g10Var;
        ip ipVar2 = g10Var.b;
        qsd.q(ipVar2);
        ipVar2.setTextColor(ord.u0(i8, this.K0));
        g10Var.b(b2);
        linearLayout.addView(g10Var, tzg.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        or5 or5Var2 = new or5(context, i8, 21, 15, 0, false, false, krdVar);
        or5Var2.setText(qo6.M0(2131750200, null));
        linearLayout.addView(or5Var2, tzg.o(-1, -2));
        int i9 = 0;
        while (true) {
            g10[] g10VarArr = this.d2;
            if (i9 >= g10VarArr.length) {
                break;
            }
            g10VarArr[i9] = new g10(context, krdVar);
            int i10 = i9 + 1;
            this.d2[i9].a(i10, true, false);
            this.d2[i9].setBackground(ord.L0(false));
            g10 g10Var2 = this.d2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            g10Var2.f = z;
            g10Var2.setOnClickListener(new o30((byte) 1));
            linearLayout.addView(this.d2[i9], tzg.o(-1, -2));
            i9 = i10;
        }
        xb xbVar = new xb(context, true, krdVar, (byte) 1);
        this.U1 = xbVar;
        xbVar.f();
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.v0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(xbVar, d);
        oo9 oo9Var = this.m1;
        int i13 = this.v0;
        oo9Var.setPadding(i13, 0, i13, an.M(64.0f));
        this.m1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        c10 c10Var3 = this.W1;
        if (i14 > 0) {
            c10Var3.setValue((int) j4);
        } else {
            c10Var3.setValue((int) l.e());
        }
        e1(false);
        this.m1.setOverScrollMode(2);
        ah0 ah0Var = new ah0(this.a, krdVar, context);
        this.T1 = ah0Var;
        ah0Var.setScaleX(0.6f);
        ah0Var.setScaleY(0.6f);
        ah0Var.setAlpha(0.0f);
        ah0Var.setEnabled(false);
        ah0Var.setClickable(false);
        this.c.addView(ah0Var, tzg.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        m6h.a(ah0Var);
        ah0Var.setOnClickListener(new z00(context, krdVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e2 = frameLayout;
        this.c.addView(frameLayout, tzg.e(-1, 100, 48));
        a1();
        this.r2.O(false);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 10), this.K0);
        this.r2 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131750224, null);
    }

    public final void U0() {
        boolean z;
        float f;
        if (this.q2 && !this.L) {
            z = true;
        } else {
            z = false;
        }
        if (this.s2 != z) {
            this.s2 = z;
            ah0 ah0Var = this.T1;
            if (ah0Var != null) {
                ah0Var.setEnabled(z);
                ah0Var.setClickable(z);
                ViewPropertyAnimator animate = ah0Var.animate();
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
                g19.t(scaleY, f3, 180L);
            }
        }
    }

    public final void V0() {
        c10 c10Var = this.W1;
        int value = c10Var.getValue();
        if (c10Var.getProgress() > 0.99f) {
            c10Var.g(qo6.M0(2131750202, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.f2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            c10Var.g(qo6.M0(2131750197, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                c10Var.g("+".concat(qo6.E(j3, ',')));
            } else {
                c10Var.g(null);
            }
        } else {
            c10Var.g(null);
        }
    }

    public final void W0(int i) {
        this.W1.f(gs5.b(this.a, i, 3), gs5.b(this.a, i, 4), true);
        c1(this.q2);
        d1(this.q2);
        Z0(this.q2);
        V0();
    }

    public final void X0(int i) {
        long j;
        if (this.t2) {
            return;
        }
        long j2 = this.f2.e.bid_amount;
        if (j2 > 0) {
            j = i - j2;
        } else {
            j = i;
        }
        long j3 = j;
        if (sgb.v(this.a, false).e && sgb.v(this.a, false).n(null, false, false).amount < j3) {
            new lib(getContext(), this.K0, j3, 14, null, null, 0L).show();
            return;
        }
        this.t2 = true;
        this.U1.setLoading(true);
        h55.c(this.a).k(this.R1, this.g2, i, new y00(this, j2, (byte) 0));
    }

    public final void Y0() {
        FrameLayout frameLayout;
        Drawable drawable = this.t0;
        if (drawable != null && this.b != null && (frameLayout = this.e2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + an.M(10.0f)));
        }
    }

    public final void Z0(boolean z) {
        long value = this.W1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.f2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        xb xbVar = this.U1;
        if (i == 0) {
            xbVar.i(qo6.M0(2131747396, null), z, true);
            xbVar.setOnClickListener(new x00(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        hr2[] hr2VarArr = this.p2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            xbVar.i(wib.h1(false, qo6.a0(null, null, 2131750218, qo6.E(value - j, ',')), hr2VarArr), z, true);
        } else {
            xbVar.i(wib.h1(false, qo6.a0(null, null, 2131750219, qo6.E(value, ',')), hr2VarArr), z, true);
        }
        xbVar.setOnClickListener(new x00(this, (byte) 1));
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        U0();
    }

    public final void a1() {
        int f = gr2.f(this.n2.e, gr2.f(this.o2.e, ord.u0(ord.F6, this.K0), ord.u0(ord.k7, this.K0)), ord.u0(ord.dk, this.K0));
        this.a2.setTextColor(f);
        ip ipVar = this.b2;
        ipVar.setTextColor(f);
        this.c2.b.setTextColor(f);
        if (ord.G1(ipVar.getSizeableBackground(), ord.q1(0.15f, f), false)) {
            ipVar.invalidate();
        }
    }

    public final void b1(long j, boolean z) {
        String i0;
        ip ipVar = (ip) this.Y1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = an.k0(i2);
        } else {
            i0 = an.i0(i2, true);
        }
        ipVar.c(i0, z, true);
    }

    public final void c1(boolean z) {
        int i;
        long value = this.W1.getValue();
        d55 d55Var = this.f2;
        int i2 = d55Var.i;
        int c = d55Var.c(ConnectionsManager.getInstance(d55Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.f2.e.bid_amount);
        g10 g10Var = this.c2;
        g10Var.d.c(wib.j1(false, "⭐️".concat(qo6.E((int) max, ',')), 0.78f, g10Var.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        g10Var.a(c, false, z);
        d55 d55Var2 = this.f2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = d55Var2.f;
        ip ipVar = this.b2;
        if (tL_starGiftAuctionState != null && c > 0 && d55Var2.d.title != null && d55Var2.d() == 1) {
            d55 d55Var3 = this.f2;
            d55Var3.getClass();
            if (!d55Var3.g(ConnectionsManager.getInstance(mfe.w0).getCurrentTime())) {
                d55 d55Var4 = this.f2;
                if (d55Var4.f.last_gift_num + c <= d55Var4.d.availability_total) {
                    ipVar.setText(this.f2.d.title + " #" + qo6.E(i, ','));
                    return;
                }
            }
        }
        ipVar.setText(null);
    }

    public final void d1(boolean z) {
        boolean z2;
        int d = this.f2.d();
        int i = (this.W1.getValue() > this.f2.e.bid_amount ? 1 : (this.W1.getValue() == this.f2.e.bid_amount ? 0 : -1));
        or5 or5Var = this.a2;
        boolean z3 = false;
        if (i > 0) {
            or5Var.c(qo6.M0(2131750251, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                or5Var.c(qo6.M0(2131750249, null), z);
            } else if (d == 3) {
                or5Var.c(qo6.M0(2131750249, null), z);
            } else if (d == 1) {
                or5Var.c(qo6.M0(2131750248, null), z);
                z2 = false;
                z3 = true;
            } else {
                or5Var.c(qo6.M0(2131750251, null), z);
            }
            this.n2.a(z3, z);
            this.o2.a(z2, z);
        }
        z2 = false;
        this.n2.a(z3, z);
        this.o2.a(z2, z);
    }

    @Override
    public final void dismiss() {
        h55.c(this.a).n(this.R1, this);
        this.V1.b();
        super.dismiss();
    }

    public final void e1(boolean z) {
        String p0;
        e R;
        int i;
        ip ipVar = (ip) this.X1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.f2.e();
        if (e < 1000000) {
            p0 = qo6.E(e, ',');
        } else {
            p0 = an.p0((int) e, 1000000);
        }
        sb.append(p0);
        ipVar.c(wib.j1(false, sb.toString(), 0.78f, this.l2), z, true);
        if (this.f2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.f2.g(currentTime);
            d55 d55Var = this.f2;
            r23 r23Var = this.V1;
            if (g) {
                long max = Math.max(0, d55Var.f.start_date - currentTime);
                r23Var.a(max);
                b1(max, z);
            } else {
                long max2 = Math.max(0, d55Var.f.next_round_at - currentTime);
                r23Var.a(max2);
                b1(max2, z);
            }
            ao aoVar = this.m2;
            pga pgaVar = this.Z1;
            if (aoVar == null && this.f2.d.sticker != null) {
                this.m2 = new ao(this.f2.d.sticker.id, ((ip) pgaVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.m2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.m2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) qo6.E(this.f2.f.gifts_left, ','));
            ((ip) pgaVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.Y1.c;
            d55 d55Var2 = this.f2;
            d55Var2.getClass();
            if (d55Var2.g(ConnectionsManager.getInstance(mfe.w0).getCurrentTime())) {
                i = 2131750252;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.f2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750254;
                } else {
                    i = 2131750253;
                }
            }
            textView.setText(qo6.M0(i, null));
            g10[] g10VarArr = this.d2;
            int min = Math.min(g10VarArr.length, this.f2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.f2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User b2 = kq7.w1(this.a).b2(l);
                    if (b2 != null) {
                        g10VarArr[i2].b(b2);
                    }
                    g10 g10Var = g10VarArr[i2];
                    g10Var.d.c(wib.j1(false, "⭐️".concat(qo6.E((int) this.f2.b(i3), ',')), 0.78f, g10Var.e), z, true);
                    g10VarArr[i2].setOnClickListener(new a10(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        d55 d55Var3 = this.f2;
        c10 c10Var = this.W1;
        c10Var.setStarsTop(d55Var3.b(d55Var3.d.gifts_per_round) + 1);
        c10Var.setTopText(qo6.G(this.f2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        c1(z);
        d1(z);
        Z0(z);
        V0();
        long n = dm3.n(this.f2.e.peer);
        long j = this.f2.e.acquired_count;
        if (this.j2 < j && !this.k2 && (R = LaunchActivity.R()) != null) {
            long j2 = this.i2;
            if (j2 != 0) {
                rx1 ra = rx1.ra(j2);
                ra.whenFullyVisible(new b10(ra, (byte) 0));
                R.presentFragment(ra);
                Runnable runnable = this.h2;
                if (runnable != null) {
                    runnable.run();
                }
                dismiss();
            }
        }
        if (n != 0) {
            this.i2 = n;
        }
        this.j2 = j;
        this.k2 = false;
    }

    @Override
    public final void h0() {
        this.q2 = false;
        U0();
        q51.h(this.c);
    }

    @Override
    public final void j0() {
        this.q2 = true;
        U0();
        q51.a(this.c, new d10((byte) 0));
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            if (this.a2 != null && this.b2 != null && this.c2 != null) {
                a1();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void q(d55 d55Var) {
        this.f2 = d55Var;
        e1(this.q2);
    }
}
