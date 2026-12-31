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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
public final class a10 extends sz0 implements qy4 {
    public static final g61[] j2 = new g61[1];
    public static final lqe[] k2 = new lqe[1];
    public final fwc R1;
    public final long S1;
    public final LinearLayout T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final g61 W1;
    public final g61 X1;
    public final g61 Y1;
    public final g61 Z1;
    public final lqe a2;
    public final p b2;
    public final TableRow c2;
    public final k61 d2;
    public final aa6 e2;
    public final aa6 f2;
    public ny4 g2;
    public final CharSequence h2;
    public kgf i2;

    public a10(Context context, wue wueVar, long j, fwc fwcVar, k15 k15Var) {
        super(context, null, false, false, 1, wueVar);
        boolean z;
        fxc fxcVar;
        ArrayList<cxc> arrayList;
        int i;
        int i2;
        String a0;
        String G;
        fxc fxcVar2;
        this.R1 = fwcVar;
        long j3 = fwcVar.id;
        this.S1 = j3;
        this.D1 = pm.M(6.0f);
        this.t1 = 0.2f;
        D();
        String str = fwcVar.title;
        String str2 = str == null ? "Gift" : str;
        LinearLayout linearLayout = new LinearLayout(context);
        this.T1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        a aVar = new a(context, wueVar);
        aVar.L(-1, false);
        aVar.setOccupyStatusBar(false);
        U0(aVar, context, wueVar, fwcVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.addView(aVar, g2i.o(-1, -2));
        linearLayout.addView(frameLayout);
        w00 w00Var = new w00(context, this.a, wueVar, (byte) 0);
        w00Var.h0 = true;
        w00Var.h(fwcVar, false, false, false, false, false);
        w00Var.setImageSize(pm.M(100.0f));
        w00Var.setImageLayer(7);
        w00Var.N.setVisibility(8);
        frameLayout.addView(w00Var, g2i.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = ave.A6;
        bwe.X(textView, i3, wueVar);
        linearLayout.addView(textView, g2i.t(-1, -2, 17, 20, 0, 20, 6));
        aa6 aa6Var = new aa6(context, null);
        this.e2 = aa6Var;
        aa6Var.setGravity(17);
        aa6Var.setText(TextUtils.concat(pm.X2(rf6.G(fwcVar.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", pm.J2(pm.S2(rf6.M0(2131750237, null), -1, 0, new u00(context, wueVar, fwcVar, (byte) 0), null), true, pm.M(2.6666667f), pm.M(1.0f))));
        aa6Var.setTextSize(1, 14.0f);
        bwe.X(aa6Var, i3, wueVar);
        int i4 = ave.D6;
        bwe.G(aa6Var, i4, wueVar);
        linearLayout.addView(aa6Var, g2i.t(-1, -2, 17, 20, 0, 20, 4));
        mqe mqeVar = new mqe(context, wueVar);
        String M0 = rf6.M0(2131750203, null);
        g61[] g61VarArr = j2;
        mqeVar.g(M0, "", null, g61VarArr);
        this.W1 = g61VarArr[0];
        mqeVar.g(rf6.M0(2131750204, null), "", null, g61VarArr);
        this.X1 = g61VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(mqeVar, g2i.e(-1, -2, 119));
        this.b2 = new p(this, new wj5[1], frameLayout2, (byte) 3);
        TableRow g = mqeVar.g(rf6.M0(2131749248, null), "", null, g61VarArr);
        this.c2 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final a10 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a10 a10Var = this.b;
                switch (b) {
                    case 0:
                        new gq8(40, (wue) null, a10Var.getContext()).show();
                        return;
                    default:
                        a10Var.W0();
                        return;
                }
            }
        });
        this.Y1 = g61VarArr[0];
        lqe[] lqeVarArr = k2;
        mqeVar.g("", "", lqeVarArr, g61VarArr);
        this.Z1 = g61VarArr[0];
        this.a2 = lqeVarArr[0];
        linearLayout.addView(frameLayout2, g2i.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        aa6 aa6Var2 = new aa6(context, wueVar);
        this.f2 = aa6Var2;
        aa6Var2.setGravity(17);
        aa6Var2.setTextSize(1, 16.0f);
        bwe.X(aa6Var2, i4, wueVar);
        bwe.G(aa6Var2, i4, wueVar);
        aa6Var2.setOnClickListener(new b0(this, new boolean[1], wueVar, (byte) 9));
        u8i.b(aa6Var2, 0.02f, 1.5f);
        if (fwcVar.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new pn(fwcVar.sticker, aa6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.h2 = spannableStringBuilder;
        } else {
            z = false;
            this.h2 = "";
        }
        k61 k61Var = new k61(wueVar, context, true);
        this.d2 = k61Var;
        k61Var.f();
        final int i5 = z;
        k61Var.setOnClickListener(new q00(this, j, context, wueVar, k15Var, (byte) 0));
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(k61Var, d);
        rb9 rb9Var = this.m1;
        int i8 = this.v0;
        rb9Var.setPadding(i8, i5, i8, pm.M(64.0f));
        this.i2.O(i5);
        ny4 l = ry4.c(this.a).l(j3, this);
        this.g2 = l;
        if (l != null && (fxcVar2 = l.f) != null) {
            if (fxcVar2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                mqeVar.g(rf6.M0(2131750211, null), rf6.E(this.g2.f.total_rounds, ','), null, null);
            } else {
                String M02 = rf6.M0(2131750212, null);
                String E = rf6.E(this.g2.f.current_round, ',');
                String E2 = rf6.E(this.g2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                mqeVar.g(M02, rf6.a0(null, null, 2131747360, objArr), null, null);
            }
        }
        ny4 ny4Var = this.g2;
        if (ny4Var != null && (fxcVar = ny4Var.f) != null && (arrayList = fxcVar.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                cxc cxcVar = this.g2.f.rounds.get(i9);
                int i10 = size - 1;
                ny4 ny4Var2 = this.g2;
                if (i9 < i10) {
                    i = 1;
                    i2 = ny4Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = ny4Var2.f.total_rounds;
                }
                int i11 = cxcVar.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = rf6.a0(null, null, 2131750210, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = rf6.a0(null, null, 2131750208, objArr3);
                }
                int i12 = cxcVar.num;
                int i13 = cxcVar.duration;
                if (i12 == i2) {
                    String c0 = rf6.c0(i13);
                    String c02 = rf6.c0(cxcVar.current_window);
                    Integer valueOf3 = Integer.valueOf(cxcVar.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = rf6.a0(null, null, 2131750209, objArr4);
                } else {
                    G = rf6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                mqeVar.g(a0, G, null, null);
            }
        }
        ny4 ny4Var3 = this.g2;
        if (ny4Var3 != null && ny4Var3.h != null) {
            y00 y00Var = new y00(this, context, wueVar, new r00(this, i5), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1), new u20((byte) 1));
            y00Var.d(new cxa(1, 1));
            y00Var.setPreviewingAttributes(this.g2.h);
            y00Var.removeView(y00Var.U);
            this.U1.addView(y00Var, i5, g2i.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.V1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(pm.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            ny4 ny4Var4 = this.g2;
            if (ny4Var4.g != null) {
                textView2.setText(rf6.M0(2131750243, null));
            } else if (ny4Var4.g(ConnectionsManager.getInstance(zhf.w0).getCurrentTime())) {
                textView2.setText(rf6.M0(2131750006, null));
            } else {
                textView2.setText(rf6.M0(2131750007, null));
            }
            textView2.setBackground(ave.X(i5, 285212671, 13, 13));
            textView2.setPadding(pm.M(12.0f), i5, pm.M(12.0f), i5);
            TextView m = qp8.m(this.U1, textView2, g2i.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            m.setTypeface(pm.o());
            m.setTextSize(1, 21.0f);
            m.setText(str2);
            m.setGravity(17);
            m.setTextColor(-1);
            TextView m2 = qp8.m(this.U1, m, g2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            m2.setTextSize(1, 13.0f);
            m2.setText(pm.J2(rf6.M0(2131750230, null), i5, pm.M(2.6666667f), pm.M(1.0f)));
            m2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            m2.setGravity(17);
            m2.setTextColor(-1342177281);
            m2.setOnClickListener(new View.OnClickListener(this) {
                public final a10 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    a10 a10Var = this.b;
                    switch (b) {
                        case 0:
                            new gq8(40, (wue) null, a10Var.getContext()).show();
                            return;
                        default:
                            a10Var.W0();
                            return;
                    }
                }
            });
            u8i.b(m2, 0.02f, 1.5f);
            this.U1.addView(m2, g2i.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            w00Var.setVisibility(8);
            textView.setVisibility(8);
            this.e2.setVisibility(8);
            aa6 aa6Var3 = new aa6(context, wueVar);
            aa6Var3.setGravity(17);
            aa6Var3.setTextSize(1, 16.0f);
            int i14 = ave.D6;
            bwe.X(aa6Var3, i14, wueVar);
            bwe.G(aa6Var3, i14, wueVar);
            aa6Var3.setOnClickListener(new b0(this, context, wueVar, (byte) 8));
            u8i.b(aa6Var3, 0.02f, 1.5f);
            this.T1.addView(aa6Var3, g2i.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            zf0 zf0Var = new zf0(d0f.c(vwc.class, this.g2.h));
            long j4 = fwcVar.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                vwc vwcVar = (vwc) zf0Var.e();
                if (vwcVar != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new pn(vwcVar.document, aa6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = rf6.E(j4, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            aa6Var3.setText(pm.J2(rf6.V(null, null, 2131750198, objArr5), true, pm.M(2.6666667f), pm.M(1.0f)));
        }
        this.T1.addView(this.f2, g2i.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        Y0(i5);
    }

    public static void U0(a aVar, Context context, wue wueVar, fwc fwcVar) {
        aVar.setActionBarMenuOnItemClick(new z00(fwcVar, wueVar, context));
        t7 a = aVar.y().a(0, 2131231253);
        a.setContentDescription(rf6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232200, rf6.M0(2131747932, null));
        a.e(3, 2131231818, rf6.M0(2131751685, null));
        a.e(2, 2131232378, rf6.M0(2131744981, null));
    }

    public static void V0(Context context, wue wueVar, int i, long j, long j3, k15 k15Var) {
        ry4 c = ry4.c(i);
        ii iiVar = new ii(context, wueVar, i, j, k15Var);
        ny4 b = c.b(j3);
        if (b != null) {
            iiVar.a(b, null);
            return;
        }
        ly4 ly4Var = new ly4(c, iiVar, j3, (byte) 0);
        ?? tLObject = new TLObject();
        tLObject.gift_id = j3;
        ?? tLMethod = new TLMethod();
        tLMethod.auction = tLObject;
        tLMethod.version = 0;
        c.getConnectionsManager().sendRequestTyped(tLMethod, new mc((byte) 0), new ye2(c, ly4Var, (byte) 15));
    }

    public static void X0(fwc fwcVar, wue wueVar, Context context) {
        if (context != null && fwcVar != null) {
            sy0 g = dd8.g(1, null, context, false);
            fy0 fy0Var = g.z0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(pm.M(17.0f), pm.M(17.0f), pm.M(17.0f), pm.M(17.0f));
            imageView.setImageResource(2131231123);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = ave.xi;
            paint.setColor(ave.u0(i, wueVar));
            xve M = bwe.M(i);
            imageView.setBackground(shapeDrawable);
            bwe.j(imageView, shapeDrawable, M, null, wueVar);
            linearLayout.addView(imageView, g2i.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(pm.o());
            textView.setGravity(17);
            textView.setText(rf6.M0(2131749684, null));
            textView.setTextSize(1, 20.0f);
            int i2 = ave.A6;
            bwe.X(textView, i2, wueVar);
            linearLayout.addView(textView, g2i.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            of4.v(14.0f, 2131749683, 1, textView2, null);
            bwe.X(textView2, i2, wueVar);
            linearLayout.addView(textView2, g2i.t(-1, -2, 17, 20, 0, 20, 16));
            hq8 hq8Var = new hq8(context, wueVar);
            int i3 = fwcVar.gifts_per_round;
            hq8Var.a.l(rf6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = fwcVar.gifts_per_round;
            hq8Var.b.setText(rf6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            hq8Var.d.setVisibility(8);
            ImageView imageView2 = hq8Var.c;
            imageView2.setImageResource(2131231916);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            bwe.s(imageView2, i2, wueVar, mode);
            linearLayout.addView(hq8Var, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            hq8 hq8Var2 = new hq8(context, wueVar);
            hq8Var2.a.l(rf6.M0(2131749690, null), false);
            hq8Var2.b.setText(rf6.G(fwcVar.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            hq8Var2.d.setVisibility(8);
            ImageView imageView3 = hq8Var2.c;
            imageView3.setImageResource(2131231786);
            bwe.s(imageView3, i2, wueVar, mode);
            linearLayout.addView(hq8Var2, g2i.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            hq8 hq8Var3 = new hq8(context, wueVar);
            hq8Var3.a.l(rf6.M0(2131749686, null), false);
            hq8Var3.b.setText(rf6.M0(2131749685, null));
            hq8Var3.d.setVisibility(8);
            ImageView imageView4 = hq8Var3.c;
            imageView4.setImageResource(2131231779);
            bwe.s(imageView4, i2, wueVar, mode);
            linearLayout.addView(hq8Var3, g2i.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            k61 k61Var = new k61(wueVar, context, true);
            k61Var.setOnClickListener(new s00(fy0Var, (byte) 0));
            k61Var.i(zxa.l2(rf6.M0(2131743301, null)), false, true);
            linearLayout.addView(k61Var, g2i.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            g.Q = linearLayout;
            g.show();
        }
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 11), this.K0);
        this.i2 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        return "";
    }

    public final void W0() {
        gxc gxcVar;
        ny4 ny4Var = this.g2;
        if (ny4Var != null && (gxcVar = ny4Var.g) != null && ny4Var.d.title != null) {
            this.b2.a(this.Y1, rf6.a0(null, null, 2131750169, Long.valueOf(gxcVar.average_price), this.g2.d.title));
        }
    }

    public final void Y0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a10.Y0(boolean):void");
    }

    @Override
    public final void dismiss() {
        ry4.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override
    public final void q(ny4 ny4Var) {
        this.g2 = ny4Var;
        Y0(true);
    }
}
