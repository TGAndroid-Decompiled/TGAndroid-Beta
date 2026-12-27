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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class a20 extends e11 implements g55 {
    public final long R1;
    public final u10 S1;
    public final LinearLayout T1;
    public final v10 U1;
    public final TextView V1;
    public final x10 W1;
    public d55 X1;
    public wde Y1;
    public int Z1;

    public a20(Context context, krd krdVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, d85 d85Var, boolean z) {
        super(context, null, false, false, 1, krdVar);
        je0 je0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        krd krdVar2;
        pj6 pj6Var;
        long j2 = starGift.id;
        this.R1 = j2;
        this.D1 = an.M(6.0f);
        this.t1 = 0.2f;
        p0(gr2.f(0.1f, ord.u0(ord.c5, this.K0), ord.u0(ord.b5, this.K0)));
        D();
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        u10 u10Var = new u10(this, context);
        this.S1 = u10Var;
        linearLayout.addView(u10Var);
        z71 z71Var = new z71(krdVar, context, true);
        z71Var.f();
        FrameLayout.LayoutParams d = tzg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(z71Var, d);
        oo9 oo9Var = this.m1;
        int i3 = this.v0;
        oo9Var.setPadding(i3, 0, i3, an.M(64.0f));
        this.Y1.O(false);
        int i4 = z ? 220 : 208;
        this.X1 = h55.c(this.a).l(j2, this);
        v10 v10Var = new v10(this, context, krdVar, new f00(this, (byte) 3), new o30((byte) 1), new o30((byte) 1), new o30((byte) 1), new o30((byte) 1), new o30((byte) 1), new o30((byte) 1), i4);
        this.U1 = v10Var;
        v10Var.d(new idb(1, 1));
        v10Var.setPreviewingAttributes(arrayList);
        v10Var.removeView(v10Var.U);
        u10Var.addView(v10Var, 0, tzg.e(-1, i4, 48));
        vg0 vg0Var = new vg0(context);
        vg0Var.setRoundRadius(an.M(45.0f));
        u10Var.addView(vg0Var, tzg.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User b2 = kq7.w1(i6).b2(Long.valueOf(mfe.h(this.a).e()));
            je0Var = new je0(0, b2);
            user = b2;
        } else if (i5 > 0) {
            TLRPC.User b22 = kq7.w1(i6).b2(Long.valueOf(j));
            je0Var = new je0(0, b22);
            user = b22;
        } else {
            TLRPC.Chat O0 = kq7.w1(i6).O0(Long.valueOf(-j));
            je0Var = new je0(O0);
            user = O0;
        }
        vg0Var.g(user, je0Var);
        TextView textView = new TextView(context);
        this.V1 = textView;
        g19.w(textView, 1, 21.0f);
        textView.setText(dm3.s(i5 != 0 ? j : mfe.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, an.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        u10Var.addView(textView, tzg.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(qo6.M0(2131749674, null));
            context2 = context;
            r12 = 0;
            krdVar2 = krdVar;
        } else {
            textView2.setText(an.J2(qo6.M0(2131750229, null), false, an.M(2.6666667f), an.M(1.0f)));
            r12 = 0;
            context2 = context;
            krdVar2 = krdVar;
            textView2.setOnClickListener(new o10(context, krdVar, j, starGift, arrayList));
            m6h.b(textView2, 0.02f, 1.5f);
        }
        u10Var.addView(textView2, tzg.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        r85 r85Var = new r85(this.a, krdVar2, context2);
        r85Var.h0 = true;
        krd krdVar3 = krdVar2;
        r85Var.h(starGift, true, false, false, false, false);
        r85Var.setImageSize(an.M(84.0f));
        r85Var.setImageLayer(7);
        r85Var.N.setVisibility(8);
        r85Var.e.g(r12);
        r85Var.setRibbonTextOneOf(this.X1.d.availability_total);
        linearLayout2.addView(r85Var, tzg.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231249);
        imageView.setScaleX(-1.0f);
        qsd.s(imageView, ord.g6, krdVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, tzg.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        x10 x10Var = new x10(this, context, this.a, krdVar3);
        this.W1 = x10Var;
        x10Var.d.removeView(x10Var.H);
        x10Var.h0 = true;
        x10Var.h(starGift, true, false, false, false, false);
        x10Var.setImageSize(an.M(100.0f));
        x10Var.setImageLayer(7);
        x10Var.N.setVisibility(8);
        x10Var.e.g(r12);
        x10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        x10Var.setRibbonText(qo6.M0(2131750199, r12));
        linearLayout2.addView(x10Var, tzg.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(qo6.M0(2131749697, r12));
        int i7 = ord.s6;
        qsd.X(textView3, i7, krdVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = an.M(14.0f);
        int i9 = ord.X5;
        int u0 = ord.u0(i9, krdVar3);
        int i10 = ord.A6;
        Drawable Z = ord.Z(M, gr2.f(0.2f, u0, ord.u0(i10, krdVar3)));
        frameLayout.setBackground(Z);
        lsd o = qsd.o(frameLayout, true);
        o.d = Z;
        o.e = r12;
        o.f = r12;
        ksd ksdVar = new ksd();
        o.e = ksdVar;
        ksdVar.c(i9, i10, 3, 0.2f, krdVar3);
        ksdVar.g = qsd.t(Z);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(an.o());
        qsd.X(textView4, i10, krdVar3);
        textView4.setText(qo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView m = g19.m(frameLayout, textView4, tzg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m.setTextSize(1, 13.0f);
        m.setGravity(21);
        m.setTypeface(an.o());
        qsd.X(m, i10, krdVar3);
        m.setText(qo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(m, tzg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View y10Var = new y10(context, i8);
        int M2 = an.M(14.0f);
        int i11 = ord.xi;
        Drawable Z2 = ord.Z(M2, ord.u0(i11, krdVar3));
        msd M3 = qsd.M(i11);
        y10Var.setBackground(Z2);
        qsd.j(y10Var, Z2, M3, null, krdVar3);
        frameLayout.addView(y10Var, tzg.e(-1, -1, 119));
        z10 z10Var = new z10(context, i8);
        z10Var.setWillNotDraw(false);
        frameLayout.addView(z10Var, tzg.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(an.o());
        textView5.setTextColor(-1);
        textView5.setText(qo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        z10Var.addView(textView5, tzg.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(an.o());
        textView6.setTextColor(-1);
        textView6.setText(qo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        z10Var.addView(textView6, tzg.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        d55 d55Var = this.X1;
        if (d55Var == null || d55Var.f == null) {
            pj6Var = null;
        } else {
            pj6Var = new pj6(context, null);
            pj6Var.setTextSize(1, 13.0f);
            pj6Var.setGravity(17);
            qsd.X(pj6Var, i7, krdVar3);
            pj6Var.setText(an.W2(qo6.V(null, null, 2131750238, qo6.E(starGift.availability_total, ','), Integer.valueOf(this.X1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), an.J2(an.S2(qo6.M0(2131750237, null), -1, 0, new m10(context, krdVar3, starGift, (byte) 1), null), true, an.M(2.6666667f), an.M(1.0f)))));
            qsd.G(pj6Var, ord.D6, krdVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(an.o());
                textView7.setGravity(17);
                textView7.setText(qo6.a0(null, null, 2131749675, starGift.title));
                textView7.setTextSize(1, 20.0f);
                qsd.X(textView7, i10, krdVar3);
                linearLayout.addView(textView7, tzg.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                kl4.u(14.0f, 2131749673, 1, textView8, null);
                qsd.X(textView8, i10, krdVar3);
                linearLayout.addView(textView8, tzg.t(-1, -2, 17, 20, 0, 20, 16));
                x19 x19Var = new x19(context, krdVar3);
                x19Var.a.l(qo6.M0(2131749681, null), false);
                x19Var.b.setText(qo6.M0(2131749680, null));
                x19Var.d.setVisibility(8);
                ImageView imageView2 = x19Var.c;
                imageView2.setImageResource(2131232136);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                qsd.s(imageView2, i10, krdVar3, mode);
                linearLayout.addView(x19Var, tzg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                x19 x19Var2 = new x19(context, krdVar3);
                x19Var2.a.l(qo6.M0(2131749679, null), false);
                x19Var2.b.setText(qo6.M0(2131749678, null));
                x19Var2.d.setVisibility(8);
                ImageView imageView3 = x19Var2.c;
                imageView3.setImageResource(2131231813);
                qsd.s(imageView3, i10, krdVar3, mode);
                linearLayout.addView(x19Var2, tzg.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                x19 x19Var3 = new x19(context, krdVar3);
                x19Var3.a.l(qo6.M0(2131749677, null), false);
                x19Var3.b.setText(qo6.M0(2131749676, null));
                x19Var3.d.setVisibility(8);
                ImageView imageView4 = x19Var3.c;
                imageView4.setImageResource(2131231924);
                qsd.s(imageView4, i10, krdVar3, mode);
                linearLayout.addView(x19Var3, tzg.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            z71Var.i(geb.k2(qo6.M0(2131743337, null)), false, true);
            z71Var.setOnClickListener(new j1(this, (byte) 14));
            return;
        }
        linearLayout.addView(linearLayout2, tzg.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, tzg.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, tzg.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (pj6Var != null) {
            linearLayout.addView(pj6Var, tzg.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        d55 d55Var2 = this.X1;
        if (d55Var2 != null && d55Var2.g(currentTime)) {
            z71Var.i(qo6.M0(2131750220, null), false, true);
        } else {
            z71Var.i(qo6.M0(2131750225, null), false, true);
        }
        d55 d55Var3 = this.X1;
        if (d55Var3 != null && d55Var3.f != null) {
            boolean g = d55Var3.g(currentTime);
            d55 d55Var4 = this.X1;
            if (g) {
                z71Var.g(qo6.a0(null, null, 2131750215, qo6.c0(d55Var4.f.start_date - currentTime)), false);
            } else {
                z71Var.g(qo6.a0(null, null, 2131750201, qo6.c0(d55Var4.f.end_date - currentTime)), false);
            }
        }
        z71Var.setOnClickListener(new o10(this, j, context, krdVar3, d85Var, (byte) 1));
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 12), this.K0);
        this.Y1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return "";
    }

    @Override
    public final void dismiss() {
        h55.c(this.a).n(this.R1, this);
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int f = gr2.f(0.1f, ord.u0(ord.c5, this.K0), ord.u0(ord.b5, this.K0));
            if (f != this.Z1) {
                this.Z1 = f;
                p0(f);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void q(d55 d55Var) {
        this.X1 = d55Var;
    }
}
