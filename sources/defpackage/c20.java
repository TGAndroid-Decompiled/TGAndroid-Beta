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
public final class c20 extends j11 implements j55 {
    public final long R1;
    public final w10 S1;
    public final LinearLayout T1;
    public final x10 U1;
    public final TextView V1;
    public final z10 W1;
    public g55 X1;
    public jtc Y1;
    public int Z1;

    public c20(Context context, z6c z6cVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, g85 g85Var, boolean z) {
        super(context, null, false, false, 1, z6cVar);
        le0 le0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        z6c z6cVar2;
        tj6 tj6Var;
        long j2 = starGift.id;
        this.R1 = j2;
        this.D1 = cn.M(6.0f);
        this.t1 = 0.2f;
        o0(mr2.f(0.1f, d7c.u0(d7c.c5, this.K0), d7c.u0(d7c.b5, this.K0)));
        E();
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        w10 w10Var = new w10(this, context);
        this.S1 = w10Var;
        linearLayout.addView(w10Var);
        d81 d81Var = new d81(z6cVar, context, true);
        d81Var.f();
        FrameLayout.LayoutParams d = eff.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(d81Var, d);
        un9 un9Var = this.m1;
        int i3 = this.v0;
        un9Var.setPadding(i3, 0, i3, cn.M(64.0f));
        this.Y1.O(false);
        int i4 = z ? 220 : 208;
        this.X1 = k55.c(this.a).l(j2, this);
        x10 x10Var = new x10(this, context, z6cVar, new h00(this, (byte) 3), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), i4);
        this.U1 = x10Var;
        x10Var.d(new pcb(1, 1));
        x10Var.setPreviewingAttributes(arrayList);
        x10Var.removeView(x10Var.U);
        w10Var.addView(x10Var, 0, eff.e(-1, i4, 48));
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(45.0f));
        w10Var.addView(yg0Var, eff.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User b2 = cq7.w1(i6).b2(Long.valueOf(yuc.h(this.a).e()));
            le0Var = new le0(0, b2);
            user = b2;
        } else if (i5 > 0) {
            TLRPC.User b22 = cq7.w1(i6).b2(Long.valueOf(j));
            le0Var = new le0(0, b22);
            user = b22;
        } else {
            TLRPC.Chat O0 = cq7.w1(i6).O0(Long.valueOf(-j));
            le0Var = new le0(O0);
            user = O0;
        }
        yg0Var.g(user, le0Var);
        TextView textView = new TextView(context);
        this.V1 = textView;
        k09.w(textView, 1, 21.0f);
        textView.setText(im3.s(i5 != 0 ? j : yuc.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, cn.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        w10Var.addView(textView, eff.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(uo6.M0(2131749674, null));
            context2 = context;
            r12 = 0;
            z6cVar2 = z6cVar;
        } else {
            textView2.setText(cn.I2(uo6.M0(2131750229, null), false, cn.M(2.6666667f), cn.M(1.0f)));
            r12 = 0;
            context2 = context;
            z6cVar2 = z6cVar;
            textView2.setOnClickListener(new q10(context, z6cVar, j, starGift, arrayList));
            slf.b(textView2, 0.02f, 1.5f);
        }
        w10Var.addView(textView2, eff.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        u85 u85Var = new u85(this.a, z6cVar2, context2);
        u85Var.h0 = true;
        z6c z6cVar3 = z6cVar2;
        u85Var.h(starGift, true, false, false, false, false);
        u85Var.setImageSize(cn.M(84.0f));
        u85Var.setImageLayer(7);
        u85Var.N.setVisibility(8);
        u85Var.e.g(r12);
        u85Var.setRibbonTextOneOf(this.X1.d.availability_total);
        linearLayout2.addView(u85Var, eff.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231249);
        imageView.setScaleX(-1.0f);
        f8c.s(imageView, d7c.g6, z6cVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, eff.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        z10 z10Var = new z10(this, context, this.a, z6cVar3);
        this.W1 = z10Var;
        z10Var.d.removeView(z10Var.H);
        z10Var.h0 = true;
        z10Var.h(starGift, true, false, false, false, false);
        z10Var.setImageSize(cn.M(100.0f));
        z10Var.setImageLayer(7);
        z10Var.N.setVisibility(8);
        z10Var.e.g(r12);
        z10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        z10Var.setRibbonText(uo6.M0(2131750199, r12));
        linearLayout2.addView(z10Var, eff.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(uo6.M0(2131749697, r12));
        int i7 = d7c.s6;
        f8c.X(textView3, i7, z6cVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(14.0f);
        int i9 = d7c.X5;
        int u0 = d7c.u0(i9, z6cVar3);
        int i10 = d7c.A6;
        Drawable Z = d7c.Z(M, mr2.f(0.2f, u0, d7c.u0(i10, z6cVar3)));
        frameLayout.setBackground(Z);
        a8c o = f8c.o(frameLayout, true);
        o.d = Z;
        o.e = r12;
        o.f = r12;
        z7c z7cVar = new z7c();
        o.e = z7cVar;
        z7cVar.c(i9, i10, 3, 0.2f, z6cVar3);
        z7cVar.g = f8c.t(Z);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(cn.o());
        f8c.X(textView4, i10, z6cVar3);
        textView4.setText(uo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView m = k09.m(frameLayout, textView4, eff.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m.setTextSize(1, 13.0f);
        m.setGravity(21);
        m.setTypeface(cn.o());
        f8c.X(m, i10, z6cVar3);
        m.setText(uo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(m, eff.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View a20Var = new a20(context, i8);
        int M2 = cn.M(14.0f);
        int i11 = d7c.xi;
        Drawable Z2 = d7c.Z(M2, d7c.u0(i11, z6cVar3));
        b8c M3 = f8c.M(i11);
        a20Var.setBackground(Z2);
        f8c.j(a20Var, Z2, M3, null, z6cVar3);
        frameLayout.addView(a20Var, eff.e(-1, -1, 119));
        b20 b20Var = new b20(context, i8);
        b20Var.setWillNotDraw(false);
        frameLayout.addView(b20Var, eff.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(cn.o());
        textView5.setTextColor(-1);
        textView5.setText(uo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        b20Var.addView(textView5, eff.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(cn.o());
        textView6.setTextColor(-1);
        textView6.setText(uo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        b20Var.addView(textView6, eff.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        g55 g55Var = this.X1;
        if (g55Var == null || g55Var.f == null) {
            tj6Var = null;
        } else {
            tj6Var = new tj6(context, null);
            tj6Var.setTextSize(1, 13.0f);
            tj6Var.setGravity(17);
            f8c.X(tj6Var, i7, z6cVar3);
            tj6Var.setText(cn.V2(uo6.V(null, null, 2131750238, uo6.E(starGift.availability_total, ','), Integer.valueOf(this.X1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), cn.I2(cn.R2(uo6.M0(2131750237, null), -1, 0, new o10(context, z6cVar3, starGift, (byte) 1), null), true, cn.M(2.6666667f), cn.M(1.0f)))));
            f8c.G(tj6Var, d7c.D6, z6cVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(cn.o());
                textView7.setGravity(17);
                textView7.setText(uo6.a0(null, null, 2131749675, starGift.title));
                textView7.setTextSize(1, 20.0f);
                f8c.X(textView7, i10, z6cVar3);
                linearLayout.addView(textView7, eff.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                pl4.u(14.0f, 2131749673, 1, textView8, null);
                f8c.X(textView8, i10, z6cVar3);
                linearLayout.addView(textView8, eff.t(-1, -2, 17, 20, 0, 20, 16));
                b19 b19Var = new b19(context, z6cVar3);
                b19Var.a.l(uo6.M0(2131749681, null), false);
                b19Var.b.setText(uo6.M0(2131749680, null));
                b19Var.d.setVisibility(8);
                ImageView imageView2 = b19Var.c;
                imageView2.setImageResource(2131232136);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                f8c.s(imageView2, i10, z6cVar3, mode);
                linearLayout.addView(b19Var, eff.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                b19 b19Var2 = new b19(context, z6cVar3);
                b19Var2.a.l(uo6.M0(2131749679, null), false);
                b19Var2.b.setText(uo6.M0(2131749678, null));
                b19Var2.d.setVisibility(8);
                ImageView imageView3 = b19Var2.c;
                imageView3.setImageResource(2131231813);
                f8c.s(imageView3, i10, z6cVar3, mode);
                linearLayout.addView(b19Var2, eff.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                b19 b19Var3 = new b19(context, z6cVar3);
                b19Var3.a.l(uo6.M0(2131749677, null), false);
                b19Var3.b.setText(uo6.M0(2131749676, null));
                b19Var3.d.setVisibility(8);
                ImageView imageView4 = b19Var3.c;
                imageView4.setImageResource(2131231924);
                f8c.s(imageView4, i10, z6cVar3, mode);
                linearLayout.addView(b19Var3, eff.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            d81Var.i(ndb.k2(uo6.M0(2131743337, null)), false, true);
            d81Var.setOnClickListener(new j1(this, (byte) 14));
            return;
        }
        linearLayout.addView(linearLayout2, eff.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, eff.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, eff.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (tj6Var != null) {
            linearLayout.addView(tj6Var, eff.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        g55 g55Var2 = this.X1;
        if (g55Var2 != null && g55Var2.g(currentTime)) {
            d81Var.i(uo6.M0(2131750220, null), false, true);
        } else {
            d81Var.i(uo6.M0(2131750225, null), false, true);
        }
        g55 g55Var3 = this.X1;
        if (g55Var3 != null && g55Var3.f != null) {
            boolean g = g55Var3.g(currentTime);
            g55 g55Var4 = this.X1;
            if (g) {
                d81Var.g(uo6.a0(null, null, 2131750215, uo6.c0(g55Var4.f.start_date - currentTime)), false);
            } else {
                d81Var.g(uo6.a0(null, null, 2131750201, uo6.c0(g55Var4.f.end_date - currentTime)), false);
            }
        }
        d81Var.setOnClickListener(new q10(this, j, context, z6cVar3, g85Var, (byte) 1));
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.K0);
        this.Y1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return "";
    }

    @Override
    public final void dismiss() {
        k55.c(this.a).n(this.R1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = mr2.f(0.1f, d7c.u0(d7c.c5, this.K0), d7c.u0(d7c.b5, this.K0));
            if (f != this.Z1) {
                this.Z1 = f;
                o0(f);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void q(g55 g55Var) {
        this.X1 = g55Var;
    }
}
