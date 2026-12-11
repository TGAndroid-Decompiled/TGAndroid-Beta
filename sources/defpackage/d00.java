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
public final class d00 extends wz0 implements nz4 {
    public final long O1;
    public final ggc P1;
    public final qf0 Q1;
    public final wb R1;
    public final f03 S1;
    public final xz T1;
    public final f6a U1;
    public final f6a V1;
    public final f6a W1;
    public final yk5 X1;
    public final io Y1;
    public final b00 Z1;
    public final b00[] a2;
    public final FrameLayout b2;
    public kz4 c2;
    public final c00 d2;
    public Runnable e2;
    public long f2;
    public long g2;
    public boolean h2;
    public final wo2[] i2;
    public an j2;
    public final on0 k2;
    public final on0 l2;
    public final wo2[] m2;
    public boolean n2;
    public rhc o2;
    public boolean p2;
    public boolean q2;

    public d00(Context context, ewb ewbVar, c00 c00Var, kz4 kz4Var) {
        super(context, null, false, false, 2, ewbVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.a2 = new b00[3];
        this.h2 = true;
        this.i2 = new wo2[1];
        qz qzVar = new qz(this);
        r63 r63Var = r63.h;
        this.k2 = new on0(0, qzVar, r63Var, 380L, false);
        this.l2 = new on0(0, new qz(this), r63Var, 380L, false);
        this.m2 = new wo2[1];
        this.c2 = kz4Var;
        this.d2 = c00Var;
        long j2 = kz4Var.b;
        this.O1 = j2;
        this.H1 = true;
        this.q1 = 0.2f;
        kz4 l = oz4.c(this.a).l(j2, this);
        this.S1 = new f03(new qz(this));
        this.B1 = false;
        this.A1 = am.M(12.0f);
        F();
        o00.T0(this.k1, context, ewbVar, l.d);
        TLRPC.User X1 = li7.s1(this.a).X1(Long.valueOf(djc.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.P1 = ggc.j(-1, linearLayout);
        xz xzVar = new xz(this, context, ewbVar);
        this.T1 = xzVar;
        xzVar.P = true;
        this.c2.e();
        kz4 kz4Var2 = this.c2;
        long j3 = kz4Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = kz4Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = kz4Var2.f.bid_levels.get(0).amount;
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
        xz xzVar2 = this.T1;
        xzVar2.f0 = iArr2;
        linearLayout.addView(xzVar2, b1f.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        f6a f6aVar = new f6a(context, ewbVar, (byte) 2);
        this.U1 = f6aVar;
        int M = am.M(12.0f);
        int i6 = jwb.a7;
        int w0 = jwb.w0(i6, this.H0);
        int k = vo2.k(jwb.w0(jwb.i6, this.H0), jwb.w0(i6, this.H0));
        pg0 i0 = jwb.i0(M, M, M, M, w0, k, k);
        dxb M2 = hxb.M(i6);
        f6aVar.setBackground(i0);
        hxb.j(f6aVar, i0, M2, null, ewbVar);
        f6aVar.setOnClickListener(new rz(this, (byte) 2));
        ((TextView) f6aVar.c).setText(jh6.M0(2131750330, null));
        f6a f6aVar2 = new f6a(context, ewbVar, (byte) 2);
        this.V1 = f6aVar2;
        ShapeDrawable b0 = jwb.b0(am.M(12.0f), jwb.w0(i6, this.H0));
        dxb M3 = hxb.M(i6);
        f6aVar2.setBackground(b0);
        hxb.j(f6aVar2, b0, M3, null, ewbVar);
        ((TextView) f6aVar2.c).setText(jh6.M0(2131750328, null));
        f6a f6aVar3 = new f6a(context, ewbVar, (byte) 2);
        this.W1 = f6aVar3;
        ShapeDrawable b02 = jwb.b0(am.M(12.0f), jwb.w0(i6, this.H0));
        dxb M4 = hxb.M(i6);
        f6aVar3.setBackground(b02);
        hxb.j(f6aVar3, b02, M4, null, ewbVar);
        ((TextView) f6aVar3.c).setText(jh6.M0(2131750331, null));
        linearLayout2.addView(f6aVar, b1f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), b1f.l(0.0f, 10, -1));
        linearLayout2.addView(f6aVar2, b1f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), b1f.l(0.0f, 10, -1));
        linearLayout2.addView(f6aVar3, b1f.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, b1f.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            hc6 hc6Var = new hc6(context, ewbVar);
            hc6Var.setGravity(17);
            hc6Var.setTextSize(1, 16.0f);
            int i7 = jwb.J6;
            hxb.X(hc6Var, i7, ewbVar);
            hxb.G(hc6Var, i7, ewbVar);
            hc6Var.setOnClickListener(new c0(this, new boolean[1], ewbVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new an(l.c, hc6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            hc6Var.setText(TextUtils.concat(am.H2(jh6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, am.M(2.6666667f), am.M(1.0f))));
            n7f.b(hc6Var, 0.02f, 1.5f);
            linearLayout.addView(hc6Var, b1f.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = jwb.L6;
        yk5 yk5Var = new yk5(context, i8, 21, 0, 0, false, true, ewbVar);
        this.X1 = yk5Var;
        linearLayout.addView(yk5Var, b1f.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        io ioVar = new io(context, false, false, false);
        this.Y1 = ioVar;
        ioVar.setTextSize(am.M(12.5f));
        ioVar.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        ioVar.setSizeableBackground(jwb.Z(0, 0, 9, 9));
        ioVar.setHideBackgroundIfEmpty(true);
        yk5Var.setOnWidthUpdateListener(new tz(this, (byte) 0));
        yk5Var.addView(ioVar, b1f.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        b00 b00Var = new b00(context, ewbVar);
        this.Z1 = b00Var;
        io ioVar2 = b00Var.b;
        hxb.q(ioVar2);
        ioVar2.setTextColor(jwb.w0(i8, this.H0));
        b00Var.b(X1);
        linearLayout.addView(b00Var, b1f.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        yk5 yk5Var2 = new yk5(context, i8, 21, 15, 0, false, false, ewbVar);
        yk5Var2.setText(jh6.M0(2131750275, null));
        linearLayout.addView(yk5Var2, b1f.o(-1, -2));
        int i9 = 0;
        while (true) {
            b00[] b00VarArr = this.a2;
            if (i9 >= b00VarArr.length) {
                break;
            }
            b00VarArr[i9] = new b00(context, ewbVar);
            int i10 = i9 + 1;
            this.a2[i9].a(i10, true, false);
            this.a2[i9].setBackground(jwb.M0(false));
            b00 b00Var2 = this.a2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            b00Var2.f = z;
            b00Var2.setOnClickListener(new f20((byte) 1));
            linearLayout.addView(this.a2[i9], b1f.o(-1, -2));
            i9 = i10;
        }
        wb wbVar = new wb(context, true, ewbVar, (byte) 1);
        this.R1 = wbVar;
        wbVar.f();
        FrameLayout.LayoutParams d = b1f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.s0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(wbVar, d);
        ye9 ye9Var = this.j1;
        int i13 = this.s0;
        ye9Var.setPadding(i13, 0, i13, am.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        xz xzVar3 = this.T1;
        if (i14 > 0) {
            xzVar3.setValue((int) j4);
        } else {
            xzVar3.setValue((int) l.e());
        }
        d1(false);
        this.j1.setOverScrollMode(2);
        qf0 qf0Var = new qf0(this.a, ewbVar, context);
        this.Q1 = qf0Var;
        qf0Var.setScaleX(0.6f);
        qf0Var.setScaleY(0.6f);
        qf0Var.setAlpha(0.0f);
        qf0Var.setEnabled(false);
        qf0Var.setClickable(false);
        this.c.addView(qf0Var, b1f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        n7f.a(qf0Var);
        qf0Var.setOnClickListener(new uz(context, ewbVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b2 = frameLayout;
        this.c.addView(frameLayout, b1f.e(-1, 100, 48));
        Z0();
        this.o2.O(false);
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.H0);
        this.o2 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131750299, null);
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
            qf0 qf0Var = this.Q1;
            if (qf0Var != null) {
                qf0Var.setEnabled(z);
                qf0Var.setClickable(z);
                ViewPropertyAnimator animate = qf0Var.animate();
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
                zr8.s(scaleY, f3, 180L);
            }
        }
    }

    public final void U0() {
        xz xzVar = this.T1;
        int value = xzVar.getValue();
        if (xzVar.getProgress() > 0.99f) {
            xzVar.g(jh6.M0(2131750277, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            xzVar.g(jh6.M0(2131750272, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                xzVar.g("+".concat(jh6.E(j3, ',')));
            } else {
                xzVar.g(null);
            }
        } else {
            xzVar.g(null);
        }
    }

    public final void V0(int i) {
        this.T1.f(ql5.b(this.a, i, 3), ql5.b(this.a, i, 4), true);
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
        if (o5b.v(this.a, false).e && o5b.v(this.a, false).n(null, false, false).amount < j3) {
            new i7b(getContext(), this.H0, j3, 14, null, null, 0L).show();
            return;
        }
        this.q2 = true;
        this.R1.setLoading(true);
        oz4.c(this.a).k(this.O1, this.d2, i, new sz(this, j2, (byte) 0));
    }

    public final void X0() {
        FrameLayout frameLayout;
        Drawable drawable = this.q0;
        if (drawable != null && this.b != null && (frameLayout = this.b2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + am.M(10.0f)));
        }
    }

    public final void Y0(boolean z) {
        long value = this.T1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        wb wbVar = this.R1;
        if (i == 0) {
            wbVar.i(jh6.M0(2131747489, null), z, true);
            wbVar.setOnClickListener(new rz(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        wo2[] wo2VarArr = this.m2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            wbVar.i(t7b.a1(false, jh6.a0(null, null, 2131750293, jh6.E(value - j, ',')), wo2VarArr), z, true);
        } else {
            wbVar.i(t7b.a1(false, jh6.a0(null, null, 2131750294, jh6.E(value, ',')), wo2VarArr), z, true);
        }
        wbVar.setOnClickListener(new rz(this, (byte) 1));
    }

    public final void Z0() {
        int f = vo2.f(this.k2.e, vo2.f(this.l2.e, jwb.w0(jwb.L6, this.H0), jwb.w0(jwb.q7, this.H0)), jwb.w0(jwb.jk, this.H0));
        this.X1.setTextColor(f);
        io ioVar = this.Y1;
        ioVar.setTextColor(f);
        this.Z1.b.setTextColor(f);
        if (jwb.H1(ioVar.getSizeableBackground(), jwb.r1(0.15f, f), false)) {
            ioVar.invalidate();
        }
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    public final void a1(long j, boolean z) {
        String i0;
        io ioVar = (io) this.V1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = am.k0(i2);
        } else {
            i0 = am.i0(i2, true);
        }
        ioVar.c(i0, z, true);
    }

    public final void b1(boolean z) {
        int i;
        long value = this.T1.getValue();
        kz4 kz4Var = this.c2;
        int i2 = kz4Var.i;
        int c = kz4Var.c(ConnectionsManager.getInstance(kz4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.c2.e.bid_amount);
        b00 b00Var = this.Z1;
        b00Var.d.c(t7b.c1(false, "⭐️".concat(jh6.E((int) max, ',')), 0.78f, b00Var.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        b00Var.a(c, false, z);
        kz4 kz4Var2 = this.c2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = kz4Var2.f;
        io ioVar = this.Y1;
        if (tL_starGiftAuctionState != null && c > 0 && kz4Var2.d.title != null && kz4Var2.d() == 1) {
            kz4 kz4Var3 = this.c2;
            kz4Var3.getClass();
            if (!kz4Var3.g(ConnectionsManager.getInstance(djc.t0).getCurrentTime())) {
                kz4 kz4Var4 = this.c2;
                if (kz4Var4.f.last_gift_num + c <= kz4Var4.d.availability_total) {
                    ioVar.setText(this.c2.d.title + " #" + jh6.E(i, ','));
                    return;
                }
            }
        }
        ioVar.setText(null);
    }

    public final void c1(boolean z) {
        boolean z2;
        int d = this.c2.d();
        int i = (this.T1.getValue() > this.c2.e.bid_amount ? 1 : (this.T1.getValue() == this.c2.e.bid_amount ? 0 : -1));
        yk5 yk5Var = this.X1;
        boolean z3 = false;
        if (i > 0) {
            yk5Var.c(jh6.M0(2131750326, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                yk5Var.c(jh6.M0(2131750324, null), z);
            } else if (d == 3) {
                yk5Var.c(jh6.M0(2131750324, null), z);
            } else if (d == 1) {
                yk5Var.c(jh6.M0(2131750323, null), z);
                z2 = false;
                z3 = true;
            } else {
                yk5Var.c(jh6.M0(2131750326, null), z);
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
        io ioVar = (io) this.U1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.c2.e();
        if (e < 1000000) {
            p0 = jh6.E(e, ',');
        } else {
            p0 = am.p0((int) e, 1000000);
        }
        sb.append(p0);
        ioVar.c(t7b.c1(false, sb.toString(), 0.78f, this.i2), z, true);
        if (this.c2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.c2.g(currentTime);
            kz4 kz4Var = this.c2;
            f03 f03Var = this.S1;
            if (g) {
                long max = Math.max(0, kz4Var.f.start_date - currentTime);
                f03Var.a(max);
                a1(max, z);
            } else {
                long max2 = Math.max(0, kz4Var.f.next_round_at - currentTime);
                f03Var.a(max2);
                a1(max2, z);
            }
            an anVar = this.j2;
            f6a f6aVar = this.W1;
            if (anVar == null && this.c2.d.sticker != null) {
                this.j2 = new an(this.c2.d.sticker.id, ((io) f6aVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.j2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.j2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) jh6.E(this.c2.f.gifts_left, ','));
            ((io) f6aVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.V1.c;
            kz4 kz4Var2 = this.c2;
            kz4Var2.getClass();
            if (kz4Var2.g(ConnectionsManager.getInstance(djc.t0).getCurrentTime())) {
                i = 2131750327;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.c2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750329;
                } else {
                    i = 2131750328;
                }
            }
            textView.setText(jh6.M0(i, null));
            b00[] b00VarArr = this.a2;
            int min = Math.min(b00VarArr.length, this.c2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.c2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = li7.s1(this.a).X1(l);
                    if (X1 != null) {
                        b00VarArr[i2].b(X1);
                    }
                    b00 b00Var = b00VarArr[i2];
                    b00Var.d.c(t7b.c1(false, "⭐️".concat(jh6.E((int) this.c2.b(i3), ',')), 0.78f, b00Var.e), z, true);
                    b00VarArr[i2].setOnClickListener(new vz(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        kz4 kz4Var3 = this.c2;
        xz xzVar = this.T1;
        xzVar.setStarsTop(kz4Var3.b(kz4Var3.d.gifts_per_round) + 1);
        xzVar.setTopText(jh6.G(this.c2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        b1(z);
        c1(z);
        Y0(z);
        U0();
        long n = fi3.n(this.c2.e.peer);
        long j = this.c2.e.acquired_count;
        if (this.g2 < j && !this.h2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.f2;
            if (j2 != 0) {
                hw1 ha = hw1.ha(j2);
                ha.whenFullyVisible(new wz(ha, (byte) 0));
                Q.presentFragment(ha);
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
        oz4.c(this.a).n(this.O1, this);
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
        e41.a(this.c, new yz((byte) 0));
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            if (this.X1 != null && this.Y1 != null && this.Z1 != null) {
                Z0();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void r(kz4 kz4Var) {
        this.c2 = kz4Var;
        d1(this.n2);
    }
}
