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
public final class q00 extends sz0 implements k05 {
    public static final h61[] g2 = new h61[1];
    public static final uvb[] h2 = new uvb[1];
    public final TL_stars.StarGift O1;
    public final long P1;
    public final LinearLayout Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public final h61 T1;
    public final h61 U1;
    public final h61 V1;
    public final h61 W1;
    public final uvb X1;
    public final p Y1;
    public final TableRow Z1;
    public final l61 a2;
    public final ud6 b2;
    public final ud6 c2;
    public h05 d2;
    public final CharSequence e2;
    public jmc f2;

    public q00(Context context, k0c k0cVar, long j, TL_stars.StarGift starGift, g35 g35Var) {
        super(context, null, false, false, 1, k0cVar);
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
        F();
        String str = starGift.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.Q1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, k0cVar);
        aVar.K(-1, false);
        aVar.setOccupyStatusBar(false);
        U0(aVar, context, k0cVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        frameLayout.addView(aVar, o6f.o(-1, -2));
        linearLayout.addView(frameLayout);
        u35 u35Var = new u35(this.a, k0cVar, context);
        u35Var.e0 = true;
        u35Var.h(starGift, false, false, false, false, false);
        u35Var.setImageSize(bm.M(100.0f));
        u35Var.setImageLayer(7);
        u35Var.K.setVisibility(8);
        frameLayout.addView(u35Var, o6f.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = p0c.A6;
        r1c.X(textView, i3, k0cVar);
        linearLayout.addView(textView, o6f.t(-1, -2, 17, 20, 0, 20, 6));
        ud6 ud6Var = new ud6(context, null);
        this.b2 = ud6Var;
        ud6Var.setGravity(17);
        ud6Var.setText(TextUtils.concat(bm.W2(wi6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", bm.I2(bm.R2(wi6.M0(2131750271, null), -1, 0, new j00(context, k0cVar, starGift, (byte) 0), null), true, bm.M(2.6666667f), bm.M(1.0f))));
        ud6Var.setTextSize(1, 14.0f);
        r1c.X(ud6Var, i3, k0cVar);
        int i4 = p0c.D6;
        r1c.G(ud6Var, i4, k0cVar);
        linearLayout.addView(ud6Var, o6f.t(-1, -2, 17, 20, 0, 20, 4));
        vvb vvbVar = new vvb(context, k0cVar);
        String M0 = wi6.M0(2131750237, null);
        h61[] h61VarArr = g2;
        vvbVar.g(M0, "", null, h61VarArr);
        this.T1 = h61VarArr[0];
        vvbVar.g(wi6.M0(2131750238, null), "", null, h61VarArr);
        this.U1 = h61VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(vvbVar, o6f.e(-1, -2, 119));
        this.Y1 = new p(this, new in5[1], frameLayout2, (byte) 3);
        TableRow g = vvbVar.g(wi6.M0(2131749278, null), "", null, h61VarArr);
        this.Z1 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final q00 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q00 q00Var = this.b;
                switch (b) {
                    case 0:
                        new lv8(40, (k0c) null, q00Var.getContext()).show();
                        return;
                    default:
                        q00Var.W0();
                        return;
                }
            }
        });
        this.V1 = h61VarArr[0];
        uvb[] uvbVarArr = h2;
        vvbVar.g("", "", uvbVarArr, h61VarArr);
        this.W1 = h61VarArr[0];
        this.X1 = uvbVarArr[0];
        linearLayout.addView(frameLayout2, o6f.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        ud6 ud6Var2 = new ud6(context, k0cVar);
        this.c2 = ud6Var2;
        ud6Var2.setGravity(17);
        ud6Var2.setTextSize(1, 16.0f);
        r1c.X(ud6Var2, i4, k0cVar);
        r1c.G(ud6Var2, i4, k0cVar);
        ud6Var2.setOnClickListener(new c0(this, new boolean[1], k0cVar, (byte) 9));
        cdf.b(ud6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new bn(starGift.sticker, ud6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.e2 = spannableStringBuilder;
        } else {
            z = false;
            this.e2 = "";
        }
        l61 l61Var = new l61(k0cVar, context, true);
        this.a2 = l61Var;
        l61Var.f();
        final int i5 = z;
        l61Var.setOnClickListener(new l00(this, j, context, k0cVar, g35Var, (byte) 0));
        FrameLayout.LayoutParams d = o6f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.s0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(l61Var, d);
        bi9 bi9Var = this.j1;
        int i8 = this.s0;
        bi9Var.setPadding(i8, i5, i8, bm.M(64.0f));
        this.f2.O(i5);
        h05 l = l05.c(this.a).l(j2, this);
        this.d2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                vvbVar.g(wi6.M0(2131750245, null), wi6.E(this.d2.f.total_rounds, ','), null, null);
            } else {
                String M02 = wi6.M0(2131750246, null);
                String E = wi6.E(this.d2.f.current_round, ',');
                String E2 = wi6.E(this.d2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                vvbVar.g(M02, wi6.a0(null, null, 2131747421, objArr), null, null);
            }
        }
        h05 h05Var = this.d2;
        if (h05Var != null && (tL_starGiftAuctionState = h05Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.d2.f.rounds.get(i9);
                int i10 = size - 1;
                h05 h05Var2 = this.d2;
                if (i9 < i10) {
                    i = 1;
                    i2 = h05Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = h05Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = wi6.a0(null, null, 2131750244, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = wi6.a0(null, null, 2131750242, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = wi6.c0(i13);
                    String c02 = wi6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = wi6.a0(null, null, 2131750243, objArr4);
                } else {
                    G = wi6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                vvbVar.g(a0, G, null, null);
            }
        }
        h05 h05Var3 = this.d2;
        if (h05Var3 != null && h05Var3.h != null) {
            o00 o00Var = new o00(this, context, k0cVar, new g00(this, i5), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1), new f20((byte) 1));
            o00Var.d(new q5b(1, 1));
            o00Var.setPreviewingAttributes(this.d2.h);
            o00Var.removeView(o00Var.R);
            this.R1.addView(o00Var, i5, o6f.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.S1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(bm.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            h05 h05Var4 = this.d2;
            if (h05Var4.g != null) {
                textView2.setText(wi6.M0(2131750277, null));
            } else if (h05Var4.g(ConnectionsManager.getInstance(znc.t0).getCurrentTime())) {
                textView2.setText(wi6.M0(2131750040, null));
            } else {
                textView2.setText(wi6.M0(2131750041, null));
            }
            textView2.setBackground(p0c.X(i5, 285212671, 13, 13));
            textView2.setPadding(bm.M(12.0f), i5, bm.M(12.0f), i5);
            TextView m = vu8.m(this.R1, textView2, o6f.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            m.setTypeface(bm.o());
            m.setTextSize(1, 21.0f);
            m.setText(str2);
            m.setGravity(17);
            m.setTextColor(-1);
            TextView m2 = vu8.m(this.R1, m, o6f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            m2.setTextSize(1, 13.0f);
            m2.setText(bm.I2(wi6.M0(2131750264, null), i5, bm.M(2.6666667f), bm.M(1.0f)));
            m2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
            m2.setGravity(17);
            m2.setTextColor(-1342177281);
            m2.setOnClickListener(new View.OnClickListener(this) {
                public final q00 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    q00 q00Var = this.b;
                    switch (b) {
                        case 0:
                            new lv8(40, (k0c) null, q00Var.getContext()).show();
                            return;
                        default:
                            q00Var.W0();
                            return;
                    }
                }
            });
            cdf.b(m2, 0.02f, 1.5f);
            this.R1.addView(m2, o6f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            u35Var.setVisibility(8);
            textView.setVisibility(8);
            this.b2.setVisibility(8);
            ud6 ud6Var3 = new ud6(context, k0cVar);
            ud6Var3.setGravity(17);
            ud6Var3.setTextSize(1, 16.0f);
            int i14 = p0c.D6;
            r1c.X(ud6Var3, i14, k0cVar);
            r1c.G(ud6Var3, i14, k0cVar);
            ud6Var3.setOnClickListener(new c0(this, context, k0cVar, (byte) 8));
            cdf.b(ud6Var3, 0.02f, 1.5f);
            this.Q1.addView(ud6Var3, o6f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            pf0 pf0Var = new pf0(c6c.c(TL_stars.starGiftAttributeModel.class, this.d2.h));
            long j3 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) pf0Var.b();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new bn(stargiftattributemodel.document, ud6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = wi6.E(j3, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            ud6Var3.setText(bm.I2(wi6.V(null, null, 2131750232, objArr5), true, bm.M(2.6666667f), bm.M(1.0f)));
        }
        this.Q1.addView(this.c2, o6f.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        Y0(i5);
    }

    public static void U0(a aVar, Context context, k0c k0cVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new p00(k0cVar, context, starGift));
        t7 a = aVar.w().a(0, 2131231252);
        a.setContentDescription(wi6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232199, wi6.M0(2131747993, null));
        a.e(3, 2131231817, wi6.M0(2131751718, null));
        a.e(2, 2131232377, wi6.M0(2131745042, null));
    }

    public static void V0(Context context, k0c k0cVar, int i, long j, long j2, g35 g35Var) {
        l05 c = l05.c(i);
        hh hhVar = new hh(context, k0cVar, i, j, g35Var);
        h05 b = c.b(j2);
        if (b != null) {
            hhVar.a(b, null);
            return;
        }
        f05 f05Var = new f05(c, hhVar, j2, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j2;
        TLMethod_payments_getStarGiftAuctionState tLMethod_payments_getStarGiftAuctionState = new TLMethod_payments_getStarGiftAuctionState();
        tLMethod_payments_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tLMethod_payments_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tLMethod_payments_getStarGiftAuctionState, new tc((byte) 0), new xg2(c, f05Var, (byte) 13));
    }

    public static void X0(k0c k0cVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            ry0 g = nu9.g(1, null, context, false);
            ey0 ey0Var = g.w0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(bm.M(17.0f), bm.M(17.0f), bm.M(17.0f), bm.M(17.0f));
            imageView.setImageResource(2131231122);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = p0c.xi;
            paint.setColor(p0c.u0(i, k0cVar));
            n1c M = r1c.M(i);
            imageView.setBackground(shapeDrawable);
            r1c.j(imageView, shapeDrawable, M, null, k0cVar);
            linearLayout.addView(imageView, o6f.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setGravity(17);
            textView.setText(wi6.M0(2131749718, null));
            textView.setTextSize(1, 20.0f);
            int i2 = p0c.A6;
            r1c.X(textView, i2, k0cVar);
            linearLayout.addView(textView, o6f.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            ho4.u(14.0f, 2131749717, 1, textView2, null);
            r1c.X(textView2, i2, k0cVar);
            linearLayout.addView(textView2, o6f.t(-1, -2, 17, 20, 0, 20, 16));
            mv8 mv8Var = new mv8(context, k0cVar);
            int i3 = starGift.gifts_per_round;
            mv8Var.a.l(wi6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            mv8Var.b.setText(wi6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            mv8Var.d.setVisibility(8);
            ImageView imageView2 = mv8Var.c;
            imageView2.setImageResource(2131231915);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            r1c.s(imageView2, i2, k0cVar, mode);
            linearLayout.addView(mv8Var, o6f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            mv8 mv8Var2 = new mv8(context, k0cVar);
            mv8Var2.a.l(wi6.M0(2131749724, null), false);
            mv8Var2.b.setText(wi6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            mv8Var2.d.setVisibility(8);
            ImageView imageView3 = mv8Var2.c;
            imageView3.setImageResource(2131231785);
            r1c.s(imageView3, i2, k0cVar, mode);
            linearLayout.addView(mv8Var2, o6f.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            mv8 mv8Var3 = new mv8(context, k0cVar);
            mv8Var3.a.l(wi6.M0(2131749720, null), false);
            mv8Var3.b.setText(wi6.M0(2131749719, null));
            mv8Var3.d.setVisibility(8);
            ImageView imageView4 = mv8Var3.c;
            imageView4.setImageResource(2131231778);
            r1c.s(imageView4, i2, k0cVar, mode);
            linearLayout.addView(mv8Var3, o6f.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            l61 l61Var = new l61(k0cVar, context, true);
            l61Var.setOnClickListener(new i00(ey0Var, (byte) 0));
            l61Var.i(o6b.k2(wi6.M0(2131743365, null)), false, true);
            linearLayout.addView(l61Var, o6f.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            g.N = linearLayout;
            g.show();
        }
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.H0);
        this.f2 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return "";
    }

    public final void W0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        h05 h05Var = this.d2;
        if (h05Var != null && (tL_starGiftAuctionStateFinished = h05Var.g) != null && h05Var.d.title != null) {
            this.Y1.a(this.V1, wi6.a0(null, null, 2131750203, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.d2.d.title));
        }
    }

    public final void Y0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q00.Y0(boolean):void");
    }

    @Override
    public final void dismiss() {
        l05.c(this.a).n(this.P1, this);
        super.dismiss();
    }

    @Override
    public final void q(h05 h05Var) {
        this.d2 = h05Var;
        Y0(true);
    }
}
