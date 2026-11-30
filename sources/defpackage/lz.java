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
public final class lz extends oy0 implements fx4 {
    public final long S1;
    public final fz T1;
    public final LinearLayout U1;
    public final gz V1;
    public final TextView W1;
    public final iz X1;
    public cx4 Y1;
    public jdc Z1;
    public int a2;

    public lz(Context context, trb trbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, wy4 wy4Var, boolean z) {
        super(context, null, false, false, 1, trbVar);
        rb0 rb0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        trb trbVar2;
        v86 v86Var;
        long j2 = starGift.id;
        this.S1 = j2;
        this.E1 = hl.M(6.0f);
        this.u1 = 0.2f;
        t0(fn2.f(0.1f, xrb.v0(xrb.i5, this.J0), xrb.v0(xrb.h5, this.J0)));
        J();
        LinearLayout linearLayout = new LinearLayout(context);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        fz fzVar = new fz(this, context);
        this.T1 = fzVar;
        linearLayout.addView(fzVar);
        d51 d51Var = new d51(trbVar, context, true);
        d51Var.f();
        FrameLayout.LayoutParams d = rwe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.u0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(d51Var, d);
        ra9 ra9Var = this.n1;
        int i3 = this.u0;
        ra9Var.setPadding(i3, 0, i3, hl.M(64.0f));
        this.Z1.O(false);
        int i4 = z ? 220 : 208;
        this.Y1 = gx4.c(this.a).l(j2, this);
        gz gzVar = new gz(this, context, trbVar, new c1(this, (byte) 28), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), i4);
        this.V1 = gzVar;
        gzVar.d(new uxa(1, 1));
        gzVar.setPreviewingAttributes(arrayList);
        gzVar.removeView(gzVar.Q);
        fzVar.addView(gzVar, 0, rwe.e(-1, i4, 48));
        de0 de0Var = new de0(context);
        de0Var.setRoundRadius(hl.M(45.0f));
        fzVar.addView(de0Var, rwe.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = ef7.s1(i6).X1(Long.valueOf(wec.h(this.a).e()));
            rb0Var = new rb0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = ef7.s1(i6).X1(Long.valueOf(j));
            rb0Var = new rb0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = ef7.s1(i6).M0(Long.valueOf(-j));
            rb0Var = new rb0(M0);
            user = M0;
        }
        de0Var.g(user, rb0Var);
        TextView textView = new TextView(context);
        this.W1 = textView;
        tn8.v(textView, 1, 21.0f);
        textView.setText(ig3.s(i5 != 0 ? j : wec.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, hl.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        fzVar.addView(textView, rwe.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(xd6.M0(2131749746, null));
            context2 = context;
            r12 = 0;
            trbVar2 = trbVar;
        } else {
            textView2.setText(hl.F2(xd6.M0(2131750302, null), false, hl.M(2.6666667f), hl.M(1.0f)));
            r12 = 0;
            context2 = context;
            trbVar2 = trbVar;
            textView2.setOnClickListener(new zy(context, trbVar, j, starGift, arrayList));
            c3f.b(textView2, 0.02f, 1.5f);
        }
        fzVar.addView(textView2, rwe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        kz4 kz4Var = new kz4(this.a, trbVar2, context2);
        kz4Var.d0 = true;
        trb trbVar3 = trbVar2;
        kz4Var.h(starGift, true, false, false, false, false);
        kz4Var.setImageSize(hl.M(84.0f));
        kz4Var.setImageLayer(7);
        kz4Var.K.setVisibility(8);
        kz4Var.e.g(r12);
        kz4Var.setRibbonTextOneOf(this.Y1.d.availability_total);
        linearLayout2.addView(kz4Var, rwe.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231246);
        imageView.setScaleX(-1.0f);
        vsb.s(imageView, xrb.m6, trbVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, rwe.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        iz izVar = new iz(this, context, this.a, trbVar3);
        this.X1 = izVar;
        izVar.d.removeView(izVar.E);
        izVar.d0 = true;
        izVar.h(starGift, true, false, false, false, false);
        izVar.setImageSize(hl.M(100.0f));
        izVar.setImageLayer(7);
        izVar.K.setVisibility(8);
        izVar.e.g(r12);
        izVar.setRibbonTextOneOf(this.Y1.d.availability_total);
        izVar.setRibbonText(xd6.M0(2131750272, r12));
        linearLayout2.addView(izVar, rwe.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(xd6.M0(2131749769, r12));
        int i7 = xrb.y6;
        vsb.X(textView3, i7, trbVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = hl.M(14.0f);
        int i9 = xrb.d6;
        int v0 = xrb.v0(i9, trbVar3);
        int i10 = xrb.G6;
        Drawable b0 = xrb.b0(M, fn2.f(0.2f, v0, xrb.v0(i10, trbVar3)));
        frameLayout.setBackground(b0);
        qsb o = vsb.o(frameLayout, true);
        o.d = b0;
        o.e = r12;
        o.f = r12;
        psb psbVar = new psb();
        o.e = psbVar;
        psbVar.c(i9, i10, 3, 0.2f, trbVar3);
        psbVar.g = vsb.t(b0);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(hl.o());
        vsb.X(textView4, i10, trbVar3);
        textView4.setText(xd6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = tn8.l(frameLayout, textView4, rwe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(hl.o());
        vsb.X(l, i10, trbVar3);
        l.setText(xd6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, rwe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View jzVar = new jz(context, i8);
        int M2 = hl.M(14.0f);
        int i11 = xrb.Fi;
        Drawable b02 = xrb.b0(M2, xrb.v0(i11, trbVar3));
        rsb M3 = vsb.M(i11);
        jzVar.setBackground(b02);
        vsb.j(jzVar, b02, M3, null, trbVar3);
        frameLayout.addView(jzVar, rwe.e(-1, -1, 119));
        kz kzVar = new kz(context, i8);
        kzVar.setWillNotDraw(false);
        frameLayout.addView(kzVar, rwe.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(hl.o());
        textView5.setTextColor(-1);
        textView5.setText(xd6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        kzVar.addView(textView5, rwe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(hl.o());
        textView6.setTextColor(-1);
        textView6.setText(xd6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        kzVar.addView(textView6, rwe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        cx4 cx4Var = this.Y1;
        if (cx4Var == null || cx4Var.f == null) {
            v86Var = null;
        } else {
            v86Var = new v86(context, null);
            v86Var.setTextSize(1, 13.0f);
            v86Var.setGravity(17);
            vsb.X(v86Var, i7, trbVar3);
            v86Var.setText(hl.S2(xd6.V(null, null, 2131750311, xd6.E(starGift.availability_total, ','), Integer.valueOf(this.Y1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), hl.F2(hl.O2(xd6.M0(2131750310, null), -1, 0, new xy(context, trbVar3, starGift, (byte) 1), null), true, hl.M(2.6666667f), hl.M(1.0f)))));
            vsb.G(v86Var, xrb.J6, trbVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(hl.o());
                textView7.setGravity(17);
                textView7.setText(xd6.a0(null, null, 2131749747, starGift.title));
                textView7.setTextSize(1, 20.0f);
                vsb.X(textView7, i10, trbVar3);
                linearLayout.addView(textView7, rwe.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                se4.v(14.0f, 2131749745, 1, textView8, null);
                vsb.X(textView8, i10, trbVar3);
                linearLayout.addView(textView8, rwe.t(-1, -2, 17, 20, 0, 20, 16));
                jo8 jo8Var = new jo8(context, trbVar3);
                jo8Var.a.l(xd6.M0(2131749753, null), false);
                jo8Var.b.setText(xd6.M0(2131749752, null));
                jo8Var.d.setVisibility(8);
                ImageView imageView2 = jo8Var.c;
                imageView2.setImageResource(2131232129);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                vsb.s(imageView2, i10, trbVar3, mode);
                linearLayout.addView(jo8Var, rwe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                jo8 jo8Var2 = new jo8(context, trbVar3);
                jo8Var2.a.l(xd6.M0(2131749751, null), false);
                jo8Var2.b.setText(xd6.M0(2131749750, null));
                jo8Var2.d.setVisibility(8);
                ImageView imageView3 = jo8Var2.c;
                imageView3.setImageResource(2131231807);
                vsb.s(imageView3, i10, trbVar3, mode);
                linearLayout.addView(jo8Var2, rwe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                jo8 jo8Var3 = new jo8(context, trbVar3);
                jo8Var3.a.l(xd6.M0(2131749749, null), false);
                jo8Var3.b.setText(xd6.M0(2131749748, null));
                jo8Var3.d.setVisibility(8);
                ImageView imageView4 = jo8Var3.c;
                imageView4.setImageResource(2131231918);
                vsb.s(imageView4, i10, trbVar3, mode);
                linearLayout.addView(jo8Var3, rwe.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            d51Var.i(sya.l2(xd6.M0(2131743535, null)), false, true);
            d51Var.setOnClickListener(new k1(this, (byte) 12));
            return;
        }
        linearLayout.addView(linearLayout2, rwe.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, rwe.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, rwe.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (v86Var != null) {
            linearLayout.addView(v86Var, rwe.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        cx4 cx4Var2 = this.Y1;
        if (cx4Var2 != null && cx4Var2.g(currentTime)) {
            d51Var.i(xd6.M0(2131750293, null), false, true);
        } else {
            d51Var.i(xd6.M0(2131750298, null), false, true);
        }
        cx4 cx4Var3 = this.Y1;
        if (cx4Var3 != null && cx4Var3.f != null) {
            boolean g = cx4Var3.g(currentTime);
            cx4 cx4Var4 = this.Y1;
            if (g) {
                d51Var.g(xd6.a0(null, null, 2131750288, xd6.c0(cx4Var4.f.start_date - currentTime)), false);
            } else {
                d51Var.g(xd6.a0(null, null, 2131750274, xd6.c0(cx4Var4.f.end_date - currentTime)), false);
            }
        }
        d51Var.setOnClickListener(new zy(this, j, context, trbVar3, wy4Var, (byte) 1));
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.J0);
        this.Z1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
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
            int f = fn2.f(0.1f, xrb.v0(xrb.i5, this.J0), xrb.v0(xrb.h5, this.J0));
            if (f != this.a2) {
                this.a2 = f;
                t0(f);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
