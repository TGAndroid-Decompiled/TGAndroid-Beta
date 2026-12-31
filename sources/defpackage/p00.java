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
public final class p00 extends sz0 implements qy4 {
    public final long R1;
    public final aff S1;
    public final bg0 T1;
    public final xb U1;
    public final jy2 V1;
    public final j00 W1;
    public final o2a X1;
    public final o2a Y1;
    public final o2a Z1;
    public final xi5 a2;
    public final xo b2;
    public final n00 c2;
    public final n00[] d2;
    public final FrameLayout e2;
    public ny4 f2;
    public final o00 g2;
    public Runnable h2;
    public long i2;
    public long j2;
    public boolean k2;
    public final fn2[] l2;
    public pn m2;
    public final zn0 n2;
    public final zn0 o2;
    public final fn2[] p2;
    public boolean q2;
    public kgf r2;
    public boolean s2;
    public boolean t2;

    public p00(Context context, wue wueVar, o00 o00Var, ny4 ny4Var) {
        super(context, null, false, false, 2, wueVar);
        long j;
        int i;
        boolean z;
        ArrayList<xkb> arrayList;
        this.d2 = new n00[3];
        this.k2 = true;
        this.l2 = new fn2[1];
        d00 d00Var = new d00(this);
        t43 t43Var = t43.h;
        this.n2 = new zn0(0, d00Var, t43Var, 380L, false);
        this.o2 = new zn0(0, new d00(this), t43Var, 380L, false);
        this.p2 = new fn2[1];
        this.f2 = ny4Var;
        this.g2 = o00Var;
        long j2 = ny4Var.b;
        this.R1 = j2;
        this.K1 = true;
        this.t1 = 0.2f;
        ny4 l = ry4.c(this.a).l(j2, this);
        this.V1 = new jy2(new d00(this));
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        D();
        a10.U0(this.n1, context, wueVar, l.d);
        s8d b2 = gg7.w1(this.a).b2(Long.valueOf(zhf.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.S1 = aff.j(-1, linearLayout);
        j00 j00Var = new j00(this, context, wueVar);
        this.W1 = j00Var;
        j00Var.S = true;
        this.f2.e();
        ny4 ny4Var2 = this.f2;
        long j3 = ny4Var2.e.bid_amount;
        fxc fxcVar = ny4Var2.f;
        if (fxcVar != null && (arrayList = fxcVar.bid_levels) != null && !arrayList.isEmpty()) {
            j = ny4Var2.f.bid_levels.get(0).amount;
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
        j00 j00Var2 = this.W1;
        j00Var2.i0 = iArr2;
        linearLayout.addView(j00Var2, g2i.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        o2a o2aVar = new o2a(context, wueVar, (byte) 2);
        this.X1 = o2aVar;
        int M = pm.M(12.0f);
        int i6 = ave.U6;
        int u0 = ave.u0(i6, this.K0);
        int l2 = en2.l(ave.u0(ave.c6, this.K0), ave.u0(i6, this.K0));
        rq9 h0 = ave.h0(M, M, M, M, u0, l2, l2);
        xve M2 = bwe.M(i6);
        o2aVar.setBackground(h0);
        bwe.j(o2aVar, h0, M2, null, wueVar);
        o2aVar.setOnClickListener(new e00(this, (byte) 2));
        ((TextView) o2aVar.c).setText(rf6.M0(2131750255, null));
        o2a o2aVar2 = new o2a(context, wueVar, (byte) 2);
        this.Y1 = o2aVar2;
        ShapeDrawable Z = ave.Z(pm.M(12.0f), ave.u0(i6, this.K0));
        xve M3 = bwe.M(i6);
        o2aVar2.setBackground(Z);
        bwe.j(o2aVar2, Z, M3, null, wueVar);
        ((TextView) o2aVar2.c).setText(rf6.M0(2131750253, null));
        o2a o2aVar3 = new o2a(context, wueVar, (byte) 2);
        this.Z1 = o2aVar3;
        ShapeDrawable Z2 = ave.Z(pm.M(12.0f), ave.u0(i6, this.K0));
        xve M4 = bwe.M(i6);
        o2aVar3.setBackground(Z2);
        bwe.j(o2aVar3, Z2, M4, null, wueVar);
        ((TextView) o2aVar3.c).setText(rf6.M0(2131750256, null));
        linearLayout2.addView(o2aVar, g2i.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), g2i.l(0.0f, 10, -1));
        linearLayout2.addView(o2aVar2, g2i.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), g2i.l(0.0f, 10, -1));
        linearLayout2.addView(o2aVar3, g2i.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, g2i.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            aa6 aa6Var = new aa6(context, wueVar);
            aa6Var.setGravity(17);
            aa6Var.setTextSize(1, 16.0f);
            int i7 = ave.D6;
            bwe.X(aa6Var, i7, wueVar);
            bwe.G(aa6Var, i7, wueVar);
            aa6Var.setOnClickListener(new b0(this, new boolean[1], wueVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new pn(l.c, aa6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            aa6Var.setText(TextUtils.concat(pm.J2(rf6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, pm.M(2.6666667f), pm.M(1.0f))));
            u8i.b(aa6Var, 0.02f, 1.5f);
            linearLayout.addView(aa6Var, g2i.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = ave.F6;
        xi5 xi5Var = new xi5(context, i8, 21, 0, 0, false, true, wueVar);
        this.a2 = xi5Var;
        linearLayout.addView(xi5Var, g2i.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        xo xoVar = new xo(context, false, false, false);
        this.b2 = xoVar;
        xoVar.setTextSize(pm.M(12.5f));
        xoVar.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        xoVar.setSizeableBackground(ave.X(0, 0, 9, 9));
        xoVar.setHideBackgroundIfEmpty(true);
        xi5Var.setOnWidthUpdateListener(new mz(this, (byte) 2));
        xi5Var.addView(xoVar, g2i.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        n00 n00Var = new n00(context, wueVar);
        this.c2 = n00Var;
        xo xoVar2 = n00Var.b;
        bwe.q(xoVar2);
        xoVar2.setTextColor(ave.u0(i8, this.K0));
        n00Var.b(b2);
        linearLayout.addView(n00Var, g2i.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        xi5 xi5Var2 = new xi5(context, i8, 21, 15, 0, false, false, wueVar);
        xi5Var2.setText(rf6.M0(2131750200, null));
        linearLayout.addView(xi5Var2, g2i.o(-1, -2));
        int i9 = 0;
        while (true) {
            n00[] n00VarArr = this.d2;
            if (i9 >= n00VarArr.length) {
                break;
            }
            n00VarArr[i9] = new n00(context, wueVar);
            int i10 = i9 + 1;
            this.d2[i9].a(i10, true, false);
            this.d2[i9].setBackground(ave.L0(false));
            n00 n00Var2 = this.d2[i9];
            if (i9 < 2) {
                z = true;
            } else {
                z = false;
            }
            n00Var2.f = z;
            n00Var2.setOnClickListener(new u20((byte) 1));
            linearLayout.addView(this.d2[i9], g2i.o(-1, -2));
            i9 = i10;
        }
        xb xbVar = new xb(context, true, wueVar, (byte) 1);
        this.U1 = xbVar;
        xbVar.f();
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.v0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(xbVar, d);
        rb9 rb9Var = this.m1;
        int i13 = this.v0;
        rb9Var.setPadding(i13, 0, i13, pm.M(64.0f));
        this.m1.setOnItemClickListener(new n5((byte) 0));
        long j4 = l.e.bid_amount;
        int i14 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
        j00 j00Var3 = this.W1;
        if (i14 > 0) {
            j00Var3.setValue((int) j4);
        } else {
            j00Var3.setValue((int) l.e());
        }
        e1(false);
        this.m1.setOverScrollMode(2);
        bg0 bg0Var = new bg0(this.a, wueVar, context);
        this.T1 = bg0Var;
        bg0Var.setScaleX(0.6f);
        bg0Var.setScaleY(0.6f);
        bg0Var.setAlpha(0.0f);
        bg0Var.setEnabled(false);
        bg0Var.setClickable(false);
        this.c.addView(bg0Var, g2i.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        u8i.a(bg0Var);
        bg0Var.setOnClickListener(new g00(context, wueVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e2 = frameLayout;
        this.c.addView(frameLayout, g2i.e(-1, 100, 48));
        a1();
        this.r2.O(false);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 10), this.K0);
        this.r2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131750224, null);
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
            bg0 bg0Var = this.T1;
            if (bg0Var != null) {
                bg0Var.setEnabled(z);
                bg0Var.setClickable(z);
                ViewPropertyAnimator animate = bg0Var.animate();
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
                qp8.t(scaleY, f3, 180L);
            }
        }
    }

    public final void V0() {
        j00 j00Var = this.W1;
        int value = j00Var.getValue();
        if (j00Var.getProgress() > 0.99f) {
            j00Var.g(rf6.M0(2131750202, null));
            return;
        }
        long j = value;
        ixc ixcVar = this.f2.e;
        long j2 = ixcVar.bid_amount;
        if (j == j2) {
            j00Var.g(rf6.M0(2131750197, null));
        } else if (j2 > 0 && !ixcVar.returned) {
            long j3 = j - j2;
            if (j3 > 0) {
                j00Var.g("+".concat(rf6.E(j3, ',')));
            } else {
                j00Var.g(null);
            }
        } else {
            j00Var.g(null);
        }
    }

    public final void W0(int i) {
        this.W1.f(pj5.b(this.a, i, 3), pj5.b(this.a, i, 4), true);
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
        if (l0b.v(this.a, false).e && l0b.v(this.a, false).n(null, false, false).amount < j3) {
            new c2b(getContext(), this.K0, j3, 14, null, null, 0L).show();
            return;
        }
        this.t2 = true;
        this.U1.setLoading(true);
        ry4.c(this.a).k(this.R1, this.g2, i, new f00(this, j2, (byte) 0));
    }

    public final void Y0() {
        FrameLayout frameLayout;
        Drawable drawable = this.t0;
        if (drawable != null && this.b != null && (frameLayout = this.e2) != null) {
            frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + drawable.getBounds().top) - frameLayout.getMeasuredHeight()) + pm.M(10.0f)));
        }
    }

    public final void Z0(boolean z) {
        long value = this.W1.getValue();
        ixc ixcVar = this.f2.e;
        long j = ixcVar.bid_amount;
        int i = (value > j ? 1 : (value == j ? 0 : -1));
        xb xbVar = this.U1;
        if (i == 0) {
            xbVar.i(rf6.M0(2131747363, null), z, true);
            xbVar.setOnClickListener(new e00(this, (byte) 0));
            return;
        }
        int i2 = (j > value ? 1 : (j == value ? 0 : -1));
        fn2[] fn2VarArr = this.p2;
        if (i2 < 0 && !ixcVar.returned) {
            xbVar.i(n2b.h1(false, rf6.a0(null, null, 2131750218, rf6.E(value - j, ',')), fn2VarArr), z, true);
        } else {
            xbVar.i(n2b.h1(false, rf6.a0(null, null, 2131750219, rf6.E(value, ',')), fn2VarArr), z, true);
        }
        xbVar.setOnClickListener(new e00(this, (byte) 1));
    }

    @Override
    public final void a0(float f) {
        super.a0(f);
        U0();
    }

    public final void a1() {
        int f = en2.f(this.n2.e, en2.f(this.o2.e, ave.u0(ave.F6, this.K0), ave.u0(ave.k7, this.K0)), ave.u0(ave.dk, this.K0));
        this.a2.setTextColor(f);
        xo xoVar = this.b2;
        xoVar.setTextColor(f);
        this.c2.b.setTextColor(f);
        if (ave.G1(xoVar.getSizeableBackground(), ave.q1(0.15f, f), false)) {
            xoVar.invalidate();
        }
    }

    public final void b1(long j, boolean z) {
        String i0;
        xo xoVar = (xo) this.Y1.b;
        int i = (j > 3600L ? 1 : (j == 3600L ? 0 : -1));
        int i2 = (int) j;
        if (i >= 0) {
            i0 = pm.k0(i2);
        } else {
            i0 = pm.i0(i2, true);
        }
        xoVar.c(i0, z, true);
    }

    public final void c1(boolean z) {
        int i;
        long value = this.W1.getValue();
        ny4 ny4Var = this.f2;
        int i2 = ny4Var.i;
        int c = ny4Var.c(ConnectionsManager.getInstance(ny4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.f2.e.bid_amount);
        n00 n00Var = this.c2;
        n00Var.d.c(n2b.j1(false, "⭐️".concat(rf6.E((int) max, ',')), 0.78f, n00Var.e), false, true);
        if (i2 > 0) {
            c = Math.min(i2, c);
        }
        n00Var.a(c, false, z);
        ny4 ny4Var2 = this.f2;
        fxc fxcVar = ny4Var2.f;
        xo xoVar = this.b2;
        if (fxcVar != null && c > 0 && ny4Var2.d.title != null && ny4Var2.d() == 1) {
            ny4 ny4Var3 = this.f2;
            ny4Var3.getClass();
            if (!ny4Var3.g(ConnectionsManager.getInstance(zhf.w0).getCurrentTime())) {
                ny4 ny4Var4 = this.f2;
                if (ny4Var4.f.last_gift_num + c <= ny4Var4.d.availability_total) {
                    xoVar.setText(this.f2.d.title + " #" + rf6.E(i, ','));
                    return;
                }
            }
        }
        xoVar.setText(null);
    }

    public final void d1(boolean z) {
        boolean z2;
        int d = this.f2.d();
        int i = (this.W1.getValue() > this.f2.e.bid_amount ? 1 : (this.W1.getValue() == this.f2.e.bid_amount ? 0 : -1));
        xi5 xi5Var = this.a2;
        boolean z3 = false;
        if (i > 0) {
            xi5Var.c(rf6.M0(2131750251, null), z);
        } else {
            z2 = true;
            if (d == 2) {
                xi5Var.c(rf6.M0(2131750249, null), z);
            } else if (d == 3) {
                xi5Var.c(rf6.M0(2131750249, null), z);
            } else if (d == 1) {
                xi5Var.c(rf6.M0(2131750248, null), z);
                z2 = false;
                z3 = true;
            } else {
                xi5Var.c(rf6.M0(2131750251, null), z);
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
        ry4.c(this.a).n(this.R1, this);
        this.V1.b();
        super.dismiss();
    }

    public final void e1(boolean z) {
        String p0;
        e R;
        int i;
        xo xoVar = (xo) this.X1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.f2.e();
        if (e < 1000000) {
            p0 = rf6.E(e, ',');
        } else {
            p0 = pm.p0((int) e, 1000000);
        }
        sb.append(p0);
        xoVar.c(n2b.j1(false, sb.toString(), 0.78f, this.l2), z, true);
        if (this.f2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.f2.g(currentTime);
            ny4 ny4Var = this.f2;
            jy2 jy2Var = this.V1;
            if (g) {
                long max = Math.max(0, ny4Var.f.start_date - currentTime);
                jy2Var.a(max);
                b1(max, z);
            } else {
                long max2 = Math.max(0, ny4Var.f.next_round_at - currentTime);
                jy2Var.a(max2);
                b1(max2, z);
            }
            pn pnVar = this.m2;
            o2a o2aVar = this.Z1;
            if (pnVar == null && this.f2.d.sticker != null) {
                this.m2 = new pn(this.f2.d.sticker.id, ((xo) o2aVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.m2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.m2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) rf6.E(this.f2.f.gifts_left, ','));
            ((xo) o2aVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.Y1.c;
            ny4 ny4Var2 = this.f2;
            ny4Var2.getClass();
            if (ny4Var2.g(ConnectionsManager.getInstance(zhf.w0).getCurrentTime())) {
                i = 2131750252;
            } else {
                fxc fxcVar = this.f2.f;
                if (fxcVar.current_round == fxcVar.total_rounds) {
                    i = 2131750254;
                } else {
                    i = 2131750253;
                }
            }
            textView.setText(rf6.M0(i, null));
            n00[] n00VarArr = this.d2;
            int min = Math.min(n00VarArr.length, this.f2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.f2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    s8d b2 = gg7.w1(this.a).b2(l);
                    if (b2 != null) {
                        n00VarArr[i2].b(b2);
                    }
                    n00 n00Var = n00VarArr[i2];
                    n00Var.d.c(n2b.j1(false, "⭐️".concat(rf6.E((int) this.f2.b(i3), ',')), 0.78f, n00Var.e), z, true);
                    n00VarArr[i2].setOnClickListener(new h00(this, longValue, (byte) 0));
                    i2 = i3;
                }
            }
        }
        ny4 ny4Var3 = this.f2;
        j00 j00Var = this.W1;
        j00Var.setStarsTop(ny4Var3.b(ny4Var3.d.gifts_per_round) + 1);
        j00Var.setTopText(rf6.G(this.f2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        c1(z);
        d1(z);
        Z0(z);
        V0();
        long n = nth.n(this.f2.e.peer);
        long j = this.f2.e.acquired_count;
        if (this.j2 < j && !this.k2 && (R = LaunchActivity.R()) != null) {
            long j2 = this.i2;
            if (j2 != 0) {
                wu1 ra = wu1.ra(j2);
                ra.whenFullyVisible(new i00(ra, (byte) 0));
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
    public final void g0() {
        this.q2 = false;
        U0();
        c41.h(this.c);
    }

    @Override
    public final void i0() {
        this.q2 = true;
        U0();
        c41.a(this.c, new k00((byte) 0));
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            if (this.a2 != null && this.b2 != null && this.c2 != null) {
                a1();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void q(ny4 ny4Var) {
        this.f2 = ny4Var;
        e1(this.q2);
    }
}
