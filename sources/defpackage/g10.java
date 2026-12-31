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
public final class g10 extends sz0 implements qy4 {
    public final long R1;
    public final b10 S1;
    public final LinearLayout T1;
    public final c10 U1;
    public final TextView V1;
    public final d10 W1;
    public ny4 X1;
    public kgf Y1;
    public int Z1;

    public g10(Context context, wue wueVar, long j, fwc fwcVar, ArrayList arrayList, k15 k15Var, boolean z) {
        super(context, null, false, false, 1, wueVar);
        nd0 nd0Var;
        s8d s8dVar;
        ?? r12;
        Context context2;
        wue wueVar2;
        aa6 aa6Var;
        long j2 = fwcVar.id;
        this.R1 = j2;
        this.D1 = pm.M(6.0f);
        this.t1 = 0.2f;
        o0(en2.f(0.1f, ave.u0(ave.c5, this.K0), ave.u0(ave.b5, this.K0)));
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        b10 b10Var = new b10(this, context);
        this.S1 = b10Var;
        linearLayout.addView(b10Var);
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.f();
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(k61Var, d);
        rb9 rb9Var = this.m1;
        int i3 = this.v0;
        rb9Var.setPadding(i3, 0, i3, pm.M(64.0f));
        this.Y1.O(false);
        int i4 = z ? 220 : 208;
        this.X1 = ry4.c(this.a).l(j2, this);
        c10 c10Var = new c10(this, context, wueVar, new mz(this, (byte) 3), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1), i4);
        this.U1 = c10Var;
        c10Var.d(new cxa(1, 1));
        c10Var.setPreviewingAttributes(arrayList);
        c10Var.removeView(c10Var.U);
        b10Var.addView(c10Var, 0, g2i.e(-1, i4, 48));
        wf0 wf0Var = new wf0(context);
        wf0Var.setRoundRadius(pm.M(45.0f));
        b10Var.addView(wf0Var, g2i.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            s8d b2 = gg7.w1(i6).b2(Long.valueOf(zhf.h(this.a).e()));
            nd0Var = new nd0(0, b2);
            s8dVar = b2;
        } else if (i5 > 0) {
            s8d b22 = gg7.w1(i6).b2(Long.valueOf(j));
            nd0Var = new nd0(0, b22);
            s8dVar = b22;
        } else {
            iqb O0 = gg7.w1(i6).O0(Long.valueOf(-j));
            nd0Var = new nd0(O0);
            s8dVar = O0;
        }
        wf0Var.g(s8dVar, nd0Var);
        TextView textView = new TextView(context);
        this.V1 = textView;
        qp8.w(textView, 1, 21.0f);
        textView.setText(nth.s(i5 != 0 ? j : zhf.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, pm.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        b10Var.addView(textView, g2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(rf6.M0(2131749674, null));
            context2 = context;
            r12 = 0;
            wueVar2 = wueVar;
        } else {
            textView2.setText(pm.J2(rf6.M0(2131750229, null), false, pm.M(2.6666667f), pm.M(1.0f)));
            r12 = 0;
            context2 = context;
            wueVar2 = wueVar;
            textView2.setOnClickListener(new q00(context, wueVar, j, fwcVar, arrayList));
            u8i.b(textView2, 0.02f, 1.5f);
        }
        b10Var.addView(textView2, g2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        w00 w00Var = new w00(context2, this.a, wueVar2, (byte) 1);
        w00Var.h0 = true;
        wue wueVar3 = wueVar2;
        w00Var.h(fwcVar, true, false, false, false, false);
        w00Var.setImageSize(pm.M(84.0f));
        w00Var.setImageLayer(7);
        w00Var.N.setVisibility(8);
        w00Var.e.g(r12);
        w00Var.setRibbonTextOneOf(this.X1.d.availability_total);
        linearLayout2.addView(w00Var, g2i.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231249);
        imageView.setScaleX(-1.0f);
        bwe.s(imageView, ave.g6, wueVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, g2i.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        d10 d10Var = new d10(this, context, this.a, wueVar3);
        this.W1 = d10Var;
        d10Var.d.removeView(d10Var.H);
        d10Var.h0 = true;
        d10Var.h(fwcVar, true, false, false, false, false);
        d10Var.setImageSize(pm.M(100.0f));
        d10Var.setImageLayer(7);
        d10Var.N.setVisibility(8);
        d10Var.e.g(r12);
        d10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        d10Var.setRibbonText(rf6.M0(2131750199, r12));
        linearLayout2.addView(d10Var, g2i.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(rf6.M0(2131749697, r12));
        int i7 = ave.s6;
        bwe.X(textView3, i7, wueVar3);
        float i8 = Utilities.i(fwcVar.availability_remains / fwcVar.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(14.0f);
        int i9 = ave.X5;
        int u0 = ave.u0(i9, wueVar3);
        int i10 = ave.A6;
        Drawable Z = ave.Z(M, en2.f(0.2f, u0, ave.u0(i10, wueVar3)));
        frameLayout.setBackground(Z);
        wve o = bwe.o(frameLayout, true);
        o.d = Z;
        o.e = r12;
        o.f = r12;
        vve vveVar = new vve();
        o.e = vveVar;
        vveVar.c(i9, i10, 3, 0.2f, wueVar3);
        vveVar.g = bwe.t(Z);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(pm.o());
        bwe.X(textView4, i10, wueVar3);
        textView4.setText(rf6.H(',', "Gift2AvailabilityLeft", fwcVar.availability_remains));
        TextView m = qp8.m(frameLayout, textView4, g2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m.setTextSize(1, 13.0f);
        m.setGravity(21);
        m.setTypeface(pm.o());
        bwe.X(m, i10, wueVar3);
        m.setText(rf6.H(',', "Gift2AvailabilitySold", fwcVar.availability_total - fwcVar.availability_remains));
        frameLayout.addView(m, g2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View e10Var = new e10(context, i8);
        int M2 = pm.M(14.0f);
        int i11 = ave.xi;
        Drawable Z2 = ave.Z(M2, ave.u0(i11, wueVar3));
        xve M3 = bwe.M(i11);
        e10Var.setBackground(Z2);
        bwe.j(e10Var, Z2, M3, null, wueVar3);
        frameLayout.addView(e10Var, g2i.e(-1, -1, 119));
        f10 f10Var = new f10(context, i8, (byte) 0);
        f10Var.setWillNotDraw(false);
        frameLayout.addView(f10Var, g2i.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(pm.o());
        textView5.setTextColor(-1);
        textView5.setText(rf6.H(',', "Gift2AvailabilityLeft", fwcVar.availability_remains));
        f10Var.addView(textView5, g2i.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(pm.o());
        textView6.setTextColor(-1);
        textView6.setText(rf6.H(',', "Gift2AvailabilitySold", fwcVar.availability_total - fwcVar.availability_remains));
        f10Var.addView(textView6, g2i.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        ny4 ny4Var = this.X1;
        if (ny4Var == null || ny4Var.f == null) {
            aa6Var = null;
        } else {
            aa6Var = new aa6(context, null);
            aa6Var.setTextSize(1, 13.0f);
            aa6Var.setGravity(17);
            bwe.X(aa6Var, i7, wueVar3);
            aa6Var.setText(pm.W2(rf6.V(null, null, 2131750238, rf6.E(fwcVar.availability_total, ','), Integer.valueOf(this.X1.f.total_rounds), Integer.valueOf(fwcVar.gifts_per_round), pm.J2(pm.S2(rf6.M0(2131750237, null), -1, 0, new u00(context, wueVar3, fwcVar, (byte) 1), null), true, pm.M(2.6666667f), pm.M(1.0f)))));
            bwe.G(aa6Var, ave.D6, wueVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(pm.o());
                textView7.setGravity(17);
                textView7.setText(rf6.a0(null, null, 2131749675, fwcVar.title));
                textView7.setTextSize(1, 20.0f);
                bwe.X(textView7, i10, wueVar3);
                linearLayout.addView(textView7, g2i.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                of4.v(14.0f, 2131749673, 1, textView8, null);
                bwe.X(textView8, i10, wueVar3);
                linearLayout.addView(textView8, g2i.t(-1, -2, 17, 20, 0, 20, 16));
                hq8 hq8Var = new hq8(context, wueVar3);
                hq8Var.a.l(rf6.M0(2131749681, null), false);
                hq8Var.b.setText(rf6.M0(2131749680, null));
                hq8Var.d.setVisibility(8);
                ImageView imageView2 = hq8Var.c;
                imageView2.setImageResource(2131232136);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                bwe.s(imageView2, i10, wueVar3, mode);
                linearLayout.addView(hq8Var, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                hq8 hq8Var2 = new hq8(context, wueVar3);
                hq8Var2.a.l(rf6.M0(2131749679, null), false);
                hq8Var2.b.setText(rf6.M0(2131749678, null));
                hq8Var2.d.setVisibility(8);
                ImageView imageView3 = hq8Var2.c;
                imageView3.setImageResource(2131231813);
                bwe.s(imageView3, i10, wueVar3, mode);
                linearLayout.addView(hq8Var2, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                hq8 hq8Var3 = new hq8(context, wueVar3);
                hq8Var3.a.l(rf6.M0(2131749677, null), false);
                hq8Var3.b.setText(rf6.M0(2131749676, null));
                hq8Var3.d.setVisibility(8);
                ImageView imageView4 = hq8Var3.c;
                imageView4.setImageResource(2131231924);
                bwe.s(imageView4, i10, wueVar3, mode);
                linearLayout.addView(hq8Var3, g2i.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            k61Var.i(zxa.l2(rf6.M0(2131743301, null)), false, true);
            k61Var.setOnClickListener(new j1(this, (byte) 14));
            return;
        }
        linearLayout.addView(linearLayout2, g2i.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, g2i.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, g2i.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (aa6Var != null) {
            linearLayout.addView(aa6Var, g2i.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ny4 ny4Var2 = this.X1;
        if (ny4Var2 != null && ny4Var2.g(currentTime)) {
            k61Var.i(rf6.M0(2131750220, null), false, true);
        } else {
            k61Var.i(rf6.M0(2131750225, null), false, true);
        }
        ny4 ny4Var3 = this.X1;
        if (ny4Var3 != null && ny4Var3.f != null) {
            boolean g = ny4Var3.g(currentTime);
            ny4 ny4Var4 = this.X1;
            if (g) {
                k61Var.g(rf6.a0(null, null, 2131750215, rf6.c0(ny4Var4.f.start_date - currentTime)), false);
            } else {
                k61Var.g(rf6.a0(null, null, 2131750201, rf6.c0(ny4Var4.f.end_date - currentTime)), false);
            }
        }
        k61Var.setOnClickListener(new q00(this, j, context, wueVar3, k15Var, (byte) 1));
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 12), this.K0);
        this.Y1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    @Override
    public final void dismiss() {
        ry4.c(this.a).n(this.R1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = en2.f(0.1f, ave.u0(ave.c5, this.K0), ave.u0(ave.b5, this.K0));
            if (f != this.Z1) {
                this.Z1 = f;
                o0(f);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void q(ny4 ny4Var) {
        this.X1 = ny4Var;
    }
}
