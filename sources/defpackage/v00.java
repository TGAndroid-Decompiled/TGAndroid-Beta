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
public final class v00 extends k01 implements h45 {
    public static final b71[] j2 = new b71[1];
    public static final p1c[] k2 = new p1c[1];
    public final TL_stars.StarGift R1;
    public final long S1;
    public final LinearLayout T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final b71 W1;
    public final b71 X1;
    public final b71 Y1;
    public final b71 Z1;
    public final p1c a2;
    public final o b2;
    public final TableRow c2;
    public final f71 d2;
    public final mi6 e2;
    public final mi6 f2;
    public e45 g2;
    public final CharSequence h2;
    public ksc i2;

    public v00(Context context, f6c f6cVar, long j, TL_stars.StarGift starGift, a75 a75Var) {
        super(context, null, false, false, 1, f6cVar);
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
        this.D1 = cm.M(6.0f);
        this.t1 = 0.2f;
        D();
        String str = starGift.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, f6cVar);
        aVar.J(-1, false);
        aVar.setOccupyStatusBar(false);
        T0(aVar, context, f6cVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.addView(aVar, zdf.o(-1, -2));
        linearLayout.addView(frameLayout);
        o75 o75Var = new o75(this.a, f6cVar, context);
        o75Var.h0 = true;
        o75Var.h(starGift, false, false, false, false, false);
        o75Var.setImageSize(cm.M(100.0f));
        o75Var.setImageLayer(7);
        o75Var.N.setVisibility(8);
        frameLayout.addView(o75Var, zdf.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = j6c.A6;
        m7c.X(textView, i3, f6cVar);
        linearLayout.addView(textView, zdf.t(-1, -2, 17, 20, 0, 20, 6));
        mi6 mi6Var = new mi6(context, null);
        this.e2 = mi6Var;
        mi6Var.setGravity(17);
        mi6Var.setText(TextUtils.concat(cm.V2(on6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", cm.H2(cm.Q2(on6.M0(2131750284, null), -1, 0, new o00(context, f6cVar, starGift, (byte) 0), null), true, cm.M(2.6666667f), cm.M(1.0f))));
        mi6Var.setTextSize(1, 14.0f);
        m7c.X(mi6Var, i3, f6cVar);
        int i4 = j6c.D6;
        m7c.G(mi6Var, i4, f6cVar);
        linearLayout.addView(mi6Var, zdf.t(-1, -2, 17, 20, 0, 20, 4));
        q1c q1cVar = new q1c(context, f6cVar);
        String M0 = on6.M0(2131750250, null);
        b71[] b71VarArr = j2;
        q1cVar.g(M0, "", null, b71VarArr);
        this.W1 = b71VarArr[0];
        q1cVar.g(on6.M0(2131750251, null), "", null, b71VarArr);
        this.X1 = b71VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(q1cVar, zdf.e(-1, -2, 119));
        this.b2 = new o(this, new pr5[1], frameLayout2, (byte) 3);
        TableRow g = q1cVar.g(on6.M0(2131749291, null), "", null, b71VarArr);
        this.c2 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final v00 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                v00 v00Var = this.b;
                switch (b) {
                    case 0:
                        new m09(40, (f6c) null, v00Var.getContext()).show();
                        return;
                    default:
                        v00Var.V0();
                        return;
                }
            }
        });
        this.Y1 = b71VarArr[0];
        p1c[] p1cVarArr = k2;
        q1cVar.g("", "", p1cVarArr, b71VarArr);
        this.Z1 = b71VarArr[0];
        this.a2 = p1cVarArr[0];
        linearLayout.addView(frameLayout2, zdf.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        mi6 mi6Var2 = new mi6(context, f6cVar);
        this.f2 = mi6Var2;
        mi6Var2.setGravity(17);
        mi6Var2.setTextSize(1, 16.0f);
        m7c.X(mi6Var2, i4, f6cVar);
        m7c.G(mi6Var2, i4, f6cVar);
        mi6Var2.setOnClickListener(new b0(this, new boolean[1], f6cVar, (byte) 9));
        nkf.b(mi6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new cn(starGift.sticker, mi6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.h2 = spannableStringBuilder;
        } else {
            z = false;
            this.h2 = "";
        }
        f71 f71Var = new f71(f6cVar, context, true);
        this.d2 = f71Var;
        f71Var.f();
        final int i5 = z;
        f71Var.setOnClickListener(new q00(this, j, context, f6cVar, a75Var, (byte) 0));
        FrameLayout.LayoutParams d = zdf.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(f71Var, d);
        bn9 bn9Var = this.m1;
        int i8 = this.v0;
        bn9Var.setPadding(i8, i5, i8, cm.M(64.0f));
        this.i2.O(i5);
        e45 l = i45.c(this.a).l(j3, this);
        this.g2 = l;
        if (l != null && (tL_starGiftAuctionState2 = l.f) != null) {
            if (tL_starGiftAuctionState2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                q1cVar.g(on6.M0(2131750258, null), on6.E(this.g2.f.total_rounds, ','), null, null);
            } else {
                String M02 = on6.M0(2131750259, null);
                String E = on6.E(this.g2.f.current_round, ',');
                String E2 = on6.E(this.g2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                q1cVar.g(M02, on6.a0(null, null, 2131747434, objArr), null, null);
            }
        }
        e45 e45Var = this.g2;
        if (e45Var != null && (tL_starGiftAuctionState = e45Var.f) != null && (arrayList = tL_starGiftAuctionState.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                TL_stars.StarGiftAuctionRound starGiftAuctionRound = this.g2.f.rounds.get(i9);
                int i10 = size - 1;
                e45 e45Var2 = this.g2;
                if (i9 < i10) {
                    i = 1;
                    i2 = e45Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = e45Var2.f.total_rounds;
                }
                int i11 = starGiftAuctionRound.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = on6.a0(null, null, 2131750257, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = on6.a0(null, null, 2131750255, objArr3);
                }
                int i12 = starGiftAuctionRound.num;
                int i13 = starGiftAuctionRound.duration;
                if (i12 == i2) {
                    String c0 = on6.c0(i13);
                    String c02 = on6.c0(starGiftAuctionRound.current_window);
                    Integer valueOf3 = Integer.valueOf(starGiftAuctionRound.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = on6.a0(null, null, 2131750256, objArr4);
                } else {
                    G = on6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                q1cVar.g(a0, G, null, null);
            }
        }
        e45 e45Var3 = this.g2;
        if (e45Var3 != null && e45Var3.h != null) {
            t00 t00Var = new t00(this, context, f6cVar, new l00(this, i5), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1), new p20((byte) 1));
            t00Var.d(new rbb(1, 1));
            t00Var.setPreviewingAttributes(this.g2.h);
            t00Var.removeView(t00Var.U);
            this.U1.addView(t00Var, i5, zdf.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.V1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(cm.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            e45 e45Var4 = this.g2;
            if (e45Var4.g != null) {
                textView2.setText(on6.M0(2131750290, null));
            } else if (e45Var4.g(ConnectionsManager.getInstance(ztc.w0).getCurrentTime())) {
                textView2.setText(on6.M0(2131750053, null));
            } else {
                textView2.setText(on6.M0(2131750054, null));
            }
            textView2.setBackground(j6c.W(i5, 285212671, 13, 13));
            textView2.setPadding(cm.M(12.0f), i5, cm.M(12.0f), i5);
            TextView l2 = wz8.l(this.U1, textView2, zdf.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            l2.setTypeface(cm.o());
            l2.setTextSize(1, 21.0f);
            l2.setText(str2);
            l2.setGravity(17);
            l2.setTextColor(-1);
            TextView l3 = wz8.l(this.U1, l2, zdf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            l3.setTextSize(1, 13.0f);
            l3.setText(cm.H2(on6.M0(2131750277, null), i5, cm.M(2.6666667f), cm.M(1.0f)));
            l3.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
            l3.setGravity(17);
            l3.setTextColor(-1342177281);
            l3.setOnClickListener(new View.OnClickListener(this) {
                public final v00 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    v00 v00Var = this.b;
                    switch (b) {
                        case 0:
                            new m09(40, (f6c) null, v00Var.getContext()).show();
                            return;
                        default:
                            v00Var.V0();
                            return;
                    }
                }
            });
            nkf.b(l3, 0.02f, 1.5f);
            this.U1.addView(l3, zdf.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            o75Var.setVisibility(8);
            textView.setVisibility(8);
            this.e2.setVisibility(8);
            mi6 mi6Var3 = new mi6(context, f6cVar);
            mi6Var3.setGravity(17);
            mi6Var3.setTextSize(1, 16.0f);
            int i14 = j6c.D6;
            m7c.X(mi6Var3, i14, f6cVar);
            m7c.G(mi6Var3, i14, f6cVar);
            mi6Var3.setOnClickListener(new b0(this, context, f6cVar, (byte) 8));
            nkf.b(mi6Var3, 0.02f, 1.5f);
            this.T1.addView(mi6Var3, zdf.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            ag0 ag0Var = new ag0(vbc.c(TL_stars.starGiftAttributeModel.class, this.g2.h));
            long j4 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ag0Var.e();
                if (stargiftattributemodel != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new cn(stargiftattributemodel.document, mi6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = on6.E(j4, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            mi6Var3.setText(cm.H2(on6.V(null, null, 2131750245, objArr5), true, cm.M(2.6666667f), cm.M(1.0f)));
        }
        this.T1.addView(this.f2, zdf.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        X0(i5);
    }

    public static void T0(a aVar, Context context, f6c f6cVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new u00(f6cVar, context, starGift));
        t7 a = aVar.w().a(0, 2131231252);
        a.setContentDescription(on6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232199, on6.M0(2131748006, null));
        a.e(3, 2131231817, on6.M0(2131751721, null));
        a.e(2, 2131232377, on6.M0(2131745056, null));
    }

    public static void U0(Context context, f6c f6cVar, int i, long j, long j3, a75 a75Var) {
        i45 c = i45.c(i);
        ih ihVar = new ih(context, f6cVar, i, j, a75Var);
        e45 b = c.b(j3);
        if (b != null) {
            ihVar.a(b, null);
            return;
        }
        c45 c45Var = new c45(c, ihVar, j3, (byte) 0);
        TL_stars.TL_inputStarGiftAuction tL_inputStarGiftAuction = new TL_stars.TL_inputStarGiftAuction();
        tL_inputStarGiftAuction.gift_id = j3;
        TL_payments.TL_getStarGiftAuctionState tL_getStarGiftAuctionState = new TL_payments.TL_getStarGiftAuctionState();
        tL_getStarGiftAuctionState.auction = tL_inputStarGiftAuction;
        tL_getStarGiftAuctionState.version = 0;
        c.getConnectionsManager().sendRequestTyped(tL_getStarGiftAuctionState, new tc((byte) 0), new ai2(c, c45Var, (byte) 13));
    }

    public static void W0(f6c f6cVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            jz0 i = le9.i(1, null, context, false);
            wy0 wy0Var = i.z0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(cm.M(17.0f), cm.M(17.0f), cm.M(17.0f), cm.M(17.0f));
            imageView.setImageResource(2131231122);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i2 = j6c.xi;
            paint.setColor(j6c.u0(i2, f6cVar));
            i7c M = m7c.M(i2);
            imageView.setBackground(shapeDrawable);
            m7c.j(imageView, shapeDrawable, M, null, f6cVar);
            linearLayout.addView(imageView, zdf.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(cm.o());
            textView.setGravity(17);
            textView.setText(on6.M0(2131749731, null));
            textView.setTextSize(1, 20.0f);
            int i3 = j6c.A6;
            m7c.X(textView, i3, f6cVar);
            linearLayout.addView(textView, zdf.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            nk4.u(14.0f, 2131749730, 1, textView2, null);
            m7c.X(textView2, i3, f6cVar);
            linearLayout.addView(textView2, zdf.t(-1, -2, 17, 20, 0, 20, 16));
            n09 n09Var = new n09(context, f6cVar);
            int i4 = starGift.gifts_per_round;
            n09Var.a.l(on6.G(i4, "GiftAuctionInfo1Header", Integer.valueOf(i4)), false);
            int i5 = starGift.gifts_per_round;
            n09Var.b.setText(on6.G(i5, "GiftAuctionInfo1Text", Integer.valueOf(i5)));
            n09Var.d.setVisibility(8);
            ImageView imageView2 = n09Var.c;
            imageView2.setImageResource(2131231915);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            m7c.s(imageView2, i3, f6cVar, mode);
            linearLayout.addView(n09Var, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            n09 n09Var2 = new n09(context, f6cVar);
            n09Var2.a.l(on6.M0(2131749737, null), false);
            n09Var2.b.setText(on6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            n09Var2.d.setVisibility(8);
            ImageView imageView3 = n09Var2.c;
            imageView3.setImageResource(2131231785);
            m7c.s(imageView3, i3, f6cVar, mode);
            linearLayout.addView(n09Var2, zdf.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            n09 n09Var3 = new n09(context, f6cVar);
            n09Var3.a.l(on6.M0(2131749733, null), false);
            n09Var3.b.setText(on6.M0(2131749732, null));
            n09Var3.d.setVisibility(8);
            ImageView imageView4 = n09Var3.c;
            imageView4.setImageResource(2131231778);
            m7c.s(imageView4, i3, f6cVar, mode);
            linearLayout.addView(n09Var3, zdf.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            f71 f71Var = new f71(f6cVar, context, true);
            f71Var.setOnClickListener(new n00(wy0Var, (byte) 0));
            f71Var.i(pcb.h2(on6.M0(2131743410, null)), false, true);
            linearLayout.addView(f71Var, zdf.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            i.Q = linearLayout;
            i.show();
        }
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new c(this, (byte) 11), this.K0);
        this.i2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    public final void V0() {
        TL_stars.TL_starGiftAuctionStateFinished tL_starGiftAuctionStateFinished;
        e45 e45Var = this.g2;
        if (e45Var != null && (tL_starGiftAuctionStateFinished = e45Var.g) != null && e45Var.d.title != null) {
            this.b2.a(this.Y1, on6.a0(null, null, 2131750216, Long.valueOf(tL_starGiftAuctionStateFinished.average_price), this.g2.d.title));
        }
    }

    public final void X0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v00.X0(boolean):void");
    }

    @Override
    public final void dismiss() {
        i45.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override
    public final void q(e45 e45Var) {
        this.g2 = e45Var;
        X0(true);
    }
}
