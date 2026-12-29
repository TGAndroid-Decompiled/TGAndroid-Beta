package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class l10 extends d01 implements g15 {
    public final long R1;
    public final f10 S1;
    public final LinearLayout T1;
    public final g10 U1;
    public final TextView V1;
    public final i10 W1;
    public d15 X1;
    public f8f Y1;
    public int Z1;

    public l10(Context context, ule uleVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, c45 c45Var, boolean z) {
        super(context, null, false, false, 1, uleVar);
        int i;
        sd0 sd0Var;
        k2d k2dVar;
        long e;
        ?? r12;
        Context context2;
        ule uleVar2;
        od6 od6Var;
        long j2 = starGift.id;
        this.R1 = j2;
        this.D1 = nm.M(6.0f);
        this.t1 = 0.2f;
        p0(so2.f(0.1f, yle.u0(yle.c5, this.K0), yle.u0(yle.b5, this.K0)));
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        f10 f10Var = new f10(this, context);
        this.S1 = f10Var;
        linearLayout.addView(f10Var);
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.f();
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i2 = d.leftMargin;
        int i3 = this.v0;
        d.leftMargin = i2 + i3;
        d.rightMargin += i3;
        this.b.addView(w61Var, d);
        ch9 ch9Var = this.m1;
        int i4 = this.v0;
        ch9Var.setPadding(i4, 0, i4, nm.M(64.0f));
        this.Y1.O(false);
        if (z) {
            i = 220;
        } else {
            i = 208;
        }
        int i5 = i;
        this.X1 = h15.c(this.a).l(j2, this);
        g10 g10Var = new g10(this, context, uleVar, new qz(this, (byte) 3), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), i5);
        this.U1 = g10Var;
        g10Var.d(new x3b(1, 1));
        g10Var.setPreviewingAttributes(arrayList);
        g10Var.removeView(g10Var.U);
        f10Var.addView(g10Var, 0, euh.e(-1, i5, 48));
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(45.0f));
        f10Var.addView(cg0Var, euh.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i7 = this.a;
        if (i6 == 0) {
            k2d b2 = mk7.w1(i7).b2(Long.valueOf(t9f.h(this.a).e()));
            sd0Var = new sd0(0, b2);
            k2dVar = b2;
        } else if (i6 > 0) {
            k2d b22 = mk7.w1(i7).b2(Long.valueOf(j));
            sd0Var = new sd0(0, b22);
            k2dVar = b22;
        } else {
            bxb O0 = mk7.w1(i7).O0(Long.valueOf(-j));
            sd0Var = new sd0(O0);
            k2dVar = O0;
        }
        cg0Var.g(k2dVar, sd0Var);
        TextView textView = new TextView(context);
        this.V1 = textView;
        nu8.w(textView, 1, 21.0f);
        if (i6 != 0) {
            e = j;
        } else {
            e = t9f.h(this.a).e();
        }
        textView.setText(gj3.s(e));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, nm.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        f10Var.addView(textView, euh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(fj6.M0(2131749674, null));
            context2 = context;
            r12 = 0;
            uleVar2 = uleVar;
        } else {
            textView2.setText(nm.J2(fj6.M0(2131750229, null), false, nm.M(2.6666667f), nm.M(1.0f)));
            r12 = 0;
            context2 = context;
            uleVar2 = uleVar;
            textView2.setOnClickListener(new z00(context, uleVar, j, starGift, arrayList));
            u0i.b(textView2, 0.02f, 1.5f);
        }
        f10Var.addView(textView2, euh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        q45 q45Var = new q45(this.a, uleVar2, context2);
        q45Var.h0 = true;
        ule uleVar3 = uleVar2;
        q45Var.h(starGift, true, false, false, false, false);
        q45Var.setImageSize(nm.M(84.0f));
        q45Var.setImageLayer(7);
        q45Var.N.setVisibility(8);
        q45Var.e.g(r12);
        q45Var.setRibbonTextOneOf(this.X1.d.availability_total);
        linearLayout2.addView(q45Var, euh.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231249);
        imageView.setScaleX(-1.0f);
        ane.s(imageView, yle.g6, uleVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, euh.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        i10 i10Var = new i10(this, context, this.a, uleVar3);
        this.W1 = i10Var;
        i10Var.d.removeView(i10Var.H);
        i10Var.h0 = true;
        i10Var.h(starGift, true, false, false, false, false);
        i10Var.setImageSize(nm.M(100.0f));
        i10Var.setImageLayer(7);
        i10Var.N.setVisibility(8);
        i10Var.e.g(r12);
        i10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        i10Var.setRibbonText(fj6.M0(2131750199, r12));
        linearLayout2.addView(i10Var, euh.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(fj6.M0(2131749697, r12));
        int i8 = yle.s6;
        ane.X(textView3, i8, uleVar3);
        float i9 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(14.0f);
        int i10 = yle.X5;
        int u0 = yle.u0(i10, uleVar3);
        int i11 = yle.A6;
        Drawable Z = yle.Z(M, so2.f(0.2f, u0, yle.u0(i11, uleVar3)));
        frameLayout.setBackground(Z);
        vme o = ane.o(frameLayout, true);
        o.d = Z;
        o.e = r12;
        o.f = r12;
        ume umeVar = new ume();
        o.e = umeVar;
        umeVar.c(i10, i11, 3, 0.2f, uleVar3);
        umeVar.g = ane.t(Z);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(nm.o());
        ane.X(textView4, i11, uleVar3);
        textView4.setText(fj6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView m = nu8.m(frameLayout, textView4, euh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m.setTextSize(1, 13.0f);
        m.setGravity(21);
        m.setTypeface(nm.o());
        ane.X(m, i11, uleVar3);
        m.setText(fj6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(m, euh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View j10Var = new j10(context, i9);
        int M2 = nm.M(14.0f);
        int i12 = yle.xi;
        Drawable Z2 = yle.Z(M2, yle.u0(i12, uleVar3));
        wme M3 = ane.M(i12);
        j10Var.setBackground(Z2);
        ane.j(j10Var, Z2, M3, null, uleVar3);
        frameLayout.addView(j10Var, euh.e(-1, -1, 119));
        k10 k10Var = new k10(context, i9);
        k10Var.setWillNotDraw(false);
        frameLayout.addView(k10Var, euh.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(nm.o());
        textView5.setTextColor(-1);
        textView5.setText(fj6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        k10Var.addView(textView5, euh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(nm.o());
        textView6.setTextColor(-1);
        textView6.setText(fj6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        k10Var.addView(textView6, euh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        d15 d15Var = this.X1;
        if (d15Var != null && d15Var.f != null) {
            od6Var = new od6(context, null);
            od6Var.setTextSize(1, 13.0f);
            od6Var.setGravity(17);
            ane.X(od6Var, i8, uleVar3);
            od6Var.setText(nm.W2(fj6.V(null, null, 2131750238, fj6.E(starGift.availability_total, ','), Integer.valueOf(this.X1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), nm.J2(nm.S2(fj6.M0(2131750237, null), -1, 0, new x00(context, uleVar3, starGift, (byte) 1), null), true, nm.M(2.6666667f), nm.M(1.0f)))));
            ane.G(od6Var, yle.D6, uleVar3);
        } else {
            od6Var = null;
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(nm.o());
                textView7.setGravity(17);
                textView7.setText(fj6.a0(null, null, 2131749675, starGift.title));
                textView7.setTextSize(1, 20.0f);
                ane.X(textView7, i11, uleVar3);
                linearLayout.addView(textView7, euh.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                sh4.u(14.0f, 2131749673, 1, textView8, null);
                ane.X(textView8, i11, uleVar3);
                linearLayout.addView(textView8, euh.t(-1, -2, 17, 20, 0, 20, 16));
                ev8 ev8Var = new ev8(context, uleVar3);
                ev8Var.a.l(fj6.M0(2131749681, null), false);
                ev8Var.b.setText(fj6.M0(2131749680, null));
                ev8Var.d.setVisibility(8);
                ImageView imageView2 = ev8Var.c;
                imageView2.setImageResource(2131232136);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                ane.s(imageView2, i11, uleVar3, mode);
                linearLayout.addView(ev8Var, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                ev8 ev8Var2 = new ev8(context, uleVar3);
                ev8Var2.a.l(fj6.M0(2131749679, null), false);
                ev8Var2.b.setText(fj6.M0(2131749678, null));
                ev8Var2.d.setVisibility(8);
                ImageView imageView3 = ev8Var2.c;
                imageView3.setImageResource(2131231813);
                ane.s(imageView3, i11, uleVar3, mode);
                linearLayout.addView(ev8Var2, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                ev8 ev8Var3 = new ev8(context, uleVar3);
                ev8Var3.a.l(fj6.M0(2131749677, null), false);
                ev8Var3.b.setText(fj6.M0(2131749676, null));
                ev8Var3.d.setVisibility(8);
                ImageView imageView4 = ev8Var3.c;
                imageView4.setImageResource(2131231924);
                ane.s(imageView4, i11, uleVar3, mode);
                linearLayout.addView(ev8Var3, euh.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            w61Var.i(v4b.k2(fj6.M0(2131743303, null)), false, true);
            w61Var.setOnClickListener(new j1(this, (byte) 14));
            return;
        }
        linearLayout.addView(linearLayout2, euh.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, euh.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, euh.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (od6Var != null) {
            linearLayout.addView(od6Var, euh.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        d15 d15Var2 = this.X1;
        if (d15Var2 != null && d15Var2.g(currentTime)) {
            w61Var.i(fj6.M0(2131750220, null), false, true);
        } else {
            w61Var.i(fj6.M0(2131750225, null), false, true);
        }
        d15 d15Var3 = this.X1;
        if (d15Var3 != null && d15Var3.f != null) {
            boolean g = d15Var3.g(currentTime);
            d15 d15Var4 = this.X1;
            if (g) {
                w61Var.g(fj6.a0(null, null, 2131750215, fj6.c0(d15Var4.f.start_date - currentTime)), false);
            } else {
                w61Var.g(fj6.a0(null, null, 2131750201, fj6.c0(d15Var4.f.end_date - currentTime)), false);
            }
        }
        w61Var.setOnClickListener(new z00(this, j, context, uleVar3, c45Var, (byte) 1));
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 12), this.K0);
        this.Y1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return "";
    }

    @Override
    public final void dismiss() {
        h15.c(this.a).n(this.R1, this);
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int f = so2.f(0.1f, yle.u0(yle.c5, this.K0), yle.u0(yle.b5, this.K0));
            if (f != this.Z1) {
                this.Z1 = f;
                p0(f);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void q(d15 d15Var) {
        this.X1 = d15Var;
    }
}
