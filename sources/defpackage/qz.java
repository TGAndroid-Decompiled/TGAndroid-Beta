package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
public final class qz extends zy0 implements by4 {
    public static final k51[] g2 = new k51[1];
    public static final kob[] h2 = new kob[1];
    public final TL_stars.StarGift O1;
    public final long P1;
    public final LinearLayout Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final k51 T1;
    public final k51 U1;
    public final k51 V1;
    public final k51 W1;
    public final kob X1;
    public final p Y1;
    public final TableRow Z1;
    public final o51 a2;
    public final t96 b2;
    public final t96 c2;
    public yx4 d2;
    public final CharSequence e2;
    public qec f2;

    public qz(Context context, atb atbVar, long j, TL_stars.StarGift starGift, sz4 sz4Var) {
        super(context, null, false, false, 1, atbVar);
        boolean z;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        ArrayList<TL_stars.StarGiftAuctionRound> arrayList;
        int i;
        int i2;
        String a0;
        String G;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState2;
        this.O1 = starGift;
        long j2 = starGift.id;
        this.P1 = j2;
        this.A1 = gl.M(6.0f);
        this.q1 = 0.2f;
        G();
        String str = starGift.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, atbVar);
        aVar.L(-1, false);
        aVar.setOccupyStatusBar(false);
        T0(aVar, context, atbVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.addView(aVar, vxe.o(-1, -2));
        linearLayout.addView(frameLayout);
        g05 g05Var = new g05(this.a, atbVar, context);
        g05Var.d0 = true;
        g05Var.h(starGift, false, false, false, false, false);
        g05Var.setImageSize(gl.M(100.0f));
        g05Var.setImageLayer(7);
        g05Var.K.setVisibility(8);
        frameLayout.addView(g05Var, vxe.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = etb.G6;
        cub.X(textView, i3, atbVar);
        linearLayout.addView(textView, vxe.t(-1, -2, 17, 20, 0, 20, 6));
        t96 t96Var = new t96(context, null);
        this.b2 = t96Var;
        t96Var.setGravity(17);
        t96Var.setText(TextUtils.concat(gl.T2(ue6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", gl.F2(gl.O2(ue6.M0(2131750310, null), -1, 0, new jz(context, atbVar, starGift, (byte) 0), null), true, gl.M(2.6666667f), gl.M(1.0f))));
        t96Var.setTextSize(1, 14.0f);
        cub.X(t96Var, i3, atbVar);
        int i4 = etb.J6;
        cub.G(t96Var, i4, atbVar);
        linearLayout.addView(t96Var, vxe.t(-1, -2, 17, 20, 0, 20, 4));
        lob lobVar = new lob(context, atbVar);
        String M0 = ue6.M0(2131750276, null);
        k51[] k51VarArr = g2;
        lobVar.g(M0, "", null, k51VarArr);
        this.T1 = k51VarArr[0];
        lobVar.g(ue6.M0(2131750277, null), "", null, k51VarArr);
        this.U1 = k51VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(lobVar, vxe.e(-1, -2, 119));
        this.Y1 = new p(this, new kj5[1], frameLayout2, (byte) 3);
        TableRow g = lobVar.g(ue6.M0(2131749351, null), "", null, k51VarArr);
        this.Z1 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final qz b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                qz qzVar = this.b;
                switch (b) {
                    case 0:
                        new op8(40, (atb) null, qzVar.getContext()).show();
                        return;
                    default:
                        qzVar.V0();
                        return;
                }
            }
        });
        this.V1 = k51VarArr[0];
        kob[] kobVarArr = h2;
        lobVar.g("", "", kobVarArr, k51VarArr);
        this.W1 = k51VarArr[0];
        this.X1 = kobVarArr[0];
        linearLayout.addView(frameLayout2, vxe.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        t96 t96Var2 = new t96(context, atbVar);
        this.c2 = t96Var2;
        t96Var2.setGravity(17);
        t96Var2.setTextSize(1, 16.0f);
        cub.X(t96Var2, i4, atbVar);
        cub.G(t96Var2, i4, atbVar);
        t96Var2.setOnClickListener(new c0(this, new boolean[1], atbVar, (byte) 9));
        g4f.b(t96Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new gm(starGift.sticker, t96Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.e2 = spannableStringBuilder;
        } else {
            z = false;
            this.e2 = "";
        }
        o51 o51Var = new o51(atbVar, context, true);
        this.a2 = o51Var;
        o51Var.f();
        final int i5 = z;
        o51Var.setOnClickListener(new lz(this, j, context, atbVar, sz4Var, (byte) 0));
        FrameLayout.LayoutParams d = vxe.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(o51Var, d);
        ub9 ub9Var = this.j1;
        int i8 = this.s0;
        ub9Var.setPadding(i8, i5, i8, gl.M(64.0f));
        this.f2.O(i5);
        yx4 l = cy4.c(this.a).l(j2, this);
        this.d2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                lobVar.g(ue6.M0(2131750284, null), ue6.E(this.d2.f.total_rounds, ','), null, null);
            } else {
                String M02 = ue6.M0(2131750285, null);
                String E = ue6.E(this.d2.f.current_round, ',');
                String E2 = ue6.E(this.d2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                lobVar.g(M02, ue6.a0(null, null, 2131747545, objArr), null, null);
            }
        }
        yx4 yx4Var = this.d2;
        if (yx4Var != null && (tL_starGiftAuctionState = yx4Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.d2.f.rounds.get(i9);
                int i10 = size - 1;
                yx4 yx4Var2 = this.d2;
                if (i9 < i10) {
                    i = 1;
                    i2 = yx4Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = yx4Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = ue6.a0(null, null, 2131750283, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = ue6.a0(null, null, 2131750281, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = ue6.c0(i13);
                    String c02 = ue6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = ue6.a0(null, null, 2131750282, objArr4);
                } else {
                    G = ue6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                lobVar.g(a0, G, null, null);
            }
        }
        yx4 yx4Var3 = this.d2;
        if (yx4Var3 != null && yx4Var3.h != null) {
            oz ozVar = new oz(this, context, atbVar, new gz(this, i5), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1), new i10((byte) 1));
            ozVar.d(new zya(1, 1));
            ozVar.setPreviewingAttributes(this.d2.h);
            ozVar.removeView(ozVar.Q);
            this.R1.addView(ozVar, i5, vxe.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.S1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(gl.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            yx4 yx4Var4 = this.d2;
            if (yx4Var4.g != null) {
                textView2.setText(ue6.M0(2131750316, null));
            } else if (yx4Var4.g(ConnectionsManager.getInstance(dgc.t0).getCurrentTime())) {
                textView2.setText(ue6.M0(2131750079, null));
            } else {
                textView2.setText(ue6.M0(2131750080, null));
            }
            textView2.setBackground(etb.Z(i5, 285212671, 13, 13));
            textView2.setPadding(gl.M(12.0f), i5, gl.M(12.0f), i5);
            TextView l2 = zo8.l(this.R1, textView2, vxe.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            l2.setTypeface(gl.o());
            l2.setTextSize(1, 21.0f);
            l2.setText(str2);
            l2.setGravity(17);
            l2.setTextColor(-1);
            TextView l3 = zo8.l(this.R1, l2, vxe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            l3.setTextSize(1, 13.0f);
            l3.setText(gl.F2(ue6.M0(2131750303, null), i5, gl.M(2.6666667f), gl.M(1.0f)));
            l3.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            l3.setGravity(17);
            l3.setTextColor(-1342177281);
            l3.setOnClickListener(new View.OnClickListener(this) {
                public final qz b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    qz qzVar = this.b;
                    switch (b) {
                        case 0:
                            new op8(40, (atb) null, qzVar.getContext()).show();
                            return;
                        default:
                            qzVar.V0();
                            return;
                    }
                }
            });
            g4f.b(l3, 0.02f, 1.5f);
            this.R1.addView(l3, vxe.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            g05Var.setVisibility(8);
            textView.setVisibility(8);
            this.b2.setVisibility(8);
            t96 t96Var3 = new t96(context, atbVar);
            t96Var3.setGravity(17);
            t96Var3.setTextSize(1, 16.0f);
            int i14 = etb.J6;
            cub.X(t96Var3, i14, atbVar);
            cub.G(t96Var3, i14, atbVar);
            t96Var3.setOnClickListener(new c0(this, context, atbVar, (byte) 8));
            g4f.b(t96Var3, 0.02f, 1.5f);
            this.Q1.addView(t96Var3, vxe.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            qe0 qe0Var = new qe0(gyb.c(TL_stars.starGiftAttributeModel.class, this.d2.h));
            long j3 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) qe0Var.b();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new gm(stargiftattributemodel.document, t96Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = ue6.E(j3, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            t96Var3.setText(gl.F2(ue6.V(null, null, 2131750271, objArr5), true, gl.M(2.6666667f), gl.M(1.0f)));
        }
        this.Q1.addView(this.c2, vxe.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        X0(i5);
    }

    public static void T0(a aVar, Context context, atb atbVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new pz(atbVar, context, starGift));
        r7 a = aVar.x().a(0, 2131231250);
        a.setContentDescription(ue6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232193, ue6.M0(2131748077, null));
        a.e(3, 2131231812, ue6.M0(2131751719, null));
        a.e(2, 2131232371, ue6.M0(2131745176, null));
    }

    public static void U0(Context context, atb atbVar, int i, long j, long j2, sz4 sz4Var) {
        cy4 c = cy4.c(i);
        mg mgVar = new mg(context, atbVar, i, j, sz4Var);
        yx4 b = c.b(j2);
        if (b != null) {
            mgVar.a(b, null);
            return;
        }
        wx4 wx4Var = new wx4(c, mgVar, j2, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j2;
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tL_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new hc((byte) 0), new tf2(c, wx4Var, (byte) 14));
    }

    public static void W0(atb atbVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            yx0 h = nm9.h(1, null, context, false);
            lx0 lx0Var = h.w0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(gl.M(17.0f), gl.M(17.0f), gl.M(17.0f), gl.M(17.0f));
            imageView.setImageResource(2131231122);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = etb.Fi;
            paint.setColor(etb.v0(i, atbVar));
            ytb M = cub.M(i);
            imageView.setBackground(shapeDrawable);
            cub.j(imageView, shapeDrawable, M, null, atbVar);
            linearLayout.addView(imageView, vxe.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(gl.o());
            textView.setGravity(17);
            textView.setText(ue6.M0(2131749756, null));
            textView.setTextSize(1, 20.0f);
            int i2 = etb.G6;
            cub.X(textView, i2, atbVar);
            linearLayout.addView(textView, vxe.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            nf4.v(14.0f, 2131749755, 1, textView2, null);
            cub.X(textView2, i2, atbVar);
            linearLayout.addView(textView2, vxe.t(-1, -2, 17, 20, 0, 20, 16));
            pp8 pp8Var = new pp8(context, atbVar);
            int i3 = starGift.gifts_per_round;
            pp8Var.a.l(ue6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            pp8Var.b.setText(ue6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            pp8Var.d.setVisibility(8);
            ImageView imageView2 = pp8Var.c;
            imageView2.setImageResource(2131231910);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            cub.s(imageView2, i2, atbVar, mode);
            linearLayout.addView(pp8Var, vxe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            pp8 pp8Var2 = new pp8(context, atbVar);
            pp8Var2.a.l(ue6.M0(2131749762, null), false);
            pp8Var2.b.setText(ue6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            pp8Var2.d.setVisibility(8);
            ImageView imageView3 = pp8Var2.c;
            imageView3.setImageResource(2131231780);
            cub.s(imageView3, i2, atbVar, mode);
            linearLayout.addView(pp8Var2, vxe.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            pp8 pp8Var3 = new pp8(context, atbVar);
            pp8Var3.a.l(ue6.M0(2131749758, null), false);
            pp8Var3.b.setText(ue6.M0(2131749757, null));
            pp8Var3.d.setVisibility(8);
            ImageView imageView4 = pp8Var3.c;
            imageView4.setImageResource(2131231773);
            cub.s(imageView4, i2, atbVar, mode);
            linearLayout.addView(pp8Var3, vxe.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            o51 o51Var = new o51(atbVar, context, true);
            o51Var.setOnClickListener(new iz(lx0Var, (byte) 0));
            o51Var.i(xza.f2(ue6.M0(2131743533, null)), false, true);
            linearLayout.addView(o51Var, vxe.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            h.N = linearLayout;
            h.show();
        }
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.H0);
        this.f2 = qecVar;
        qecVar.r = false;
        return qecVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    public final void V0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        yx4 yx4Var = this.d2;
        if (yx4Var != null && (tL_starGiftAuctionStateFinished = yx4Var.g) != null && yx4Var.d.title != null) {
            this.Y1.a(this.V1, ue6.a0(null, null, 2131750242, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.d2.d.title));
        }
    }

    public final void X0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz.X0(boolean):void");
    }

    @Override
    public final void dismiss() {
        cy4.c(this.a).n(this.P1, this);
        super.dismiss();
    }

    @Override
    public final void q(yx4 yx4Var) {
        this.d2 = yx4Var;
        X0(true);
    }
}
