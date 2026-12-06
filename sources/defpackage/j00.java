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
public final class j00 extends rz0 implements lz4 {
    public static final c61[] g2 = new c61[1];
    public static final yqb[] h2 = new yqb[1];
    public final TL_stars.StarGift O1;
    public final long P1;
    public final LinearLayout Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final c61 T1;
    public final c61 U1;
    public final c61 V1;
    public final c61 W1;
    public final yqb X1;
    public final p Y1;
    public final TableRow Z1;
    public final g61 a2;
    public final db6 b2;
    public final db6 c2;
    public iz4 d2;
    public final CharSequence e2;
    public hhc f2;

    public j00(Context context, nvb nvbVar, long j, TL_stars.StarGift starGift, c15 c15Var) {
        super(context, null, false, false, 1, nvbVar);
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
        this.A1 = ul.M(6.0f);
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
        a aVar = new a(context, nvbVar);
        aVar.L(-1, false);
        aVar.setOccupyStatusBar(false);
        T0(aVar, context, nvbVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.addView(aVar, n0f.o(-1, -2));
        linearLayout.addView(frameLayout);
        q15 q15Var = new q15(this.a, nvbVar, context);
        q15Var.e0 = true;
        q15Var.h(starGift, false, false, false, false, false);
        q15Var.setImageSize(ul.M(100.0f));
        q15Var.setImageLayer(7);
        q15Var.K.setVisibility(8);
        frameLayout.addView(q15Var, n0f.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = svb.G6;
        qwb.X(textView, i3, nvbVar);
        linearLayout.addView(textView, n0f.t(-1, -2, 17, 20, 0, 20, 6));
        db6 db6Var = new db6(context, null);
        this.b2 = db6Var;
        db6Var.setGravity(17);
        db6Var.setText(TextUtils.concat(ul.U2(fg6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", ul.G2(ul.P2(fg6.M0(2131750311, null), -1, 0, new c00(context, nvbVar, starGift, (byte) 0), null), true, ul.M(2.6666667f), ul.M(1.0f))));
        db6Var.setTextSize(1, 14.0f);
        qwb.X(db6Var, i3, nvbVar);
        int i4 = svb.J6;
        qwb.G(db6Var, i4, nvbVar);
        linearLayout.addView(db6Var, n0f.t(-1, -2, 17, 20, 0, 20, 4));
        zqb zqbVar = new zqb(context, nvbVar);
        String M0 = fg6.M0(2131750277, null);
        c61[] c61VarArr = g2;
        zqbVar.g(M0, "", null, c61VarArr);
        this.T1 = c61VarArr[0];
        zqbVar.g(fg6.M0(2131750278, null), "", null, c61VarArr);
        this.U1 = c61VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(zqbVar, n0f.e(-1, -2, 119));
        this.Y1 = new p(this, new uk5[1], frameLayout2, (byte) 3);
        TableRow g = zqbVar.g(fg6.M0(2131749352, null), "", null, c61VarArr);
        this.Z1 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final j00 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j00 j00Var = this.b;
                switch (b) {
                    case 0:
                        new tr8(40, (nvb) null, j00Var.getContext()).show();
                        return;
                    default:
                        j00Var.V0();
                        return;
                }
            }
        });
        this.V1 = c61VarArr[0];
        yqb[] yqbVarArr = h2;
        zqbVar.g("", "", yqbVarArr, c61VarArr);
        this.W1 = c61VarArr[0];
        this.X1 = yqbVarArr[0];
        linearLayout.addView(frameLayout2, n0f.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        db6 db6Var2 = new db6(context, nvbVar);
        this.c2 = db6Var2;
        db6Var2.setGravity(17);
        db6Var2.setTextSize(1, 16.0f);
        qwb.X(db6Var2, i4, nvbVar);
        qwb.G(db6Var2, i4, nvbVar);
        db6Var2.setOnClickListener(new c0(this, new boolean[1], nvbVar, (byte) 9));
        b7f.b(db6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new um(starGift.sticker, db6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.e2 = spannableStringBuilder;
        } else {
            z = false;
            this.e2 = "";
        }
        g61 g61Var = new g61(nvbVar, context, true);
        this.a2 = g61Var;
        g61Var.f();
        final int i5 = z;
        g61Var.setOnClickListener(new e00(this, j, context, nvbVar, c15Var, (byte) 0));
        FrameLayout.LayoutParams d = n0f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(g61Var, d);
        ce9 ce9Var = this.j1;
        int i8 = this.s0;
        ce9Var.setPadding(i8, i5, i8, ul.M(64.0f));
        this.f2.O(i5);
        iz4 l = mz4.c(this.a).l(j2, this);
        this.d2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                zqbVar.g(fg6.M0(2131750285, null), fg6.E(this.d2.f.total_rounds, ','), null, null);
            } else {
                String M02 = fg6.M0(2131750286, null);
                String E = fg6.E(this.d2.f.current_round, ',');
                String E2 = fg6.E(this.d2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                zqbVar.g(M02, fg6.a0(null, null, 2131747503, objArr), null, null);
            }
        }
        iz4 iz4Var = this.d2;
        if (iz4Var != null && (tL_starGiftAuctionState = iz4Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.d2.f.rounds.get(i9);
                int i10 = size - 1;
                iz4 iz4Var2 = this.d2;
                if (i9 < i10) {
                    i = 1;
                    i2 = iz4Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = iz4Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = fg6.a0(null, null, 2131750284, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = fg6.a0(null, null, 2131750282, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = fg6.c0(i13);
                    String c02 = fg6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = fg6.a0(null, null, 2131750283, objArr4);
                } else {
                    G = fg6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                zqbVar.g(a0, G, null, null);
            }
        }
        iz4 iz4Var3 = this.d2;
        if (iz4Var3 != null && iz4Var3.h != null) {
            h00 h00Var = new h00(this, context, nvbVar, new zz(this, i5), new b20((byte) 1), new b20((byte) 1), new b20((byte) 1), new b20((byte) 1), new b20((byte) 1), new b20((byte) 1));
            h00Var.d(new o1b(1, 1));
            h00Var.setPreviewingAttributes(this.d2.h);
            h00Var.removeView(h00Var.Q);
            this.R1.addView(h00Var, i5, n0f.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.S1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(ul.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            iz4 iz4Var4 = this.d2;
            if (iz4Var4.g != null) {
                textView2.setText(fg6.M0(2131750317, null));
            } else if (iz4Var4.g(ConnectionsManager.getInstance(uic.t0).getCurrentTime())) {
                textView2.setText(fg6.M0(2131750080, null));
            } else {
                textView2.setText(fg6.M0(2131750081, null));
            }
            textView2.setBackground(svb.Z(i5, 285212671, 13, 13));
            textView2.setPadding(ul.M(12.0f), i5, ul.M(12.0f), i5);
            TextView l2 = er8.l(this.R1, textView2, n0f.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            l2.setTypeface(ul.o());
            l2.setTextSize(1, 21.0f);
            l2.setText(str2);
            l2.setGravity(17);
            l2.setTextColor(-1);
            TextView l3 = er8.l(this.R1, l2, n0f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            l3.setTextSize(1, 13.0f);
            l3.setText(ul.G2(fg6.M0(2131750304, null), i5, ul.M(2.6666667f), ul.M(1.0f)));
            l3.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
            l3.setGravity(17);
            l3.setTextColor(-1342177281);
            l3.setOnClickListener(new View.OnClickListener(this) {
                public final j00 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    j00 j00Var = this.b;
                    switch (b) {
                        case 0:
                            new tr8(40, (nvb) null, j00Var.getContext()).show();
                            return;
                        default:
                            j00Var.V0();
                            return;
                    }
                }
            });
            b7f.b(l3, 0.02f, 1.5f);
            this.R1.addView(l3, n0f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            q15Var.setVisibility(8);
            textView.setVisibility(8);
            this.b2.setVisibility(8);
            db6 db6Var3 = new db6(context, nvbVar);
            db6Var3.setGravity(17);
            db6Var3.setTextSize(1, 16.0f);
            int i14 = svb.J6;
            qwb.X(db6Var3, i14, nvbVar);
            qwb.G(db6Var3, i14, nvbVar);
            db6Var3.setOnClickListener(new c0(this, context, nvbVar, (byte) 8));
            b7f.b(db6Var3, 0.02f, 1.5f);
            this.Q1.addView(db6Var3, n0f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            jf0 jf0Var = new jf0(u0c.c(TL_stars.starGiftAttributeModel.class, this.d2.h));
            long j3 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) jf0Var.b();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new um(stargiftattributemodel.document, db6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = fg6.E(j3, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            db6Var3.setText(ul.G2(fg6.V(null, null, 2131750272, objArr5), true, ul.M(2.6666667f), ul.M(1.0f)));
        }
        this.Q1.addView(this.c2, n0f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        X0(i5);
    }

    public static void T0(a aVar, Context context, nvb nvbVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new i00(nvbVar, context, starGift));
        t7 a = aVar.x().a(0, 2131231250);
        a.setContentDescription(fg6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232193, fg6.M0(2131748075, null));
        a.e(3, 2131231812, fg6.M0(2131751720, null));
        a.e(2, 2131232371, fg6.M0(2131745131, null));
    }

    public static void U0(Context context, nvb nvbVar, int i, long j, long j2, c15 c15Var) {
        mz4 c = mz4.c(i);
        bh bhVar = new bh(context, nvbVar, i, j, c15Var);
        iz4 b = c.b(j2);
        if (b != null) {
            bhVar.a(b, null);
            return;
        }
        gz4 gz4Var = new gz4(c, bhVar, j2, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j2;
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tL_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new sc((byte) 0), new lg2(c, gz4Var, (byte) 14));
    }

    public static void W0(nvb nvbVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            qy0 h = to9.h(1, null, context, false);
            dy0 dy0Var = h.w0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(ul.M(17.0f), ul.M(17.0f), ul.M(17.0f), ul.M(17.0f));
            imageView.setImageResource(2131231122);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = svb.Di;
            paint.setColor(svb.w0(i, nvbVar));
            mwb M = qwb.M(i);
            imageView.setBackground(shapeDrawable);
            qwb.j(imageView, shapeDrawable, M, null, nvbVar);
            linearLayout.addView(imageView, n0f.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(ul.o());
            textView.setGravity(17);
            textView.setText(fg6.M0(2131749757, null));
            textView.setTextSize(1, 20.0f);
            int i2 = svb.G6;
            qwb.X(textView, i2, nvbVar);
            linearLayout.addView(textView, n0f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            xg4.u(14.0f, 2131749756, 1, textView2, null);
            qwb.X(textView2, i2, nvbVar);
            linearLayout.addView(textView2, n0f.t(-1, -2, 17, 20, 0, 20, 16));
            ur8 ur8Var = new ur8(context, nvbVar);
            int i3 = starGift.gifts_per_round;
            ur8Var.a.l(fg6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            ur8Var.b.setText(fg6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            ur8Var.d.setVisibility(8);
            ImageView imageView2 = ur8Var.c;
            imageView2.setImageResource(2131231910);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            qwb.s(imageView2, i2, nvbVar, mode);
            linearLayout.addView(ur8Var, n0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ur8 ur8Var2 = new ur8(context, nvbVar);
            ur8Var2.a.l(fg6.M0(2131749763, null), false);
            ur8Var2.b.setText(fg6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            ur8Var2.d.setVisibility(8);
            ImageView imageView3 = ur8Var2.c;
            imageView3.setImageResource(2131231780);
            qwb.s(imageView3, i2, nvbVar, mode);
            linearLayout.addView(ur8Var2, n0f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ur8 ur8Var3 = new ur8(context, nvbVar);
            ur8Var3.a.l(fg6.M0(2131749759, null), false);
            ur8Var3.b.setText(fg6.M0(2131749758, null));
            ur8Var3.d.setVisibility(8);
            ImageView imageView4 = ur8Var3.c;
            imageView4.setImageResource(2131231773);
            qwb.s(imageView4, i2, nvbVar, mode);
            linearLayout.addView(ur8Var3, n0f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            g61 g61Var = new g61(nvbVar, context, true);
            g61Var.setOnClickListener(new b00(dy0Var, (byte) 0));
            g61Var.i(m2b.f2(fg6.M0(2131743485, null)), false, true);
            linearLayout.addView(g61Var, n0f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            h.N = linearLayout;
            h.show();
        }
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.H0);
        this.f2 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    public final void V0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        iz4 iz4Var = this.d2;
        if (iz4Var != null && (tL_starGiftAuctionStateFinished = iz4Var.g) != null && iz4Var.d.title != null) {
            this.Y1.a(this.V1, fg6.a0(null, null, 2131750243, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.d2.d.title));
        }
    }

    public final void X0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j00.X0(boolean):void");
    }

    @Override
    public final void dismiss() {
        mz4.c(this.a).n(this.P1, this);
        super.dismiss();
    }

    @Override
    public final void r(iz4 iz4Var) {
        this.d2 = iz4Var;
        X0(true);
    }
}
