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
public final class v00 extends wz0 implements nz4 {
    public final long O1;
    public final p00 P1;
    public final LinearLayout Q1;
    public final q00 R1;
    public final TextView S1;
    public final s00 T1;
    public kz4 U1;
    public rhc V1;
    public int W1;

    public v00(Context context, ewb ewbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, g25 g25Var, boolean z) {
        super(context, null, false, false, 1, ewbVar);
        zc0 zc0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        ewb ewbVar2;
        hc6 hc6Var;
        long j2 = starGift.id;
        this.O1 = j2;
        this.A1 = am.M(6.0f);
        this.q1 = 0.2f;
        o0(vo2.f(0.1f, jwb.w0(jwb.i5, this.H0), jwb.w0(jwb.h5, this.H0)));
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        p00 p00Var = new p00(this, context);
        this.P1 = p00Var;
        linearLayout.addView(p00Var);
        l61 l61Var = new l61(ewbVar, context, true);
        l61Var.f();
        FrameLayout.LayoutParams d = b1f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(l61Var, d);
        ye9 ye9Var = this.j1;
        int i3 = this.s0;
        ye9Var.setPadding(i3, 0, i3, am.M(64.0f));
        this.V1.O(false);
        int i4 = z ? 220 : 208;
        this.U1 = oz4.c(this.a).l(j2, this);
        q00 q00Var = new q00(this, context, ewbVar, new tz(this, (byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), i4);
        this.R1 = q00Var;
        q00Var.d(new e2b(1, 1));
        q00Var.setPreviewingAttributes(arrayList);
        q00Var.removeView(q00Var.R);
        p00Var.addView(q00Var, 0, b1f.e(-1, i4, 48));
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(am.M(45.0f));
        p00Var.addView(lf0Var, b1f.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = li7.s1(i6).X1(Long.valueOf(djc.h(this.a).e()));
            zc0Var = new zc0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = li7.s1(i6).X1(Long.valueOf(j));
            zc0Var = new zc0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = li7.s1(i6).M0(Long.valueOf(-j));
            zc0Var = new zc0(M0);
            user = M0;
        }
        lf0Var.g(user, zc0Var);
        TextView textView = new TextView(context);
        this.S1 = textView;
        zr8.v(textView, 1, 21.0f);
        textView.setText(fi3.s(i5 != 0 ? j : djc.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, am.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        p00Var.addView(textView, b1f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(jh6.M0(2131749749, null));
            context2 = context;
            r12 = 0;
            ewbVar2 = ewbVar;
        } else {
            textView2.setText(am.H2(jh6.M0(2131750304, null), false, am.M(2.6666667f), am.M(1.0f)));
            r12 = 0;
            context2 = context;
            ewbVar2 = ewbVar;
            textView2.setOnClickListener(new j00(context, ewbVar, j, starGift, arrayList));
            n7f.b(textView2, 0.02f, 1.5f);
        }
        p00Var.addView(textView2, b1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        u25 u25Var = new u25(this.a, ewbVar2, context2);
        u25Var.e0 = true;
        ewb ewbVar3 = ewbVar2;
        u25Var.h(starGift, true, false, false, false, false);
        u25Var.setImageSize(am.M(84.0f));
        u25Var.setImageLayer(7);
        u25Var.K.setVisibility(8);
        u25Var.e.h(r12);
        u25Var.setRibbonTextOneOf(this.U1.d.availability_total);
        linearLayout2.addView(u25Var, b1f.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231246);
        imageView.setScaleX(-1.0f);
        hxb.s(imageView, jwb.m6, ewbVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, b1f.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        s00 s00Var = new s00(this, context, this.a, ewbVar3);
        this.T1 = s00Var;
        s00Var.d.removeView(s00Var.E);
        s00Var.e0 = true;
        s00Var.h(starGift, true, false, false, false, false);
        s00Var.setImageSize(am.M(100.0f));
        s00Var.setImageLayer(7);
        s00Var.K.setVisibility(8);
        s00Var.e.h(r12);
        s00Var.setRibbonTextOneOf(this.U1.d.availability_total);
        s00Var.setRibbonText(jh6.M0(2131750274, r12));
        linearLayout2.addView(s00Var, b1f.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(jh6.M0(2131749772, r12));
        int i7 = jwb.y6;
        hxb.X(textView3, i7, ewbVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = am.M(14.0f);
        int i9 = jwb.d6;
        int w0 = jwb.w0(i9, ewbVar3);
        int i10 = jwb.G6;
        Drawable b0 = jwb.b0(M, vo2.f(0.2f, w0, jwb.w0(i10, ewbVar3)));
        frameLayout.setBackground(b0);
        cxb o = hxb.o(frameLayout, true);
        o.d = b0;
        o.e = r12;
        o.f = r12;
        bxb bxbVar = new bxb();
        o.e = bxbVar;
        bxbVar.c(i9, i10, 3, 0.2f, ewbVar3);
        bxbVar.g = hxb.t(b0);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(am.o());
        hxb.X(textView4, i10, ewbVar3);
        textView4.setText(jh6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = zr8.l(frameLayout, textView4, b1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(am.o());
        hxb.X(l, i10, ewbVar3);
        l.setText(jh6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, b1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View t00Var = new t00(context, i8);
        int M2 = am.M(14.0f);
        int i11 = jwb.Di;
        Drawable b02 = jwb.b0(M2, jwb.w0(i11, ewbVar3));
        dxb M3 = hxb.M(i11);
        t00Var.setBackground(b02);
        hxb.j(t00Var, b02, M3, null, ewbVar3);
        frameLayout.addView(t00Var, b1f.e(-1, -1, 119));
        u00 u00Var = new u00(context, i8);
        u00Var.setWillNotDraw(false);
        frameLayout.addView(u00Var, b1f.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(am.o());
        textView5.setTextColor(-1);
        textView5.setText(jh6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        u00Var.addView(textView5, b1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(am.o());
        textView6.setTextColor(-1);
        textView6.setText(jh6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        u00Var.addView(textView6, b1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        kz4 kz4Var = this.U1;
        if (kz4Var == null || kz4Var.f == null) {
            hc6Var = null;
        } else {
            hc6Var = new hc6(context, null);
            hc6Var.setTextSize(1, 13.0f);
            hc6Var.setGravity(17);
            hxb.X(hc6Var, i7, ewbVar3);
            hc6Var.setText(am.U2(jh6.V(null, null, 2131750313, jh6.E(starGift.availability_total, ','), Integer.valueOf(this.U1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), am.H2(am.Q2(jh6.M0(2131750312, null), -1, 0, new h00(context, ewbVar3, starGift, (byte) 1), null), true, am.M(2.6666667f), am.M(1.0f)))));
            hxb.G(hc6Var, jwb.J6, ewbVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(am.o());
                textView7.setGravity(17);
                textView7.setText(jh6.a0(null, null, 2131749750, starGift.title));
                textView7.setTextSize(1, 20.0f);
                hxb.X(textView7, i10, ewbVar3);
                linearLayout.addView(textView7, b1f.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                ah4.u(14.0f, 2131749748, 1, textView8, null);
                hxb.X(textView8, i10, ewbVar3);
                linearLayout.addView(textView8, b1f.t(-1, -2, 17, 20, 0, 20, 16));
                ps8 ps8Var = new ps8(context, ewbVar3);
                ps8Var.a.l(jh6.M0(2131749756, null), false);
                ps8Var.b.setText(jh6.M0(2131749755, null));
                ps8Var.d.setVisibility(8);
                ImageView imageView2 = ps8Var.c;
                imageView2.setImageResource(2131232131);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                hxb.s(imageView2, i10, ewbVar3, mode);
                linearLayout.addView(ps8Var, b1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                ps8 ps8Var2 = new ps8(context, ewbVar3);
                ps8Var2.a.l(jh6.M0(2131749754, null), false);
                ps8Var2.b.setText(jh6.M0(2131749753, null));
                ps8Var2.d.setVisibility(8);
                ImageView imageView3 = ps8Var2.c;
                imageView3.setImageResource(2131231808);
                hxb.s(imageView3, i10, ewbVar3, mode);
                linearLayout.addView(ps8Var2, b1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                ps8 ps8Var3 = new ps8(context, ewbVar3);
                ps8Var3.a.l(jh6.M0(2131749752, null), false);
                ps8Var3.b.setText(jh6.M0(2131749751, null));
                ps8Var3.d.setVisibility(8);
                ImageView imageView4 = ps8Var3.c;
                imageView4.setImageResource(2131231919);
                hxb.s(imageView4, i10, ewbVar3, mode);
                linearLayout.addView(ps8Var3, b1f.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            l61Var.i(d3b.h2(jh6.M0(2131743462, null)), false, true);
            l61Var.setOnClickListener(new k1(this, (byte) 13));
            return;
        }
        linearLayout.addView(linearLayout2, b1f.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, b1f.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, b1f.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (hc6Var != null) {
            linearLayout.addView(hc6Var, b1f.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        kz4 kz4Var2 = this.U1;
        if (kz4Var2 != null && kz4Var2.g(currentTime)) {
            l61Var.i(jh6.M0(2131750295, null), false, true);
        } else {
            l61Var.i(jh6.M0(2131750300, null), false, true);
        }
        kz4 kz4Var3 = this.U1;
        if (kz4Var3 != null && kz4Var3.f != null) {
            boolean g = kz4Var3.g(currentTime);
            kz4 kz4Var4 = this.U1;
            if (g) {
                l61Var.g(jh6.a0(null, null, 2131750290, jh6.c0(kz4Var4.f.start_date - currentTime)), false);
            } else {
                l61Var.g(jh6.a0(null, null, 2131750276, jh6.c0(kz4Var4.f.end_date - currentTime)), false);
            }
        }
        l61Var.setOnClickListener(new j00(this, j, context, ewbVar3, g25Var, (byte) 1));
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.H0);
        this.V1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    @Override
    public final void dismiss() {
        oz4.c(this.a).n(this.O1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = vo2.f(0.1f, jwb.w0(jwb.i5, this.H0), jwb.w0(jwb.h5, this.H0));
            if (f != this.W1) {
                this.W1 = f;
                o0(f);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void r(kz4 kz4Var) {
        this.U1 = kz4Var;
    }
}
