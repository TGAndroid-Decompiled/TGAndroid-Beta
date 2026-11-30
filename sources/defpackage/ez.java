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
public final class ez extends oy0 implements kw4 {
    public static final z41[] k2 = new z41[1];
    public static final wlb[] l2 = new wlb[1];
    public final TL_stars.StarGift S1;
    public final long T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final TextView W1;
    public final z41 X1;
    public final z41 Y1;
    public final z41 Z1;
    public final z41 a2;
    public final wlb b2;
    public final p c2;
    public final TableRow d2;
    public final d51 e2;
    public final s76 f2;
    public final s76 g2;
    public hw4 h2;
    public final CharSequence i2;
    public ccc j2;

    public ez(Context context, kqb kqbVar, long j, TL_stars.StarGift starGift, by4 by4Var) {
        super(context, null, false, false, 1, kqbVar);
        boolean z;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        ArrayList<TL_stars.StarGiftAuctionRound> arrayList;
        int i;
        int i2;
        String a0;
        String G;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState2;
        this.S1 = starGift;
        long j2 = starGift.id;
        this.T1 = j2;
        this.E1 = gl.M(6.0f);
        this.u1 = 0.2f;
        J();
        String str = starGift.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.U1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, kqbVar);
        aVar.H(-1, false);
        aVar.setOccupyStatusBar(false);
        Z0(aVar, context, kqbVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        frameLayout.addView(aVar, que.o(-1, -2));
        linearLayout.addView(frameLayout);
        py4 py4Var = new py4(this.a, kqbVar, context);
        py4Var.d0 = true;
        py4Var.h(starGift, false, false, false, false, false);
        py4Var.setImageSize(gl.M(100.0f));
        py4Var.setImageLayer(7);
        py4Var.K.setVisibility(8);
        frameLayout.addView(py4Var, que.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = pqb.G6;
        nrb.X(textView, i3, kqbVar);
        linearLayout.addView(textView, que.t(-1, -2, 17, 20, 0, 20, 6));
        s76 s76Var = new s76(context, null);
        this.f2 = s76Var;
        s76Var.setGravity(17);
        s76Var.setText(TextUtils.concat(gl.T2(sc6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", gl.F2(gl.O2(sc6.M0(2131750310, null), -1, 0, new xy(context, kqbVar, starGift, (byte) 0), null), true, gl.M(2.6666667f), gl.M(1.0f))));
        s76Var.setTextSize(1, 14.0f);
        nrb.X(s76Var, i3, kqbVar);
        int i4 = pqb.J6;
        nrb.G(s76Var, i4, kqbVar);
        linearLayout.addView(s76Var, que.t(-1, -2, 17, 20, 0, 20, 4));
        xlb xlbVar = new xlb(context, kqbVar);
        String M0 = sc6.M0(2131750276, null);
        z41[] z41VarArr = k2;
        xlbVar.g(M0, "", null, z41VarArr);
        this.X1 = z41VarArr[0];
        xlbVar.g(sc6.M0(2131750277, null), "", null, z41VarArr);
        this.Y1 = z41VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(xlbVar, que.e(-1, -2, 119));
        this.c2 = new p(this, new jh5[1], frameLayout2, (byte) 3);
        TableRow g = xlbVar.g(sc6.M0(2131749351, null), "", null, z41VarArr);
        this.d2 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final ez b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ez ezVar = this.b;
                switch (b) {
                    case 0:
                        new an8(40, (kqb) null, ezVar.getContext()).show();
                        return;
                    default:
                        ezVar.b1();
                        return;
                }
            }
        });
        this.Z1 = z41VarArr[0];
        wlb[] wlbVarArr = l2;
        xlbVar.g("", "", wlbVarArr, z41VarArr);
        this.a2 = z41VarArr[0];
        this.b2 = wlbVarArr[0];
        linearLayout.addView(frameLayout2, que.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        s76 s76Var2 = new s76(context, kqbVar);
        this.g2 = s76Var2;
        s76Var2.setGravity(17);
        s76Var2.setTextSize(1, 16.0f);
        nrb.X(s76Var2, i4, kqbVar);
        nrb.G(s76Var2, i4, kqbVar);
        s76Var2.setOnClickListener(new c0(this, new boolean[1], kqbVar, (byte) 9));
        g1f.b(s76Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new gm(starGift.sticker, s76Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.i2 = spannableStringBuilder;
        } else {
            z = false;
            this.i2 = "";
        }
        d51 d51Var = new d51(kqbVar, context, true);
        this.e2 = d51Var;
        d51Var.f();
        final int i5 = z;
        d51Var.setOnClickListener(new zy(this, j, context, kqbVar, by4Var, (byte) 0));
        FrameLayout.LayoutParams d = que.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.u0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(d51Var, d);
        l99 l99Var = this.n1;
        int i8 = this.u0;
        l99Var.setPadding(i8, i5, i8, gl.M(64.0f));
        this.j2.O(i5);
        hw4 l = lw4.c(this.a).l(j2, this);
        this.h2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                xlbVar.g(sc6.M0(2131750284, null), sc6.E(this.h2.f.total_rounds, ','), null, null);
            } else {
                String M02 = sc6.M0(2131750285, null);
                String E = sc6.E(this.h2.f.current_round, ',');
                String E2 = sc6.E(this.h2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                xlbVar.g(M02, sc6.a0(null, null, 2131747547, objArr), null, null);
            }
        }
        hw4 hw4Var = this.h2;
        if (hw4Var != null && (tL_starGiftAuctionState = hw4Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.h2.f.rounds.get(i9);
                int i10 = size - 1;
                hw4 hw4Var2 = this.h2;
                if (i9 < i10) {
                    i = 1;
                    i2 = hw4Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = hw4Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = sc6.a0(null, null, 2131750283, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = sc6.a0(null, null, 2131750281, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = sc6.c0(i13);
                    String c02 = sc6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = sc6.a0(null, null, 2131750282, objArr4);
                } else {
                    G = sc6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                xlbVar.g(a0, G, null, null);
            }
        }
        hw4 hw4Var3 = this.h2;
        if (hw4Var3 != null && hw4Var3.h != null) {
            cz czVar = new cz(this, context, kqbVar, new uy(this, i5), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1), new x00((byte) 1));
            czVar.d(new mwa(1, 1));
            czVar.setPreviewingAttributes(this.h2.h);
            czVar.removeView(czVar.Q);
            this.V1.addView(czVar, i5, que.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.W1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(gl.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            hw4 hw4Var4 = this.h2;
            if (hw4Var4.g != null) {
                textView2.setText(sc6.M0(2131750316, null));
            } else if (hw4Var4.g(ConnectionsManager.getInstance(pdc.t0).getCurrentTime())) {
                textView2.setText(sc6.M0(2131750079, null));
            } else {
                textView2.setText(sc6.M0(2131750080, null));
            }
            textView2.setBackground(pqb.Z(i5, 285212671, 13, 13));
            textView2.setPadding(gl.M(12.0f), i5, gl.M(12.0f), i5);
            TextView l3 = km8.l(this.V1, textView2, que.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            l3.setTypeface(gl.o());
            l3.setTextSize(1, 21.0f);
            l3.setText(str2);
            l3.setGravity(17);
            l3.setTextColor(-1);
            TextView l4 = km8.l(this.V1, l3, que.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            l4.setTextSize(1, 13.0f);
            l4.setText(gl.F2(sc6.M0(2131750303, null), i5, gl.M(2.6666667f), gl.M(1.0f)));
            l4.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            l4.setGravity(17);
            l4.setTextColor(-1342177281);
            l4.setOnClickListener(new View.OnClickListener(this) {
                public final ez b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    ez ezVar = this.b;
                    switch (b) {
                        case 0:
                            new an8(40, (kqb) null, ezVar.getContext()).show();
                            return;
                        default:
                            ezVar.b1();
                            return;
                    }
                }
            });
            g1f.b(l4, 0.02f, 1.5f);
            this.V1.addView(l4, que.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            py4Var.setVisibility(8);
            textView.setVisibility(8);
            this.f2.setVisibility(8);
            s76 s76Var3 = new s76(context, kqbVar);
            s76Var3.setGravity(17);
            s76Var3.setTextSize(1, 16.0f);
            int i14 = pqb.J6;
            nrb.X(s76Var3, i14, kqbVar);
            nrb.G(s76Var3, i14, kqbVar);
            s76Var3.setOnClickListener(new c0(this, context, kqbVar, (byte) 8));
            g1f.b(s76Var3, 0.02f, 1.5f);
            this.U1.addView(s76Var3, que.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            ge0 ge0Var = new ge0(svb.c(TL_stars.starGiftAttributeModel.class, this.h2.h));
            long j3 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ge0Var.b();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new gm(stargiftattributemodel.document, s76Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = sc6.E(j3, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            s76Var3.setText(gl.F2(sc6.V(null, null, 2131750271, objArr5), true, gl.M(2.6666667f), gl.M(1.0f)));
        }
        this.U1.addView(this.g2, que.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        d1(i5);
    }

    public static void Z0(a aVar, Context context, kqb kqbVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new dz(kqbVar, context, starGift));
        r7 a = aVar.u().a(0, 2131231250);
        a.setContentDescription(sc6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232193, sc6.M0(2131748077, null));
        a.e(3, 2131231812, sc6.M0(2131751719, null));
        a.e(2, 2131232371, sc6.M0(2131745178, null));
    }

    public static void a1(Context context, kqb kqbVar, int i, long j, long j2, by4 by4Var) {
        lw4 c = lw4.c(i);
        mg mgVar = new mg(context, kqbVar, i, j, by4Var);
        hw4 b = c.b(j2);
        if (b != null) {
            mgVar.a(b, null);
            return;
        }
        fw4 fw4Var = new fw4(c, mgVar, j2, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j2;
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tL_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new hc((byte) 0), new ze2(c, fw4Var, (byte) 14));
    }

    public static void c1(kqb kqbVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            nx0 h = ck9.h(1, null, context, false);
            ax0 ax0Var = h.y0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(gl.M(17.0f), gl.M(17.0f), gl.M(17.0f), gl.M(17.0f));
            imageView.setImageResource(2131231122);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = pqb.Fi;
            paint.setColor(pqb.v0(i, kqbVar));
            jrb M = nrb.M(i);
            imageView.setBackground(shapeDrawable);
            nrb.j(imageView, shapeDrawable, M, null, kqbVar);
            linearLayout.addView(imageView, que.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(gl.o());
            textView.setGravity(17);
            textView.setText(sc6.M0(2131749756, null));
            textView.setTextSize(1, 20.0f);
            int i2 = pqb.G6;
            nrb.X(textView, i2, kqbVar);
            linearLayout.addView(textView, que.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            me4.u(14.0f, 2131749755, 1, textView2, null);
            nrb.X(textView2, i2, kqbVar);
            linearLayout.addView(textView2, que.t(-1, -2, 17, 20, 0, 20, 16));
            bn8 bn8Var = new bn8(context, kqbVar);
            int i3 = starGift.gifts_per_round;
            bn8Var.a.l(sc6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            bn8Var.b.setText(sc6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            bn8Var.d.setVisibility(8);
            ImageView imageView2 = bn8Var.c;
            imageView2.setImageResource(2131231910);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            nrb.s(imageView2, i2, kqbVar, mode);
            linearLayout.addView(bn8Var, que.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            bn8 bn8Var2 = new bn8(context, kqbVar);
            bn8Var2.a.l(sc6.M0(2131749762, null), false);
            bn8Var2.b.setText(sc6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            bn8Var2.d.setVisibility(8);
            ImageView imageView3 = bn8Var2.c;
            imageView3.setImageResource(2131231780);
            nrb.s(imageView3, i2, kqbVar, mode);
            linearLayout.addView(bn8Var2, que.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            bn8 bn8Var3 = new bn8(context, kqbVar);
            bn8Var3.a.l(sc6.M0(2131749758, null), false);
            bn8Var3.b.setText(sc6.M0(2131749757, null));
            bn8Var3.d.setVisibility(8);
            ImageView imageView4 = bn8Var3.c;
            imageView4.setImageResource(2131231773);
            nrb.s(imageView4, i2, kqbVar, mode);
            linearLayout.addView(bn8Var3, que.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            d51 d51Var = new d51(kqbVar, context, true);
            d51Var.setOnClickListener(new wy(ax0Var, (byte) 0));
            d51Var.i(kxa.l2(sc6.M0(2131743535, null)), false, true);
            linearLayout.addView(d51Var, que.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            h.O = linearLayout;
            h.show();
        }
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.J0);
        this.j2 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return "";
    }

    public final void b1() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        hw4 hw4Var = this.h2;
        if (hw4Var != null && (tL_starGiftAuctionStateFinished = hw4Var.g) != null && hw4Var.d.title != null) {
            this.c2.a(this.Z1, sc6.a0(null, null, 2131750242, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.h2.d.title));
        }
    }

    public final void d1(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez.d1(boolean):void");
    }

    @Override
    public final void dismiss() {
        lw4.c(this.a).n(this.T1, this);
        super.dismiss();
    }

    @Override
    public final void q(hw4 hw4Var) {
        this.h2 = hw4Var;
        d1(true);
    }
}
