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
public final class k00 extends k01 implements h45 {
    public final long R1;
    public final zqc S1;
    public final cg0 T1;
    public final xb U1;
    public final x13 V1;
    public final e00 W1;
    public final gfa X1;
    public final gfa Y1;
    public final gfa Z1;
    public final qq5 a2;
    public final ko b2;
    public final i00 c2;
    public final i00[] d2;
    public final FrameLayout e2;
    public e45 f2;
    public final j00 g2;
    public Runnable h2;
    public long i2;
    public long j2;
    public boolean k2;
    public final mq2[] l2;
    public cn m2;
    public final fo0 n2;
    public final fo0 o2;
    public final mq2[] p2;
    public boolean q2;
    public ksc r2;
    public boolean s2;
    public boolean t2;

    public k00(Context context, f6c f6cVar, j00 j00Var, e45 e45Var) {
        super(context, null, false, false, 2, f6cVar);
        long j;
        int i;
        boolean z;
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.d2 = new i00[3];
        this.k2 = true;
        this.l2 = new mq2[1];
        wz wzVar = new wz(this);
        i83 i83Var = i83.h;
        this.n2 = new fo0(0, wzVar, i83Var, 380L, false);
        this.o2 = new fo0(0, new wz(this), i83Var, 380L, false);
        this.p2 = new mq2[1];
        this.f2 = e45Var;
        this.g2 = j00Var;
        long j2 = e45Var.b;
        this.R1 = j2;
        this.K1 = true;
        this.t1 = 0.2f;
        e45 l = i45.c(this.a).l(j2, this);
        this.V1 = new x13(new wz(this));
        this.E1 = false;
        this.D1 = cm.M(12.0f);
        D();
        v00.T0(this.n1, context, f6cVar, l.d);
        TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(ztc.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.S1 = zqc.j(-1, linearLayout);
        e00 e00Var = new e00(this, context, f6cVar);
        this.W1 = e00Var;
        e00Var.S = true;
        this.f2.e();
        e45 e45Var2 = this.f2;
        long j3 = e45Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = e45Var2.f;
        if (tL_starGiftAuctionState != null && (arrayList = tL_starGiftAuctionState.bid_levels) != null && !arrayList.isEmpty()) {
            j = e45Var2.f.bid_levels.get(0).amount;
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
        e00 e00Var2 = this.W1;
        e00Var2.i0 = iArr2;
        linearLayout.addView(e00Var2, zdf.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        gfa gfaVar = new gfa(context, f6cVar, (byte) 2);
        this.X1 = gfaVar;
        int M = cm.M(12.0f);
        int i6 = j6c.U6;
        int u0 = j6c.u0(i6, this.K0);
        int k = lq2.k(j6c.u0(j6c.c6, this.K0), j6c.u0(i6, this.K0));
        w2a g0 = j6c.g0(M, M, M, M, u0, k, k);
        i7c M2 = m7c.M(i6);
        gfaVar.setBackground(g0);
        m7c.j(gfaVar, g0, M2, null, f6cVar);
        gfaVar.setOnClickListener(new yz(this, (byte) 2));
        ((TextView) gfaVar.c).setText(on6.M0(2131750302, null));
        gfa gfaVar2 = new gfa(context, f6cVar, (byte) 2);
        this.Y1 = gfaVar2;
        ShapeDrawable Y = j6c.Y(cm.M(12.0f), j6c.u0(i6, this.K0));
        i7c M3 = m7c.M(i6);
        gfaVar2.setBackground(Y);
        m7c.j(gfaVar2, Y, M3, null, f6cVar);
        ((TextView) gfaVar2.c).setText(on6.M0(2131750300, null));
        gfa gfaVar3 = new gfa(context, f6cVar, (byte) 2);
        this.Z1 = gfaVar3;
        ShapeDrawable Y2 = j6c.Y(cm.M(12.0f), j6c.u0(i6, this.K0));
        i7c M4 = m7c.M(i6);
        gfaVar3.setBackground(Y2);
        m7c.j(gfaVar3, Y2, M4, null, f6cVar);
        ((TextView) gfaVar3.c).setText(on6.M0(2131750303, null));
        linearLayout2.addView(gfaVar, zdf.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), zdf.l(0.0f, 10, -1));
        linearLayout2.addView(gfaVar2, zdf.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), zdf.l(0.0f, 10, -1));
        linearLayout2.addView(gfaVar3, zdf.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, zdf.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            mi6 mi6Var = new mi6(context, f6cVar);
            mi6Var.setGravity(17);
            mi6Var.setTextSize(1, 16.0f);
            int i7 = j6c.D6;
            m7c.X(mi6Var, i7, f6cVar);
            m7c.G(mi6Var, i7, f6cVar);
            mi6Var.setOnClickListener(new b0(this, new boolean[1], f6cVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new cn(l.c, mi6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            mi6Var.setText(TextUtils.concat(cm.H2(on6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, cm.M(2.6666667f), cm.M(1.0f))));
            nkf.b(mi6Var, 0.02f, 1.5f);
            linearLayout.addView(mi6Var, zdf.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = j6c.F6;
        qq5 qq5Var = new qq5(context, i8, 21, 0, 0, false, true, f6cVar);
        this.a2 = qq5Var;
        linearLayout.addView(qq5Var, zdf.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        ko koVar = new ko(context, false, false, false);
        this.b2 = koVar;
        koVar.setTextSize(cm.M(12.5f));
        koVar.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        koVar.setSizeableBackground(j6c.W(0, 0, 9, 9));
        koVar.setHideBackgroundIfEmpty(true);
        qq5Var.setOnWidthUpdateListener(new a00(this, (byte) 0));
        qq5Var.addView(koVar, zdf.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        i00 i00Var = new i00(context, f6cVar);
        this.c2 = i00Var;
        ko koVar2 = i00Var.b;
        m7c.q(koVar2);
        koVar2.setTextColor(j6c.u0(i8, this.K0));
        i00Var.b(X1);
        linearLayout.addView(i00Var, zdf.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        qq5 qq5Var2 = new qq5(context, i8, 21, 15, 0, false, false, f6cVar);
        qq5Var2.setText(on6.M0(2131750247, null));
        linearLayout.addView(qq5Var2, zdf.o(-1, -2));
        int i9 = 0;
        while (true) {
            i00[] i00VarArr = this.d2;
            if (i9 >= i00VarArr.length) {
                break;
            }
            i00VarArr[i9] = new i00(context, f6cVar);
            int i10 = i9 + 1;
            this.d2[i9].a(i10, true, false);
            this.d2[i9].setBackground(j6c.K0(false));
            i00 i00Var2 = this.d2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            i00Var2.f = z;
            i00Var2.setOnClickListener(new p20((byte) 1));
            linearLayout.addView(this.d2[i9], zdf.o(-1, -2));
            i9 = i10;
        }
        xb xbVar = new xb(context, true, f6cVar, (byte) 1);
        this.U1 = xbVar;
        xbVar.f();
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.v0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(xbVar, d);
        bn9 bn9Var = this.m1;
        int i13 = this.v0;
        bn9Var.setPadding(i13, 0, i13, cm.M(64.0f));
        this.m1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        e00 e00Var3 = this.W1;
        if (i14 > 0) {
            e00Var3.setValue((int) j4);
        } else {
            e00Var3.setValue((int) l.e());
        }
        d1(false);
        this.m1.setOverScrollMode(2);
        cg0 cg0Var = new cg0(this.a, f6cVar, context);
        this.T1 = cg0Var;
        cg0Var.setScaleX(0.6f);
        cg0Var.setScaleY(0.6f);
        cg0Var.setAlpha(0.0f);
        cg0Var.setEnabled(false);
        cg0Var.setClickable(false);
        this.c.addView(cg0Var, zdf.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        nkf.a(cg0Var);
        cg0Var.setOnClickListener(new b00(context, f6cVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e2 = frameLayout;
        this.c.addView(frameLayout, zdf.e(-1, 100, 48));
        Z0();
        this.r2.O(false);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.K0);
        this.r2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131750271, null);
    }

    public final void T0() {
        boolean z;
        float f;
        if (this.q2 && !this.L) {
            z = true;
        } else {
            z = false;
        }
        if (this.s2 != z) {
            this.s2 = z;
            cg0 cg0Var = this.T1;
            if (cg0Var != null) {
                cg0Var.setEnabled(z);
                cg0Var.setClickable(z);
                ViewPropertyAnimator animate = cg0Var.animate();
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
                wz8.t(scaleY, f3, 180L);
            }
        }
    }

    public final void U0() {
        e00 e00Var = this.W1;
        int value = e00Var.getValue();
        if (e00Var.getProgress() > 0.99f) {
            e00Var.g(on6.M0(2131750249, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.f2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            e00Var.g(on6.M0(2131750244, null));
        } else if (j2 > 0 && !tL_StarGiftAuctionUserState.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                e00Var.g("+".concat(on6.E(j3, ',')));
            } else {
                e00Var.g(null);
            }
        } else {
            e00Var.g(null);
        }
    }

    public final void V0(int i) {
        this.W1.f(ir5.b(this.a, i, 3), ir5.b(this.a, i, 4), true);
        b1(this.q2);
        c1(this.q2);
        Y0(this.q2);
        U0();
    }

    public final void W0(int i) {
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
        if (afb.v(this.a, false).e && afb.v(this.a, false).n(null, false, false).amount < j3) {
            new ugb(getContext(), this.K0, j3, 14, null, null, 0L).show();
            return;
        }
        this.t2 = true;
        this.U1.setLoading(true);
        i45.c(this.a).k(this.R1, this.g2, i, new zz(this, j2, (byte) 0));
    }

    public final void X0() {
        FrameLayout frameLayout;
        Drawable drawable = this.t0;
        if (drawable != null && this.b != null && (frameLayout = this.e2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + cm.M(10.0f)));
        }
    }

    public final void Y0(boolean z) {
        long value = this.W1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.f2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        xb xbVar = this.U1;
        if (i == 0) {
            xbVar.i(on6.M0(2131747437, null), z, true);
            xbVar.setOnClickListener(new yz(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        mq2[] mq2VarArr = this.p2;
        if (i2 < 0 && !tL_StarGiftAuctionUserState.returned) {
            xbVar.i(fhb.h1(false, on6.a0(null, null, 2131750265, on6.E(value - j, ',')), mq2VarArr), z, true);
        } else {
            xbVar.i(fhb.h1(false, on6.a0(null, null, 2131750266, on6.E(value, ',')), mq2VarArr), z, true);
        }
        xbVar.setOnClickListener(new yz(this, (byte) 1));
    }

    @Override
    public final void Z(float f) {
        super.Z(f);
        T0();
    }

    public final void Z0() {
        int f = lq2.f(this.n2.e, lq2.f(this.o2.e, j6c.u0(j6c.F6, this.K0), j6c.u0(j6c.k7, this.K0)), j6c.u0(j6c.dk, this.K0));
        this.a2.setTextColor(f);
        ko koVar = this.b2;
        koVar.setTextColor(f);
        this.c2.b.setTextColor(f);
        if (j6c.F1(koVar.getSizeableBackground(), j6c.p1(0.15f, f), false)) {
            koVar.invalidate();
        }
    }

    public final void a1(long j, boolean z) {
        String i0;
        ko koVar = (ko) this.Y1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = cm.k0(i2);
        } else {
            i0 = cm.i0(i2, true);
        }
        koVar.c(i0, z, true);
    }

    public final void b1(boolean z) {
        int i;
        long value = this.W1.getValue();
        e45 e45Var = this.f2;
        int i2 = e45Var.i;
        int c = e45Var.c(ConnectionsManager.getInstance(e45Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.f2.e.bid_amount);
        i00 i00Var = this.c2;
        i00Var.d.c(fhb.j1(false, "⭐️".concat(on6.E((int) max, ',')), 0.78f, i00Var.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        i00Var.a(c, false, z);
        e45 e45Var2 = this.f2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = e45Var2.f;
        ko koVar = this.b2;
        if (tL_starGiftAuctionState != null && c > 0 && e45Var2.d.title != null && e45Var2.d() == 1) {
            e45 e45Var3 = this.f2;
            e45Var3.getClass();
            if (!e45Var3.g(ConnectionsManager.getInstance(ztc.w0).getCurrentTime())) {
                e45 e45Var4 = this.f2;
                if (e45Var4.f.last_gift_num + c <= e45Var4.d.availability_total) {
                    koVar.setText(this.f2.d.title + " #" + on6.E(i, ','));
                    return;
                }
            }
        }
        koVar.setText(null);
    }

    public final void c1(boolean z) {
        boolean z2;
        int d = this.f2.d();
        int i = (this.W1.getValue() > this.f2.e.bid_amount ? 1 : (this.W1.getValue() == this.f2.e.bid_amount ? 0 : -1));
        qq5 qq5Var = this.a2;
        boolean z3 = false;
        if (i > 0) {
            qq5Var.c(on6.M0(2131750298, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                qq5Var.c(on6.M0(2131750296, null), z);
            } else if (d == 3) {
                qq5Var.c(on6.M0(2131750296, null), z);
            } else if (d == 1) {
                qq5Var.c(on6.M0(2131750295, null), z);
                z2 = false;
                z3 = true;
            } else {
                qq5Var.c(on6.M0(2131750298, null), z);
            }
            this.n2.a(z3, z);
            this.o2.a(z2, z);
        }
        z2 = false;
        this.n2.a(z3, z);
        this.o2.a(z2, z);
    }

    public final void d1(boolean z) {
        String p0;
        e Q;
        int i;
        ko koVar = (ko) this.X1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.f2.e();
        if (e < 1000000) {
            p0 = on6.E(e, ',');
        } else {
            p0 = cm.p0((int) e, 1000000);
        }
        sb.append(p0);
        koVar.c(fhb.j1(false, sb.toString(), 0.78f, this.l2), z, true);
        if (this.f2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.f2.g(currentTime);
            e45 e45Var = this.f2;
            x13 x13Var = this.V1;
            if (g) {
                long max = Math.max(0, e45Var.f.start_date - currentTime);
                x13Var.a(max);
                a1(max, z);
            } else {
                long max2 = Math.max(0, e45Var.f.next_round_at - currentTime);
                x13Var.a(max2);
                a1(max2, z);
            }
            cn cnVar = this.m2;
            gfa gfaVar = this.Z1;
            if (cnVar == null && this.f2.d.sticker != null) {
                this.m2 = new cn(this.f2.d.sticker.id, ((ko) gfaVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.m2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.m2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) on6.E(this.f2.f.gifts_left, ','));
            ((ko) gfaVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.Y1.c;
            e45 e45Var2 = this.f2;
            e45Var2.getClass();
            if (e45Var2.g(ConnectionsManager.getInstance(ztc.w0).getCurrentTime())) {
                i = 2131750299;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.f2.f;
                if (tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds) {
                    i = 2131750301;
                } else {
                    i = 2131750300;
                }
            }
            textView.setText(on6.M0(i, null));
            i00[] i00VarArr = this.d2;
            int min = Math.min(i00VarArr.length, this.f2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.f2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = ep7.s1(this.a).X1(l);
                    if (X1 != null) {
                        i00VarArr[i2].b(X1);
                    }
                    i00 i00Var = i00VarArr[i2];
                    i00Var.d.c(fhb.j1(false, "⭐️".concat(on6.E((int) this.f2.b(i3), ',')), 0.78f, i00Var.e), z, true);
                    i00VarArr[i2].setOnClickListener(new c00(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        e45 e45Var3 = this.f2;
        e00 e00Var = this.W1;
        e00Var.setStarsTop(e45Var3.b(e45Var3.d.gifts_per_round) + 1);
        e00Var.setTopText(on6.G(this.f2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        b1(z);
        c1(z);
        Y0(z);
        U0();
        long n = gl3.n(this.f2.e.peer);
        long j = this.f2.e.acquired_count;
        if (this.j2 < j && !this.k2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.i2;
            if (j2 != 0) {
                zw1 ka = zw1.ka(j2);
                ka.whenFullyVisible(new d00(ka, (byte) 0));
                Q.presentFragment(ka);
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
    public final void dismiss() {
        i45.c(this.a).n(this.R1, this);
        this.V1.b();
        super.dismiss();
    }

    @Override
    public final void f0() {
        this.q2 = false;
        T0();
        w41.h(this.c);
    }

    @Override
    public final void h0() {
        this.q2 = true;
        T0();
        w41.a(this.c, new f00((byte) 0));
    }

    @Override
    public final void k0() {
        super.k0();
        try {
            if (this.a2 != null && this.b2 != null && this.c2 != null) {
                Z0();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void q(e45 e45Var) {
        this.f2 = e45Var;
        d1(this.q2);
    }
}
