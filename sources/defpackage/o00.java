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
public final class o00 extends wz0 implements nz4 {
    public static final h61[] g2 = new h61[1];
    public static final prb[] h2 = new prb[1];
    public final TL_stars.StarGift O1;
    public final long P1;
    public final LinearLayout Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final h61 T1;
    public final h61 U1;
    public final h61 V1;
    public final h61 W1;
    public final prb X1;
    public final p Y1;
    public final TableRow Z1;
    public final l61 a2;
    public final hc6 b2;
    public final hc6 c2;
    public kz4 d2;
    public final CharSequence e2;
    public rhc f2;

    public o00(Context context, ewb ewbVar, long j, TL_stars.StarGift starGift, g25 g25Var) {
        super(context, null, false, false, 1, ewbVar);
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
        this.A1 = am.M(6.0f);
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
        a aVar = new a(context, ewbVar);
        aVar.L(-1, false);
        aVar.setOccupyStatusBar(false);
        T0(aVar, context, ewbVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.addView(aVar, b1f.o(-1, -2));
        linearLayout.addView(frameLayout);
        u25 u25Var = new u25(this.a, ewbVar, context);
        u25Var.e0 = true;
        u25Var.h(starGift, false, false, false, false, false);
        u25Var.setImageSize(am.M(100.0f));
        u25Var.setImageLayer(7);
        u25Var.K.setVisibility(8);
        frameLayout.addView(u25Var, b1f.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(am.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = jwb.G6;
        hxb.X(textView, i3, ewbVar);
        linearLayout.addView(textView, b1f.t(-1, -2, 17, 20, 0, 20, 6));
        hc6 hc6Var = new hc6(context, null);
        this.b2 = hc6Var;
        hc6Var.setGravity(17);
        hc6Var.setText(TextUtils.concat(am.V2(jh6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", am.H2(am.Q2(jh6.M0(2131750312, null), -1, 0, new h00(context, ewbVar, starGift, (byte) 0), null), true, am.M(2.6666667f), am.M(1.0f))));
        hc6Var.setTextSize(1, 14.0f);
        hxb.X(hc6Var, i3, ewbVar);
        int i4 = jwb.J6;
        hxb.G(hc6Var, i4, ewbVar);
        linearLayout.addView(hc6Var, b1f.t(-1, -2, 17, 20, 0, 20, 4));
        qrb qrbVar = new qrb(context, ewbVar);
        String M0 = jh6.M0(2131750278, null);
        h61[] h61VarArr = g2;
        qrbVar.g(M0, "", null, h61VarArr);
        this.T1 = h61VarArr[0];
        qrbVar.g(jh6.M0(2131750279, null), "", null, h61VarArr);
        this.U1 = h61VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(qrbVar, b1f.e(-1, -2, 119));
        this.Y1 = new p(this, new xl5[1], frameLayout2, (byte) 3);
        TableRow g = qrbVar.g(jh6.M0(2131749335, null), "", null, h61VarArr);
        this.Z1 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final o00 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                o00 o00Var = this.b;
                switch (b) {
                    case 0:
                        new os8(40, (ewb) null, o00Var.getContext()).show();
                        return;
                    default:
                        o00Var.V0();
                        return;
                }
            }
        });
        this.V1 = h61VarArr[0];
        prb[] prbVarArr = h2;
        qrbVar.g("", "", prbVarArr, h61VarArr);
        this.W1 = h61VarArr[0];
        this.X1 = prbVarArr[0];
        linearLayout.addView(frameLayout2, b1f.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        hc6 hc6Var2 = new hc6(context, ewbVar);
        this.c2 = hc6Var2;
        hc6Var2.setGravity(17);
        hc6Var2.setTextSize(1, 16.0f);
        hxb.X(hc6Var2, i4, ewbVar);
        hxb.G(hc6Var2, i4, ewbVar);
        hc6Var2.setOnClickListener(new c0(this, new boolean[1], ewbVar, (byte) 9));
        n7f.b(hc6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new an(starGift.sticker, hc6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.e2 = spannableStringBuilder;
        } else {
            z = false;
            this.e2 = "";
        }
        l61 l61Var = new l61(ewbVar, context, true);
        this.a2 = l61Var;
        l61Var.f();
        final int i5 = z;
        l61Var.setOnClickListener(new j00(this, j, context, ewbVar, g25Var, (byte) 0));
        FrameLayout.LayoutParams d = b1f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(l61Var, d);
        ye9 ye9Var = this.j1;
        int i8 = this.s0;
        ye9Var.setPadding(i8, i5, i8, am.M(64.0f));
        this.f2.O(i5);
        kz4 l = oz4.c(this.a).l(j2, this);
        this.d2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                qrbVar.g(jh6.M0(2131750286, null), jh6.E(this.d2.f.total_rounds, ','), null, null);
            } else {
                String M02 = jh6.M0(2131750287, null);
                String E = jh6.E(this.d2.f.current_round, ',');
                String E2 = jh6.E(this.d2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                qrbVar.g(M02, jh6.a0(null, null, 2131747486, objArr), null, null);
            }
        }
        kz4 kz4Var = this.d2;
        if (kz4Var != null && (tL_starGiftAuctionState = kz4Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.d2.f.rounds.get(i9);
                int i10 = size - 1;
                kz4 kz4Var2 = this.d2;
                if (i9 < i10) {
                    i = 1;
                    i2 = kz4Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = kz4Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = jh6.a0(null, null, 2131750285, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = jh6.a0(null, null, 2131750283, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = jh6.c0(i13);
                    String c02 = jh6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = jh6.a0(null, null, 2131750284, objArr4);
                } else {
                    G = jh6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                qrbVar.g(a0, G, null, null);
            }
        }
        kz4 kz4Var3 = this.d2;
        if (kz4Var3 != null && kz4Var3.h != null) {
            m00 m00Var = new m00(this, context, ewbVar, new e00(this, i5), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1));
            m00Var.d(new e2b(1, 1));
            m00Var.setPreviewingAttributes(this.d2.h);
            m00Var.removeView(m00Var.R);
            this.R1.addView(m00Var, i5, b1f.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.S1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(am.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            kz4 kz4Var4 = this.d2;
            if (kz4Var4.g != null) {
                textView2.setText(jh6.M0(2131750318, null));
            } else if (kz4Var4.g(ConnectionsManager.getInstance(djc.t0).getCurrentTime())) {
                textView2.setText(jh6.M0(2131750081, null));
            } else {
                textView2.setText(jh6.M0(2131750082, null));
            }
            textView2.setBackground(jwb.Z(i5, 285212671, 13, 13));
            textView2.setPadding(am.M(12.0f), i5, am.M(12.0f), i5);
            TextView l2 = zr8.l(this.R1, textView2, b1f.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            l2.setTypeface(am.o());
            l2.setTextSize(1, 21.0f);
            l2.setText(str2);
            l2.setGravity(17);
            l2.setTextColor(-1);
            TextView l3 = zr8.l(this.R1, l2, b1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            l3.setTextSize(1, 13.0f);
            l3.setText(am.H2(jh6.M0(2131750305, null), i5, am.M(2.6666667f), am.M(1.0f)));
            l3.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
            l3.setGravity(17);
            l3.setTextColor(-1342177281);
            l3.setOnClickListener(new View.OnClickListener(this) {
                public final o00 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    o00 o00Var = this.b;
                    switch (b) {
                        case 0:
                            new os8(40, (ewb) null, o00Var.getContext()).show();
                            return;
                        default:
                            o00Var.V0();
                            return;
                    }
                }
            });
            n7f.b(l3, 0.02f, 1.5f);
            this.R1.addView(l3, b1f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            u25Var.setVisibility(8);
            textView.setVisibility(8);
            this.b2.setVisibility(8);
            hc6 hc6Var3 = new hc6(context, ewbVar);
            hc6Var3.setGravity(17);
            hc6Var3.setTextSize(1, 16.0f);
            int i14 = jwb.J6;
            hxb.X(hc6Var3, i14, ewbVar);
            hxb.G(hc6Var3, i14, ewbVar);
            hc6Var3.setOnClickListener(new c0(this, context, ewbVar, (byte) 8));
            n7f.b(hc6Var3, 0.02f, 1.5f);
            this.Q1.addView(hc6Var3, b1f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            of0 of0Var = new of0(j1c.c(TL_stars.starGiftAttributeModel.class, this.d2.h));
            long j3 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) of0Var.b();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new an(stargiftattributemodel.document, hc6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = jh6.E(j3, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            hc6Var3.setText(am.H2(jh6.V(null, null, 2131750273, objArr5), true, am.M(2.6666667f), am.M(1.0f)));
        }
        this.Q1.addView(this.c2, b1f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        X0(i5);
    }

    public static void T0(a aVar, Context context, ewb ewbVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new n00(ewbVar, context, starGift));
        t7 a = aVar.x().a(0, 2131231250);
        a.setContentDescription(jh6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232195, jh6.M0(2131748058, null));
        a.e(3, 2131231813, jh6.M0(2131751721, null));
        a.e(2, 2131232373, jh6.M0(2131745108, null));
    }

    public static void U0(Context context, ewb ewbVar, int i, long j, long j2, g25 g25Var) {
        oz4 c = oz4.c(i);
        gh ghVar = new gh(context, ewbVar, i, j, g25Var);
        kz4 b = c.b(j2);
        if (b != null) {
            ghVar.a(b, null);
            return;
        }
        iz4 iz4Var = new iz4(c, ghVar, j2, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j2;
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tL_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new sc((byte) 0), new og2(c, iz4Var, (byte) 14));
    }

    public static void W0(ewb ewbVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            vy0 h = gp9.h(1, null, context, false);
            iy0 iy0Var = h.w0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(am.M(17.0f), am.M(17.0f), am.M(17.0f), am.M(17.0f));
            imageView.setImageResource(2131231122);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = jwb.Di;
            paint.setColor(jwb.w0(i, ewbVar));
            dxb M = hxb.M(i);
            imageView.setBackground(shapeDrawable);
            hxb.j(imageView, shapeDrawable, M, null, ewbVar);
            linearLayout.addView(imageView, b1f.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(am.o());
            textView.setGravity(17);
            textView.setText(jh6.M0(2131749759, null));
            textView.setTextSize(1, 20.0f);
            int i2 = jwb.G6;
            hxb.X(textView, i2, ewbVar);
            linearLayout.addView(textView, b1f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            ah4.u(14.0f, 2131749758, 1, textView2, null);
            hxb.X(textView2, i2, ewbVar);
            linearLayout.addView(textView2, b1f.t(-1, -2, 17, 20, 0, 20, 16));
            ps8 ps8Var = new ps8(context, ewbVar);
            int i3 = starGift.gifts_per_round;
            ps8Var.a.l(jh6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            ps8Var.b.setText(jh6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            ps8Var.d.setVisibility(8);
            ImageView imageView2 = ps8Var.c;
            imageView2.setImageResource(2131231911);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            hxb.s(imageView2, i2, ewbVar, mode);
            linearLayout.addView(ps8Var, b1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ps8 ps8Var2 = new ps8(context, ewbVar);
            ps8Var2.a.l(jh6.M0(2131749765, null), false);
            ps8Var2.b.setText(jh6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            ps8Var2.d.setVisibility(8);
            ImageView imageView3 = ps8Var2.c;
            imageView3.setImageResource(2131231781);
            hxb.s(imageView3, i2, ewbVar, mode);
            linearLayout.addView(ps8Var2, b1f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ps8 ps8Var3 = new ps8(context, ewbVar);
            ps8Var3.a.l(jh6.M0(2131749761, null), false);
            ps8Var3.b.setText(jh6.M0(2131749760, null));
            ps8Var3.d.setVisibility(8);
            ImageView imageView4 = ps8Var3.c;
            imageView4.setImageResource(2131231774);
            hxb.s(imageView4, i2, ewbVar, mode);
            linearLayout.addView(ps8Var3, b1f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            l61 l61Var = new l61(ewbVar, context, true);
            l61Var.setOnClickListener(new g00(iy0Var, (byte) 0));
            l61Var.i(d3b.h2(jh6.M0(2131743462, null)), false, true);
            linearLayout.addView(l61Var, b1f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            h.N = linearLayout;
            h.show();
        }
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.H0);
        this.f2 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    public final void V0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        kz4 kz4Var = this.d2;
        if (kz4Var != null && (tL_starGiftAuctionStateFinished = kz4Var.g) != null && kz4Var.d.title != null) {
            this.Y1.a(this.V1, jh6.a0(null, null, 2131750244, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.d2.d.title));
        }
    }

    public final void X0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o00.X0(boolean):void");
    }

    @Override
    public final void dismiss() {
        oz4.c(this.a).n(this.P1, this);
        super.dismiss();
    }

    @Override
    public final void r(kz4 kz4Var) {
        this.d2 = kz4Var;
        X0(true);
    }
}
