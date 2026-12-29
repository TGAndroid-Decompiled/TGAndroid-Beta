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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;
public final class e10 extends d01 implements g15 {
    public static final s61[] j2 = new s61[1];
    public static final ihe[] k2 = new ihe[1];
    public final TL_stars.StarGift R1;
    public final long S1;
    public final LinearLayout T1;
    public final FrameLayout U1;
    public final TextView V1;
    public final s61 W1;
    public final s61 X1;
    public final s61 Y1;
    public final s61 Z1;
    public final ihe a2;
    public final p b2;
    public final TableRow c2;
    public final w61 d2;
    public final od6 e2;
    public final od6 f2;
    public d15 g2;
    public final CharSequence h2;
    public f8f i2;

    public e10(Context context, ule uleVar, long j, TL_stars.StarGift starGift, c45 c45Var) {
        super(context, null, false, false, 1, uleVar);
        boolean z;
        vsc vscVar;
        ArrayList<ssc> arrayList;
        int i;
        int i2;
        String a0;
        String G;
        vsc vscVar2;
        this.R1 = starGift;
        long j3 = starGift.id;
        this.S1 = j3;
        this.D1 = nm.M(6.0f);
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
        a aVar = new a(context, uleVar);
        aVar.M(-1, false);
        aVar.setOccupyStatusBar(false);
        U0(aVar, context, uleVar, starGift);
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        frameLayout.addView(aVar, euh.o(-1, -2));
        linearLayout.addView(frameLayout);
        q45 q45Var = new q45(this.a, uleVar, context);
        q45Var.h0 = true;
        q45Var.h(starGift, false, false, false, false, false);
        q45Var.setImageSize(nm.M(100.0f));
        q45Var.setImageLayer(7);
        q45Var.N.setVisibility(8);
        frameLayout.addView(q45Var, euh.d(130, 130.0f, 17, 0.0f, 18.0f, 0.0f, 14.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setText(str2);
        textView.setTextSize(1, 20.0f);
        int i3 = yle.A6;
        ane.X(textView, i3, uleVar);
        linearLayout.addView(textView, euh.t(-1, -2, 17, 20, 0, 20, 6));
        od6 od6Var = new od6(context, null);
        this.e2 = od6Var;
        od6Var.setGravity(17);
        od6Var.setText(TextUtils.concat(nm.X2(fj6.G(starGift.gifts_per_round, "Gift2AuctionInfo2", str2)), " ", nm.J2(nm.S2(fj6.M0(2131750237, null), -1, 0, new x00(context, uleVar, starGift, (byte) 0), null), true, nm.M(2.6666667f), nm.M(1.0f))));
        od6Var.setTextSize(1, 14.0f);
        ane.X(od6Var, i3, uleVar);
        int i4 = yle.D6;
        ane.G(od6Var, i4, uleVar);
        linearLayout.addView(od6Var, euh.t(-1, -2, 17, 20, 0, 20, 4));
        jhe jheVar = new jhe(context, uleVar);
        String M0 = fj6.M0(2131750203, null);
        s61[] s61VarArr = j2;
        jheVar.g(M0, "", null, s61VarArr);
        this.W1 = s61VarArr[0];
        jheVar.g(fj6.M0(2131750204, null), "", null, s61VarArr);
        this.X1 = s61VarArr[0];
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        frameLayout2.addView(jheVar, euh.e(-1, -2, 119));
        this.b2 = new p(this, new an5[1], frameLayout2, (byte) 3);
        TableRow g = jheVar.g(fj6.M0(2131749248, null), "", null, s61VarArr);
        this.c2 = g;
        g.setOnClickListener(new View.OnClickListener(this) {
            public final e10 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e10 e10Var = this.b;
                switch (b) {
                    case 0:
                        new dv8(40, (ule) null, e10Var.getContext()).show();
                        return;
                    default:
                        e10Var.W0();
                        return;
                }
            }
        });
        this.Y1 = s61VarArr[0];
        ihe[] iheVarArr = k2;
        jheVar.g("", "", iheVarArr, s61VarArr);
        this.Z1 = s61VarArr[0];
        this.a2 = iheVarArr[0];
        linearLayout.addView(frameLayout2, euh.k(16.0f, 16.0f, 14.0f, 18.0f, -1, -2));
        od6 od6Var2 = new od6(context, uleVar);
        this.f2 = od6Var2;
        od6Var2.setGravity(17);
        od6Var2.setTextSize(1, 16.0f);
        ane.X(od6Var2, i4, uleVar);
        ane.G(od6Var2, i4, uleVar);
        od6Var2.setOnClickListener(new b0(this, new boolean[1], uleVar, (byte) 9));
        u0i.b(od6Var2, 0.02f, 1.5f);
        if (starGift.sticker != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            z = false;
            spannableStringBuilder.setSpan(new nn(starGift.sticker, od6Var2.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            this.h2 = spannableStringBuilder;
        } else {
            z = false;
            this.h2 = "";
        }
        w61 w61Var = new w61(uleVar, context, true);
        this.d2 = w61Var;
        w61Var.f();
        final int i5 = z;
        w61Var.setOnClickListener(new z00(this, j, context, uleVar, c45Var, (byte) 0));
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i6 = d.leftMargin;
        int i7 = this.v0;
        d.leftMargin = i6 + i7;
        d.rightMargin += i7;
        this.b.addView(w61Var, d);
        ch9 ch9Var = this.m1;
        int i8 = this.v0;
        ch9Var.setPadding(i8, i5, i8, nm.M(64.0f));
        this.i2.O(i5);
        d15 l = h15.c(this.a).l(j3, this);
        this.g2 = l;
        if (l != null && (vscVar2 = l.f) != null) {
            if (vscVar2.start_date > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                jheVar.g(fj6.M0(2131750211, null), fj6.E(this.g2.f.total_rounds, ','), null, null);
            } else {
                String M02 = fj6.M0(2131750212, null);
                String E = fj6.E(this.g2.f.current_round, ',');
                String E2 = fj6.E(this.g2.f.total_rounds, ',');
                Object[] objArr = new Object[2];
                objArr[i5] = E;
                objArr[1] = E2;
                jheVar.g(M02, fj6.a0(null, null, 2131747360, objArr), null, null);
            }
        }
        d15 d15Var = this.g2;
        if (d15Var != null && (vscVar = d15Var.f) != null && (arrayList = vscVar.rounds) != null) {
            int size = arrayList.size();
            for (int i9 = i5; i9 < size; i9++) {
                ssc sscVar = this.g2.f.rounds.get(i9);
                int i10 = size - 1;
                d15 d15Var2 = this.g2;
                if (i9 < i10) {
                    i = 1;
                    i2 = d15Var2.f.rounds.get(i9 + 1).num - 1;
                } else {
                    i = 1;
                    i2 = d15Var2.f.total_rounds;
                }
                int i11 = sscVar.num;
                if (i11 == i2) {
                    Object[] objArr2 = new Object[i];
                    objArr2[i5] = Integer.valueOf(i11);
                    a0 = fj6.a0(null, null, 2131750210, objArr2);
                } else {
                    Integer valueOf = Integer.valueOf(i11);
                    Integer valueOf2 = Integer.valueOf(i2);
                    Object[] objArr3 = new Object[2];
                    objArr3[i5] = valueOf;
                    objArr3[i] = valueOf2;
                    a0 = fj6.a0(null, null, 2131750208, objArr3);
                }
                int i12 = sscVar.num;
                int i13 = sscVar.duration;
                if (i12 == i2) {
                    String c0 = fj6.c0(i13);
                    String c02 = fj6.c0(sscVar.current_window);
                    Integer valueOf3 = Integer.valueOf(sscVar.extend_top);
                    Object[] objArr4 = new Object[3];
                    objArr4[i5] = c0;
                    objArr4[1] = c02;
                    objArr4[2] = valueOf3;
                    G = fj6.a0(null, null, 2131750209, objArr4);
                } else {
                    G = fj6.G(i13 / 60, "Gift2AuctionTableCurrentRoundsTwoDuration", new Object[i5]);
                }
                jheVar.g(a0, G, null, null);
            }
        }
        d15 d15Var3 = this.g2;
        if (d15Var3 != null && d15Var3.h != null) {
            c10 c10Var = new c10(this, context, uleVar, new u00(this, i5), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1), new z20((byte) 1));
            c10Var.d(new x3b(1, 1));
            c10Var.setPreviewingAttributes(this.g2.h);
            c10Var.removeView(c10Var.U);
            this.U1.addView(c10Var, i5, euh.e(-1, 288, 48));
            TextView textView2 = new TextView(context);
            this.V1 = textView2;
            textView2.setGravity(17);
            textView2.setTypeface(nm.o());
            textView2.setTextColor(-1);
            textView2.setTextSize(1, 12.0f);
            d15 d15Var4 = this.g2;
            if (d15Var4.g != null) {
                textView2.setText(fj6.M0(2131750243, null));
            } else if (d15Var4.g(ConnectionsManager.getInstance(t9f.w0).getCurrentTime())) {
                textView2.setText(fj6.M0(2131750006, null));
            } else {
                textView2.setText(fj6.M0(2131750007, null));
            }
            textView2.setBackground(yle.X(i5, 285212671, 13, 13));
            textView2.setPadding(nm.M(12.0f), i5, nm.M(12.0f), i5);
            TextView m = nu8.m(this.U1, textView2, euh.d(-2, 26.0f, 81, 16.0f, 0.0f, 16.0f, 77.0f), context);
            m.setTypeface(nm.o());
            m.setTextSize(1, 21.0f);
            m.setText(str2);
            m.setGravity(17);
            m.setTextColor(-1);
            TextView m2 = nu8.m(this.U1, m, euh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 40.0f), context);
            m2.setTextSize(1, 13.0f);
            m2.setText(nm.J2(fj6.M0(2131750230, null), i5, nm.M(2.6666667f), nm.M(1.0f)));
            m2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            m2.setGravity(17);
            m2.setTextColor(-1342177281);
            m2.setOnClickListener(new View.OnClickListener(this) {
                public final e10 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = i5;
                    e10 e10Var = this.b;
                    switch (b) {
                        case 0:
                            new dv8(40, (ule) null, e10Var.getContext()).show();
                            return;
                        default:
                            e10Var.W0();
                            return;
                    }
                }
            });
            u0i.b(m2, 0.02f, 1.5f);
            this.U1.addView(m2, euh.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 12.0f));
            q45Var.setVisibility(8);
            textView.setVisibility(8);
            this.e2.setVisibility(8);
            od6 od6Var3 = new od6(context, uleVar);
            od6Var3.setGravity(17);
            od6Var3.setTextSize(1, 16.0f);
            int i14 = yle.D6;
            ane.X(od6Var3, i14, uleVar);
            ane.G(od6Var3, i14, uleVar);
            od6Var3.setOnClickListener(new b0(this, context, uleVar, (byte) 8));
            u0i.b(od6Var3, 0.02f, 1.5f);
            this.T1.addView(od6Var3, euh.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
            fg0 fg0Var = new fg0(hre.c(lsc.class, this.g2.h));
            long j4 = starGift.upgrade_variants;
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            for (int i15 = i5; i15 < 3; i15++) {
                lsc lscVar = (lsc) fg0Var.e();
                if (lscVar != null) {
                    spannableStringBuilder2.append('*');
                    spannableStringBuilder2.setSpan(new nn(lscVar.document, od6Var3.getPaint().getFontMetricsInt()), i15, i15 + 1, 33);
                }
            }
            String E3 = fj6.E(j4, ',');
            Object[] objArr5 = new Object[2];
            objArr5[i5] = spannableStringBuilder2;
            objArr5[1] = E3;
            od6Var3.setText(nm.J2(fj6.V(null, null, 2131750198, objArr5), true, nm.M(2.6666667f), nm.M(1.0f)));
        }
        this.T1.addView(this.f2, euh.k(16.0f, 0.0f, 14.0f, 18.0f, -1, -2));
        Y0(i5);
    }

    public static void U0(a aVar, Context context, ule uleVar, TL_stars.StarGift starGift) {
        aVar.setActionBarMenuOnItemClick(new d10(uleVar, context, starGift));
        r7 a = aVar.y().a(0, 2131231253);
        a.setContentDescription(fj6.M0(2131754834, "AccDescrMoreOptions"));
        a.e(4, 2131232200, fj6.M0(2131747932, null));
        a.e(3, 2131231818, fj6.M0(2131751685, null));
        a.e(2, 2131232378, fj6.M0(2131744981, null));
    }

    public static void V0(Context context, ule uleVar, int i, long j, long j3, c45 c45Var) {
        h15 c = h15.c(i);
        fi fiVar = new fi(context, uleVar, i, j, c45Var);
        d15 b = c.b(j3);
        if (b != null) {
            fiVar.a(b, null);
            return;
        }
        b15 b15Var = new b15(c, fiVar, j3, (byte) 0);
        ?? tLObject = new TLObject();
        tLObject.gift_id = j3;
        ?? tLMethod = new TLMethod();
        tLMethod.auction = tLObject;
        tLMethod.version = 0;
        c.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new kg2(c, b15Var, (byte) 15));
    }

    public static void X0(ule uleVar, Context context, TL_stars.StarGift starGift) {
        if (context != null && starGift != null) {
            dz0 h = y69.h(1, null, context, false);
            qy0 qy0Var = h.z0;
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            ImageView imageView = new ImageView(context);
            imageView.setPadding(nm.M(17.0f), nm.M(17.0f), nm.M(17.0f), nm.M(17.0f));
            imageView.setImageResource(2131231123);
            ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
            Paint paint = shapeDrawable.getPaint();
            int i = yle.xi;
            paint.setColor(yle.u0(i, uleVar));
            wme M = ane.M(i);
            imageView.setBackground(shapeDrawable);
            ane.j(imageView, shapeDrawable, M, null, uleVar);
            linearLayout.addView(imageView, euh.t(80, 80, 17, 0, 21, 0, 16));
            TextView textView = new TextView(context);
            textView.setTypeface(nm.o());
            textView.setGravity(17);
            textView.setText(fj6.M0(2131749684, null));
            textView.setTextSize(1, 20.0f);
            int i2 = yle.A6;
            ane.X(textView, i2, uleVar);
            linearLayout.addView(textView, euh.t(-1, -2, 17, 20, 0, 20, 6));
            TextView textView2 = new TextView(context);
            textView2.setGravity(17);
            sh4.u(14.0f, 2131749683, 1, textView2, null);
            ane.X(textView2, i2, uleVar);
            linearLayout.addView(textView2, euh.t(-1, -2, 17, 20, 0, 20, 16));
            ev8 ev8Var = new ev8(context, uleVar);
            int i3 = starGift.gifts_per_round;
            ev8Var.a.l(fj6.G(i3, "GiftAuctionInfo1Header", Integer.valueOf(i3)), false);
            int i4 = starGift.gifts_per_round;
            ev8Var.b.setText(fj6.G(i4, "GiftAuctionInfo1Text", Integer.valueOf(i4)));
            ev8Var.d.setVisibility(8);
            ImageView imageView2 = ev8Var.c;
            imageView2.setImageResource(2131231916);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
            ane.s(imageView2, i2, uleVar, mode);
            linearLayout.addView(ev8Var, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ev8 ev8Var2 = new ev8(context, uleVar);
            ev8Var2.a.l(fj6.M0(2131749690, null), false);
            ev8Var2.b.setText(fj6.G(starGift.gifts_per_round, "GiftAuctionInfo2Text", new Object[0]));
            ev8Var2.d.setVisibility(8);
            ImageView imageView3 = ev8Var2.c;
            imageView3.setImageResource(2131231786);
            ane.s(imageView3, i2, uleVar, mode);
            linearLayout.addView(ev8Var2, euh.k(6.0f, 0.0f, 6.0f, -2.0f, -1, -2));
            ev8 ev8Var3 = new ev8(context, uleVar);
            ev8Var3.a.l(fj6.M0(2131749686, null), false);
            ev8Var3.b.setText(fj6.M0(2131749685, null));
            ev8Var3.d.setVisibility(8);
            ImageView imageView4 = ev8Var3.c;
            imageView4.setImageResource(2131231779);
            ane.s(imageView4, i2, uleVar, mode);
            linearLayout.addView(ev8Var3, euh.k(6.0f, 0.0f, 6.0f, 8.0f, -1, -2));
            w61 w61Var = new w61(uleVar, context, true);
            w61Var.setOnClickListener(new w00(qy0Var, (byte) 0));
            w61Var.i(v4b.k2(fj6.M0(2131743303, null)), false, true);
            linearLayout.addView(w61Var, euh.k(16.0f, 10.0f, 16.0f, 8.0f, -1, 48));
            h.Q = linearLayout;
            h.show();
        }
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 11), this.K0);
        this.i2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return "";
    }

    public final void W0() {
        wsc wscVar;
        d15 d15Var = this.g2;
        if (d15Var != null && (wscVar = d15Var.g) != null && d15Var.d.title != null) {
            this.b2.a(this.Y1, fj6.a0(null, null, 2131750169, Long.valueOf(wscVar.average_price), this.g2.d.title));
        }
    }

    public final void Y0(boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e10.Y0(boolean):void");
    }

    @Override
    public final void dismiss() {
        h15.c(this.a).n(this.S1, this);
        super.dismiss();
    }

    @Override
    public final void q(d15 d15Var) {
        this.g2 = d15Var;
        Y0(true);
    }
}
