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
public final class v10 extends k11 implements l55 {
    public static final b81[] j2 = new b81[1];
    public static final q3c[] k2 = new q3c[1];
    public final TL_stars.StarGift R1;
    public final long S1;
    public final LinearLayout T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final b81 W1;
    public final b81 X1;
    public final b81 Y1;
    public final b81 Z1;
    public final q3c a2;
    public final o b2;
    public final TableRow c2;
    public final f81 d2;
    public final vj6 e2;
    public final vj6 f2;
    public i55 g2;
    public final CharSequence h2;
    public suc i2;

    public v10(Context context, h8c h8cVar, long j, TL_stars.StarGift starGift, i85 i85Var) {
        super(context, null, false, false, 1, h8cVar);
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
        a aVar = new a(context, h8cVar);
        aVar.L(-1, false);
        aVar.setOccupyStatusBar(false);
        U0(aVar, context, h8cVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.addView(aVar, mgf.o(-1, -2));
        linearLayout.addView(frameLayout);
        w85 w85Var = new w85(this.a, h8cVar, context);
        w85Var.h0 = true;
        w85Var.h(starGift, false, false, false, false, false);
        w85Var.setImageSize(cn.M(100.0f));
        w85Var.setImageLayer(7);
        w85Var.N.setVisibility(8);
        frameLayout.addView(w85Var, mgf.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = l8c.A6;
        n9c.X(textView, i3, h8cVar);
        linearLayout.addView(textView, mgf.t(-1, -2, 17, 20, 0, 20, 6));
        vj6 vj6Var = new vj6(context, null);
        this.e2 = vj6Var;
        vj6Var.setGravity(17);
        vj6Var.setText(TextUtils.concat(cn.W2(xo6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", cn.I2(cn.R2(xo6.M0(2131750238, null), -1, 0, new o10(context, h8cVar, starGift, (byte) 0), null), true, cn.M(2.6666667f), cn.M(1.0f))));
        vj6Var.setTextSize(1, 14.0f);
        n9c.X(vj6Var, i3, h8cVar);
        int i4 = l8c.D6;
        n9c.G(vj6Var, i4, h8cVar);
        linearLayout.addView(vj6Var, mgf.t(-1, -2, 17, 20, 0, 20, 4));
        r3c r3cVar = new r3c(context, h8cVar);
        String M0 = xo6.M0(2131750204, null);
        b81[] b81VarArr = j2;
        r3cVar.g(M0, "", null, b81VarArr);
        this.W1 = b81VarArr[0];
        r3cVar.g(xo6.M0(2131750205, null), "", null, b81VarArr);
        this.X1 = b81VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(r3cVar, mgf.e(-1, -2, 119));
        this.b2 = new o(this, new ws5[1], frameLayout2, (byte) 3);
        TableRow g = r3cVar.g(xo6.M0(2131749245, null), "", null, b81VarArr);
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
                        new z19(40, (h8c) null, v10Var.getContext()).show();
                        return;
                    default:
                        v10Var.W0();
                        return;
                }
            }
        });
        this.Y1 = b81VarArr[0];
        q3c[] q3cVarArr = k2;
        r3cVar.g("", "", q3cVarArr, b81VarArr);
        this.Z1 = b81VarArr[0];
        this.a2 = q3cVarArr[0];
        linearLayout.addView(frameLayout2, mgf.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        vj6 vj6Var2 = new vj6(context, h8cVar);
        this.f2 = vj6Var2;
        vj6Var2.setGravity(17);
        vj6Var2.setTextSize(1, 16.0f);
        n9c.X(vj6Var2, i4, h8cVar);
        n9c.G(vj6Var2, i4, h8cVar);
        vj6Var2.setOnClickListener(new b0(this, new boolean[1], h8cVar, (byte) 9));
        anf.b(vj6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new co(starGift.sticker, vj6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.h2 = spannableStringBuilder;
        } else {
            z = false;
            this.h2 = "";
        }
        f81 f81Var = new f81(h8cVar, context, true);
        this.d2 = f81Var;
        f81Var.f();
        final int i5 = z;
        f81Var.setOnClickListener(new q10(this, j, context, h8cVar, i85Var, (byte) 0));
        FrameLayout.LayoutParams d = mgf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(f81Var, d);
        uo9 uo9Var = this.m1;
        int i8 = this.v0;
        uo9Var.setPadding(i8, i5, i8, cn.M(64.0f));
        this.i2.O(i5);
        i55 l = m55.c(this.a).l(j3, this);
        this.g2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                r3cVar.g(xo6.M0(2131750212, null), xo6.E(this.g2.f.total_rounds, ','), null, null);
            } else {
                String M02 = xo6.M0(2131750213, null);
                String E = xo6.E(this.g2.f.current_round, ',');
                String E2 = xo6.E(this.g2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                r3cVar.g(M02, xo6.a0(null, null, 2131747390, objArr), null, null);
            }
        }
        i55 i55Var = this.g2;
        if (i55Var != null && (tL_starGiftAuctionState = i55Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.g2.f.rounds.get(i9);
                int i10 = size - 1;
                i55 i55Var2 = this.g2;
                if (i9 < i10) {
                    i = 1;
                    i2 = i55Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = i55Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = xo6.a0(null, null, 2131750211, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = xo6.a0(null, null, 2131750209, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = xo6.c0(i13);
                    String c02 = xo6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = xo6.a0(null, null, 2131750210, objArr4);
                } else {
                    G = xo6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                r3cVar.g(a0, G, null, null);
            }
        }
        i55 i55Var3 = this.g2;
        if (i55Var3 != null && i55Var3.h != null) {
            t10 t10Var = new t10(this, context, h8cVar, new l10(this, i5), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1), new q30((byte) 1));
            t10Var.d(new odb(1, 1));
            t10Var.setPreviewingAttributes(this.g2.h);
            t10Var.removeView(t10Var.U);
            this.U1.addView(t10Var, i5, mgf.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.V1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(cn.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            i55 i55Var4 = this.g2;
            if (i55Var4.g != null) {
                textView2.setText(xo6.M0(2131750244, null));
            } else if (i55Var4.g(ConnectionsManager.getInstance(hwc.w0).getCurrentTime())) {
                textView2.setText(xo6.M0(2131750007, null));
            } else {
                textView2.setText(xo6.M0(2131750008, null));
            }
            textView2.setBackground(l8c.X(i5, 285212671, 13, 13));
            textView2.setPadding(cn.M(12.0f), i5, cn.M(12.0f), i5);
            TextView m = j19.m(this.U1, textView2, mgf.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            m.setTypeface(cn.o());
            m.setTextSize(1, 21.0f);
            m.setText(str2);
            m.setGravity(17);
            m.setTextColor(-1);
            TextView m2 = j19.m(this.U1, m, mgf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            m2.setTextSize(1, 13.0f);
            m2.setText(cn.I2(xo6.M0(2131750231, null), i5, cn.M(2.6666667f), cn.M(1.0f)));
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
                            new z19(40, (h8c) null, v10Var.getContext()).show();
                            return;
                        default:
                            v10Var.W0();
                            return;
                    }
                }
            });
            anf.b(m2, 0.02f, 1.5f);
            this.U1.addView(m2, mgf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            w85Var.setVisibility(8);
            textView.setVisibility(8);
            this.e2.setVisibility(8);
            vj6 vj6Var3 = new vj6(context, h8cVar);
            vj6Var3.setGravity(17);
            vj6Var3.setTextSize(1, 16.0f);
            int i14 = l8c.D6;
            n9c.X(vj6Var3, i14, h8cVar);
            n9c.G(vj6Var3, i14, h8cVar);
            vj6Var3.setOnClickListener(new b0(this, context, h8cVar, (byte) 8));
            anf.b(vj6Var3, 0.02f, 1.5f);
            this.T1.addView(vj6Var3, mgf.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            bh0 bh0Var = new bh0(aec.c(TL_stars.starGiftAttributeModel.class, this.g2.h));
            long j4 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) bh0Var.e();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new co(stargiftattributemodel.document, vj6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = xo6.E(j4, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            vj6Var3.setText(cn.I2(xo6.V(null, null, 2131750199, objArr5), true, cn.M(2.6666667f), cn.M(1.0f)));
        }
        this.T1.addView(this.f2, mgf.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        Y0(i5);
    }

    public static void U0(a aVar, Context context, h8c h8cVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new u10(h8cVar, context, starGift));
        t7 a = aVar.y().a(0, 2131231253);
        a.setContentDescription(xo6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232200, xo6.M0(2131747962, null));
        a.e(3, 2131231818, xo6.M0(2131751685, null));
        a.e(2, 2131232378, xo6.M0(2131745011, null));
    }

    public static void V0(Context context, h8c h8cVar, int i, long j, long j3, i85 i85Var) {
        m55 c = m55.c(i);
        ii iiVar = new ii(context, h8cVar, i, j, i85Var);
        i55 b = c.b(j3);
        if (b != null) {
            iiVar.a(b, null);
            return;
        }
        g55 g55Var = new g55(c, iiVar, j3, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j3;
        TLMethod_payments_getStarGiftAuctionState tLMethod_payments_getStarGiftAuctionState = new TLMethod_payments_getStarGiftAuctionState();
        tLMethod_payments_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tLMethod_payments_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState, new oc((byte) 0), new ej2(c, g55Var, (byte) 15));
    }

    public static void X0(h8c h8cVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            i01 h = dg9.h(1, null, context, false);
            vz0 vz0Var = h.z0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(cn.M(17.0f), cn.M(17.0f), cn.M(17.0f), cn.M(17.0f));
            imageView.setImageResource(2131231123);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = l8c.xi;
            paint.setColor(l8c.u0(i, h8cVar));
            j9c M = n9c.M(i);
            imageView.setBackground(shapeDrawable);
            n9c.j(imageView, shapeDrawable, M, null, h8cVar);
            linearLayout.addView(imageView, mgf.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(cn.o());
            textView.setGravity(17);
            textView.setText(xo6.M0(2131749685, null));
            textView.setTextSize(1, 20.0f);
            int i2 = l8c.A6;
            n9c.X(textView, i2, h8cVar);
            linearLayout.addView(textView, mgf.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            rl4.u(14.0f, 2131749684, 1, textView2, null);
            n9c.X(textView2, i2, h8cVar);
            linearLayout.addView(textView2, mgf.t(-1, -2, 17, 20, 0, 20, 16));
            a29 a29Var = new a29(context, h8cVar);
            int i3 = starGift.gifts_per_round;
            a29Var.a.l(xo6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            a29Var.b.setText(xo6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            a29Var.d.setVisibility(8);
            ImageView imageView2 = a29Var.c;
            imageView2.setImageResource(2131231916);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            n9c.s(imageView2, i2, h8cVar, mode);
            linearLayout.addView(a29Var, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            a29 a29Var2 = new a29(context, h8cVar);
            a29Var2.a.l(xo6.M0(2131749691, null), false);
            a29Var2.b.setText(xo6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            a29Var2.d.setVisibility(8);
            ImageView imageView3 = a29Var2.c;
            imageView3.setImageResource(2131231786);
            n9c.s(imageView3, i2, h8cVar, mode);
            linearLayout.addView(a29Var2, mgf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            a29 a29Var3 = new a29(context, h8cVar);
            a29Var3.a.l(xo6.M0(2131749687, null), false);
            a29Var3.b.setText(xo6.M0(2131749686, null));
            a29Var3.d.setVisibility(8);
            ImageView imageView4 = a29Var3.c;
            imageView4.setImageResource(2131231779);
            n9c.s(imageView4, i2, h8cVar, mode);
            linearLayout.addView(a29Var3, mgf.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            f81 f81Var = new f81(h8cVar, context, true);
            f81Var.setOnClickListener(new n10(vz0Var, (byte) 0));
            f81Var.i(meb.k2(xo6.M0(2131743334, null)), false, true);
            linearLayout.addView(f81Var, mgf.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            h.Q = linearLayout;
            h.show();
        }
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.K0);
        this.i2 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return "";
    }

    public final void W0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        i55 i55Var = this.g2;
        if (i55Var != null && (tL_starGiftAuctionStateFinished = i55Var.g) != null && i55Var.d.title != null) {
            this.b2.a(this.Y1, xo6.a0(null, null, 2131750170, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.g2.d.title));
        }
    }

    public final void Y0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v10.Y0(boolean):void");
    }

    @Override
    public final void dismiss() {
        m55.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override
    public final void q(i55 i55Var) {
        this.g2 = i55Var;
        Y0(true);
    }
}
