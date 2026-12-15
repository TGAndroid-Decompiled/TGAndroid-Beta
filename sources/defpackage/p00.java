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
public final class p00 extends wz0 implements g05 {
    public static final k61[] g2 = new k61[1];
    public static final otb[] h2 = new otb[1];
    public final TL_stars.StarGift O1;
    public final long P1;
    public final LinearLayout Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final k61 T1;
    public final k61 U1;
    public final k61 V1;
    public final k61 W1;
    public final otb X1;
    public final p Y1;
    public final TableRow Z1;
    public final o61 a2;
    public final id6 b2;
    public final id6 c2;
    public d05 d2;
    public final CharSequence e2;
    public vjc f2;

    public p00(Context context, cyb cybVar, long j, TL_stars.StarGift starGift, y25 y25Var) {
        super(context, null, false, false, 1, cybVar);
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
        this.A1 = bm.M(6.0f);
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
        a aVar = new a(context, cybVar);
        aVar.L(-1, false);
        aVar.setOccupyStatusBar(false);
        T0(aVar, context, cybVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.addView(aVar, l3f.o(-1, -2));
        linearLayout.addView(frameLayout);
        m35 m35Var = new m35(this.a, cybVar, context);
        m35Var.e0 = true;
        m35Var.h(starGift, false, false, false, false, false);
        m35Var.setImageSize(bm.M(100.0f));
        m35Var.setImageLayer(7);
        m35Var.K.setVisibility(8);
        frameLayout.addView(m35Var, l3f.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = gyb.A6;
        izb.X(textView, i3, cybVar);
        linearLayout.addView(textView, l3f.t(-1, -2, 17, 20, 0, 20, 6));
        id6 id6Var = new id6(context, null);
        this.b2 = id6Var;
        id6Var.setGravity(17);
        id6Var.setText(TextUtils.concat(bm.V2(ki6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", bm.H2(bm.Q2(ki6.M0(2131750308, null), -1, 0, new i00(context, cybVar, starGift, (byte) 0), null), true, bm.M(2.6666667f), bm.M(1.0f))));
        id6Var.setTextSize(1, 14.0f);
        izb.X(id6Var, i3, cybVar);
        int i4 = gyb.D6;
        izb.G(id6Var, i4, cybVar);
        linearLayout.addView(id6Var, l3f.t(-1, -2, 17, 20, 0, 20, 4));
        ptb ptbVar = new ptb(context, cybVar);
        String M0 = ki6.M0(2131750274, null);
        k61[] k61VarArr = g2;
        ptbVar.g(M0, "", null, k61VarArr);
        this.T1 = k61VarArr[0];
        ptbVar.g(ki6.M0(2131750275, null), "", null, k61VarArr);
        this.U1 = k61VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(ptbVar, l3f.e(-1, -2, 119));
        this.Y1 = new p(this, new xm5[1], frameLayout2, (byte) 3);
        TableRow g = ptbVar.g(ki6.M0(2131749326, null), "", null, k61VarArr);
        this.Z1 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final p00 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p00 p00Var = this.b;
                switch (b) {
                    case 0:
                        new ut8(40, (cyb) null, p00Var.getContext()).show();
                        return;
                    default:
                        p00Var.V0();
                        return;
                }
            }
        });
        this.V1 = k61VarArr[0];
        otb[] otbVarArr = h2;
        ptbVar.g("", "", otbVarArr, k61VarArr);
        this.W1 = k61VarArr[0];
        this.X1 = otbVarArr[0];
        linearLayout.addView(frameLayout2, l3f.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        id6 id6Var2 = new id6(context, cybVar);
        this.c2 = id6Var2;
        id6Var2.setGravity(17);
        id6Var2.setTextSize(1, 16.0f);
        izb.X(id6Var2, i4, cybVar);
        izb.G(id6Var2, i4, cybVar);
        id6Var2.setOnClickListener(new c0(this, new boolean[1], cybVar, (byte) 9));
        v9f.b(id6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new bn(starGift.sticker, id6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.e2 = spannableStringBuilder;
        } else {
            z = false;
            this.e2 = "";
        }
        o61 o61Var = new o61(cybVar, context, true);
        this.a2 = o61Var;
        o61Var.f();
        final int i5 = z;
        o61Var.setOnClickListener(new k00(this, j, context, cybVar, y25Var, (byte) 0));
        FrameLayout.LayoutParams d = l3f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(o61Var, d);
        gg9 gg9Var = this.j1;
        int i8 = this.s0;
        gg9Var.setPadding(i8, i5, i8, bm.M(64.0f));
        this.f2.O(i5);
        d05 l = h05.c(this.a).l(j2, this);
        this.d2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                ptbVar.g(ki6.M0(2131750282, null), ki6.E(this.d2.f.total_rounds, ','), null, null);
            } else {
                String M02 = ki6.M0(2131750283, null);
                String E = ki6.E(this.d2.f.current_round, ',');
                String E2 = ki6.E(this.d2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                ptbVar.g(M02, ki6.a0(null, null, 2131747470, objArr), null, null);
            }
        }
        d05 d05Var = this.d2;
        if (d05Var != null && (tL_starGiftAuctionState = d05Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.d2.f.rounds.get(i9);
                int i10 = size - 1;
                d05 d05Var2 = this.d2;
                if (i9 < i10) {
                    i = 1;
                    i2 = d05Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = d05Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = ki6.a0(null, null, 2131750281, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = ki6.a0(null, null, 2131750279, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = ki6.c0(i13);
                    String c02 = ki6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = ki6.a0(null, null, 2131750280, objArr4);
                } else {
                    G = ki6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                ptbVar.g(a0, G, null, null);
            }
        }
        d05 d05Var3 = this.d2;
        if (d05Var3 != null && d05Var3.h != null) {
            n00 n00Var = new n00(this, context, cybVar, new f00(this, i5), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1));
            n00Var.d(new w3b(1, 1));
            n00Var.setPreviewingAttributes(this.d2.h);
            n00Var.removeView(n00Var.R);
            this.R1.addView(n00Var, i5, l3f.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.S1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(bm.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            d05 d05Var4 = this.d2;
            if (d05Var4.g != null) {
                textView2.setText(ki6.M0(2131750314, null));
            } else if (d05Var4.g(ConnectionsManager.getInstance(ilc.t0).getCurrentTime())) {
                textView2.setText(ki6.M0(2131750077, null));
            } else {
                textView2.setText(ki6.M0(2131750078, null));
            }
            textView2.setBackground(gyb.W(i5, 285212671, 13, 13));
            textView2.setPadding(bm.M(12.0f), i5, bm.M(12.0f), i5);
            TextView l2 = ft8.l(this.R1, textView2, l3f.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            l2.setTypeface(bm.o());
            l2.setTextSize(1, 21.0f);
            l2.setText(str2);
            l2.setGravity(17);
            l2.setTextColor(-1);
            TextView l3 = ft8.l(this.R1, l2, l3f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            l3.setTextSize(1, 13.0f);
            l3.setText(bm.H2(ki6.M0(2131750301, null), i5, bm.M(2.6666667f), bm.M(1.0f)));
            l3.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            l3.setGravity(17);
            l3.setTextColor(-1342177281);
            l3.setOnClickListener(new View.OnClickListener(this) {
                public final p00 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    p00 p00Var = this.b;
                    switch (b) {
                        case 0:
                            new ut8(40, (cyb) null, p00Var.getContext()).show();
                            return;
                        default:
                            p00Var.V0();
                            return;
                    }
                }
            });
            v9f.b(l3, 0.02f, 1.5f);
            this.R1.addView(l3, l3f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            m35Var.setVisibility(8);
            textView.setVisibility(8);
            this.b2.setVisibility(8);
            id6 id6Var3 = new id6(context, cybVar);
            id6Var3.setGravity(17);
            id6Var3.setTextSize(1, 16.0f);
            int i14 = gyb.D6;
            izb.X(id6Var3, i14, cybVar);
            izb.G(id6Var3, i14, cybVar);
            id6Var3.setOnClickListener(new c0(this, context, cybVar, (byte) 8));
            v9f.b(id6Var3, 0.02f, 1.5f);
            this.Q1.addView(id6Var3, l3f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            pf0 pf0Var = new pf0(n3c.c(TL_stars.starGiftAttributeModel.class, this.d2.h));
            long j3 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) pf0Var.b();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new bn(stargiftattributemodel.document, id6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = ki6.E(j3, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            id6Var3.setText(bm.H2(ki6.V(null, null, 2131750269, objArr5), true, bm.M(2.6666667f), bm.M(1.0f)));
        }
        this.Q1.addView(this.c2, l3f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        X0(i5);
    }

    public static void T0(a aVar, Context context, cyb cybVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new o00(cybVar, context, starGift));
        t7 a = aVar.x().a(0, 2131231250);
        a.setContentDescription(ki6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232195, ki6.M0(2131748042, null));
        a.e(3, 2131231813, ki6.M0(2131751721, null));
        a.e(2, 2131232373, ki6.M0(2131745092, null));
    }

    public static void U0(Context context, cyb cybVar, int i, long j, long j2, y25 y25Var) {
        h05 c = h05.c(i);
        hh hhVar = new hh(context, cybVar, i, j, y25Var);
        d05 b = c.b(j2);
        if (b != null) {
            hhVar.a(b, null);
            return;
        }
        b05 b05Var = new b05(c, hhVar, j2, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j2;
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tL_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new tc((byte) 0), new xg2(c, b05Var, (byte) 13));
    }

    public static void W0(cyb cybVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            vy0 g = ss9.g(1, null, context, false);
            iy0 iy0Var = g.w0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(bm.M(17.0f), bm.M(17.0f), bm.M(17.0f), bm.M(17.0f));
            imageView.setImageResource(2131231122);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = gyb.xi;
            paint.setColor(gyb.u0(i, cybVar));
            ezb M = izb.M(i);
            imageView.setBackground(shapeDrawable);
            izb.j(imageView, shapeDrawable, M, null, cybVar);
            linearLayout.addView(imageView, l3f.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setGravity(17);
            textView.setText(ki6.M0(2131749755, null));
            textView.setTextSize(1, 20.0f);
            int i2 = gyb.A6;
            izb.X(textView, i2, cybVar);
            linearLayout.addView(textView, l3f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            jo4.u(14.0f, 2131749754, 1, textView2, null);
            izb.X(textView2, i2, cybVar);
            linearLayout.addView(textView2, l3f.t(-1, -2, 17, 20, 0, 20, 16));
            vt8 vt8Var = new vt8(context, cybVar);
            int i3 = starGift.gifts_per_round;
            vt8Var.a.l(ki6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            vt8Var.b.setText(ki6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            vt8Var.d.setVisibility(8);
            ImageView imageView2 = vt8Var.c;
            imageView2.setImageResource(2131231911);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            izb.s(imageView2, i2, cybVar, mode);
            linearLayout.addView(vt8Var, l3f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            vt8 vt8Var2 = new vt8(context, cybVar);
            vt8Var2.a.l(ki6.M0(2131749761, null), false);
            vt8Var2.b.setText(ki6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            vt8Var2.d.setVisibility(8);
            ImageView imageView3 = vt8Var2.c;
            imageView3.setImageResource(2131231781);
            izb.s(imageView3, i2, cybVar, mode);
            linearLayout.addView(vt8Var2, l3f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            vt8 vt8Var3 = new vt8(context, cybVar);
            vt8Var3.a.l(ki6.M0(2131749757, null), false);
            vt8Var3.b.setText(ki6.M0(2131749756, null));
            vt8Var3.d.setVisibility(8);
            ImageView imageView4 = vt8Var3.c;
            imageView4.setImageResource(2131231774);
            izb.s(imageView4, i2, cybVar, mode);
            linearLayout.addView(vt8Var3, l3f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            o61 o61Var = new o61(cybVar, context, true);
            o61Var.setOnClickListener(new h00(iy0Var, (byte) 0));
            o61Var.i(v4b.g2(ki6.M0(2131743446, null)), false, true);
            linearLayout.addView(o61Var, l3f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            g.N = linearLayout;
            g.show();
        }
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        vjc vjcVar = new vjc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.H0);
        this.f2 = vjcVar;
        vjcVar.r = false;
        return vjcVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    public final void V0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        d05 d05Var = this.d2;
        if (d05Var != null && (tL_starGiftAuctionStateFinished = d05Var.g) != null && d05Var.d.title != null) {
            this.Y1.a(this.V1, ki6.a0(null, null, 2131750240, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.d2.d.title));
        }
    }

    public final void X0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p00.X0(boolean):void");
    }

    @Override
    public final void dismiss() {
        h05.c(this.a).n(this.P1, this);
        super.dismiss();
    }

    @Override
    public final void q(d05 d05Var) {
        this.d2 = d05Var;
        X0(true);
    }
}
