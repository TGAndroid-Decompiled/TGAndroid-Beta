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
public final class fz extends zy0 implements by4 {
    public final long O1;
    public final hdc P1;
    public final se0 Q1;
    public final tb R1;
    public final fz2 S1;
    public final zy T1;
    public final rt U1;
    public final rt V1;
    public final rt W1;
    public final li5 X1;
    public final hn Y1;
    public final dz Z1;
    public final dz[] a2;
    public final FrameLayout b2;
    public yx4 c2;
    public final ez d2;
    public Runnable e2;
    public long f2;
    public long g2;
    public boolean h2;
    public final zn2[] i2;
    public gm j2;
    public final qm0 k2;
    public final qm0 l2;
    public final zn2[] m2;
    public boolean n2;
    public qec o2;
    public boolean p2;
    public boolean q2;

    public fz(Context context, atb atbVar, ez ezVar, yx4 yx4Var) {
        super(context, null, false, false, 2, atbVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.a2 = new dz[3];
        this.h2 = true;
        this.i2 = new zn2[1];
        ty tyVar = new ty(this);
        q53 q53Var = q53.h;
        this.k2 = new qm0(0, tyVar, q53Var, 380L, false);
        this.l2 = new qm0(0, new ty(this), q53Var, 380L, false);
        this.m2 = new zn2[1];
        this.c2 = yx4Var;
        this.d2 = ezVar;
        long j2 = yx4Var.b;
        this.O1 = j2;
        this.H1 = true;
        this.q1 = 0.2f;
        yx4 l = cy4.c(this.a).l(j2, this);
        this.S1 = new fz2(new ty(this));
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        G();
        qz.T0(this.k1, context, atbVar, l.d);
        TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(dgc.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.P1 = hdc.j(-1, linearLayout);
        zy zyVar = new zy(this, context, atbVar);
        this.T1 = zyVar;
        zyVar.P = true;
        this.c2.e();
        yx4 yx4Var2 = this.c2;
        long j3 = yx4Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = yx4Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = yx4Var2.f.bid_levels.get(0).amount;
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
        zy zyVar2 = this.T1;
        zyVar2.f0 = iArr2;
        linearLayout.addView(zyVar2, vxe.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        rt rtVar = new rt(context, atbVar, (byte) 1);
        this.U1 = rtVar;
        int M = gl.M(12.0f);
        int i6 = etb.a7;
        int v0 = etb.v0(i6, this.H0);
        int k = yn2.k(etb.v0(etb.i6, this.H0), etb.v0(i6, this.H0));
        rf0 i0 = etb.i0(M, M, M, M, v0, k, k);
        ytb M2 = cub.M(i6);
        rtVar.setBackground(i0);
        cub.j(rtVar, i0, M2, null, atbVar);
        rtVar.setOnClickListener(new uy(this, (byte) 2));
        ((TextView) rtVar.c).setText(ue6.M0(2131750328, null));
        rt rtVar2 = new rt(context, atbVar, (byte) 1);
        this.V1 = rtVar2;
        ShapeDrawable b0 = etb.b0(gl.M(12.0f), etb.v0(i6, this.H0));
        ytb M3 = cub.M(i6);
        rtVar2.setBackground(b0);
        cub.j(rtVar2, b0, M3, null, atbVar);
        ((TextView) rtVar2.c).setText(ue6.M0(2131750326, null));
        rt rtVar3 = new rt(context, atbVar, (byte) 1);
        this.W1 = rtVar3;
        ShapeDrawable b02 = etb.b0(gl.M(12.0f), etb.v0(i6, this.H0));
        ytb M4 = cub.M(i6);
        rtVar3.setBackground(b02);
        cub.j(rtVar3, b02, M4, null, atbVar);
        ((TextView) rtVar3.c).setText(ue6.M0(2131750329, null));
        linearLayout2.addView(rtVar, vxe.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), vxe.l(0.0f, 10, -1));
        linearLayout2.addView(rtVar2, vxe.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), vxe.l(0.0f, 10, -1));
        linearLayout2.addView(rtVar3, vxe.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, vxe.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            t96 t96Var = new t96(context, atbVar);
            t96Var.setGravity(17);
            t96Var.setTextSize(1, 16.0f);
            int i7 = etb.J6;
            cub.X(t96Var, i7, atbVar);
            cub.G(t96Var, i7, atbVar);
            t96Var.setOnClickListener(new c0(this, new boolean[1], atbVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new gm(l.c, t96Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            t96Var.setText(TextUtils.concat(gl.F2(ue6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, gl.M(2.6666667f), gl.M(1.0f))));
            g4f.b(t96Var, 0.02f, 1.5f);
            linearLayout.addView(t96Var, vxe.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = etb.L6;
        li5 li5Var = new li5(context, i8, 21, 0, 0, false, true, atbVar);
        this.X1 = li5Var;
        linearLayout.addView(li5Var, vxe.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        hn hnVar = new hn(context, false, false, false);
        this.Y1 = hnVar;
        hnVar.setTextSize(gl.M(12.5f));
        hnVar.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        hnVar.setSizeableBackground(etb.Z(0, 0, 9, 9));
        hnVar.setHideBackgroundIfEmpty(true);
        li5Var.setOnWidthUpdateListener(new c1(this, (byte) 29));
        li5Var.addView(hnVar, vxe.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        dz dzVar = new dz(context, atbVar);
        this.Z1 = dzVar;
        hn hnVar2 = dzVar.b;
        cub.q(hnVar2);
        hnVar2.setTextColor(etb.v0(i8, this.H0));
        dzVar.b(X1);
        linearLayout.addView(dzVar, vxe.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        li5 li5Var2 = new li5(context, i8, 21, 15, 0, false, false, atbVar);
        li5Var2.setText(ue6.M0(2131750273, null));
        linearLayout.addView(li5Var2, vxe.o(-1, -2));
        int i9 = 0;
        while (true) {
            dz[] dzVarArr = this.a2;
            if (i9 >= dzVarArr.length) {
                break;
            }
            dzVarArr[i9] = new dz(context, atbVar);
            int i10 = i9 + 1;
            this.a2[i9].a(i10, true, false);
            this.a2[i9].setBackground(etb.L0(false));
            dz dzVar2 = this.a2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            dzVar2.f = z;
            dzVar2.setOnClickListener(new i10((byte) 1));
            linearLayout.addView(this.a2[i9], vxe.o(-1, -2));
            i9 = i10;
        }
        tb tbVar = new tb(context, true, atbVar, (byte) 1);
        this.R1 = tbVar;
        tbVar.f();
        FrameLayout.LayoutParams d = vxe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.s0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(tbVar, d);
        ub9 ub9Var = this.j1;
        int i13 = this.s0;
        ub9Var.setPadding(i13, 0, i13, gl.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        zy zyVar3 = this.T1;
        if (i14 > 0) {
            zyVar3.setValue((int) j4);
        } else {
            zyVar3.setValue((int) l.e());
        }
        d1(false);
        this.j1.setOverScrollMode(2);
        se0 se0Var = new se0(this.a, atbVar, context);
        this.Q1 = se0Var;
        se0Var.setScaleX(0.6f);
        se0Var.setScaleY(0.6f);
        se0Var.setAlpha(0.0f);
        se0Var.setEnabled(false);
        se0Var.setClickable(false);
        this.c.addView(se0Var, vxe.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        g4f.a(se0Var);
        se0Var.setOnClickListener(new wy(context, atbVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b2 = frameLayout;
        this.c.addView(frameLayout, vxe.e(-1, 100, 48));
        Z0();
        this.o2.O(false);
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.H0);
        this.o2 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131750297, null);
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
            se0 se0Var = this.Q1;
            if (se0Var != null) {
                se0Var.setEnabled(z);
                se0Var.setClickable(z);
                ViewPropertyAnimator animate = se0Var.animate();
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
                zo8.s(scaleY, f3, 180L);
            }
        }
    }

    public final void U0() {
        zy zyVar = this.T1;
        int value = zyVar.getValue();
        if (zyVar.getProgress() > 0.99f) {
            zyVar.g(ue6.M0(2131750275, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            zyVar.g(ue6.M0(2131750270, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                zyVar.g("+".concat(ue6.E(j3, ',')));
            } else {
                zyVar.g(null);
            }
        } else {
            zyVar.g(null);
        }
    }

    public final void V0(int i) {
        this.T1.f(dj5.b(this.a, i, 3), dj5.b(this.a, i, 4), true);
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
        if (j2b.v(this.a, false).e && j2b.v(this.a, false).n(null, false, false).amount < j3) {
            new c4b(getContext(), this.H0, j3, 14, null, null, 0L).show();
            return;
        }
        this.q2 = true;
        this.R1.setLoading(true);
        cy4.c(this.a).k(this.O1, this.d2, i, new vy(this, j2, (byte) 0));
    }

    public final void X0() {
        FrameLayout frameLayout;
        Drawable drawable = this.q0;
        if (drawable != null && this.b != null && (frameLayout = this.b2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + gl.M(10.0f)));
        }
    }

    public final void Y0(boolean z) {
        long value = this.T1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        tb tbVar = this.R1;
        if (i == 0) {
            tbVar.i(ue6.M0(2131747548, null), z, true);
            tbVar.setOnClickListener(new uy(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        zn2[] zn2VarArr = this.m2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            tbVar.i(m4b.Z0(false, ue6.a0(null, null, 2131750291, ue6.E(value - j, ',')), zn2VarArr), z, true);
        } else {
            tbVar.i(m4b.Z0(false, ue6.a0(null, null, 2131750292, ue6.E(value, ',')), zn2VarArr), z, true);
        }
        tbVar.setOnClickListener(new uy(this, (byte) 1));
    }

    public final void Z0() {
        int f = yn2.f(this.k2.e, yn2.f(this.l2.e, etb.v0(etb.L6, this.H0), etb.v0(etb.q7, this.H0)), etb.v0(etb.lk, this.H0));
        this.X1.setTextColor(f);
        hn hnVar = this.Y1;
        hnVar.setTextColor(f);
        this.Z1.b.setTextColor(f);
        if (etb.F1(hnVar.getSizeableBackground(), etb.p1(0.15f, f), false)) {
            hnVar.invalidate();
        }
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    public final void a1(long j, boolean z) {
        String i0;
        hn hnVar = (hn) this.V1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = gl.k0(i2);
        } else {
            i0 = gl.i0(i2, true);
        }
        hnVar.c(i0, z, true);
    }

    public final void b1(boolean z) {
        int i;
        long value = this.T1.getValue();
        yx4 yx4Var = this.c2;
        int i2 = yx4Var.i;
        int c = yx4Var.c(ConnectionsManager.getInstance(yx4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.c2.e.bid_amount);
        dz dzVar = this.Z1;
        dzVar.d.c(m4b.b1(false, "⭐️".concat(ue6.E((int) max, ',')), 0.78f, dzVar.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        dzVar.a(c, false, z);
        yx4 yx4Var2 = this.c2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = yx4Var2.f;
        hn hnVar = this.Y1;
        if (tL_starGiftAuctionState != null && c > 0 && yx4Var2.d.title != null && yx4Var2.d() == 1) {
            yx4 yx4Var3 = this.c2;
            yx4Var3.getClass();
            if (!yx4Var3.g(ConnectionsManager.getInstance(dgc.t0).getCurrentTime())) {
                yx4 yx4Var4 = this.c2;
                if (yx4Var4.f.last_gift_num + c <= yx4Var4.d.availability_total) {
                    hnVar.setText(this.c2.d.title + " #" + ue6.E(i, ','));
                    return;
                }
            }
        }
        hnVar.setText(null);
    }

    public final void c1(boolean z) {
        boolean z2;
        int d = this.c2.d();
        int i = (this.T1.getValue() > this.c2.e.bid_amount ? 1 : (this.T1.getValue() == this.c2.e.bid_amount ? 0 : -1));
        li5 li5Var = this.X1;
        boolean z3 = false;
        if (i > 0) {
            li5Var.c(ue6.M0(2131750324, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                li5Var.c(ue6.M0(2131750322, null), z);
            } else if (d == 3) {
                li5Var.c(ue6.M0(2131750322, null), z);
            } else if (d == 1) {
                li5Var.c(ue6.M0(2131750321, null), z);
                z2 = false;
                z3 = true;
            } else {
                li5Var.c(ue6.M0(2131750324, null), z);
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
        hn hnVar = (hn) this.U1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.c2.e();
        if (e < 1000000) {
            p0 = ue6.E(e, ',');
        } else {
            p0 = gl.p0((int) e, 1000000);
        }
        sb.append(p0);
        hnVar.c(m4b.b1(false, sb.toString(), 0.78f, this.i2), z, true);
        if (this.c2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.c2.g(currentTime);
            yx4 yx4Var = this.c2;
            fz2 fz2Var = this.S1;
            if (g) {
                long max = Math.max(0, yx4Var.f.start_date - currentTime);
                fz2Var.a(max);
                a1(max, z);
            } else {
                long max2 = Math.max(0, yx4Var.f.next_round_at - currentTime);
                fz2Var.a(max2);
                a1(max2, z);
            }
            gm gmVar = this.j2;
            rt rtVar = this.W1;
            if (gmVar == null && this.c2.d.sticker != null) {
                this.j2 = new gm(this.c2.d.sticker.id, ((hn) rtVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.j2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.j2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) ue6.E(this.c2.f.gifts_left, ','));
            ((hn) rtVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.V1.c;
            yx4 yx4Var2 = this.c2;
            yx4Var2.getClass();
            if (yx4Var2.g(ConnectionsManager.getInstance(dgc.t0).getCurrentTime())) {
                i = 2131750325;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.c2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750327;
                } else {
                    i = 2131750326;
                }
            }
            textView.setText(ue6.M0(i, null));
            dz[] dzVarArr = this.a2;
            int min = Math.min(dzVarArr.length, this.c2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.c2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = fg7.s1(this.a).X1(l);
                    if (X1 != null) {
                        dzVarArr[i2].b(X1);
                    }
                    dz dzVar = dzVarArr[i2];
                    dzVar.d.c(m4b.b1(false, "⭐️".concat(ue6.E((int) this.c2.b(i3), ',')), 0.78f, dzVar.e), z, true);
                    dzVarArr[i2].setOnClickListener(new xy(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        yx4 yx4Var3 = this.c2;
        zy zyVar = this.T1;
        zyVar.setStarsTop(yx4Var3.b(yx4Var3.d.gifts_per_round) + 1);
        zyVar.setTopText(ue6.G(this.c2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        b1(z);
        c1(z);
        Y0(z);
        U0();
        long n = bh3.n(this.c2.e.peer);
        long j = this.c2.e.acquired_count;
        if (this.g2 < j && !this.h2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.f2;
            if (j2 != 0) {
                ov1 ga = ov1.ga(j2);
                ga.whenFullyVisible(new yy(ga, (byte) 0));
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
        cy4.c(this.a).n(this.O1, this);
        this.S1.b();
        super.dismiss();
    }

    @Override
    public final void g0() {
        this.n2 = false;
        T0();
        h31.h(this.c);
    }

    @Override
    public final void i0() {
        this.n2 = true;
        T0();
        h31.a(this.c, new az((byte) 0));
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            if (this.X1 != null && this.Y1 != null && this.Z1 != null) {
                Z0();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void q(yx4 yx4Var) {
        this.c2 = yx4Var;
        d1(this.n2);
    }
}
