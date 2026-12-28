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
public final class l10 extends d01 implements f15 {
    public final long R1;
    public final f10 S1;
    public final LinearLayout T1;
    public final g10 U1;
    public final TextView V1;
    public final i10 W1;
    public c15 X1;
    public o4f Y1;
    public int Z1;

    public l10(Context context, wie wieVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, b45 b45Var, boolean z) {
        super(context, null, false, false, 1, wieVar);
        int i;
        sd0 sd0Var;
        qzc qzcVar;
        long e;
        ?? r12;
        Context context2;
        wie wieVar2;
        kd6 kd6Var;
        long j2 = starGift.id;
        this.R1 = j2;
        this.D1 = nm.M(6.0f);
        this.t1 = 0.2f;
        p0(ro2.f(0.1f, aje.u0(aje.c5, this.K0), aje.u0(aje.b5, this.K0)));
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
        v61 v61Var = new v61(wieVar, context, true);
        v61Var.f();
        FrameLayout.LayoutParams d = nqh.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i2 = d.leftMargin;
        int i3 = this.v0;
        d.leftMargin = i2 + i3;
        d.rightMargin += i3;
        this.b.addView(v61Var, d);
        kf9 kf9Var = this.m1;
        int i4 = this.v0;
        kf9Var.setPadding(i4, 0, i4, nm.M(64.0f));
        this.Y1.O(false);
        if (z) {
            i = 220;
        } else {
            i = 208;
        }
        int i5 = i;
        this.X1 = g15.c(this.a).l(j2, this);
        g10 g10Var = new g10(this, context, wieVar, new qz(this, (byte) 3), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), i5);
        this.U1 = g10Var;
        g10Var.d(new e2b(1, 1));
        g10Var.setPreviewingAttributes(arrayList);
        g10Var.removeView(g10Var.U);
        f10Var.addView(g10Var, 0, nqh.e(-1, i5, 48));
        cg0 cg0Var = new cg0(context);
        cg0Var.setRoundRadius(nm.M(45.0f));
        f10Var.addView(cg0Var, nqh.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i6 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i7 = this.a;
        if (i6 == 0) {
            qzc b2 = gj7.w1(i7).b2(Long.valueOf(b6f.h(this.a).e()));
            sd0Var = new sd0(0, b2);
            qzcVar = b2;
        } else if (i6 > 0) {
            qzc b22 = gj7.w1(i7).b2(Long.valueOf(j));
            sd0Var = new sd0(0, b22);
            qzcVar = b22;
        } else {
            tub O0 = gj7.w1(i7).O0(Long.valueOf(-j));
            sd0Var = new sd0(O0);
            qzcVar = O0;
        }
        cg0Var.g(qzcVar, sd0Var);
        TextView textView = new TextView(context);
        this.V1 = textView;
        vs8.w(textView, 1, 21.0f);
        if (i6 != 0) {
            e = j;
        } else {
            e = b6f.h(this.a).e();
        }
        textView.setText(fj3.s(e));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, nm.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        f10Var.addView(textView, nqh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(ki6.M0(2131749674, null));
            context2 = context;
            r12 = 0;
            wieVar2 = wieVar;
        } else {
            textView2.setText(nm.J2(ki6.M0(2131750229, null), false, nm.M(2.6666667f), nm.M(1.0f)));
            r12 = 0;
            context2 = context;
            wieVar2 = wieVar;
            textView2.setOnClickListener(new z00(context, wieVar, j, starGift, arrayList));
            cxh.b(textView2, 0.02f, 1.5f);
        }
        f10Var.addView(textView2, nqh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        p45 p45Var = new p45(this.a, wieVar2, context2);
        p45Var.h0 = true;
        wie wieVar3 = wieVar2;
        p45Var.h(starGift, true, false, false, false, false);
        p45Var.setImageSize(nm.M(84.0f));
        p45Var.setImageLayer(7);
        p45Var.N.setVisibility(8);
        p45Var.e.g(r12);
        p45Var.setRibbonTextOneOf(this.X1.d.availability_total);
        linearLayout2.addView(p45Var, nqh.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231249);
        imageView.setScaleX(-1.0f);
        cke.s(imageView, aje.g6, wieVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, nqh.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        i10 i10Var = new i10(this, context, this.a, wieVar3);
        this.W1 = i10Var;
        i10Var.d.removeView(i10Var.H);
        i10Var.h0 = true;
        i10Var.h(starGift, true, false, false, false, false);
        i10Var.setImageSize(nm.M(100.0f));
        i10Var.setImageLayer(7);
        i10Var.N.setVisibility(8);
        i10Var.e.g(r12);
        i10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        i10Var.setRibbonText(ki6.M0(2131750199, r12));
        linearLayout2.addView(i10Var, nqh.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(ki6.M0(2131749697, r12));
        int i8 = aje.s6;
        cke.X(textView3, i8, wieVar3);
        float i9 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(14.0f);
        int i10 = aje.X5;
        int u0 = aje.u0(i10, wieVar3);
        int i11 = aje.A6;
        Drawable Z = aje.Z(M, ro2.f(0.2f, u0, aje.u0(i11, wieVar3)));
        frameLayout.setBackground(Z);
        xje o = cke.o(frameLayout, true);
        o.d = Z;
        o.e = r12;
        o.f = r12;
        wje wjeVar = new wje();
        o.e = wjeVar;
        wjeVar.c(i10, i11, 3, 0.2f, wieVar3);
        wjeVar.g = cke.t(Z);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(nm.o());
        cke.X(textView4, i11, wieVar3);
        textView4.setText(ki6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView m = vs8.m(frameLayout, textView4, nqh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m.setTextSize(1, 13.0f);
        m.setGravity(21);
        m.setTypeface(nm.o());
        cke.X(m, i11, wieVar3);
        m.setText(ki6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(m, nqh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View j10Var = new j10(context, i9);
        int M2 = nm.M(14.0f);
        int i12 = aje.xi;
        Drawable Z2 = aje.Z(M2, aje.u0(i12, wieVar3));
        yje M3 = cke.M(i12);
        j10Var.setBackground(Z2);
        cke.j(j10Var, Z2, M3, null, wieVar3);
        frameLayout.addView(j10Var, nqh.e(-1, -1, 119));
        k10 k10Var = new k10(context, i9);
        k10Var.setWillNotDraw(false);
        frameLayout.addView(k10Var, nqh.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(nm.o());
        textView5.setTextColor(-1);
        textView5.setText(ki6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        k10Var.addView(textView5, nqh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(nm.o());
        textView6.setTextColor(-1);
        textView6.setText(ki6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        k10Var.addView(textView6, nqh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        c15 c15Var = this.X1;
        if (c15Var != null && c15Var.f != null) {
            kd6Var = new kd6(context, null);
            kd6Var.setTextSize(1, 13.0f);
            kd6Var.setGravity(17);
            cke.X(kd6Var, i8, wieVar3);
            kd6Var.setText(nm.W2(ki6.V(null, null, 2131750238, ki6.E(starGift.availability_total, ','), Integer.valueOf(this.X1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), nm.J2(nm.S2(ki6.M0(2131750237, null), -1, 0, new x00(context, wieVar3, starGift, (byte) 1), null), true, nm.M(2.6666667f), nm.M(1.0f)))));
            cke.G(kd6Var, aje.D6, wieVar3);
        } else {
            kd6Var = null;
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(nm.o());
                textView7.setGravity(17);
                textView7.setText(ki6.a0(null, null, 2131749675, starGift.title));
                textView7.setTextSize(1, 20.0f);
                cke.X(textView7, i11, wieVar3);
                linearLayout.addView(textView7, nqh.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                rh4.u(14.0f, 2131749673, 1, textView8, null);
                cke.X(textView8, i11, wieVar3);
                linearLayout.addView(textView8, nqh.t(-1, -2, 17, 20, 0, 20, 16));
                mt8 mt8Var = new mt8(context, wieVar3);
                mt8Var.a.l(ki6.M0(2131749681, null), false);
                mt8Var.b.setText(ki6.M0(2131749680, null));
                mt8Var.d.setVisibility(8);
                ImageView imageView2 = mt8Var.c;
                imageView2.setImageResource(2131232136);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                cke.s(imageView2, i11, wieVar3, mode);
                linearLayout.addView(mt8Var, nqh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                mt8 mt8Var2 = new mt8(context, wieVar3);
                mt8Var2.a.l(ki6.M0(2131749679, null), false);
                mt8Var2.b.setText(ki6.M0(2131749678, null));
                mt8Var2.d.setVisibility(8);
                ImageView imageView3 = mt8Var2.c;
                imageView3.setImageResource(2131231813);
                cke.s(imageView3, i11, wieVar3, mode);
                linearLayout.addView(mt8Var2, nqh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                mt8 mt8Var3 = new mt8(context, wieVar3);
                mt8Var3.a.l(ki6.M0(2131749677, null), false);
                mt8Var3.b.setText(ki6.M0(2131749676, null));
                mt8Var3.d.setVisibility(8);
                ImageView imageView4 = mt8Var3.c;
                imageView4.setImageResource(2131231924);
                cke.s(imageView4, i11, wieVar3, mode);
                linearLayout.addView(mt8Var3, nqh.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            v61Var.i(c3b.k2(ki6.M0(2131743337, null)), false, true);
            v61Var.setOnClickListener(new j1(this, (byte) 14));
            return;
        }
        linearLayout.addView(linearLayout2, nqh.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, nqh.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, nqh.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (kd6Var != null) {
            linearLayout.addView(kd6Var, nqh.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        c15 c15Var2 = this.X1;
        if (c15Var2 != null && c15Var2.g(currentTime)) {
            v61Var.i(ki6.M0(2131750220, null), false, true);
        } else {
            v61Var.i(ki6.M0(2131750225, null), false, true);
        }
        c15 c15Var3 = this.X1;
        if (c15Var3 != null && c15Var3.f != null) {
            boolean g = c15Var3.g(currentTime);
            c15 c15Var4 = this.X1;
            if (g) {
                v61Var.g(ki6.a0(null, null, 2131750215, ki6.c0(c15Var4.f.start_date - currentTime)), false);
            } else {
                v61Var.g(ki6.a0(null, null, 2131750201, ki6.c0(c15Var4.f.end_date - currentTime)), false);
            }
        }
        v61Var.setOnClickListener(new z00(this, j, context, wieVar3, b45Var, (byte) 1));
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 12), this.K0);
        this.Y1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return "";
    }

    @Override
    public final void dismiss() {
        g15.c(this.a).n(this.R1, this);
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int f = ro2.f(0.1f, aje.u0(aje.c5, this.K0), aje.u0(aje.b5, this.K0));
            if (f != this.Z1) {
                this.Z1 = f;
                p0(f);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void q(c15 c15Var) {
        this.X1 = c15Var;
    }
}
