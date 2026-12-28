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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t00 extends d01 implements f15 {
    public final long R1;
    public final d3f S1;
    public final hg0 T1;
    public final vb U1;
    public final wz2 V1;
    public final n00 W1;
    public final u6a X1;
    public final u6a Y1;
    public final u6a Z1;
    public final zl5 a2;
    public final vo b2;
    public final r00 c2;
    public final r00[] d2;
    public final FrameLayout e2;
    public c15 f2;
    public final s00 g2;
    public Runnable h2;
    public long i2;
    public long j2;
    public boolean k2;
    public final so2[] l2;
    public nn m2;
    public final fo0 n2;
    public final fo0 o2;
    public final so2[] p2;
    public boolean q2;
    public o4f r2;
    public boolean s2;
    public boolean t2;

    public t00(Context context, wie wieVar, s00 s00Var, c15 c15Var) {
        super(context, null, false, false, 2, wieVar);
        long j;
        int i;
        boolean z;
        ArrayList<zpb> arrayList;
        this.d2 = new r00[3];
        this.k2 = true;
        this.l2 = new so2[1];
        h00 h00Var = new h00(this);
        h63 h63Var = h63.h;
        this.n2 = new fo0(0, h00Var, h63Var, 380L, false);
        this.o2 = new fo0(0, new h00(this), h63Var, 380L, false);
        this.p2 = new so2[1];
        this.f2 = c15Var;
        this.g2 = s00Var;
        long j2 = c15Var.b;
        this.R1 = j2;
        this.K1 = true;
        this.t1 = 0.2f;
        c15 l = g15.c(this.a).l(j2, this);
        this.V1 = new wz2(new h00(this));
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        D();
        e10.U0(this.n1, context, wieVar, l.d);
        qzc b2 = gj7.w1(this.a).b2(Long.valueOf(b6f.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.S1 = d3f.j(-1, linearLayout);
        n00 n00Var = new n00(this, context, wieVar);
        this.W1 = n00Var;
        n00Var.S = true;
        this.f2.e();
        c15 c15Var2 = this.f2;
        long j3 = c15Var2.e.bid_amount;
        dqc dqcVar = c15Var2.f;
        if (dqcVar != null && (arrayList = dqcVar.bid_levels) != null && !arrayList.isEmpty()) {
            j = c15Var2.f.bid_levels.get(0).amount;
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
        n00 n00Var2 = this.W1;
        n00Var2.i0 = iArr2;
        linearLayout.addView(n00Var2, nqh.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        u6a u6aVar = new u6a(context, wieVar, (byte) 2);
        this.X1 = u6aVar;
        int M = nm.M(12.0f);
        int i6 = aje.U6;
        int u0 = aje.u0(i6, this.K0);
        int l2 = ro2.l(aje.u0(aje.c6, this.K0), aje.u0(i6, this.K0));
        wu9 h0 = aje.h0(M, M, M, M, u0, l2, l2);
        yje M2 = cke.M(i6);
        u6aVar.setBackground(h0);
        cke.j(u6aVar, h0, M2, null, wieVar);
        u6aVar.setOnClickListener(new i00(this, (byte) 2));
        ((TextView) u6aVar.c).setText(ki6.M0(2131750255, null));
        u6a u6aVar2 = new u6a(context, wieVar, (byte) 2);
        this.Y1 = u6aVar2;
        ShapeDrawable Z = aje.Z(nm.M(12.0f), aje.u0(i6, this.K0));
        yje M3 = cke.M(i6);
        u6aVar2.setBackground(Z);
        cke.j(u6aVar2, Z, M3, null, wieVar);
        ((TextView) u6aVar2.c).setText(ki6.M0(2131750253, null));
        u6a u6aVar3 = new u6a(context, wieVar, (byte) 2);
        this.Z1 = u6aVar3;
        ShapeDrawable Z2 = aje.Z(nm.M(12.0f), aje.u0(i6, this.K0));
        yje M4 = cke.M(i6);
        u6aVar3.setBackground(Z2);
        cke.j(u6aVar3, Z2, M4, null, wieVar);
        ((TextView) u6aVar3.c).setText(ki6.M0(2131750256, null));
        linearLayout2.addView(u6aVar, nqh.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), nqh.l(0.0f, 10, -1));
        linearLayout2.addView(u6aVar2, nqh.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), nqh.l(0.0f, 10, -1));
        linearLayout2.addView(u6aVar3, nqh.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, nqh.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            kd6 kd6Var = new kd6(context, wieVar);
            kd6Var.setGravity(17);
            kd6Var.setTextSize(1, 16.0f);
            int i7 = aje.D6;
            cke.X(kd6Var, i7, wieVar);
            cke.G(kd6Var, i7, wieVar);
            kd6Var.setOnClickListener(new b0(this, new boolean[1], wieVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new nn(l.c, kd6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            kd6Var.setText(TextUtils.concat(nm.J2(ki6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, nm.M(2.6666667f), nm.M(1.0f))));
            cxh.b(kd6Var, 0.02f, 1.5f);
            linearLayout.addView(kd6Var, nqh.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = aje.F6;
        zl5 zl5Var = new zl5(context, i8, 21, 0, 0, false, true, wieVar);
        this.a2 = zl5Var;
        linearLayout.addView(zl5Var, nqh.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        vo voVar = new vo(context, false, false, false);
        this.b2 = voVar;
        voVar.setTextSize(nm.M(12.5f));
        voVar.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        voVar.setSizeableBackground(aje.X(0, 0, 9, 9));
        voVar.setHideBackgroundIfEmpty(true);
        zl5Var.setOnWidthUpdateListener(new qz(this, (byte) 2));
        zl5Var.addView(voVar, nqh.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        r00 r00Var = new r00(context, wieVar);
        this.c2 = r00Var;
        vo voVar2 = r00Var.b;
        cke.q(voVar2);
        voVar2.setTextColor(aje.u0(i8, this.K0));
        r00Var.b(b2);
        linearLayout.addView(r00Var, nqh.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        zl5 zl5Var2 = new zl5(context, i8, 21, 15, 0, false, false, wieVar);
        zl5Var2.setText(ki6.M0(2131750200, null));
        linearLayout.addView(zl5Var2, nqh.o(-1, -2));
        int i9 = 0;
        while (true) {
            r00[] r00VarArr = this.d2;
            if (i9 >= r00VarArr.length) {
                break;
            }
            r00VarArr[i9] = new r00(context, wieVar);
            int i10 = i9 + 1;
            this.d2[i9].a(i10, true, false);
            this.d2[i9].setBackground(aje.L0(false));
            r00 r00Var2 = this.d2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            r00Var2.f = z;
            r00Var2.setOnClickListener(new z20((byte) 1));
            linearLayout.addView(this.d2[i9], nqh.o(-1, -2));
            i9 = i10;
        }
        vb vbVar = new vb(context, true, wieVar, (byte) 1);
        this.U1 = vbVar;
        vbVar.f();
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.v0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(vbVar, d);
        kf9 kf9Var = this.m1;
        int i13 = this.v0;
        kf9Var.setPadding(i13, 0, i13, nm.M(64.0f));
        this.m1.setOnItemClickListener(new l5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        n00 n00Var3 = this.W1;
        if (i14 > 0) {
            n00Var3.setValue((int) j4);
        } else {
            n00Var3.setValue((int) l.e());
        }
        e1(false);
        this.m1.setOverScrollMode(2);
        hg0 hg0Var = new hg0(this.a, wieVar, context);
        this.T1 = hg0Var;
        hg0Var.setScaleX(0.6f);
        hg0Var.setScaleY(0.6f);
        hg0Var.setAlpha(0.0f);
        hg0Var.setEnabled(false);
        hg0Var.setClickable(false);
        this.c.addView(hg0Var, nqh.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        cxh.a(hg0Var);
        hg0Var.setOnClickListener(new k00(context, wieVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e2 = frameLayout;
        this.c.addView(frameLayout, nqh.e(-1, 100, 48));
        a1();
        this.r2.O(false);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 10), this.K0);
        this.r2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131750224, null);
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
            hg0 hg0Var = this.T1;
            if (hg0Var != null) {
                hg0Var.setEnabled(z);
                hg0Var.setClickable(z);
                ViewPropertyAnimator animate = hg0Var.animate();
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
                vs8.t(scaleY, f3, 180L);
            }
        }
    }

    public final void V0() {
        n00 n00Var = this.W1;
        int value = n00Var.getValue();
        if (n00Var.getProgress() > 0.99f) {
            n00Var.g(ki6.M0(2131750202, null));
            return;
        }
        long j = value;
        gqc gqcVar = this.f2.e;
        long j2 = gqcVar.bid_amount;
        if (j == j2) {
            n00Var.g(ki6.M0(2131750197, null));
        } else if (j2 > 0 && !gqcVar.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                n00Var.g("+".concat(ki6.E(j3, ',')));
            } else {
                n00Var.g(null);
            }
        } else {
            n00Var.g(null);
        }
    }

    public final void W0(int i) {
        this.W1.f(rm5.b(this.a, i, 3), rm5.b(this.a, i, 4), true);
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
        if (o5b.v(this.a, false).e && o5b.v(this.a, false).n(null, false, false).amount < j3) {
            new h7b(getContext(), this.K0, j3, 14, null, null, 0L).show();
            return;
        }
        this.t2 = true;
        this.U1.setLoading(true);
        g15.c(this.a).k(this.R1, this.g2, i, new j00(this, j2, (byte) 0));
    }

    public final void Y0() {
        FrameLayout frameLayout;
        Drawable drawable = this.t0;
        if (drawable != null && this.b != null && (frameLayout = this.e2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + nm.M(10.0f)));
        }
    }

    public final void Z0(boolean z) {
        long value = this.W1.getValue();
        gqc gqcVar = this.f2.e;
        long j = gqcVar.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        vb vbVar = this.U1;
        if (i == 0) {
            vbVar.i(ki6.M0(2131747396, null), z, true);
            vbVar.setOnClickListener(new i00(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        so2[] so2VarArr = this.p2;
        if (i2 < 0 && !gqcVar.returned) {
            vbVar.i(s7b.h1(false, ki6.a0(null, null, 2131750218, ki6.E(value - j, ',')), so2VarArr), z, true);
        } else {
            vbVar.i(s7b.h1(false, ki6.a0(null, null, 2131750219, ki6.E(value, ',')), so2VarArr), z, true);
        }
        vbVar.setOnClickListener(new i00(this, (byte) 1));
    }

    public final void a1() {
        int f = ro2.f(this.n2.e, ro2.f(this.o2.e, aje.u0(aje.F6, this.K0), aje.u0(aje.k7, this.K0)), aje.u0(aje.dk, this.K0));
        this.a2.setTextColor(f);
        vo voVar = this.b2;
        voVar.setTextColor(f);
        this.c2.b.setTextColor(f);
        if (aje.G1(voVar.getSizeableBackground(), aje.q1(0.15f, f), false)) {
            voVar.invalidate();
        }
    }

    @Override
    public final void b0(float f) {
        super.b0(f);
        U0();
    }

    public final void b1(long j, boolean z) {
        String i0;
        vo voVar = (vo) this.Y1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = nm.k0(i2);
        } else {
            i0 = nm.i0(i2, true);
        }
        voVar.c(i0, z, true);
    }

    public final void c1(boolean z) {
        int i;
        long value = this.W1.getValue();
        c15 c15Var = this.f2;
        int i2 = c15Var.i;
        int c = c15Var.c(ConnectionsManager.getInstance(c15Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.f2.e.bid_amount);
        r00 r00Var = this.c2;
        r00Var.d.c(s7b.j1(false, "⭐️".concat(ki6.E((int) max, ',')), 0.78f, r00Var.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        r00Var.a(c, false, z);
        c15 c15Var2 = this.f2;
        dqc dqcVar = c15Var2.f;
        vo voVar = this.b2;
        if (dqcVar != null && c > 0 && c15Var2.d.title != null && c15Var2.d() == 1) {
            c15 c15Var3 = this.f2;
            c15Var3.getClass();
            if (!c15Var3.g(ConnectionsManager.getInstance(b6f.w0).getCurrentTime())) {
                c15 c15Var4 = this.f2;
                if (c15Var4.f.last_gift_num + c <= c15Var4.d.availability_total) {
                    voVar.setText(this.f2.d.title + " #" + ki6.E(i, ','));
                    return;
                }
            }
        }
        voVar.setText(null);
    }

    public final void d1(boolean z) {
        boolean z2;
        int d = this.f2.d();
        int i = (this.W1.getValue() > this.f2.e.bid_amount ? 1 : (this.W1.getValue() == this.f2.e.bid_amount ? 0 : -1));
        zl5 zl5Var = this.a2;
        boolean z3 = false;
        if (i > 0) {
            zl5Var.c(ki6.M0(2131750251, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                zl5Var.c(ki6.M0(2131750249, null), z);
            } else if (d == 3) {
                zl5Var.c(ki6.M0(2131750249, null), z);
            } else if (d == 1) {
                zl5Var.c(ki6.M0(2131750248, null), z);
                z2 = false;
                z3 = true;
            } else {
                zl5Var.c(ki6.M0(2131750251, null), z);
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
        g15.c(this.a).n(this.R1, this);
        this.V1.b();
        super.dismiss();
    }

    public final void e1(boolean z) {
        String p0;
        e R;
        int i;
        vo voVar = (vo) this.X1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.f2.e();
        if (e < 1000000) {
            p0 = ki6.E(e, ',');
        } else {
            p0 = nm.p0((int) e, 1000000);
        }
        sb.append(p0);
        voVar.c(s7b.j1(false, sb.toString(), 0.78f, this.l2), z, true);
        if (this.f2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.f2.g(currentTime);
            c15 c15Var = this.f2;
            wz2 wz2Var = this.V1;
            if (g) {
                long max = Math.max(0, c15Var.f.start_date - currentTime);
                wz2Var.a(max);
                b1(max, z);
            } else {
                long max2 = Math.max(0, c15Var.f.next_round_at - currentTime);
                wz2Var.a(max2);
                b1(max2, z);
            }
            nn nnVar = this.m2;
            u6a u6aVar = this.Z1;
            if (nnVar == null && this.f2.d.sticker != null) {
                this.m2 = new nn(this.f2.d.sticker.id, ((vo) u6aVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.m2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.m2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) ki6.E(this.f2.f.gifts_left, ','));
            ((vo) u6aVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.Y1.c;
            c15 c15Var2 = this.f2;
            c15Var2.getClass();
            if (c15Var2.g(ConnectionsManager.getInstance(b6f.w0).getCurrentTime())) {
                i = 2131750252;
            } else {
                dqc dqcVar = this.f2.f;
                if (dqcVar.current_round == dqcVar.total_rounds) {
                    i = 2131750254;
                } else {
                    i = 2131750253;
                }
            }
            textView.setText(ki6.M0(i, null));
            r00[] r00VarArr = this.d2;
            int min = Math.min(r00VarArr.length, this.f2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.f2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    qzc b2 = gj7.w1(this.a).b2(l);
                    if (b2 != null) {
                        r00VarArr[i2].b(b2);
                    }
                    r00 r00Var = r00VarArr[i2];
                    r00Var.d.c(s7b.j1(false, "⭐️".concat(ki6.E((int) this.f2.b(i3), ',')), 0.78f, r00Var.e), z, true);
                    r00VarArr[i2].setOnClickListener(new l00(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        c15 c15Var3 = this.f2;
        n00 n00Var = this.W1;
        n00Var.setStarsTop(c15Var3.b(c15Var3.d.gifts_per_round) + 1);
        n00Var.setTopText(ki6.G(this.f2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        c1(z);
        d1(z);
        Z0(z);
        V0();
        long n = fj3.n(this.f2.e.peer);
        long j = this.f2.e.acquired_count;
        if (this.j2 < j && !this.k2 && (R = LaunchActivity.R()) != null) {
            long j2 = this.i2;
            if (j2 != 0) {
                yv1 ra = yv1.ra(j2);
                ra.whenFullyVisible(new m00(ra, (byte) 0));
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
        n41.h(this.c);
    }

    @Override
    public final void j0() {
        this.q2 = true;
        U0();
        n41.a(this.c, new o00((byte) 0));
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            if (this.a2 != null && this.b2 != null && this.c2 != null) {
                a1();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void q(c15 c15Var) {
        this.f2 = c15Var;
        e1(this.q2);
    }
}
