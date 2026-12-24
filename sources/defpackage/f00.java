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
public final class f00 extends sz0 implements k05 {
    public final long O1;
    public final ykc P1;
    public final rf0 Q1;
    public final xb R1;
    public final p03 S1;
    public final zz T1;
    public final k9a U1;
    public final k9a V1;
    public final k9a W1;
    public final jm5 X1;
    public final jo Y1;
    public final d00 Z1;
    public final d00[] a2;
    public final FrameLayout b2;
    public h05 c2;
    public final e00 d2;
    public Runnable e2;
    public long f2;
    public long g2;
    public boolean h2;
    public final gp2[] i2;
    public bn j2;
    public final mn0 k2;
    public final mn0 l2;
    public final gp2[] m2;
    public boolean n2;
    public jmc o2;
    public boolean p2;
    public boolean q2;

    public f00(Context context, k0c k0cVar, e00 e00Var, h05 h05Var) {
        super(context, null, false, false, 2, k0cVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.a2 = new d00[3];
        this.h2 = true;
        this.i2 = new gp2[1];
        rz rzVar = new rz(this);
        a73 a73Var = a73.h;
        this.k2 = new mn0(0, rzVar, a73Var, 380L, false);
        this.l2 = new mn0(0, new rz(this), a73Var, 380L, false);
        this.m2 = new gp2[1];
        this.c2 = h05Var;
        this.d2 = e00Var;
        long j2 = h05Var.b;
        this.O1 = j2;
        this.H1 = true;
        this.q1 = 0.2f;
        h05 l = l05.c(this.a).l(j2, this);
        this.S1 = new p03(new rz(this));
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        F();
        q00.U0(this.k1, context, k0cVar, l.d);
        TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(znc.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.P1 = ykc.j(-1, linearLayout);
        zz zzVar = new zz(this, context, k0cVar);
        this.T1 = zzVar;
        zzVar.P = true;
        this.c2.e();
        h05 h05Var2 = this.c2;
        long j3 = h05Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = h05Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = h05Var2.f.bid_levels.get(0).amount;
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
        zz zzVar2 = this.T1;
        zzVar2.f0 = iArr2;
        linearLayout.addView(zzVar2, n6f.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        k9a k9aVar = new k9a(context, k0cVar, (byte) 2);
        this.U1 = k9aVar;
        int M = bm.M(12.0f);
        int i6 = p0c.U6;
        int u0 = p0c.u0(i6, this.H0);
        int l2 = fp2.l(p0c.u0(p0c.c6, this.H0), p0c.u0(i6, this.H0));
        tx9 h0 = p0c.h0(M, M, M, M, u0, l2, l2);
        n1c M2 = r1c.M(i6);
        k9aVar.setBackground(h0);
        r1c.j(k9aVar, h0, M2, null, k0cVar);
        k9aVar.setOnClickListener(new tz(this, (byte) 2));
        ((TextView) k9aVar.c).setText(wi6.M0(2131750289, null));
        k9a k9aVar2 = new k9a(context, k0cVar, (byte) 2);
        this.V1 = k9aVar2;
        ShapeDrawable Z = p0c.Z(bm.M(12.0f), p0c.u0(i6, this.H0));
        n1c M3 = r1c.M(i6);
        k9aVar2.setBackground(Z);
        r1c.j(k9aVar2, Z, M3, null, k0cVar);
        ((TextView) k9aVar2.c).setText(wi6.M0(2131750287, null));
        k9a k9aVar3 = new k9a(context, k0cVar, (byte) 2);
        this.W1 = k9aVar3;
        ShapeDrawable Z2 = p0c.Z(bm.M(12.0f), p0c.u0(i6, this.H0));
        n1c M4 = r1c.M(i6);
        k9aVar3.setBackground(Z2);
        r1c.j(k9aVar3, Z2, M4, null, k0cVar);
        ((TextView) k9aVar3.c).setText(wi6.M0(2131750290, null));
        linearLayout2.addView(k9aVar, n6f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), n6f.l(0.0f, 10, -1));
        linearLayout2.addView(k9aVar2, n6f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), n6f.l(0.0f, 10, -1));
        linearLayout2.addView(k9aVar3, n6f.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, n6f.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            ud6 ud6Var = new ud6(context, k0cVar);
            ud6Var.setGravity(17);
            ud6Var.setTextSize(1, 16.0f);
            int i7 = p0c.D6;
            r1c.X(ud6Var, i7, k0cVar);
            r1c.G(ud6Var, i7, k0cVar);
            ud6Var.setOnClickListener(new c0(this, new boolean[1], k0cVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new bn(l.c, ud6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            ud6Var.setText(TextUtils.concat(bm.I2(wi6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, bm.M(2.6666667f), bm.M(1.0f))));
            bdf.b(ud6Var, 0.02f, 1.5f);
            linearLayout.addView(ud6Var, n6f.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = p0c.F6;
        jm5 jm5Var = new jm5(context, i8, 21, 0, 0, false, true, k0cVar);
        this.X1 = jm5Var;
        linearLayout.addView(jm5Var, n6f.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        jo joVar = new jo(context, false, false, false);
        this.Y1 = joVar;
        joVar.setTextSize(bm.M(12.5f));
        joVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        joVar.setSizeableBackground(p0c.X(0, 0, 9, 9));
        joVar.setHideBackgroundIfEmpty(true);
        jm5Var.setOnWidthUpdateListener(new vz(this, (byte) 0));
        jm5Var.addView(joVar, n6f.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        d00 d00Var = new d00(context, k0cVar);
        this.Z1 = d00Var;
        jo joVar2 = d00Var.b;
        r1c.q(joVar2);
        joVar2.setTextColor(p0c.u0(i8, this.H0));
        d00Var.b(Z1);
        linearLayout.addView(d00Var, n6f.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        jm5 jm5Var2 = new jm5(context, i8, 21, 15, 0, false, false, k0cVar);
        jm5Var2.setText(wi6.M0(2131750234, null));
        linearLayout.addView(jm5Var2, n6f.o(-1, -2));
        int i9 = 0;
        while (true) {
            d00[] d00VarArr = this.a2;
            if (i9 >= d00VarArr.length) {
                break;
            }
            d00VarArr[i9] = new d00(context, k0cVar);
            int i10 = i9 + 1;
            this.a2[i9].a(i10, true, false);
            this.a2[i9].setBackground(p0c.L0(false));
            d00 d00Var2 = this.a2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            d00Var2.f = z;
            d00Var2.setOnClickListener(new f20((byte) 1));
            linearLayout.addView(this.a2[i9], n6f.o(-1, -2));
            i9 = i10;
        }
        xb xbVar = new xb(context, true, k0cVar, (byte) 1);
        this.R1 = xbVar;
        xbVar.f();
        FrameLayout.LayoutParams d = n6f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.s0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(xbVar, d);
        bi9 bi9Var = this.j1;
        int i13 = this.s0;
        bi9Var.setPadding(i13, 0, i13, bm.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        zz zzVar3 = this.T1;
        if (i14 > 0) {
            zzVar3.setValue((int) j4);
        } else {
            zzVar3.setValue((int) l.e());
        }
        e1(false);
        this.j1.setOverScrollMode(2);
        rf0 rf0Var = new rf0(this.a, k0cVar, context);
        this.Q1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        rf0Var.setEnabled(false);
        rf0Var.setClickable(false);
        this.c.addView(rf0Var, n6f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        bdf.a(rf0Var);
        rf0Var.setOnClickListener(new wz(context, k0cVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b2 = frameLayout;
        this.c.addView(frameLayout, n6f.e(-1, 100, 48));
        a1();
        this.o2.O(false);
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.H0);
        this.o2 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131750258, null);
    }

    public final void U0() {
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
                vu8.t(scaleY, f3, 180L);
            }
        }
    }

    public final void V0() {
        zz zzVar = this.T1;
        int value = zzVar.getValue();
        if (zzVar.getProgress() > 0.99f) {
            zzVar.g(wi6.M0(2131750236, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            zzVar.g(wi6.M0(2131750231, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                zzVar.g("+".concat(wi6.E(j3, ',')));
            } else {
                zzVar.g(null);
            }
        } else {
            zzVar.g(null);
        }
    }

    public final void W0(int i) {
        this.T1.f(bn5.b(this.a, i, 3), bn5.b(this.a, i, 4), true);
        c1(this.n2);
        d1(this.n2);
        Z0(this.n2);
        V0();
    }

    public final void X0(int i) {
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
        if (a9b.v(this.a, false).e && a9b.v(this.a, false).n(null, false, false).amount < j3) {
            new uab(getContext(), this.H0, j3, 14, null, null, 0L).show();
            return;
        }
        this.q2 = true;
        this.R1.setLoading(true);
        l05.c(this.a).k(this.O1, this.d2, i, new uz(this, j2, (byte) 0));
    }

    public final void Y0() {
        FrameLayout frameLayout;
        Drawable drawable = this.q0;
        if (drawable != null && this.b != null && (frameLayout = this.b2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + bm.M(10.0f)));
        }
    }

    public final void Z0(boolean z) {
        long value = this.T1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        xb xbVar = this.R1;
        if (i == 0) {
            xbVar.i(wi6.M0(2131747424, null), z, true);
            xbVar.setOnClickListener(new tz(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        gp2[] gp2VarArr = this.m2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            xbVar.i(fbb.a1(false, wi6.a0(null, null, 2131750252, wi6.E(value - j, ',')), gp2VarArr), z, true);
        } else {
            xbVar.i(fbb.a1(false, wi6.a0(null, null, 2131750253, wi6.E(value, ',')), gp2VarArr), z, true);
        }
        xbVar.setOnClickListener(new tz(this, (byte) 1));
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        U0();
    }

    public final void a1() {
        int f = fp2.f(this.k2.e, fp2.f(this.l2.e, p0c.u0(p0c.F6, this.H0), p0c.u0(p0c.k7, this.H0)), p0c.u0(p0c.dk, this.H0));
        this.X1.setTextColor(f);
        jo joVar = this.Y1;
        joVar.setTextColor(f);
        this.Z1.b.setTextColor(f);
        if (p0c.F1(joVar.getSizeableBackground(), p0c.p1(0.15f, f), false)) {
            joVar.invalidate();
        }
    }

    public final void b1(long j, boolean z) {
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

    public final void c1(boolean z) {
        int i;
        long value = this.T1.getValue();
        h05 h05Var = this.c2;
        int i2 = h05Var.i;
        int c = h05Var.c(ConnectionsManager.getInstance(h05Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.c2.e.bid_amount);
        d00 d00Var = this.Z1;
        d00Var.d.c(fbb.c1(false, "⭐️".concat(wi6.E((int) max, ',')), 0.78f, d00Var.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        d00Var.a(c, false, z);
        h05 h05Var2 = this.c2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = h05Var2.f;
        jo joVar = this.Y1;
        if (tL_starGiftAuctionState != null && c > 0 && h05Var2.d.title != null && h05Var2.d() == 1) {
            h05 h05Var3 = this.c2;
            h05Var3.getClass();
            if (!h05Var3.g(ConnectionsManager.getInstance(znc.t0).getCurrentTime())) {
                h05 h05Var4 = this.c2;
                if (h05Var4.f.last_gift_num + c <= h05Var4.d.availability_total) {
                    joVar.setText(this.c2.d.title + " #" + wi6.E(i, ','));
                    return;
                }
            }
        }
        joVar.setText(null);
    }

    public final void d1(boolean z) {
        boolean z2;
        int d = this.c2.d();
        int i = (this.T1.getValue() > this.c2.e.bid_amount ? 1 : (this.T1.getValue() == this.c2.e.bid_amount ? 0 : -1));
        jm5 jm5Var = this.X1;
        boolean z3 = false;
        if (i > 0) {
            jm5Var.c(wi6.M0(2131750285, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                jm5Var.c(wi6.M0(2131750283, null), z);
            } else if (d == 3) {
                jm5Var.c(wi6.M0(2131750283, null), z);
            } else if (d == 1) {
                jm5Var.c(wi6.M0(2131750282, null), z);
                z2 = false;
                z3 = true;
            } else {
                jm5Var.c(wi6.M0(2131750285, null), z);
            }
            this.k2.a(z3, z);
            this.l2.a(z2, z);
        }
        z2 = false;
        this.k2.a(z3, z);
        this.l2.a(z2, z);
    }

    @Override
    public final void dismiss() {
        l05.c(this.a).n(this.O1, this);
        this.S1.b();
        super.dismiss();
    }

    public final void e1(boolean z) {
        String p0;
        e R;
        int i;
        jo joVar = (jo) this.U1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.c2.e();
        if (e < 1000000) {
            p0 = wi6.E(e, ',');
        } else {
            p0 = bm.p0((int) e, 1000000);
        }
        sb.append(p0);
        joVar.c(fbb.c1(false, sb.toString(), 0.78f, this.i2), z, true);
        if (this.c2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.c2.g(currentTime);
            h05 h05Var = this.c2;
            p03 p03Var = this.S1;
            if (g) {
                long max = Math.max(0, h05Var.f.start_date - currentTime);
                p03Var.a(max);
                b1(max, z);
            } else {
                long max2 = Math.max(0, h05Var.f.next_round_at - currentTime);
                p03Var.a(max2);
                b1(max2, z);
            }
            bn bnVar = this.j2;
            k9a k9aVar = this.W1;
            if (bnVar == null && this.c2.d.sticker != null) {
                this.j2 = new bn(this.c2.d.sticker.id, ((jo) k9aVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.j2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.j2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) wi6.E(this.c2.f.gifts_left, ','));
            ((jo) k9aVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.V1.c;
            h05 h05Var2 = this.c2;
            h05Var2.getClass();
            if (h05Var2.g(ConnectionsManager.getInstance(znc.t0).getCurrentTime())) {
                i = 2131750286;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.c2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750288;
                } else {
                    i = 2131750287;
                }
            }
            textView.setText(wi6.M0(i, null));
            d00[] d00VarArr = this.a2;
            int min = Math.min(d00VarArr.length, this.c2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.c2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User Z1 = pk7.u1(this.a).Z1(l);
                    if (Z1 != null) {
                        d00VarArr[i2].b(Z1);
                    }
                    d00 d00Var = d00VarArr[i2];
                    d00Var.d.c(fbb.c1(false, "⭐️".concat(wi6.E((int) this.c2.b(i3), ',')), 0.78f, d00Var.e), z, true);
                    d00VarArr[i2].setOnClickListener(new xz(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        h05 h05Var3 = this.c2;
        zz zzVar = this.T1;
        zzVar.setStarsTop(h05Var3.b(h05Var3.d.gifts_per_round) + 1);
        zzVar.setTopText(wi6.G(this.c2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        c1(z);
        d1(z);
        Z0(z);
        V0();
        long n = qi3.n(this.c2.e.peer);
        long j = this.c2.e.acquired_count;
        if (this.g2 < j && !this.h2 && (R = LaunchActivity.R()) != null) {
            long j2 = this.f2;
            if (j2 != 0) {
                zv1 fa = zv1.fa(j2);
                fa.whenFullyVisible(new yz(fa, (byte) 0));
                R.presentFragment(fa);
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
    public final void g0() {
        this.n2 = false;
        U0();
        b41.h(this.c);
    }

    @Override
    public final void i0() {
        this.n2 = true;
        U0();
        b41.a(this.c, new a00((byte) 0));
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            if (this.X1 != null && this.Y1 != null && this.Z1 != null) {
                a1();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void q(h05 h05Var) {
        this.c2 = h05Var;
        e1(this.n2);
    }
}
