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
public final class e00 extends mz0 implements fz4 {
    public static final x51[] g2 = new x51[1];
    public static final qqb[] h2 = new qqb[1];
    public final TL_stars.StarGift O1;
    public final long P1;
    public final LinearLayout Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final x51 T1;
    public final x51 U1;
    public final x51 V1;
    public final x51 W1;
    public final qqb X1;
    public final p Y1;
    public final TableRow Z1;
    public final b61 a2;
    public final ya6 b2;
    public final ya6 c2;
    public cz4 d2;
    public final CharSequence e2;
    public ahc f2;

    public e00(Context context, hvb hvbVar, long j, TL_stars.StarGift starGift, w05 w05Var) {
        super(context, null, false, false, 1, hvbVar);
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
        this.A1 = pl.M(6.0f);
        this.q1 = 0.2f;
        F();
        String str = starGift.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, hvbVar);
        aVar.L(-1, false);
        aVar.setOccupyStatusBar(false);
        T0(aVar, context, hvbVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.addView(aVar, j0f.o(-1, -2));
        linearLayout.addView(frameLayout);
        k15 k15Var = new k15(this.a, hvbVar, context);
        k15Var.d0 = true;
        k15Var.h(starGift, false, false, false, false, false);
        k15Var.setImageSize(pl.M(100.0f));
        k15Var.setImageLayer(7);
        k15Var.K.setVisibility(8);
        frameLayout.addView(k15Var, j0f.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = lvb.G6;
        jwb.X(textView, i3, hvbVar);
        linearLayout.addView(textView, j0f.t(-1, -2, 17, 20, 0, 20, 6));
        ya6 ya6Var = new ya6(context, null);
        this.b2 = ya6Var;
        ya6Var.setGravity(17);
        ya6Var.setText(TextUtils.concat(pl.U2(ag6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", pl.G2(pl.P2(ag6.M0(2131750310, null), -1, 0, new xz(context, hvbVar, starGift, (byte) 0), null), true, pl.M(2.6666667f), pl.M(1.0f))));
        ya6Var.setTextSize(1, 14.0f);
        jwb.X(ya6Var, i3, hvbVar);
        int i4 = lvb.J6;
        jwb.G(ya6Var, i4, hvbVar);
        linearLayout.addView(ya6Var, j0f.t(-1, -2, 17, 20, 0, 20, 4));
        rqb rqbVar = new rqb(context, hvbVar);
        String M0 = ag6.M0(2131750276, null);
        x51[] x51VarArr = g2;
        rqbVar.g(M0, "", null, x51VarArr);
        this.T1 = x51VarArr[0];
        rqbVar.g(ag6.M0(2131750277, null), "", null, x51VarArr);
        this.U1 = x51VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(rqbVar, j0f.e(-1, -2, 119));
        this.Y1 = new p(this, new ok5[1], frameLayout2, (byte) 3);
        TableRow g = rqbVar.g(ag6.M0(2131749351, null), "", null, x51VarArr);
        this.Z1 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final e00 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e00 e00Var = this.b;
                switch (b) {
                    case 0:
                        new mr8(40, (hvb) null, e00Var.getContext()).show();
                        return;
                    default:
                        e00Var.V0();
                        return;
                }
            }
        });
        this.V1 = x51VarArr[0];
        qqb[] qqbVarArr = h2;
        rqbVar.g("", "", qqbVarArr, x51VarArr);
        this.W1 = x51VarArr[0];
        this.X1 = qqbVarArr[0];
        linearLayout.addView(frameLayout2, j0f.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        ya6 ya6Var2 = new ya6(context, hvbVar);
        this.c2 = ya6Var2;
        ya6Var2.setGravity(17);
        ya6Var2.setTextSize(1, 16.0f);
        jwb.X(ya6Var2, i4, hvbVar);
        jwb.G(ya6Var2, i4, hvbVar);
        ya6Var2.setOnClickListener(new c0(this, new boolean[1], hvbVar, (byte) 9));
        x6f.b(ya6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new pm(starGift.sticker, ya6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.e2 = spannableStringBuilder;
        } else {
            z = false;
            this.e2 = "";
        }
        b61 b61Var = new b61(hvbVar, context, true);
        this.a2 = b61Var;
        b61Var.f();
        final int i5 = z;
        b61Var.setOnClickListener(new zz(this, j, context, hvbVar, w05Var, (byte) 0));
        FrameLayout.LayoutParams d = j0f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(b61Var, d);
        td9 td9Var = this.j1;
        int i8 = this.s0;
        td9Var.setPadding(i8, i5, i8, pl.M(64.0f));
        this.f2.O(i5);
        cz4 l = gz4.c(this.a).l(j2, this);
        this.d2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                rqbVar.g(ag6.M0(2131750284, null), ag6.E(this.d2.f.total_rounds, ','), null, null);
            } else {
                String M02 = ag6.M0(2131750285, null);
                String E = ag6.E(this.d2.f.current_round, ',');
                String E2 = ag6.E(this.d2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                rqbVar.g(M02, ag6.a0(null, null, 2131747502, objArr), null, null);
            }
        }
        cz4 cz4Var = this.d2;
        if (cz4Var != null && (tL_starGiftAuctionState = cz4Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.d2.f.rounds.get(i9);
                int i10 = size - 1;
                cz4 cz4Var2 = this.d2;
                if (i9 < i10) {
                    i = 1;
                    i2 = cz4Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = cz4Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = ag6.a0(null, null, 2131750283, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = ag6.a0(null, null, 2131750281, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = ag6.c0(i13);
                    String c02 = ag6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = ag6.a0(null, null, 2131750282, objArr4);
                } else {
                    G = ag6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                rqbVar.g(a0, G, null, null);
            }
        }
        cz4 cz4Var3 = this.d2;
        if (cz4Var3 != null && cz4Var3.h != null) {
            c00 c00Var = new c00(this, context, hvbVar, new uz(this, i5), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1), new w10((byte) 1));
            c00Var.d(new f1b(1, 1));
            c00Var.setPreviewingAttributes(this.d2.h);
            c00Var.removeView(c00Var.Q);
            this.R1.addView(c00Var, i5, j0f.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.S1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(pl.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            cz4 cz4Var4 = this.d2;
            if (cz4Var4.g != null) {
                textView2.setText(ag6.M0(2131750316, null));
            } else if (cz4Var4.g(ConnectionsManager.getInstance(nic.t0).getCurrentTime())) {
                textView2.setText(ag6.M0(2131750079, null));
            } else {
                textView2.setText(ag6.M0(2131750080, null));
            }
            textView2.setBackground(lvb.Z(i5, 285212671, 13, 13));
            textView2.setPadding(pl.M(12.0f), i5, pl.M(12.0f), i5);
            TextView l2 = xq8.l(this.R1, textView2, j0f.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            l2.setTypeface(pl.o());
            l2.setTextSize(1, 21.0f);
            l2.setText(str2);
            l2.setGravity(17);
            l2.setTextColor(-1);
            TextView l3 = xq8.l(this.R1, l2, j0f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            l3.setTextSize(1, 13.0f);
            l3.setText(pl.G2(ag6.M0(2131750303, null), i5, pl.M(2.6666667f), pl.M(1.0f)));
            l3.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            l3.setGravity(17);
            l3.setTextColor(-1342177281);
            l3.setOnClickListener(new View.OnClickListener(this) {
                public final e00 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    e00 e00Var = this.b;
                    switch (b) {
                        case 0:
                            new mr8(40, (hvb) null, e00Var.getContext()).show();
                            return;
                        default:
                            e00Var.V0();
                            return;
                    }
                }
            });
            x6f.b(l3, 0.02f, 1.5f);
            this.R1.addView(l3, j0f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            k15Var.setVisibility(8);
            textView.setVisibility(8);
            this.b2.setVisibility(8);
            ya6 ya6Var3 = new ya6(context, hvbVar);
            ya6Var3.setGravity(17);
            ya6Var3.setTextSize(1, 16.0f);
            int i14 = lvb.J6;
            jwb.X(ya6Var3, i14, hvbVar);
            jwb.G(ya6Var3, i14, hvbVar);
            ya6Var3.setOnClickListener(new c0(this, context, hvbVar, (byte) 8));
            x6f.b(ya6Var3, 0.02f, 1.5f);
            this.Q1.addView(ya6Var3, j0f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            ef0 ef0Var = new ef0(n0c.c(TL_stars.starGiftAttributeModel.class, this.d2.h));
            long j3 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ef0Var.b();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new pm(stargiftattributemodel.document, ya6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = ag6.E(j3, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            ya6Var3.setText(pl.G2(ag6.V(null, null, 2131750271, objArr5), true, pl.M(2.6666667f), pl.M(1.0f)));
        }
        this.Q1.addView(this.c2, j0f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        X0(i5);
    }

    public static void T0(a aVar, Context context, hvb hvbVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new d00(hvbVar, context, starGift));
        s7 a = aVar.w().a(0, 2131231250);
        a.setContentDescription(ag6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232193, ag6.M0(2131748074, null));
        a.e(3, 2131231812, ag6.M0(2131751719, null));
        a.e(2, 2131232371, ag6.M0(2131745130, null));
    }

    public static void U0(Context context, hvb hvbVar, int i, long j, long j2, w05 w05Var) {
        gz4 c = gz4.c(i);
        vg vgVar = new vg(context, hvbVar, i, j, w05Var);
        cz4 b = c.b(j2);
        if (b != null) {
            vgVar.a(b, null);
            return;
        }
        az4 az4Var = new az4(c, vgVar, j2, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j2;
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tL_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new qc((byte) 0), new gg2(c, az4Var, (byte) 14));
    }

    public static void W0(hvb hvbVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            ly0 h = io9.h(1, null, context, false);
            yx0 yx0Var = h.w0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(pl.M(17.0f), pl.M(17.0f), pl.M(17.0f), pl.M(17.0f));
            imageView.setImageResource(2131231122);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = lvb.Fi;
            paint.setColor(lvb.v0(i, hvbVar));
            fwb M = jwb.M(i);
            imageView.setBackground(shapeDrawable);
            jwb.j(imageView, shapeDrawable, M, null, hvbVar);
            linearLayout.addView(imageView, j0f.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(pl.o());
            textView.setGravity(17);
            textView.setText(ag6.M0(2131749756, null));
            textView.setTextSize(1, 20.0f);
            int i2 = lvb.G6;
            jwb.X(textView, i2, hvbVar);
            linearLayout.addView(textView, j0f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            tg4.v(14.0f, 2131749755, 1, textView2, null);
            jwb.X(textView2, i2, hvbVar);
            linearLayout.addView(textView2, j0f.t(-1, -2, 17, 20, 0, 20, 16));
            nr8 nr8Var = new nr8(context, hvbVar);
            int i3 = starGift.gifts_per_round;
            nr8Var.a.l(ag6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            nr8Var.b.setText(ag6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            nr8Var.d.setVisibility(8);
            ImageView imageView2 = nr8Var.c;
            imageView2.setImageResource(2131231910);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            jwb.s(imageView2, i2, hvbVar, mode);
            linearLayout.addView(nr8Var, j0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            nr8 nr8Var2 = new nr8(context, hvbVar);
            nr8Var2.a.l(ag6.M0(2131749762, null), false);
            nr8Var2.b.setText(ag6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            nr8Var2.d.setVisibility(8);
            ImageView imageView3 = nr8Var2.c;
            imageView3.setImageResource(2131231780);
            jwb.s(imageView3, i2, hvbVar, mode);
            linearLayout.addView(nr8Var2, j0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            nr8 nr8Var3 = new nr8(context, hvbVar);
            nr8Var3.a.l(ag6.M0(2131749758, null), false);
            nr8Var3.b.setText(ag6.M0(2131749757, null));
            nr8Var3.d.setVisibility(8);
            ImageView imageView4 = nr8Var3.c;
            imageView4.setImageResource(2131231773);
            jwb.s(imageView4, i2, hvbVar, mode);
            linearLayout.addView(nr8Var3, j0f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            b61 b61Var = new b61(hvbVar, context, true);
            b61Var.setOnClickListener(new wz(yx0Var, (byte) 0));
            b61Var.i(d2b.f2(ag6.M0(2131743484, null)), false, true);
            linearLayout.addView(b61Var, j0f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            h.N = linearLayout;
            h.show();
        }
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.H0);
        this.f2 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    public final void V0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        cz4 cz4Var = this.d2;
        if (cz4Var != null && (tL_starGiftAuctionStateFinished = cz4Var.g) != null && cz4Var.d.title != null) {
            this.Y1.a(this.V1, ag6.a0(null, null, 2131750242, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.d2.d.title));
        }
    }

    public final void X0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e00.X0(boolean):void");
    }

    @Override
    public final void dismiss() {
        gz4.c(this.a).n(this.P1, this);
        super.dismiss();
    }

    @Override
    public final void q(cz4 cz4Var) {
        this.d2 = cz4Var;
        X0(true);
    }
}
