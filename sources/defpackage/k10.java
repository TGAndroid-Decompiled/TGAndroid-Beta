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
public final class k10 extends k11 implements l55 {
    public final long R1;
    public final htc S1;
    public final dh0 T1;
    public final xb U1;
    public final z23 V1;
    public final e10 W1;
    public final wga X1;
    public final wga Y1;
    public final wga Z1;
    public final xr5 a2;
    public final kp b2;
    public final i10 c2;
    public final i10[] d2;
    public final FrameLayout e2;
    public i55 f2;
    public final j10 g2;
    public Runnable h2;
    public long i2;
    public long j2;
    public boolean k2;
    public final pr2[] l2;
    public co m2;
    public final fp0 n2;
    public final fp0 o2;
    public final pr2[] p2;
    public boolean q2;
    public suc r2;
    public boolean s2;
    public boolean t2;

    public k10(Context context, h8c h8cVar, j10 j10Var, i55 i55Var) {
        super(context, null, false, false, 2, h8cVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.d2 = new i10[3];
        this.k2 = true;
        this.l2 = new pr2[1];
        y00 y00Var = new y00(this);
        m93 m93Var = m93.h;
        this.n2 = new fp0(0, y00Var, m93Var, 380L, false);
        this.o2 = new fp0(0, new y00(this), m93Var, 380L, false);
        this.p2 = new pr2[1];
        this.f2 = i55Var;
        this.g2 = j10Var;
        long j2 = i55Var.b;
        this.R1 = j2;
        this.K1 = true;
        this.t1 = 0.2f;
        i55 l = m55.c(this.a).l(j2, this);
        this.V1 = new z23(new y00(this));
        this.E1 = false;
        this.D1 = cn.M(12.0f);
        E();
        v10.U0(this.n1, context, h8cVar, l.d);
        TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(hwc.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.S1 = htc.j(-1, linearLayout);
        e10 e10Var = new e10(this, context, h8cVar);
        this.W1 = e10Var;
        e10Var.S = true;
        this.f2.e();
        i55 i55Var2 = this.f2;
        long j3 = i55Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = i55Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = i55Var2.f.bid_levels.get(0).amount;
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
        e10 e10Var2 = this.W1;
        e10Var2.i0 = iArr2;
        linearLayout.addView(e10Var2, mgf.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        wga wgaVar = new wga(context, h8cVar, (byte) 2);
        this.X1 = wgaVar;
        int M = cn.M(12.0f);
        int i6 = l8c.U6;
        int u0 = l8c.u0(i6, this.K0);
        int l2 = or2.l(l8c.u0(l8c.c6, this.K0), l8c.u0(i6, this.K0));
        l4a h0 = l8c.h0(M, M, M, M, u0, l2, l2);
        j9c M2 = n9c.M(i6);
        wgaVar.setBackground(h0);
        n9c.j(wgaVar, h0, M2, null, h8cVar);
        wgaVar.setOnClickListener(new z00(this, (byte) 2));
        ((TextView) wgaVar.c).setText(xo6.M0(2131750256, null));
        wga wgaVar2 = new wga(context, h8cVar, (byte) 2);
        this.Y1 = wgaVar2;
        ShapeDrawable Z = l8c.Z(cn.M(12.0f), l8c.u0(i6, this.K0));
        j9c M3 = n9c.M(i6);
        wgaVar2.setBackground(Z);
        n9c.j(wgaVar2, Z, M3, null, h8cVar);
        ((TextView) wgaVar2.c).setText(xo6.M0(2131750254, null));
        wga wgaVar3 = new wga(context, h8cVar, (byte) 2);
        this.Z1 = wgaVar3;
        ShapeDrawable Z2 = l8c.Z(cn.M(12.0f), l8c.u0(i6, this.K0));
        j9c M4 = n9c.M(i6);
        wgaVar3.setBackground(Z2);
        n9c.j(wgaVar3, Z2, M4, null, h8cVar);
        ((TextView) wgaVar3.c).setText(xo6.M0(2131750257, null));
        linearLayout2.addView(wgaVar, mgf.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), mgf.l(0.0f, 10, -1));
        linearLayout2.addView(wgaVar2, mgf.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), mgf.l(0.0f, 10, -1));
        linearLayout2.addView(wgaVar3, mgf.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, mgf.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            vj6 vj6Var = new vj6(context, h8cVar);
            vj6Var.setGravity(17);
            vj6Var.setTextSize(1, 16.0f);
            int i7 = l8c.D6;
            n9c.X(vj6Var, i7, h8cVar);
            n9c.G(vj6Var, i7, h8cVar);
            vj6Var.setOnClickListener(new b0(this, new boolean[1], h8cVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new co(l.c, vj6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            vj6Var.setText(TextUtils.concat(cn.I2(xo6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, cn.M(2.6666667f), cn.M(1.0f))));
            anf.b(vj6Var, 0.02f, 1.5f);
            linearLayout.addView(vj6Var, mgf.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = l8c.F6;
        xr5 xr5Var = new xr5(context, i8, 21, 0, 0, false, true, h8cVar);
        this.a2 = xr5Var;
        linearLayout.addView(xr5Var, mgf.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        kp kpVar = new kp(context, false, false, false);
        this.b2 = kpVar;
        kpVar.setTextSize(cn.M(12.5f));
        kpVar.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        kpVar.setSizeableBackground(l8c.X(0, 0, 9, 9));
        kpVar.setHideBackgroundIfEmpty(true);
        xr5Var.setOnWidthUpdateListener(new h00(this, (byte) 2));
        xr5Var.addView(kpVar, mgf.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        i10 i10Var = new i10(context, h8cVar);
        this.c2 = i10Var;
        kp kpVar2 = i10Var.b;
        n9c.q(kpVar2);
        kpVar2.setTextColor(l8c.u0(i8, this.K0));
        i10Var.b(a2);
        linearLayout.addView(i10Var, mgf.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        xr5 xr5Var2 = new xr5(context, i8, 21, 15, 0, false, false, h8cVar);
        xr5Var2.setText(xo6.M0(2131750201, null));
        linearLayout.addView(xr5Var2, mgf.o(-1, -2));
        int i9 = 0;
        while (true) {
            i10[] i10VarArr = this.d2;
            if (i9 >= i10VarArr.length) {
                break;
            }
            i10VarArr[i9] = new i10(context, h8cVar);
            int i10 = i9 + 1;
            this.d2[i9].a(i10, true, false);
            this.d2[i9].setBackground(l8c.L0(false));
            i10 i10Var2 = this.d2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            i10Var2.f = z;
            i10Var2.setOnClickListener(new q30((byte) 1));
            linearLayout.addView(this.d2[i9], mgf.o(-1, -2));
            i9 = i10;
        }
        xb xbVar = new xb(context, true, h8cVar, (byte) 1);
        this.U1 = xbVar;
        xbVar.f();
        FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.v0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(xbVar, d);
        uo9 uo9Var = this.m1;
        int i13 = this.v0;
        uo9Var.setPadding(i13, 0, i13, cn.M(64.0f));
        this.m1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        e10 e10Var3 = this.W1;
        if (i14 > 0) {
            e10Var3.setValue((int) j4);
        } else {
            e10Var3.setValue((int) l.e());
        }
        e1(false);
        this.m1.setOverScrollMode(2);
        dh0 dh0Var = new dh0(this.a, h8cVar, context);
        this.T1 = dh0Var;
        dh0Var.setScaleX(0.6f);
        dh0Var.setScaleY(0.6f);
        dh0Var.setAlpha(0.0f);
        dh0Var.setEnabled(false);
        dh0Var.setClickable(false);
        this.c.addView(dh0Var, mgf.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        anf.a(dh0Var);
        dh0Var.setOnClickListener(new b10(context, h8cVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e2 = frameLayout;
        this.c.addView(frameLayout, mgf.e(-1, 100, 48));
        a1();
        this.r2.O(false);
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.K0);
        this.r2 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131750225, null);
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
            dh0 dh0Var = this.T1;
            if (dh0Var != null) {
                dh0Var.setEnabled(z);
                dh0Var.setClickable(z);
                ViewPropertyAnimator animate = dh0Var.animate();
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
                j19.t(scaleY, f3, 180L);
            }
        }
    }

    public final void V0() {
        e10 e10Var = this.W1;
        int value = e10Var.getValue();
        if (e10Var.getProgress() > 0.99f) {
            e10Var.g(xo6.M0(2131750203, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.f2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            e10Var.g(xo6.M0(2131750198, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                e10Var.g("+".concat(xo6.E(j3, ',')));
            } else {
                e10Var.g(null);
            }
        } else {
            e10Var.g(null);
        }
    }

    public final void W0(int i) {
        this.W1.f(ps5.b(this.a, i, 3), ps5.b(this.a, i, 4), true);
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
        if (ygb.v(this.a, false).e && ygb.v(this.a, false).n(null, false, false).amount < j3) {
            new sib(getContext(), this.K0, j3, 14, null, null, 0L).show();
            return;
        }
        this.t2 = true;
        this.U1.setLoading(true);
        m55.c(this.a).k(this.R1, this.g2, i, new a10(this, j2, (byte) 0));
    }

    public final void Y0() {
        FrameLayout frameLayout;
        Drawable drawable = this.t0;
        if (drawable != null && this.b != null && (frameLayout = this.e2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + cn.M(10.0f)));
        }
    }

    public final void Z0(boolean z) {
        long value = this.W1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.f2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        xb xbVar = this.U1;
        if (i == 0) {
            xbVar.i(xo6.M0(2131747393, null), z, true);
            xbVar.setOnClickListener(new z00(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        pr2[] pr2VarArr = this.p2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            xbVar.i(djb.h1(false, xo6.a0(null, null, 2131750219, xo6.E(value - j, ',')), pr2VarArr), z, true);
        } else {
            xbVar.i(djb.h1(false, xo6.a0(null, null, 2131750220, xo6.E(value, ',')), pr2VarArr), z, true);
        }
        xbVar.setOnClickListener(new z00(this, (byte) 1));
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        U0();
    }

    public final void a1() {
        int f = or2.f(this.n2.e, or2.f(this.o2.e, l8c.u0(l8c.F6, this.K0), l8c.u0(l8c.k7, this.K0)), l8c.u0(l8c.dk, this.K0));
        this.a2.setTextColor(f);
        kp kpVar = this.b2;
        kpVar.setTextColor(f);
        this.c2.b.setTextColor(f);
        if (l8c.G1(kpVar.getSizeableBackground(), l8c.q1(0.15f, f), false)) {
            kpVar.invalidate();
        }
    }

    public final void b1(long j, boolean z) {
        String i0;
        kp kpVar = (kp) this.Y1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = cn.k0(i2);
        } else {
            i0 = cn.i0(i2, true);
        }
        kpVar.c(i0, z, true);
    }

    public final void c1(boolean z) {
        int i;
        long value = this.W1.getValue();
        i55 i55Var = this.f2;
        int i2 = i55Var.i;
        int c = i55Var.c(ConnectionsManager.getInstance(i55Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.f2.e.bid_amount);
        i10 i10Var = this.c2;
        i10Var.d.c(djb.j1(false, "⭐️".concat(xo6.E((int) max, ',')), 0.78f, i10Var.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        i10Var.a(c, false, z);
        i55 i55Var2 = this.f2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = i55Var2.f;
        kp kpVar = this.b2;
        if (tL_starGiftAuctionState != null && c > 0 && i55Var2.d.title != null && i55Var2.d() == 1) {
            i55 i55Var3 = this.f2;
            i55Var3.getClass();
            if (!i55Var3.g(ConnectionsManager.getInstance(hwc.w0).getCurrentTime())) {
                i55 i55Var4 = this.f2;
                if (i55Var4.f.last_gift_num + c <= i55Var4.d.availability_total) {
                    kpVar.setText(this.f2.d.title + " #" + xo6.E(i, ','));
                    return;
                }
            }
        }
        kpVar.setText(null);
    }

    public final void d1(boolean z) {
        boolean z2;
        int d = this.f2.d();
        int i = (this.W1.getValue() > this.f2.e.bid_amount ? 1 : (this.W1.getValue() == this.f2.e.bid_amount ? 0 : -1));
        xr5 xr5Var = this.a2;
        boolean z3 = false;
        if (i > 0) {
            xr5Var.c(xo6.M0(2131750252, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                xr5Var.c(xo6.M0(2131750250, null), z);
            } else if (d == 3) {
                xr5Var.c(xo6.M0(2131750250, null), z);
            } else if (d == 1) {
                xr5Var.c(xo6.M0(2131750249, null), z);
                z2 = false;
                z3 = true;
            } else {
                xr5Var.c(xo6.M0(2131750252, null), z);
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
        m55.c(this.a).n(this.R1, this);
        this.V1.b();
        super.dismiss();
    }

    public final void e1(boolean z) {
        String p0;
        e R;
        int i;
        kp kpVar = (kp) this.X1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.f2.e();
        if (e < 1000000) {
            p0 = xo6.E(e, ',');
        } else {
            p0 = cn.p0((int) e, 1000000);
        }
        sb.append(p0);
        kpVar.c(djb.j1(false, sb.toString(), 0.78f, this.l2), z, true);
        if (this.f2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.f2.g(currentTime);
            i55 i55Var = this.f2;
            z23 z23Var = this.V1;
            if (g) {
                long max = Math.max(0, i55Var.f.start_date - currentTime);
                z23Var.a(max);
                b1(max, z);
            } else {
                long max2 = Math.max(0, i55Var.f.next_round_at - currentTime);
                z23Var.a(max2);
                b1(max2, z);
            }
            co coVar = this.m2;
            wga wgaVar = this.Z1;
            if (coVar == null && this.f2.d.sticker != null) {
                this.m2 = new co(this.f2.d.sticker.id, ((kp) wgaVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.m2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.m2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) xo6.E(this.f2.f.gifts_left, ','));
            ((kp) wgaVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.Y1.c;
            i55 i55Var2 = this.f2;
            i55Var2.getClass();
            if (i55Var2.g(ConnectionsManager.getInstance(hwc.w0).getCurrentTime())) {
                i = 2131750253;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.f2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750255;
                } else {
                    i = 2131750254;
                }
            }
            textView.setText(xo6.M0(i, null));
            i10[] i10VarArr = this.d2;
            int min = Math.min(i10VarArr.length, this.f2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.f2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User a2 = pq7.v1(this.a).a2(l);
                    if (a2 != null) {
                        i10VarArr[i2].b(a2);
                    }
                    i10 i10Var = i10VarArr[i2];
                    i10Var.d.c(djb.j1(false, "⭐️".concat(xo6.E((int) this.f2.b(i3), ',')), 0.78f, i10Var.e), z, true);
                    i10VarArr[i2].setOnClickListener(new c10(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        i55 i55Var3 = this.f2;
        e10 e10Var = this.W1;
        e10Var.setStarsTop(i55Var3.b(i55Var3.d.gifts_per_round) + 1);
        e10Var.setTopText(xo6.G(this.f2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        c1(z);
        d1(z);
        Z0(z);
        V0();
        long n = km3.n(this.f2.e.peer);
        long j = this.f2.e.acquired_count;
        if (this.j2 < j && !this.k2 && (R = LaunchActivity.R()) != null) {
            long j2 = this.i2;
            if (j2 != 0) {
                yx1 na = yx1.na(j2);
                na.whenFullyVisible(new d10(na, (byte) 0));
                R.presentFragment(na);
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
    public final void g0() {
        this.q2 = false;
        U0();
        w51.h(this.c);
    }

    @Override
    public final void i0() {
        this.q2 = true;
        U0();
        w51.a(this.c, new f10((byte) 0));
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            if (this.a2 != null && this.b2 != null && this.c2 != null) {
                a1();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void q(i55 i55Var) {
        this.f2 = i55Var;
        e1(this.q2);
    }
}
