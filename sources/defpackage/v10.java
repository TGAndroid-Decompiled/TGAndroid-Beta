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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getStarGiftAuctionState;
import org.telegram.ui.ActionBar.a;
public final class v10 extends j11 implements j55 {
    public static final z71[] j2 = new z71[1];
    public static final k2c[] k2 = new k2c[1];
    public final TL_stars.StarGift R1;
    public final long S1;
    public final LinearLayout T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final z71 W1;
    public final z71 X1;
    public final z71 Y1;
    public final z71 Z1;
    public final k2c a2;
    public final o b2;
    public final TableRow c2;
    public final d81 d2;
    public final tj6 e2;
    public final tj6 f2;
    public g55 g2;
    public final CharSequence h2;
    public jtc i2;

    public v10(Context context, z6c z6cVar, long j, TL_stars.StarGift starGift, g85 g85Var) {
        super(context, null, false, false, 1, z6cVar);
        boolean z;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState;
        ArrayList<TL_stars.StarGiftAuctionRound> arrayList;
        int i;
        int i2;
        String a0;
        String G;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState2;
        this.R1 = starGift;
        long j3 = starGift.id;
        this.S1 = j3;
        this.D1 = cn.M(6.0f);
        this.t1 = 0.2f;
        E();
        String str = starGift.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, z6cVar);
        aVar.M(-1, false);
        aVar.setOccupyStatusBar(false);
        U0(aVar, context, z6cVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.addView(aVar, eff.o(-1, -2));
        linearLayout.addView(frameLayout);
        u85 u85Var = new u85(this.a, z6cVar, context);
        u85Var.h0 = true;
        u85Var.h(starGift, false, false, false, false, false);
        u85Var.setImageSize(cn.M(100.0f));
        u85Var.setImageLayer(7);
        u85Var.N.setVisibility(8);
        frameLayout.addView(u85Var, eff.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = d7c.A6;
        f8c.X(textView, i3, z6cVar);
        linearLayout.addView(textView, eff.t(-1, -2, 17, 20, 0, 20, 6));
        tj6 tj6Var = new tj6(context, null);
        this.e2 = tj6Var;
        tj6Var.setGravity(17);
        tj6Var.setText(TextUtils.concat(cn.W2(uo6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", cn.I2(cn.R2(uo6.M0(2131750237, null), -1, 0, new o10(context, z6cVar, starGift, (byte) 0), null), true, cn.M(2.6666667f), cn.M(1.0f))));
        tj6Var.setTextSize(1, 14.0f);
        f8c.X(tj6Var, i3, z6cVar);
        int i4 = d7c.D6;
        f8c.G(tj6Var, i4, z6cVar);
        linearLayout.addView(tj6Var, eff.t(-1, -2, 17, 20, 0, 20, 4));
        l2c l2cVar = new l2c(context, z6cVar);
        String M0 = uo6.M0(2131750203, null);
        z71[] z71VarArr = j2;
        l2cVar.g(M0, "", null, z71VarArr);
        this.W1 = z71VarArr[0];
        l2cVar.g(uo6.M0(2131750204, null), "", null, z71VarArr);
        this.X1 = z71VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(l2cVar, eff.e(-1, -2, 119));
        this.b2 = new o(this, new ss5[1], frameLayout2, (byte) 3);
        TableRow g = l2cVar.g(uo6.M0(2131749248, null), "", null, z71VarArr);
        this.c2 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final v10 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v10 v10Var = this.b;
                switch (b) {
                    case 0:
                        new a19(40, (z6c) null, v10Var.getContext()).show();
                        return;
                    default:
                        v10Var.W0();
                        return;
                }
            }
        });
        this.Y1 = z71VarArr[0];
        k2c[] k2cVarArr = k2;
        l2cVar.g("", "", k2cVarArr, z71VarArr);
        this.Z1 = z71VarArr[0];
        this.a2 = k2cVarArr[0];
        linearLayout.addView(frameLayout2, eff.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        tj6 tj6Var2 = new tj6(context, z6cVar);
        this.f2 = tj6Var2;
        tj6Var2.setGravity(17);
        tj6Var2.setTextSize(1, 16.0f);
        f8c.X(tj6Var2, i4, z6cVar);
        f8c.G(tj6Var2, i4, z6cVar);
        tj6Var2.setOnClickListener(new b0(this, new boolean[1], z6cVar, (byte) 9));
        slf.b(tj6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new co(starGift.sticker, tj6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.h2 = spannableStringBuilder;
        } else {
            z = false;
            this.h2 = "";
        }
        d81 d81Var = new d81(z6cVar, context, true);
        this.d2 = d81Var;
        d81Var.f();
        final int i5 = z;
        d81Var.setOnClickListener(new q10(this, j, context, z6cVar, g85Var, (byte) 0));
        FrameLayout.LayoutParams d = eff.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(d81Var, d);
        un9 un9Var = this.m1;
        int i8 = this.v0;
        un9Var.setPadding(i8, i5, i8, cn.M(64.0f));
        this.i2.O(i5);
        g55 l = k55.c(this.a).l(j3, this);
        this.g2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                l2cVar.g(uo6.M0(2131750211, null), uo6.E(this.g2.f.total_rounds, ','), null, null);
            } else {
                String M02 = uo6.M0(2131750212, null);
                String E = uo6.E(this.g2.f.current_round, ',');
                String E2 = uo6.E(this.g2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                l2cVar.g(M02, uo6.a0(null, null, 2131747393, objArr), null, null);
            }
        }
        g55 g55Var = this.g2;
        if (g55Var != null && (tL_starGiftAuctionState = g55Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.g2.f.rounds.get(i9);
                int i10 = size - 1;
                g55 g55Var2 = this.g2;
                if (i9 < i10) {
                    i = 1;
                    i2 = g55Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = g55Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = uo6.a0(null, null, 2131750210, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = uo6.a0(null, null, 2131750208, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = uo6.c0(i13);
                    String c02 = uo6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = uo6.a0(null, null, 2131750209, objArr4);
                } else {
                    G = uo6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                l2cVar.g(a0, G, null, null);
            }
        }
        g55 g55Var3 = this.g2;
        if (g55Var3 != null && g55Var3.h != null) {
            t10 t10Var = new t10(this, context, z6cVar, new l10(this, i5), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1));
            t10Var.d(new pcb(1, 1));
            t10Var.setPreviewingAttributes(this.g2.h);
            t10Var.removeView(t10Var.U);
            this.U1.addView(t10Var, i5, eff.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.V1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(cn.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            g55 g55Var4 = this.g2;
            if (g55Var4.g != null) {
                textView2.setText(uo6.M0(2131750243, null));
            } else if (g55Var4.g(ConnectionsManager.getInstance(yuc.w0).getCurrentTime())) {
                textView2.setText(uo6.M0(2131750006, null));
            } else {
                textView2.setText(uo6.M0(2131750007, null));
            }
            textView2.setBackground(d7c.X(i5, 285212671, 13, 13));
            textView2.setPadding(cn.M(12.0f), i5, cn.M(12.0f), i5);
            TextView m = k09.m(this.U1, textView2, eff.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            m.setTypeface(cn.o());
            m.setTextSize(1, 21.0f);
            m.setText(str2);
            m.setGravity(17);
            m.setTextColor(-1);
            TextView m2 = k09.m(this.U1, m, eff.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            m2.setTextSize(1, 13.0f);
            m2.setText(cn.I2(uo6.M0(2131750230, null), i5, cn.M(2.6666667f), cn.M(1.0f)));
            m2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            m2.setGravity(17);
            m2.setTextColor(-1342177281);
            m2.setOnClickListener(new View.OnClickListener(this) {
                public final v10 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    v10 v10Var = this.b;
                    switch (b) {
                        case 0:
                            new a19(40, (z6c) null, v10Var.getContext()).show();
                            return;
                        default:
                            v10Var.W0();
                            return;
                    }
                }
            });
            slf.b(m2, 0.02f, 1.5f);
            this.U1.addView(m2, eff.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            u85Var.setVisibility(8);
            textView.setVisibility(8);
            this.e2.setVisibility(8);
            tj6 tj6Var3 = new tj6(context, z6cVar);
            tj6Var3.setGravity(17);
            tj6Var3.setTextSize(1, 16.0f);
            int i14 = d7c.D6;
            f8c.X(tj6Var3, i14, z6cVar);
            f8c.G(tj6Var3, i14, z6cVar);
            tj6Var3.setOnClickListener(new b0(this, context, z6cVar, (byte) 8));
            slf.b(tj6Var3, 0.02f, 1.5f);
            this.T1.addView(tj6Var3, eff.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            bh0 bh0Var = new bh0(qcc.c(TL_stars.starGiftAttributeModel.class, this.g2.h));
            long j4 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) bh0Var.e();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new co(stargiftattributemodel.document, tj6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = uo6.E(j4, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            tj6Var3.setText(cn.I2(uo6.V(null, null, 2131750198, objArr5), true, cn.M(2.6666667f), cn.M(1.0f)));
        }
        this.T1.addView(this.f2, eff.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        Y0(i5);
    }

    public static void U0(a aVar, Context context, z6c z6cVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new u10(z6cVar, context, starGift));
        t7 a = aVar.z().a(0, 2131231253);
        a.setContentDescription(uo6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232200, uo6.M0(2131747965, null));
        a.e(3, 2131231818, uo6.M0(2131751685, null));
        a.e(2, 2131232378, uo6.M0(2131745014, null));
    }

    public static void V0(Context context, z6c z6cVar, int i, long j, long j3, g85 g85Var) {
        k55 c = k55.c(i);
        ii iiVar = new ii(context, z6cVar, i, j, g85Var);
        g55 b = c.b(j3);
        if (b != null) {
            iiVar.a(b, null);
            return;
        }
        e55 e55Var = new e55(c, iiVar, j3, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j3;
        TLMethod_payments_getStarGiftAuctionState tLMethod_payments_getStarGiftAuctionState = new TLMethod_payments_getStarGiftAuctionState();
        tLMethod_payments_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tLMethod_payments_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState, new oc((byte) 0), new cj2(c, e55Var, (byte) 15));
    }

    public static void X0(z6c z6cVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            h01 h = hd9.h(1, null, context, false);
            uz0 uz0Var = h.z0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(cn.M(17.0f), cn.M(17.0f), cn.M(17.0f), cn.M(17.0f));
            imageView.setImageResource(2131231123);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = d7c.xi;
            paint.setColor(d7c.u0(i, z6cVar));
            b8c M = f8c.M(i);
            imageView.setBackground(shapeDrawable);
            f8c.j(imageView, shapeDrawable, M, null, z6cVar);
            linearLayout.addView(imageView, eff.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(cn.o());
            textView.setGravity(17);
            textView.setText(uo6.M0(2131749684, null));
            textView.setTextSize(1, 20.0f);
            int i2 = d7c.A6;
            f8c.X(textView, i2, z6cVar);
            linearLayout.addView(textView, eff.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            pl4.u(14.0f, 2131749683, 1, textView2, null);
            f8c.X(textView2, i2, z6cVar);
            linearLayout.addView(textView2, eff.t(-1, -2, 17, 20, 0, 20, 16));
            b19 b19Var = new b19(context, z6cVar);
            int i3 = starGift.gifts_per_round;
            b19Var.a.l(uo6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            b19Var.b.setText(uo6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            b19Var.d.setVisibility(8);
            ImageView imageView2 = b19Var.c;
            imageView2.setImageResource(2131231916);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            f8c.s(imageView2, i2, z6cVar, mode);
            linearLayout.addView(b19Var, eff.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            b19 b19Var2 = new b19(context, z6cVar);
            b19Var2.a.l(uo6.M0(2131749690, null), false);
            b19Var2.b.setText(uo6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            b19Var2.d.setVisibility(8);
            ImageView imageView3 = b19Var2.c;
            imageView3.setImageResource(2131231786);
            f8c.s(imageView3, i2, z6cVar, mode);
            linearLayout.addView(b19Var2, eff.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            b19 b19Var3 = new b19(context, z6cVar);
            b19Var3.a.l(uo6.M0(2131749686, null), false);
            b19Var3.b.setText(uo6.M0(2131749685, null));
            b19Var3.d.setVisibility(8);
            ImageView imageView4 = b19Var3.c;
            imageView4.setImageResource(2131231779);
            f8c.s(imageView4, i2, z6cVar, mode);
            linearLayout.addView(b19Var3, eff.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            d81 d81Var = new d81(z6cVar, context, true);
            d81Var.setOnClickListener(new n10(uz0Var, (byte) 0));
            d81Var.i(ndb.k2(uo6.M0(2131743337, null)), false, true);
            linearLayout.addView(d81Var, eff.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            h.Q = linearLayout;
            h.show();
        }
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.K0);
        this.i2 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return "";
    }

    public final void W0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        g55 g55Var = this.g2;
        if (g55Var != null && (tL_starGiftAuctionStateFinished = g55Var.g) != null && g55Var.d.title != null) {
            this.b2.a(this.Y1, uo6.a0(null, null, 2131750169, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.g2.d.title));
        }
    }

    public final void Y0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v10.Y0(boolean):void");
    }

    @Override
    public final void dismiss() {
        k55.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override
    public final void q(g55 g55Var) {
        this.g2 = g55Var;
        Y0(true);
    }
}
