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
public final class c20 extends k11 implements l55 {
    public final long R1;
    public final w10 S1;
    public final LinearLayout T1;
    public final x10 U1;
    public final TextView V1;
    public final z10 W1;
    public i55 X1;
    public suc Y1;
    public int Z1;

    public c20(Context context, h8c h8cVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, i85 i85Var, boolean z) {
        super(context, null, false, false, 1, h8cVar);
        le0 le0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        h8c h8cVar2;
        vj6 vj6Var;
        long j2 = starGift.id;
        this.R1 = j2;
        this.D1 = cn.M(6.0f);
        this.t1 = 0.2f;
        o0(or2.f(0.1f, l8c.u0(l8c.c5, this.K0), l8c.u0(l8c.b5, this.K0)));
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
        f81 f81Var = new f81(h8cVar, context, true);
        f81Var.f();
        FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(f81Var, d);
        uo9 uo9Var = this.m1;
        int i3 = this.v0;
        uo9Var.setPadding(i3, 0, i3, cn.M(64.0f));
        this.Y1.O(false);
        int i4 = z ? 220 : 208;
        this.X1 = m55.c(this.a).l(j2, this);
        x10 x10Var = new x10(this, context, h8cVar, new h00(this, (byte) 3), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), i4);
        this.U1 = x10Var;
        x10Var.d(new odb(1, 1));
        x10Var.setPreviewingAttributes(arrayList);
        x10Var.removeView(x10Var.U);
        w10Var.addView(x10Var, 0, mgf.e(-1, i4, 48));
        yg0 yg0Var = new yg0(context);
        yg0Var.setRoundRadius(cn.M(45.0f));
        w10Var.addView(yg0Var, mgf.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User a2 = pq7.v1(i6).a2(Long.valueOf(hwc.h(this.a).e()));
            le0Var = new le0(0, a2);
            user = a2;
        } else if (i5 > 0) {
            TLRPC.User a22 = pq7.v1(i6).a2(Long.valueOf(j));
            le0Var = new le0(0, a22);
            user = a22;
        } else {
            TLRPC.Chat N0 = pq7.v1(i6).N0(Long.valueOf(-j));
            le0Var = new le0(N0);
            user = N0;
        }
        yg0Var.g(user, le0Var);
        TextView textView = new TextView(context);
        this.V1 = textView;
        j19.w(textView, 1, 21.0f);
        textView.setText(km3.s(i5 != 0 ? j : hwc.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, cn.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        w10Var.addView(textView, mgf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(xo6.M0(2131749675, null));
            context2 = context;
            r12 = 0;
            h8cVar2 = h8cVar;
        } else {
            textView2.setText(cn.I2(xo6.M0(2131750230, null), false, cn.M(2.6666667f), cn.M(1.0f)));
            r12 = 0;
            context2 = context;
            h8cVar2 = h8cVar;
            textView2.setOnClickListener(new q10(context, h8cVar, j, starGift, arrayList));
            anf.b(textView2, 0.02f, 1.5f);
        }
        w10Var.addView(textView2, mgf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        w85 w85Var = new w85(this.a, h8cVar2, context2);
        w85Var.h0 = true;
        h8c h8cVar3 = h8cVar2;
        w85Var.h(starGift, true, false, false, false, false);
        w85Var.setImageSize(cn.M(84.0f));
        w85Var.setImageLayer(7);
        w85Var.N.setVisibility(8);
        w85Var.e.g(r12);
        w85Var.setRibbonTextOneOf(this.X1.d.availability_total);
        linearLayout2.addView(w85Var, mgf.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231249);
        imageView.setScaleX(-1.0f);
        n9c.s(imageView, l8c.g6, h8cVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, mgf.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        z10 z10Var = new z10(this, context, this.a, h8cVar3);
        this.W1 = z10Var;
        z10Var.d.removeView(z10Var.H);
        z10Var.h0 = true;
        z10Var.h(starGift, true, false, false, false, false);
        z10Var.setImageSize(cn.M(100.0f));
        z10Var.setImageLayer(7);
        z10Var.N.setVisibility(8);
        z10Var.e.g(r12);
        z10Var.setRibbonTextOneOf(this.X1.d.availability_total);
        z10Var.setRibbonText(xo6.M0(2131750200, r12));
        linearLayout2.addView(z10Var, mgf.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(xo6.M0(2131749698, r12));
        int i7 = l8c.s6;
        n9c.X(textView3, i7, h8cVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(14.0f);
        int i9 = l8c.X5;
        int u0 = l8c.u0(i9, h8cVar3);
        int i10 = l8c.A6;
        Drawable Z = l8c.Z(M, or2.f(0.2f, u0, l8c.u0(i10, h8cVar3)));
        frameLayout.setBackground(Z);
        i9c o = n9c.o(frameLayout, true);
        o.d = Z;
        o.e = r12;
        o.f = r12;
        h9c h9cVar = new h9c();
        o.e = h9cVar;
        h9cVar.c(i9, i10, 3, 0.2f, h8cVar3);
        h9cVar.g = n9c.t(Z);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(cn.o());
        n9c.X(textView4, i10, h8cVar3);
        textView4.setText(xo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView m = j19.m(frameLayout, textView4, mgf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m.setTextSize(1, 13.0f);
        m.setGravity(21);
        m.setTypeface(cn.o());
        n9c.X(m, i10, h8cVar3);
        m.setText(xo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(m, mgf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View a20Var = new a20(context, i8);
        int M2 = cn.M(14.0f);
        int i11 = l8c.xi;
        Drawable Z2 = l8c.Z(M2, l8c.u0(i11, h8cVar3));
        j9c M3 = n9c.M(i11);
        a20Var.setBackground(Z2);
        n9c.j(a20Var, Z2, M3, null, h8cVar3);
        frameLayout.addView(a20Var, mgf.e(-1, -1, 119));
        b20 b20Var = new b20(context, i8);
        b20Var.setWillNotDraw(false);
        frameLayout.addView(b20Var, mgf.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(cn.o());
        textView5.setTextColor(-1);
        textView5.setText(xo6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        b20Var.addView(textView5, mgf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(cn.o());
        textView6.setTextColor(-1);
        textView6.setText(xo6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        b20Var.addView(textView6, mgf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        i55 i55Var = this.X1;
        if (i55Var == null || i55Var.f == null) {
            vj6Var = null;
        } else {
            vj6Var = new vj6(context, null);
            vj6Var.setTextSize(1, 13.0f);
            vj6Var.setGravity(17);
            n9c.X(vj6Var, i7, h8cVar3);
            vj6Var.setText(cn.V2(xo6.V(null, null, 2131750239, xo6.E(starGift.availability_total, ','), Integer.valueOf(this.X1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), cn.I2(cn.R2(xo6.M0(2131750238, null), -1, 0, new o10(context, h8cVar3, starGift, (byte) 1), null), true, cn.M(2.6666667f), cn.M(1.0f)))));
            n9c.G(vj6Var, l8c.D6, h8cVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(cn.o());
                textView7.setGravity(17);
                textView7.setText(xo6.a0(null, null, 2131749676, starGift.title));
                textView7.setTextSize(1, 20.0f);
                n9c.X(textView7, i10, h8cVar3);
                linearLayout.addView(textView7, mgf.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                rl4.u(14.0f, 2131749674, 1, textView8, null);
                n9c.X(textView8, i10, h8cVar3);
                linearLayout.addView(textView8, mgf.t(-1, -2, 17, 20, 0, 20, 16));
                a29 a29Var = new a29(context, h8cVar3);
                a29Var.a.l(xo6.M0(2131749682, null), false);
                a29Var.b.setText(xo6.M0(2131749681, null));
                a29Var.d.setVisibility(8);
                ImageView imageView2 = a29Var.c;
                imageView2.setImageResource(2131232136);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                n9c.s(imageView2, i10, h8cVar3, mode);
                linearLayout.addView(a29Var, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                a29 a29Var2 = new a29(context, h8cVar3);
                a29Var2.a.l(xo6.M0(2131749680, null), false);
                a29Var2.b.setText(xo6.M0(2131749679, null));
                a29Var2.d.setVisibility(8);
                ImageView imageView3 = a29Var2.c;
                imageView3.setImageResource(2131231813);
                n9c.s(imageView3, i10, h8cVar3, mode);
                linearLayout.addView(a29Var2, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                a29 a29Var3 = new a29(context, h8cVar3);
                a29Var3.a.l(xo6.M0(2131749678, null), false);
                a29Var3.b.setText(xo6.M0(2131749677, null));
                a29Var3.d.setVisibility(8);
                ImageView imageView4 = a29Var3.c;
                imageView4.setImageResource(2131231924);
                n9c.s(imageView4, i10, h8cVar3, mode);
                linearLayout.addView(a29Var3, mgf.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            f81Var.i(meb.k2(xo6.M0(2131743334, null)), false, true);
            f81Var.setOnClickListener(new j1(this, (byte) 14));
            return;
        }
        linearLayout.addView(linearLayout2, mgf.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, mgf.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, mgf.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (vj6Var != null) {
            linearLayout.addView(vj6Var, mgf.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        i55 i55Var2 = this.X1;
        if (i55Var2 != null && i55Var2.g(currentTime)) {
            f81Var.i(xo6.M0(2131750221, null), false, true);
        } else {
            f81Var.i(xo6.M0(2131750226, null), false, true);
        }
        i55 i55Var3 = this.X1;
        if (i55Var3 != null && i55Var3.f != null) {
            boolean g = i55Var3.g(currentTime);
            i55 i55Var4 = this.X1;
            if (g) {
                f81Var.g(xo6.a0(null, null, 2131750216, xo6.c0(i55Var4.f.start_date - currentTime)), false);
            } else {
                f81Var.g(xo6.a0(null, null, 2131750202, xo6.c0(i55Var4.f.end_date - currentTime)), false);
            }
        }
        f81Var.setOnClickListener(new q10(this, j, context, h8cVar3, i85Var, (byte) 1));
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.K0);
        this.Y1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return "";
    }

    @Override
    public final void dismiss() {
        m55.c(this.a).n(this.R1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = or2.f(0.1f, l8c.u0(l8c.c5, this.K0), l8c.u0(l8c.b5, this.K0));
            if (f != this.Z1) {
                this.Z1 = f;
                o0(f);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void q(i55 i55Var) {
        this.X1 = i55Var;
    }
}
