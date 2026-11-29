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
public final class m00 extends nz0 implements fx4 {
    public final long S1;
    public final g00 T1;
    public final LinearLayout U1;
    public final h00 V1;
    public final TextView W1;
    public final j00 X1;
    public cx4 Y1;
    public ncc Z1;
    public int a2;

    public m00(Context context, wqb wqbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, xy4 xy4Var, boolean z) {
        super(context, null, false, false, 1, wqbVar);
        rc0 rc0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        wqb wqbVar2;
        n86 n86Var;
        long j2 = starGift.id;
        this.S1 = j2;
        this.E1 = hm.L(6.0f);
        this.u1 = 0.2f;
        t0(co2.f(0.1f, brb.v0(brb.i5, this.J0), brb.v0(brb.h5, this.J0)));
        J();
        LinearLayout linearLayout = new LinearLayout(context);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        g00 g00Var = new g00(this, context);
        this.T1 = g00Var;
        linearLayout.addView(g00Var);
        c61 c61Var = new c61(wqbVar, context, true);
        c61Var.f();
        FrameLayout.LayoutParams d = dve.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.u0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(c61Var, d);
        u99 u99Var = this.n1;
        int i3 = this.u0;
        u99Var.setPadding(i3, 0, i3, hm.L(64.0f));
        this.Z1.O(false);
        int i4 = z ? 220 : 208;
        this.Y1 = gx4.c(this.a).l(j2, this);
        h00 h00Var = new h00(this, context, wqbVar, new f00(this, (byte) 0), new x10((byte) 1), new x10((byte) 1), new x10((byte) 1), new x10((byte) 1), new x10((byte) 1), new x10((byte) 1), i4);
        this.V1 = h00Var;
        h00Var.d(new uwa(1, 1));
        h00Var.setPreviewingAttributes(arrayList);
        h00Var.removeView(h00Var.Q);
        g00Var.addView(h00Var, 0, dve.e(-1, i4, 48));
        df0 df0Var = new df0(context);
        df0Var.setRoundRadius(hm.L(45.0f));
        g00Var.addView(df0Var, dve.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User Y1 = ye7.t1(i6).Y1(Long.valueOf(aec.h(this.a).e()));
            rc0Var = new rc0(0, Y1);
            user = Y1;
        } else if (i5 > 0) {
            TLRPC.User Y12 = ye7.t1(i6).Y1(Long.valueOf(j));
            rc0Var = new rc0(0, Y12);
            user = Y12;
        } else {
            TLRPC.Chat N0 = ye7.t1(i6).N0(Long.valueOf(-j));
            rc0Var = new rc0(N0);
            user = N0;
        }
        df0Var.g(user, rc0Var);
        TextView textView = new TextView(context);
        this.W1 = textView;
        um8.v(textView, 1, 21.0f);
        textView.setText(fh3.s(i5 != 0 ? j : aec.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, hm.L(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        g00Var.addView(textView, dve.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(nd6.M0(2131749722, null));
            context2 = context;
            r12 = 0;
            wqbVar2 = wqbVar;
        } else {
            textView2.setText(hm.E2(nd6.M0(2131750278, null), false, hm.L(2.6666667f), hm.L(1.0f)));
            r12 = 0;
            context2 = context;
            wqbVar2 = wqbVar;
            textView2.setOnClickListener(new zz(context, wqbVar, j, starGift, arrayList));
            s1f.b(textView2, 0.02f, 1.5f);
        }
        g00Var.addView(textView2, dve.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        lz4 lz4Var = new lz4(this.a, wqbVar2, context2);
        lz4Var.d0 = true;
        wqb wqbVar3 = wqbVar2;
        lz4Var.h(starGift, true, false, false, false, false);
        lz4Var.setImageSize(hm.L(84.0f));
        lz4Var.setImageLayer(7);
        lz4Var.K.setVisibility(8);
        lz4Var.e.g(r12);
        lz4Var.setRibbonTextOneOf(this.Y1.d.availability_total);
        linearLayout2.addView(lz4Var, dve.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231244);
        imageView.setScaleX(-1.0f);
        asb.s(imageView, brb.m6, wqbVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, dve.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        j00 j00Var = new j00(this, context, this.a, wqbVar3);
        this.X1 = j00Var;
        j00Var.d.removeView(j00Var.E);
        j00Var.d0 = true;
        j00Var.h(starGift, true, false, false, false, false);
        j00Var.setImageSize(hm.L(100.0f));
        j00Var.setImageLayer(7);
        j00Var.K.setVisibility(8);
        j00Var.e.g(r12);
        j00Var.setRibbonTextOneOf(this.Y1.d.availability_total);
        j00Var.setRibbonText(nd6.M0(2131750248, r12));
        linearLayout2.addView(j00Var, dve.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(nd6.M0(2131749745, r12));
        int i7 = brb.y6;
        asb.X(textView3, i7, wqbVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int L = hm.L(14.0f);
        int i9 = brb.d6;
        int v0 = brb.v0(i9, wqbVar3);
        int i10 = brb.G6;
        Drawable b0 = brb.b0(L, co2.f(0.2f, v0, brb.v0(i10, wqbVar3)));
        frameLayout.setBackground(b0);
        vrb o = asb.o(frameLayout, true);
        o.d = b0;
        o.e = r12;
        o.f = r12;
        urb urbVar = new urb();
        o.e = urbVar;
        urbVar.c(i9, i10, 3, 0.2f, wqbVar3);
        urbVar.g = asb.t(b0);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(hm.o());
        asb.X(textView4, i10, wqbVar3);
        textView4.setText(nd6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = um8.l(frameLayout, textView4, dve.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(hm.o());
        asb.X(l, i10, wqbVar3);
        l.setText(nd6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, dve.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View k00Var = new k00(context, i8);
        int L2 = hm.L(14.0f);
        int i11 = brb.Fi;
        Drawable b02 = brb.b0(L2, brb.v0(i11, wqbVar3));
        wrb M = asb.M(i11);
        k00Var.setBackground(b02);
        asb.j(k00Var, b02, M, null, wqbVar3);
        frameLayout.addView(k00Var, dve.e(-1, -1, 119));
        l00 l00Var = new l00(context, i8);
        l00Var.setWillNotDraw(false);
        frameLayout.addView(l00Var, dve.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(hm.o());
        textView5.setTextColor(-1);
        textView5.setText(nd6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        l00Var.addView(textView5, dve.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(hm.o());
        textView6.setTextColor(-1);
        textView6.setText(nd6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        l00Var.addView(textView6, dve.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        cx4 cx4Var = this.Y1;
        if (cx4Var == null || cx4Var.f == null) {
            n86Var = null;
        } else {
            n86Var = new n86(context, null);
            n86Var.setTextSize(1, 13.0f);
            n86Var.setGravity(17);
            asb.X(n86Var, i7, wqbVar3);
            n86Var.setText(hm.R2(nd6.V(null, null, 2131750287, nd6.E(starGift.availability_total, ','), Integer.valueOf(this.Y1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), hm.E2(hm.N2(nd6.M0(2131750286, null), -1, 0, new xz(context, wqbVar3, starGift, (byte) 1), null), true, hm.L(2.6666667f), hm.L(1.0f)))));
            asb.G(n86Var, brb.J6, wqbVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(hm.o());
                textView7.setGravity(17);
                textView7.setText(nd6.a0(null, null, 2131749723, starGift.title));
                textView7.setTextSize(1, 20.0f);
                asb.X(textView7, i10, wqbVar3);
                linearLayout.addView(textView7, dve.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                te4.u(14.0f, 2131749721, 1, textView8, null);
                asb.X(textView8, i10, wqbVar3);
                linearLayout.addView(textView8, dve.t(-1, -2, 17, 20, 0, 20, 16));
                kn8 kn8Var = new kn8(context, wqbVar3);
                kn8Var.a.l(nd6.M0(2131749729, null), false);
                kn8Var.b.setText(nd6.M0(2131749728, null));
                kn8Var.d.setVisibility(8);
                ImageView imageView2 = kn8Var.c;
                imageView2.setImageResource(2131232127);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                asb.s(imageView2, i10, wqbVar3, mode);
                linearLayout.addView(kn8Var, dve.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                kn8 kn8Var2 = new kn8(context, wqbVar3);
                kn8Var2.a.l(nd6.M0(2131749727, null), false);
                kn8Var2.b.setText(nd6.M0(2131749726, null));
                kn8Var2.d.setVisibility(8);
                ImageView imageView3 = kn8Var2.c;
                imageView3.setImageResource(2131231805);
                asb.s(imageView3, i10, wqbVar3, mode);
                linearLayout.addView(kn8Var2, dve.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                kn8 kn8Var3 = new kn8(context, wqbVar3);
                kn8Var3.a.l(nd6.M0(2131749725, null), false);
                kn8Var3.b.setText(nd6.M0(2131749724, null));
                kn8Var3.d.setVisibility(8);
                ImageView imageView4 = kn8Var3.c;
                imageView4.setImageResource(2131231916);
                asb.s(imageView4, i10, wqbVar3, mode);
                linearLayout.addView(kn8Var3, dve.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            c61Var.i(sxa.l2(nd6.M0(2131743511, null)), false, true);
            c61Var.setOnClickListener(new k1(this, (byte) 13));
            return;
        }
        linearLayout.addView(linearLayout2, dve.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, dve.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, dve.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (n86Var != null) {
            linearLayout.addView(n86Var, dve.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        cx4 cx4Var2 = this.Y1;
        if (cx4Var2 != null && cx4Var2.g(currentTime)) {
            c61Var.i(nd6.M0(2131750269, null), false, true);
        } else {
            c61Var.i(nd6.M0(2131750274, null), false, true);
        }
        cx4 cx4Var3 = this.Y1;
        if (cx4Var3 != null && cx4Var3.f != null) {
            boolean g = cx4Var3.g(currentTime);
            cx4 cx4Var4 = this.Y1;
            if (g) {
                c61Var.g(nd6.a0(null, null, 2131750264, nd6.c0(cx4Var4.f.start_date - currentTime)), false);
            } else {
                c61Var.g(nd6.a0(null, null, 2131750250, nd6.c0(cx4Var4.f.end_date - currentTime)), false);
            }
        }
        c61Var.setOnClickListener(new zz(this, j, context, wqbVar3, xy4Var, (byte) 1));
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.J0);
        this.Z1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return "";
    }

    @Override
    public final void dismiss() {
        gx4.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override
    public final void q(cx4 cx4Var) {
        this.Y1 = cx4Var;
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            int f = co2.f(0.1f, brb.v0(brb.i5, this.J0), brb.v0(brb.h5, this.J0));
            if (f != this.a2) {
                this.a2 = f;
                t0(f);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
