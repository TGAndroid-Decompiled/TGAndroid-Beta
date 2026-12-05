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
public final class m00 extends mz0 implements fz4 {
    public final long O1;
    public final g00 P1;
    public final LinearLayout Q1;
    public final h00 R1;
    public final TextView S1;
    public final j00 T1;
    public cz4 U1;
    public ahc V1;
    public int W1;

    public m00(Context context, hvb hvbVar, long j, TL_stars.StarGift starGift, ArrayList arrayList, w05 w05Var, boolean z) {
        super(context, null, false, false, 1, hvbVar);
        pc0 pc0Var;
        TLRPC.User user;
        ?? r12;
        Context context2;
        hvb hvbVar2;
        ya6 ya6Var;
        long j2 = starGift.id;
        this.O1 = j2;
        this.A1 = pl.M(6.0f);
        this.q1 = 0.2f;
        o0(mo2.f(0.1f, lvb.v0(lvb.i5, this.H0), lvb.v0(lvb.h5, this.H0)));
        F();
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        g00 g00Var = new g00(this, context);
        this.P1 = g00Var;
        linearLayout.addView(g00Var);
        b61 b61Var = new b61(hvbVar, context, true);
        b61Var.f();
        FrameLayout.LayoutParams d = j0f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(b61Var, d);
        td9 td9Var = this.j1;
        int i3 = this.s0;
        td9Var.setPadding(i3, 0, i3, pl.M(64.0f));
        this.V1.O(false);
        int i4 = z ? 220 : 208;
        this.U1 = gz4.c(this.a).l(j2, this);
        h00 h00Var = new h00(this, context, hvbVar, new f00(this, (byte) 0), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1), i4);
        this.R1 = h00Var;
        h00Var.d(new f1b(1, 1));
        h00Var.setPreviewingAttributes(arrayList);
        h00Var.removeView(h00Var.Q);
        g00Var.addView(h00Var, 0, j0f.e(-1, i4, 48));
        bf0 bf0Var = new bf0(context);
        bf0Var.setRoundRadius(pl.M(45.0f));
        g00Var.addView(bf0Var, j0f.d(90, 90.0f, 49, 0.0f, 42.0f, 0.0f, 0.0f));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i6 = this.a;
        if (i5 == 0) {
            TLRPC.User X1 = kh7.s1(i6).X1(Long.valueOf(nic.h(this.a).e()));
            pc0Var = new pc0(0, X1);
            user = X1;
        } else if (i5 > 0) {
            TLRPC.User X12 = kh7.s1(i6).X1(Long.valueOf(j));
            pc0Var = new pc0(0, X12);
            user = X12;
        } else {
            TLRPC.Chat M0 = kh7.s1(i6).M0(Long.valueOf(-j));
            pc0Var = new pc0(M0);
            user = M0;
        }
        bf0Var.g(user, pc0Var);
        TextView textView = new TextView(context);
        this.S1 = textView;
        xq8.v(textView, 1, 21.0f);
        textView.setText(uh3.s(i5 != 0 ? j : nic.h(this.a).e()));
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, pl.M(36.0f), 0);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        g00Var.addView(textView, j0f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.0f));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 13.0f);
        textView2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        textView2.setGravity(17);
        textView2.setTextColor(-1342177281);
        if (z) {
            textView2.setText(ag6.M0(2131749746, null));
            context2 = context;
            r12 = 0;
            hvbVar2 = hvbVar;
        } else {
            textView2.setText(pl.G2(ag6.M0(2131750302, null), false, pl.M(2.6666667f), pl.M(1.0f)));
            r12 = 0;
            context2 = context;
            hvbVar2 = hvbVar;
            textView2.setOnClickListener(new zz(context, hvbVar, j, starGift, arrayList));
            x6f.b(textView2, 0.02f, 1.5f);
        }
        g00Var.addView(textView2, j0f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.setClickable(true);
        k15 k15Var = new k15(this.a, hvbVar2, context2);
        k15Var.d0 = true;
        hvb hvbVar3 = hvbVar2;
        k15Var.h(starGift, true, false, false, false, false);
        k15Var.setImageSize(pl.M(84.0f));
        k15Var.setImageLayer(7);
        k15Var.K.setVisibility(8);
        k15Var.e.g(r12);
        k15Var.setRibbonTextOneOf(this.U1.d.availability_total);
        linearLayout2.addView(k15Var, j0f.l(0.0f, 116, 116));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131231246);
        imageView.setScaleX(-1.0f);
        jwb.s(imageView, lvb.m6, hvbVar3, PorterDuff.Mode.SRC_IN);
        linearLayout2.addView(imageView, j0f.q(24, 24, 0.0f, 16, 12, 0, 12, 0));
        j00 j00Var = new j00(this, context, this.a, hvbVar3);
        this.T1 = j00Var;
        j00Var.d.removeView(j00Var.E);
        j00Var.d0 = true;
        j00Var.h(starGift, true, false, false, false, false);
        j00Var.setImageSize(pl.M(100.0f));
        j00Var.setImageLayer(7);
        j00Var.K.setVisibility(8);
        j00Var.e.g(r12);
        j00Var.setRibbonTextOneOf(this.U1.d.availability_total);
        j00Var.setRibbonText(ag6.M0(2131750272, r12));
        linearLayout2.addView(j00Var, j0f.l(0.0f, 116, 116));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        textView3.setGravity(17);
        textView3.setText(ag6.M0(2131749769, r12));
        int i7 = lvb.y6;
        jwb.X(textView3, i7, hvbVar3);
        float i8 = Utilities.i(starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pl.M(14.0f);
        int i9 = lvb.d6;
        int v0 = lvb.v0(i9, hvbVar3);
        int i10 = lvb.G6;
        Drawable b0 = lvb.b0(M, mo2.f(0.2f, v0, lvb.v0(i10, hvbVar3)));
        frameLayout.setBackground(b0);
        ewb o = jwb.o(frameLayout, true);
        o.d = b0;
        o.e = r12;
        o.f = r12;
        dwb dwbVar = new dwb();
        o.e = dwbVar;
        dwbVar.c(i9, i10, 3, 0.2f, hvbVar3);
        dwbVar.g = jwb.t(b0);
        TextView textView4 = new TextView(context);
        textView4.setTextSize(1, 13.0f);
        textView4.setGravity(19);
        textView4.setTypeface(pl.o());
        jwb.X(textView4, i10, hvbVar3);
        textView4.setText(ag6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        TextView l = xq8.l(frameLayout, textView4, j0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l.setTextSize(1, 13.0f);
        l.setGravity(21);
        l.setTypeface(pl.o());
        jwb.X(l, i10, hvbVar3);
        l.setText(ag6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        frameLayout.addView(l, j0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View k00Var = new k00(context, i8);
        int M2 = pl.M(14.0f);
        int i11 = lvb.Fi;
        Drawable b02 = lvb.b0(M2, lvb.v0(i11, hvbVar3));
        fwb M3 = jwb.M(i11);
        k00Var.setBackground(b02);
        jwb.j(k00Var, b02, M3, null, hvbVar3);
        frameLayout.addView(k00Var, j0f.e(-1, -1, 119));
        l00 l00Var = new l00(context, i8);
        l00Var.setWillNotDraw(false);
        frameLayout.addView(l00Var, j0f.e(-1, -1, 119));
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        textView5.setGravity(19);
        textView5.setTypeface(pl.o());
        textView5.setTextColor(-1);
        textView5.setText(ag6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
        l00Var.addView(textView5, j0f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView6 = new TextView(context);
        textView6.setTextSize(1, 13.0f);
        textView6.setGravity(21);
        textView6.setTypeface(pl.o());
        textView6.setTextColor(-1);
        textView6.setText(ag6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
        l00Var.addView(textView6, j0f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        cz4 cz4Var = this.U1;
        if (cz4Var == null || cz4Var.f == null) {
            ya6Var = null;
        } else {
            ya6Var = new ya6(context, null);
            ya6Var.setTextSize(1, 13.0f);
            ya6Var.setGravity(17);
            jwb.X(ya6Var, i7, hvbVar3);
            ya6Var.setText(pl.T2(ag6.V(null, null, 2131750311, ag6.E(starGift.availability_total, ','), Integer.valueOf(this.U1.f.total_rounds), Integer.valueOf(starGift.gifts_per_round), pl.G2(pl.P2(ag6.M0(2131750310, null), -1, 0, new xz(context, hvbVar3, starGift, (byte) 1), null), true, pl.M(2.6666667f), pl.M(1.0f)))));
            jwb.G(ya6Var, lvb.J6, hvbVar3);
        }
        if (z) {
            if (context != null) {
                TextView textView7 = new TextView(context);
                textView7.setTypeface(pl.o());
                textView7.setGravity(17);
                textView7.setText(ag6.a0(null, null, 2131749747, starGift.title));
                textView7.setTextSize(1, 20.0f);
                jwb.X(textView7, i10, hvbVar3);
                linearLayout.addView(textView7, j0f.t(-1, -2, 17, 20, 14, 20, 6));
                TextView textView8 = new TextView(context);
                textView8.setGravity(17);
                tg4.v(14.0f, 2131749745, 1, textView8, null);
                jwb.X(textView8, i10, hvbVar3);
                linearLayout.addView(textView8, j0f.t(-1, -2, 17, 20, 0, 20, 16));
                nr8 nr8Var = new nr8(context, hvbVar3);
                nr8Var.a.l(ag6.M0(2131749753, null), false);
                nr8Var.b.setText(ag6.M0(2131749752, null));
                nr8Var.d.setVisibility(8);
                ImageView imageView2 = nr8Var.c;
                imageView2.setImageResource(2131232129);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
                jwb.s(imageView2, i10, hvbVar3, mode);
                linearLayout.addView(nr8Var, j0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                nr8 nr8Var2 = new nr8(context, hvbVar3);
                nr8Var2.a.l(ag6.M0(2131749751, null), false);
                nr8Var2.b.setText(ag6.M0(2131749750, null));
                nr8Var2.d.setVisibility(8);
                ImageView imageView3 = nr8Var2.c;
                imageView3.setImageResource(2131231807);
                jwb.s(imageView3, i10, hvbVar3, mode);
                linearLayout.addView(nr8Var2, j0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
                nr8 nr8Var3 = new nr8(context, hvbVar3);
                nr8Var3.a.l(ag6.M0(2131749749, null), false);
                nr8Var3.b.setText(ag6.M0(2131749748, null));
                nr8Var3.d.setVisibility(8);
                ImageView imageView4 = nr8Var3.c;
                imageView4.setImageResource(2131231918);
                jwb.s(imageView4, i10, hvbVar3, mode);
                linearLayout.addView(nr8Var3, j0f.k(6.0f, 0.0f, 6.0f, 14.0f, -1, -2));
            }
            b61Var.i(d2b.f2(ag6.M0(2131743484, null)), false, true);
            b61Var.setOnClickListener(new k1(this, (byte) 12));
            return;
        }
        linearLayout.addView(linearLayout2, j0f.k(0.0f, 20.0f, 0.0f, 10.0f, -1, -2));
        linearLayout.addView(textView3, j0f.k(40.0f, 0.0f, 40.0f, 15.0f, -1, -2));
        linearLayout.addView(frameLayout, j0f.k(14.0f, 18.0f, 14.0f, 10.0f, -1, 28));
        if (ya6Var != null) {
            linearLayout.addView(ya6Var, j0f.k(40.0f, 0.0f, 40.0f, 32.0f, -1, -2));
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        cz4 cz4Var2 = this.U1;
        if (cz4Var2 != null && cz4Var2.g(currentTime)) {
            b61Var.i(ag6.M0(2131750293, null), false, true);
        } else {
            b61Var.i(ag6.M0(2131750298, null), false, true);
        }
        cz4 cz4Var3 = this.U1;
        if (cz4Var3 != null && cz4Var3.f != null) {
            boolean g = cz4Var3.g(currentTime);
            cz4 cz4Var4 = this.U1;
            if (g) {
                b61Var.g(ag6.a0(null, null, 2131750288, ag6.c0(cz4Var4.f.start_date - currentTime)), false);
            } else {
                b61Var.g(ag6.a0(null, null, 2131750274, ag6.c0(cz4Var4.f.end_date - currentTime)), false);
            }
        }
        b61Var.setOnClickListener(new zz(this, j, context, hvbVar3, w05Var, (byte) 1));
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 12), this.H0);
        this.V1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    @Override
    public final void dismiss() {
        gz4.c(this.a).n(this.O1, this);
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int f = mo2.f(0.1f, lvb.v0(lvb.i5, this.H0), lvb.v0(lvb.h5, this.H0));
            if (f != this.W1) {
                this.W1 = f;
                o0(f);
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void q(cz4 cz4Var) {
        this.U1 = cz4Var;
    }
}
