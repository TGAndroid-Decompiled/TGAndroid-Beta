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
public final class e00 extends nz0 implements fx4 {
    public static final y51[] k2 = new y51[1];
    public static final gmb[] l2 = new gmb[1];
    public final TL_stars.StarGift S1;
    public final long T1;
    public final LinearLayout U1;
    public final FrameLayout V1;
    public final TextView W1;
    public final y51 X1;
    public final y51 Y1;
    public final y51 Z1;
    public final y51 a2;
    public final gmb b2;
    public final p c2;
    public final TableRow d2;
    public final c61 e2;
    public final n86 f2;
    public final n86 g2;
    public cx4 h2;
    public final CharSequence i2;
    public ncc j2;

    public e00(Context context, wqb wqbVar, long j, TL_stars.StarGift starGift, xy4 xy4Var) {
        super(context, null, false, false, 1, wqbVar);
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
        this.E1 = hm.L(6.0f);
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
        a aVar = new a(context, wqbVar);
        aVar.I(-1, false);
        aVar.setOccupyStatusBar(false);
        Z0(aVar, context, wqbVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        frameLayout.addView(aVar, dve.o(-1, -2));
        linearLayout.addView(frameLayout);
        lz4 lz4Var = new lz4(this.a, wqbVar, context);
        lz4Var.d0 = true;
        lz4Var.h(starGift, false, false, false, false, false);
        lz4Var.setImageSize(hm.L(100.0f));
        lz4Var.setImageLayer(7);
        lz4Var.K.setVisibility(8);
        frameLayout.addView(lz4Var, dve.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = brb.G6;
        asb.X(textView, i3, wqbVar);
        linearLayout.addView(textView, dve.t(-1, -2, 17, 20, 0, 20, 6));
        n86 n86Var = new n86(context, null);
        this.f2 = n86Var;
        n86Var.setGravity(17);
        n86Var.setText(TextUtils.concat(hm.S2(nd6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", hm.E2(hm.N2(nd6.M0(2131750286, null), -1, 0, new xz(context, wqbVar, starGift, (byte) 0), null), true, hm.L(2.6666667f), hm.L(1.0f))));
        n86Var.setTextSize(1, 14.0f);
        asb.X(n86Var, i3, wqbVar);
        int i4 = brb.J6;
        asb.G(n86Var, i4, wqbVar);
        linearLayout.addView(n86Var, dve.t(-1, -2, 17, 20, 0, 20, 4));
        hmb hmbVar = new hmb(context, wqbVar);
        String M0 = nd6.M0(2131750252, null);
        y51[] y51VarArr = k2;
        hmbVar.g(M0, "", null, y51VarArr);
        this.X1 = y51VarArr[0];
        hmbVar.g(nd6.M0(2131750253, null), "", null, y51VarArr);
        this.Y1 = y51VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(hmbVar, dve.e(-1, -2, 119));
        this.c2 = new p(this, new ei5[1], frameLayout2, (byte) 3);
        TableRow g = hmbVar.g(nd6.M0(2131749327, null), "", null, y51VarArr);
        this.d2 = g;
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
                        new jn8(40, (wqb) null, e00Var.getContext()).show();
                        return;
                    default:
                        e00Var.b1();
                        return;
                }
            }
        });
        this.Z1 = y51VarArr[0];
        gmb[] gmbVarArr = l2;
        hmbVar.g("", "", gmbVarArr, y51VarArr);
        this.a2 = y51VarArr[0];
        this.b2 = gmbVarArr[0];
        linearLayout.addView(frameLayout2, dve.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        n86 n86Var2 = new n86(context, wqbVar);
        this.g2 = n86Var2;
        n86Var2.setGravity(17);
        n86Var2.setTextSize(1, 16.0f);
        asb.X(n86Var2, i4, wqbVar);
        asb.G(n86Var2, i4, wqbVar);
        n86Var2.setOnClickListener(new c0(this, new boolean[1], wqbVar, (byte) 9));
        s1f.b(n86Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new hn(starGift.sticker, n86Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.i2 = spannableStringBuilder;
        } else {
            z = false;
            this.i2 = "";
        }
        c61 c61Var = new c61(wqbVar, context, true);
        this.e2 = c61Var;
        c61Var.f();
        final int i5 = z;
        c61Var.setOnClickListener(new zz(this, j, context, wqbVar, xy4Var, (byte) 0));
        FrameLayout.LayoutParams d = dve.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.u0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(c61Var, d);
        u99 u99Var = this.n1;
        int i8 = this.u0;
        u99Var.setPadding(i8, i5, i8, hm.L(64.0f));
        this.j2.O(i5);
        cx4 l = gx4.c(this.a).l(j2, this);
        this.h2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                hmbVar.g(nd6.M0(2131750260, null), nd6.E(this.h2.f.total_rounds, ','), null, null);
            } else {
                String M02 = nd6.M0(2131750261, null);
                String E = nd6.E(this.h2.f.current_round, ',');
                String E2 = nd6.E(this.h2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                hmbVar.g(M02, nd6.a0(null, null, 2131747523, objArr), null, null);
            }
        }
        cx4 cx4Var = this.h2;
        if (cx4Var != null && (tL_starGiftAuctionState = cx4Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.h2.f.rounds.get(i9);
                int i10 = size - 1;
                cx4 cx4Var2 = this.h2;
                if (i9 < i10) {
                    i = 1;
                    i2 = cx4Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = cx4Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = nd6.a0(null, null, 2131750259, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = nd6.a0(null, null, 2131750257, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = nd6.c0(i13);
                    String c02 = nd6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = nd6.a0(null, null, 2131750258, objArr4);
                } else {
                    G = nd6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                hmbVar.g(a0, G, null, null);
            }
        }
        cx4 cx4Var3 = this.h2;
        if (cx4Var3 != null && cx4Var3.h != null) {
            c00 c00Var = new c00(this, context, wqbVar, new uz(this, i5), new x10((byte) 1), new x10((byte) 1), new x10((byte) 1), new x10((byte) 1), new x10((byte) 1), new x10((byte) 1));
            c00Var.d(new uwa(1, 1));
            c00Var.setPreviewingAttributes(this.h2.h);
            c00Var.removeView(c00Var.Q);
            this.V1.addView(c00Var, i5, dve.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.W1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(hm.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            cx4 cx4Var4 = this.h2;
            if (cx4Var4.g != null) {
                textView2.setText(nd6.M0(2131750292, null));
            } else if (cx4Var4.g(ConnectionsManager.getInstance(aec.t0).getCurrentTime())) {
                textView2.setText(nd6.M0(2131750055, null));
            } else {
                textView2.setText(nd6.M0(2131750056, null));
            }
            textView2.setBackground(brb.Z(i5, 285212671, 13, 13));
            textView2.setPadding(hm.L(12.0f), i5, hm.L(12.0f), i5);
            TextView l3 = um8.l(this.V1, textView2, dve.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            l3.setTypeface(hm.o());
            l3.setTextSize(1, 21.0f);
            l3.setText(str2);
            l3.setGravity(17);
            l3.setTextColor(-1);
            TextView l4 = um8.l(this.V1, l3, dve.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            l4.setTextSize(1, 13.0f);
            l4.setText(hm.E2(nd6.M0(2131750279, null), i5, hm.L(2.6666667f), hm.L(1.0f)));
            l4.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
            l4.setGravity(17);
            l4.setTextColor(-1342177281);
            l4.setOnClickListener(new View.OnClickListener(this) {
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
                            new jn8(40, (wqb) null, e00Var.getContext()).show();
                            return;
                        default:
                            e00Var.b1();
                            return;
                    }
                }
            });
            s1f.b(l4, 0.02f, 1.5f);
            this.V1.addView(l4, dve.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            lz4Var.setVisibility(8);
            textView.setVisibility(8);
            this.f2.setVisibility(8);
            n86 n86Var3 = new n86(context, wqbVar);
            n86Var3.setGravity(17);
            n86Var3.setTextSize(1, 16.0f);
            int i14 = brb.J6;
            asb.X(n86Var3, i14, wqbVar);
            asb.G(n86Var3, i14, wqbVar);
            n86Var3.setOnClickListener(new c0(this, context, wqbVar, (byte) 8));
            s1f.b(n86Var3, 0.02f, 1.5f);
            this.U1.addView(n86Var3, dve.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            gf0 gf0Var = new gf0(cwb.c(TL_stars.starGiftAttributeModel.class, this.h2.h));
            long j3 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) gf0Var.b();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new hn(stargiftattributemodel.document, n86Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = nd6.E(j3, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            n86Var3.setText(hm.E2(nd6.V(null, null, 2131750247, objArr5), true, hm.L(2.6666667f), hm.L(1.0f)));
        }
        this.U1.addView(this.g2, dve.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        d1(i5);
    }

    public static void Z0(a aVar, Context context, wqb wqbVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new d00(wqbVar, context, starGift));
        r7 a = aVar.u().a(0, 2131231248);
        a.setContentDescription(nd6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232191, nd6.M0(2131748053, null));
        a.e(3, 2131231810, nd6.M0(2131751695, null));
        a.e(2, 2131232369, nd6.M0(2131745154, null));
    }

    public static void a1(Context context, wqb wqbVar, int i, long j, long j2, xy4 xy4Var) {
        gx4 c = gx4.c(i);
        nh nhVar = new nh(context, wqbVar, i, j, xy4Var);
        cx4 b = c.b(j2);
        if (b != null) {
            nhVar.a(b, null);
            return;
        }
        ax4 ax4Var = new ax4(c, nhVar, j2, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j2;
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tL_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new lc((byte) 0), new wf2(c, ax4Var, (byte) 16));
    }

    public static void c1(wqb wqbVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            my0 h = mk9.h(1, null, context, false);
            zx0 zx0Var = h.y0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(hm.L(17.0f), hm.L(17.0f), hm.L(17.0f), hm.L(17.0f));
            imageView.setImageResource(2131231120);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = brb.Fi;
            paint.setColor(brb.v0(i, wqbVar));
            wrb M = asb.M(i);
            imageView.setBackground(shapeDrawable);
            asb.j(imageView, shapeDrawable, M, null, wqbVar);
            linearLayout.addView(imageView, dve.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(hm.o());
            textView.setGravity(17);
            textView.setText(nd6.M0(2131749732, null));
            textView.setTextSize(1, 20.0f);
            int i2 = brb.G6;
            asb.X(textView, i2, wqbVar);
            linearLayout.addView(textView, dve.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            te4.u(14.0f, 2131749731, 1, textView2, null);
            asb.X(textView2, i2, wqbVar);
            linearLayout.addView(textView2, dve.t(-1, -2, 17, 20, 0, 20, 16));
            kn8 kn8Var = new kn8(context, wqbVar);
            int i3 = starGift.gifts_per_round;
            kn8Var.a.l(nd6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            kn8Var.b.setText(nd6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            kn8Var.d.setVisibility(8);
            ImageView imageView2 = kn8Var.c;
            imageView2.setImageResource(2131231908);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            asb.s(imageView2, i2, wqbVar, mode);
            linearLayout.addView(kn8Var, dve.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            kn8 kn8Var2 = new kn8(context, wqbVar);
            kn8Var2.a.l(nd6.M0(2131749738, null), false);
            kn8Var2.b.setText(nd6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            kn8Var2.d.setVisibility(8);
            ImageView imageView3 = kn8Var2.c;
            imageView3.setImageResource(2131231778);
            asb.s(imageView3, i2, wqbVar, mode);
            linearLayout.addView(kn8Var2, dve.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            kn8 kn8Var3 = new kn8(context, wqbVar);
            kn8Var3.a.l(nd6.M0(2131749734, null), false);
            kn8Var3.b.setText(nd6.M0(2131749733, null));
            kn8Var3.d.setVisibility(8);
            ImageView imageView4 = kn8Var3.c;
            imageView4.setImageResource(2131231771);
            asb.s(imageView4, i2, wqbVar, mode);
            linearLayout.addView(kn8Var3, dve.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            c61 c61Var = new c61(wqbVar, context, true);
            c61Var.setOnClickListener(new wz(zx0Var, (byte) 0));
            c61Var.i(sxa.l2(nd6.M0(2131743511, null)), false, true);
            linearLayout.addView(c61Var, dve.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            h.O = linearLayout;
            h.show();
        }
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.J0);
        this.j2 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return "";
    }

    public final void b1() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        cx4 cx4Var = this.h2;
        if (cx4Var != null && (tL_starGiftAuctionStateFinished = cx4Var.g) != null && cx4Var.d.title != null) {
            this.c2.a(this.Z1, nd6.a0(null, null, 2131750218, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.h2.d.title));
        }
    }

    public final void d1(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e00.d1(boolean):void");
    }

    @Override
    public final void dismiss() {
        gx4.c(this.a).n(this.T1, this);
        super.dismiss();
    }

    @Override
    public final void q(cx4 cx4Var) {
        this.h2 = cx4Var;
        d1(true);
    }
}
