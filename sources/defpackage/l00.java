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
public final class l00 extends lz0 implements wy4 {
    public final long O1;
    public final f00 P1;
    public final LinearLayout Q1;
    public final g00 R1;
    public final TextView S1;
    public final i00 T1;
    public ty4 U1;
    public lfc V1;
    public int W1;

    public l00(Context context, stb stbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, n05 n05Var, boolean z) {
        super(context, null, false, false, 1, stbVar);
        oc0 oc0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        stb stbVar2;
        na6 na6Var;
        long j2 = starGift.id;
        this.O1 = j2;
        this.A1 = ol.M(6.0f);
        this.q1 = 0.2f;
        o0(lo2.f(0.1f, xtb.v0(xtb.i5, this.H0), xtb.v0(xtb.h5, this.H0)));
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        f00 f00Var = new f00(this, context);
        this.P1 = f00Var;
        linearLayout.addView(f00Var);
        a61 a61Var = new a61(stbVar, context, true);
        a61Var.f();
        FrameLayout.LayoutParams d = tye.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(a61Var, d);
        mc9 mc9Var = this.j1;
        int i3 = this.s0;
        mc9Var.setPadding(i3, 0, i3, ol.M(64.0f));
        this.V1.O(false);
        int i4 = z ? 220 : 208;
        this.U1 = xy4.c(this.a).l(j2, this);
        g00 g00Var = new g00(this, context, stbVar, new e00(this, (byte) 0), new v10((byte) 1), new v10((byte) 1), new v10((byte) 1), new v10((byte) 1), new v10((byte) 1), new v10((byte) 1), i4);
        this.R1 = g00Var;
        g00Var.d(new sza(1, 1));
        g00Var.setPreviewingAttributes(arrayList);
        g00Var.removeView(g00Var.Q);
        f00Var.addView(g00Var, 0, tye.e(-1, i4, 48));
        af0 af0Var = new af0(context);
        af0Var.setRoundRadius(ol.M(45.0f));
        f00Var.addView(af0Var, tye.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = zg7.s1(i6).X1(Long.valueOf(ygc.h(this.a).e()));
            oc0Var = new oc0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = zg7.s1(i6).X1(Long.valueOf(j));
            oc0Var = new oc0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = zg7.s1(i6).M0(Long.valueOf(-j));
            oc0Var = new oc0(M0);
            user = M0;
        }
        af0Var.g(user, oc0Var);
        TextView textView = new TextView(context);
        this.S1 = textView;
        op8.v(textView, 1, 21.0f);
        textView.setText(uh3.s(i5 != 0 ? j : ygc.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, ol.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        f00Var.addView(textView, tye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(pf6.M0(2131749746, null));
            context2 = context;
            r12 = 0;
            stbVar2 = stbVar;
        } else {
            textView2.setText(ol.F2(pf6.M0(2131750302, null), false, ol.M(2.6666667f), ol.M(1.0f)));
            r12 = 0;
            context2 = context;
            stbVar2 = stbVar;
            textView2.setOnClickListener(new yz(context, stbVar, j, starGift, arrayList));
            e5f.b(textView2, 0.02f, 1.5f);
        }
        f00Var.addView(textView2, tye.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        b15 b15Var = new b15(this.a, stbVar2, context2);
        b15Var.d0 = true;
        stb stbVar3 = stbVar2;
        b15Var.h(starGift, true, false, false, false, false);
        b15Var.setImageSize(ol.M(84.0f));
        b15Var.setImageLayer(7);
        b15Var.K.setVisibility(8);
        b15Var.e.g(r12);
        b15Var.setRibbonTextOneOf(this.U1.d.availability_total);
        linearLayout2.addView(b15Var, tye.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231246);
        imageView.setScaleX(-1.0f);
        vub.s(imageView, xtb.m6, stbVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, tye.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        i00 i00Var = new i00(this, context, this.a, stbVar3);
        this.T1 = i00Var;
        i00Var.d.removeView(i00Var.E);
        i00Var.d0 = true;
        i00Var.h(starGift, true, false, false, false, false);
        i00Var.setImageSize(ol.M(100.0f));
        i00Var.setImageLayer(7);
        i00Var.K.setVisibility(8);
        i00Var.e.g(r12);
        i00Var.setRibbonTextOneOf(this.U1.d.availability_total);
        i00Var.setRibbonText(pf6.M0(2131750272, r12));
        linearLayout2.addView(i00Var, tye.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(pf6.M0(2131749769, r12));
        int i7 = xtb.y6;
        vub.X(textView3, i7, stbVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ol.M(14.0f);
        int i9 = xtb.d6;
        int v0 = xtb.v0(i9, stbVar3);
        int i10 = xtb.G6;
        Drawable b0 = xtb.b0(M, lo2.f(0.2f, v0, xtb.v0(i10, stbVar3)));
        frameLayout.setBackground(b0);
        qub o = vub.o(frameLayout, true);
        o.d = b0;
        o.e = r12;
        o.f = r12;
        pub pubVar = new pub();
        o.e = pubVar;
        pubVar.c(i9, i10, 3, 0.2f, stbVar3);
        pubVar.g = vub.t(b0);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(ol.o());
        vub.X(textView4, i10, stbVar3);
        textView4.setText(pf6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = op8.l(frameLayout, textView4, tye.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(ol.o());
        vub.X(l, i10, stbVar3);
        l.setText(pf6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, tye.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View j00Var = new j00(context, i8);
        int M2 = ol.M(14.0f);
        int i11 = xtb.Fi;
        Drawable b02 = xtb.b0(M2, xtb.v0(i11, stbVar3));
        rub M3 = vub.M(i11);
        j00Var.setBackground(b02);
        vub.j(j00Var, b02, M3, null, stbVar3);
        frameLayout.addView(j00Var, tye.e(-1, -1, 119));
        k00 k00Var = new k00(context, i8);
        k00Var.setWillNotDraw(false);
        frameLayout.addView(k00Var, tye.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(ol.o());
        textView5.setTextColor(-1);
        textView5.setText(pf6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        k00Var.addView(textView5, tye.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(ol.o());
        textView6.setTextColor(-1);
        textView6.setText(pf6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        k00Var.addView(textView6, tye.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        ty4 ty4Var = this.U1;
        if (ty4Var == null || ty4Var.f == null) {
            na6Var = null;
        } else {
            na6Var = new na6(context, null);
            na6Var.setTextSize(1, 13.0f);
            na6Var.setGravity(17);
            vub.X(na6Var, i7, stbVar3);
            na6Var.setText(ol.S2(pf6.V(null, null, 2131750311, pf6.E(starGift.availability_total, ','), Integer.valueOf(this.U1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), ol.F2(ol.O2(pf6.M0(2131750310, null), -1, 0, new wz(context, stbVar3, starGift, (byte) 1), null), true, ol.M(2.6666667f), ol.M(1.0f)))));
            vub.G(na6Var, xtb.J6, stbVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(ol.o());
                textView7.setGravity(17);
                textView7.setText(pf6.a0(null, null, 2131749747, starGift.title));
                textView7.setTextSize(1, 20.0f);
                vub.X(textView7, i10, stbVar3);
                linearLayout.addView(textView7, tye.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                jg4.u(14.0f, 2131749745, 1, textView8, null);
                vub.X(textView8, i10, stbVar3);
                linearLayout.addView(textView8, tye.t(-1, -2, 17, 20, 0, 20, 16));
                eq8 eq8Var = new eq8(context, stbVar3);
                eq8Var.a.l(pf6.M0(2131749753, null), false);
                eq8Var.b.setText(pf6.M0(2131749752, null));
                eq8Var.d.setVisibility(8);
                ImageView imageView2 = eq8Var.c;
                imageView2.setImageResource(2131232129);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                vub.s(imageView2, i10, stbVar3, mode);
                linearLayout.addView(eq8Var, tye.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                eq8 eq8Var2 = new eq8(context, stbVar3);
                eq8Var2.a.l(pf6.M0(2131749751, null), false);
                eq8Var2.b.setText(pf6.M0(2131749750, null));
                eq8Var2.d.setVisibility(8);
                ImageView imageView3 = eq8Var2.c;
                imageView3.setImageResource(2131231807);
                vub.s(imageView3, i10, stbVar3, mode);
                linearLayout.addView(eq8Var2, tye.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                eq8 eq8Var3 = new eq8(context, stbVar3);
                eq8Var3.a.l(pf6.M0(2131749749, null), false);
                eq8Var3.b.setText(pf6.M0(2131749748, null));
                eq8Var3.d.setVisibility(8);
                ImageView imageView4 = eq8Var3.c;
                imageView4.setImageResource(2131231918);
                vub.s(imageView4, i10, stbVar3, mode);
                linearLayout.addView(eq8Var3, tye.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            a61Var.i(q0b.f2(pf6.M0(2131743529, null)), false, true);
            a61Var.setOnClickListener(new k1(this, (byte) 12));
            return;
        }
        linearLayout.addView(linearLayout2, tye.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, tye.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, tye.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (na6Var != null) {
            linearLayout.addView(na6Var, tye.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        ty4 ty4Var2 = this.U1;
        if (ty4Var2 != null && ty4Var2.g(currentTime)) {
            a61Var.i(pf6.M0(2131750293, null), false, true);
        } else {
            a61Var.i(pf6.M0(2131750298, null), false, true);
        }
        ty4 ty4Var3 = this.U1;
        if (ty4Var3 != null && ty4Var3.f != null) {
            boolean g = ty4Var3.g(currentTime);
            ty4 ty4Var4 = this.U1;
            if (g) {
                a61Var.g(pf6.a0(null, null, 2131750288, pf6.c0(ty4Var4.f.start_date - currentTime)), false);
            } else {
                a61Var.g(pf6.a0(null, null, 2131750274, pf6.c0(ty4Var4.f.end_date - currentTime)), false);
            }
        }
        a61Var.setOnClickListener(new yz(this, j, context, stbVar3, n05Var, (byte) 1));
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.H0);
        this.V1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    @Override
    public final void dismiss() {
        xy4.c(this.a).n(this.O1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = lo2.f(0.1f, xtb.v0(xtb.i5, this.H0), xtb.v0(xtb.h5, this.H0));
            if (f != this.W1) {
                this.W1 = f;
                o0(f);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void q(ty4 ty4Var) {
        this.U1 = ty4Var;
    }
}
