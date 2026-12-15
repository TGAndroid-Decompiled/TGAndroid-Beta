package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class na5 implements vmc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public na5(de deVar, vmc vmcVar, b53 b53Var, Context context, int i) {
        this.d = deVar;
        this.e = vmcVar;
        this.f = b53Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        eb5 eb5Var;
        int i;
        ib5 ib5Var;
        int i2;
        ViewGroup viewGroup;
        final int i3;
        CharSequence V;
        int i4;
        int i5;
        String str;
        int i6;
        qc6 qc6Var;
        String M0;
        int i7;
        int i8;
        int i9;
        TL_wallet.tonConnectSession tonconnectsession;
        e S;
        byte b = this.a;
        int i10 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        int i11 = 0;
        switch (b) {
            case 0:
                Context context = (Context) obj6;
                c cVar = (c) obj5;
                cyb cybVar = (cyb) obj4;
                final qc6 qc6Var2 = (qc6) obj3;
                final eb5 eb5Var2 = (eb5) obj;
                String str2 = (String) obj2;
                if (eb5Var2 != null) {
                    int i12 = eb5Var2.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = eb5Var2.a;
                    String str3 = eb5Var2.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.H1 || joa.w || joa.B || ilc.t0 != i10) {
                            cVar.g.u(eb5Var2);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final ib5 ib5Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(eb5Var2.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            jr7 jr7Var = new jr7(context, cybVar, new View[0]);
                            jr7Var.z0(gyb.u0(gyb.U6, cybVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = jo4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            izb.s(k, gyb.A6, cybVar, PorterDuff.Mode.SRC_IN);
                            int i13 = gyb.c6;
                            zv9 c0 = gyb.c0(gyb.u0(i13, cybVar), 1, -1);
                            ezb M = izb.M(i13);
                            k.setBackground(c0);
                            izb.j(k, c0, null, M, cybVar);
                            k.setContentDescription(ki6.M0(2131752000, null));
                            k.setOnClickListener(new eh3(eb5Var2, jr7Var, (byte) 25));
                            linearLayout2.addView(k, l3f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            mf0 mf0Var = new mf0(context);
                            mf0Var.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                qc6Var = qc6Var2;
                                mf0Var.q(vt5.p(p8d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            } else {
                                qc6Var = qc6Var2;
                            }
                            linearLayout2.addView(mf0Var, l3f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = ib5.v(context, ki6.M0(2131742544, null), 18, cybVar);
                            v.setTypeface(bm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, l3f.o(-1, -2));
                            TextView v2 = ib5.v(context, bm.K0(tonconnectsession2.manifest.url, false), 14, cybVar);
                            int i14 = gyb.t6;
                            izb.X(v2, i14, cybVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, l3f.o(-1, -2));
                            linearLayout2.addView(linearLayout3, l3f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, l3f.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M2 = bm.M(16.0f);
                            int i15 = gyb.X5;
                            ShapeDrawable Y = gyb.Y(M2, gyb.u0(i15, cybVar));
                            ezb M3 = izb.M(i15);
                            linearLayout4.setBackground(Y);
                            izb.j(linearLayout4, Y, M3, null, cybVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = ki6.M0(2131742736, null);
                                i7 = 16;
                            }
                            TextView v3 = ib5.v(context, M0, i7, cybVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = ib5.v(context, ki6.M0(2131742543, null), 14, cybVar);
                                v4.setGravity(3);
                                v4.setTypeface(bm.o());
                                izb.X(v4, gyb.F6, cybVar);
                                linearLayout4.addView(v4, l3f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = ib5.v(context, "!", 12, cybVar);
                                v5.setTypeface(bm.o());
                                v5.setTextColor(-1);
                                int M4 = bm.M(8.0f);
                                int i16 = gyb.k7;
                                ShapeDrawable Y2 = gyb.Y(M4, gyb.u0(i16, cybVar));
                                ezb M5 = izb.M(i16);
                                v5.setBackground(Y2);
                                izb.j(v5, Y2, M5, null, cybVar);
                                linearLayout5.addView(v5, l3f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = ib5.v(context, ki6.M0(2131742737, null), 14, cybVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, l3f.o(-1, -2));
                                linearLayout4.addView(linearLayout5, l3f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, l3f.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new wx4(jSONObject, jr7Var, cybVar, (byte) 4));
                            }
                            ol3 ol3Var = new ol3(context, (byte) 1);
                            ol3Var.addView(linearLayout4);
                            linearLayout.addView(ol3Var, l3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            ir7 ir7Var = new ir7(context);
                            ir7Var.getContent().addView(linearLayout, l3f.c(-2.0f, -1));
                            jr7Var.y0(ir7Var);
                            LinearLayout i17 = ss9.i(context, 1);
                            if (equals) {
                                TextView v7 = ib5.v(context, ki6.M0(2131742562, null), 14, cybVar);
                                v7.setGravity(3);
                                izb.X(v7, i14, cybVar);
                                i17.addView(v7, l3f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            o61 o61Var = new o61(cybVar, context, true);
                            o61Var.setRoundRadius(24);
                            o61Var.e();
                            o61Var.setText(ki6.M0(2131752564, null));
                            o61 i18 = n4c.i(24, cybVar, context, true);
                            i18.setText(ki6.M0(2131742545, null));
                            i18.setEnabled(false);
                            linearLayout6.addView(o61Var, l3f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i18, l3f.m(1.0f, 0, 44, 6, 0, 0));
                            i17.addView(linearLayout6);
                            jr7Var.A0(i17);
                            jr7Var.x0 = new qu(eb5Var2, (byte) 1);
                            pj4 pj4Var = new pj4(ol3Var, eb5Var2, i18, (byte) 14);
                            ol3Var.getViewTreeObserver().addOnScrollChangedListener(new od(pj4Var, (byte) 1));
                            ol3Var.getViewTreeObserver().addOnGlobalLayoutListener(new ta5(pj4Var, (byte) 0));
                            final ua5 ua5Var = new ua5(i18, o61Var, ib5Var2, eb5Var2, jr7Var, cybVar, pj4Var);
                            i18.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ua5 ua5Var2 = ua5Var;
                                    switch (b2) {
                                        case 0:
                                            ua5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            ua5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            o61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ua5 ua5Var2 = ua5Var;
                                    switch (b2) {
                                        case 0:
                                            ua5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            ua5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final cb5 cb5Var = new cb5(zArr, eb5Var2, jr7Var, (byte) 0);
                            eb5Var2.r = new ra5(jr7Var, (byte) 0);
                            final qc6 qc6Var3 = qc6Var;
                            jr7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    qc6 qc6Var4 = qc6Var3;
                                    eb5 eb5Var3 = eb5Var2;
                                    ib5 ib5Var3 = ib5Var2;
                                    Runnable runnable = cb5Var;
                                    boolean[] zArr2 = zArr;
                                    cb5 cb5Var2 = (cb5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            bm.r(cb5Var2);
                                            ib5Var3.u(eb5Var3);
                                            if (qc6Var4 != null) {
                                                qc6Var4.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            bm.r(cb5Var2);
                                            ib5Var3.u(eb5Var3);
                                            if (qc6Var4 != null) {
                                                qc6Var4.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            jr7Var.show();
                            bm.g3(cb5Var, Math.max(0L, i12 - ib5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            ib5Var2.u(eb5Var2);
                            m41.c0(ib5.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    ib5 ib5Var3 = D.g;
                    hb5 hb5Var = eb5Var2.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final jr7 jr7Var2 = new jr7(context, cybVar, new View[0]);
                    jr7Var2.z0(gyb.u0(gyb.U6, cybVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    mf0 mf0Var2 = new mf0(context);
                    mf0Var2.setRoundRadius(bm.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        eb5Var = eb5Var2;
                        i = i10;
                        ib5Var = ib5Var3;
                        mf0Var2.q(vt5.p(p8d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        eb5Var = eb5Var2;
                        i = i10;
                        ib5Var = ib5Var3;
                    }
                    linearLayout7.addView(mf0Var2, l3f.t(76, 76, 1, 0, 24, 0, 0));
                    if (equals2) {
                        i2 = 2131742749;
                    } else {
                        i2 = 2131742748;
                    }
                    TextView v8 = ib5.v(context, ki6.V(null, null, i2, tonconnectsession2.manifest.name), 20, cybVar);
                    v8.setTypeface(bm.o());
                    linearLayout7.addView(v8, l3f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = bm.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(ib5.g(context, K0, cybVar), l3f.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    y1d y1dVar = new y1d(context, 2131232845, 24);
                    y1dVar.getCardHolderView().setMaxLines(2);
                    y1dVar.getCardHolderView().setSingleLine(false);
                    List<gb5> list = hb5Var.b;
                    long j = hb5Var.c;
                    y1dVar.setCardHolder(v3d.b0(((gb5) list.get(0)).a));
                    y1dVar.getBalanceView().setText(ib5.j(j));
                    y1dVar.getUsdBalanceView().setText(D.q(j, false));
                    linearLayout7.addView(y1dVar, l3f.o(-1, -2));
                    y1dVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            jr7 jr7Var3 = jr7Var2;
                            switch (b2) {
                                case 0:
                                    rs1 rs1Var = jr7Var3.h1;
                                    if (1 < jr7Var3.i1.size() && 1 != rs1Var.getCurrentPosition()) {
                                        for (View view2 : rs1Var.getViewPages()) {
                                            if (view2 != null) {
                                                bm.w1(view2);
                                            }
                                        }
                                        rs1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    rs1 rs1Var2 = jr7Var3.h1;
                                    if (jr7Var3.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : rs1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                bm.w1(view3);
                                            }
                                        }
                                        rs1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ir7 ir7Var2 = new ir7(context);
                    ir7Var2.getContent().addView(linearLayout7, l3f.c(-2.0f, -1));
                    jr7Var2.y0(ir7Var2);
                    ViewGroup i19 = ss9.i(context, 1);
                    LinearLayout i20 = ss9.i(context, 0);
                    i19.addView(i20, l3f.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i21 = gyb.c6;
                    zv9 c02 = gyb.c0(gyb.u0(i21, cybVar), 1, -1);
                    ezb M6 = izb.M(i21);
                    imageView.setBackground(c02);
                    izb.j(imageView, c02, null, M6, cybVar);
                    int i22 = gyb.A6;
                    izb.s(imageView, i22, cybVar, PorterDuff.Mode.SRC_IN);
                    v9f.a(imageView);
                    i20.addView(imageView, l3f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    mf0 mf0Var3 = new mf0(context);
                    mf0Var3.setRoundRadius(bm.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = i19;
                        mf0Var3.q(vt5.p(p8d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = i19;
                    }
                    i20.addView(mf0Var3, l3f.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    i20.addView(linearLayout8, l3f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    izb.X(textView, i22, cybVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, l3f.o(-1, -2));
                    textView.setText(ki6.M0(2131742720, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        izb.X(textView2, gyb.t6, cybVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, l3f.o(-1, -2));
                        textView2.setText(K0);
                    } else {
                        i3 = 1;
                    }
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = i3;
                            jr7 jr7Var3 = jr7Var2;
                            switch (b2) {
                                case 0:
                                    rs1 rs1Var = jr7Var3.h1;
                                    if (1 < jr7Var3.i1.size() && 1 != rs1Var.getCurrentPosition()) {
                                        for (View view2 : rs1Var.getViewPages()) {
                                            if (view2 != null) {
                                                bm.w1(view2);
                                            }
                                        }
                                        rs1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    rs1 rs1Var2 = jr7Var3.h1;
                                    if (jr7Var3.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : rs1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                bm.w1(view3);
                                            }
                                        }
                                        rs1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F = ib5.F(context, ki6.M0(2131742584, null), cybVar);
                    String C = ib5.C(((gb5) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = ki6.V(null, null, 2131742446, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = ki6.V(null, null, 2131742447, objArr2);
                    }
                    F.addView(ib5.b(context, w, V, null, null, cybVar), l3f.o(-1, -2));
                    linearLayout9.addView(F, l3f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = ib5.F(context, ki6.M0(2131742760, null), cybVar);
                    for (gb5 gb5Var : list) {
                        if (gb5Var.b != null && gb5Var.d == null) {
                            i6 = 2131742706;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742452;
                        }
                        F2.addView(ib5.b(context, ki6.M0(i6, str), ki6.V(str, str, 2131742447, ib5.C(gb5Var.a)), ib5.a(-gb5Var.e), gb5Var.d, cybVar), l3f.o(-1, -2));
                    }
                    linearLayout9.addView(F2, l3f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    ol3 ol3Var2 = new ol3(context, (byte) 2);
                    ol3Var2.setFillViewport(false);
                    ol3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(ol3Var2, l3f.o(-1, -2));
                    ir7 ir7Var3 = new ir7(context);
                    ir7Var3.getContent().addView(viewGroup2, l3f.c(-2.0f, -1));
                    jr7Var2.y0(ir7Var3);
                    LinearLayout i23 = ss9.i(context, 1);
                    TextView v9 = ib5.v(context, null, 14, cybVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new th6(bm.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(ki6.V(null, null, 2131742672, spannableStringBuilder));
                    if (equals2) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    izb.X(v9, gyb.t6, cybVar);
                    i23.addView(v9, l3f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                    o61 o61Var2 = new o61(cybVar, context, true);
                    o61Var2.setRoundRadius(24);
                    o61Var2.e();
                    o61Var2.setText(ki6.M0(2131742696, null));
                    linearLayout10.addView(o61Var2, l3f.m(1.0f, 0, 44, 0, 6, 0));
                    o61 i24 = n4c.i(24, cybVar, context, true);
                    if (equals2) {
                        i5 = 2131742545;
                    } else {
                        i5 = 2131742721;
                    }
                    i24.setText(ki6.M0(i5, null));
                    i24.setEnabled(false);
                    linearLayout10.addView(i24, l3f.m(1.0f, 0, 44, 6, 0, 0));
                    i23.addView(linearLayout10);
                    jr7Var2.A0(i23);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final eb5 eb5Var3 = eb5Var;
                    final ib5 ib5Var4 = ib5Var;
                    final pa5 pa5Var = new pa5(eb5Var3, zArr3, i24, o61Var2, ib5Var4, jr7Var2, zArr2, cybVar);
                    i24.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            pa5 pa5Var2 = pa5Var;
                            switch (b2) {
                                case 0:
                                    pa5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    pa5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    o61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            pa5 pa5Var2 = pa5Var;
                            switch (b2) {
                                case 0:
                                    pa5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    pa5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final cb5 cb5Var2 = new cb5(zArr2, eb5Var3, jr7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = hb5Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    eb5Var3.r = new ra5(jr7Var2, (byte) 0);
                    jr7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            qc6 qc6Var4 = qc6Var2;
                            eb5 eb5Var32 = eb5Var3;
                            ib5 ib5Var32 = ib5Var4;
                            Runnable runnable = cb5Var2;
                            boolean[] zArr22 = zArr2;
                            cb5 cb5Var22 = (cb5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    bm.r(cb5Var22);
                                    ib5Var32.u(eb5Var32);
                                    if (qc6Var4 != null) {
                                        qc6Var4.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    bm.r(cb5Var22);
                                    ib5Var32.u(eb5Var32);
                                    if (qc6Var4 != null) {
                                        qc6Var4.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    jr7Var2.show();
                    bm.g3(cb5Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    f92 f92Var = new f92(zArr2, eb5Var3, zArr3, i24, equals2, D, v9, jr7Var2, cybVar);
                    WalletEngine2 walletEngine2 = ib5Var4.b.b;
                    if (!eb5Var3.n && !ib5Var4.i(eb5Var3) && ib5Var4.A(eb5Var3) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(hb5Var, new rd(ib5Var4, eb5Var3, f92Var, (byte) 23));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(hb5Var, new p(ib5Var4, eb5Var3, f92Var, (byte) 21));
                            return;
                        }
                    }
                    f92Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    m41.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                u11 u11Var = (u11) obj5;
                oj7 oj7Var = (oj7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (user2 != null) {
                    oj7Var.j4(user2, false, false);
                    oj7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                xc6 xc6Var = (xc6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = xc6Var.a;
                xc6Var.h = -1;
                if (!xc6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        xc6Var.c();
                        if (xc6Var.a()) {
                            xc6.d().g0(tL_error2, false);
                            return;
                        }
                        return;
                    }
                    if (tonconnectpending != null && (tonconnectsession = tonconnectpending.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                        ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                        int size = arrayList.size();
                        while (true) {
                            if (i11 < size) {
                                TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i11);
                                i11++;
                                TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(xc6Var.b).getCurrentTime()) {
                                    if (xc6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        xc6Var.c();
                                        ib5.q(xc6Var.a, xc6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new qc6(xc6Var, str7, (byte) 1));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i25 = this.b;
                    if (i25 < 10) {
                        de7 de7Var = new de7(xc6Var, str5, str6, str7, i25, (byte) 20);
                        xc6Var.j = de7Var;
                        bm.g3(de7Var, 500L);
                        return;
                    }
                    xc6Var.c();
                    if (xc6Var.a()) {
                        m41.c0(ki6.M0(2131742464, null));
                        return;
                    }
                    return;
                }
                xc6Var.c();
                return;
            case 3:
                vmc vmcVar = (vmc) obj4;
                b53 b53Var = (b53) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    vmcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        b53Var.c(context2, new m43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new g88(new yo1(vmcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        bm.f3(new f85(vmcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    vmcVar.a(null, e3.getMessage());
                    return;
                }
            default:
                o61 o61Var3 = (o61) obj6;
                vy0 vy0Var = (vy0) obj5;
                View view = (View) obj4;
                mo2 mo2Var = (mo2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                o61Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new m41(vy0Var.E, vy0Var.H0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder n = zu2.n("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    n.append(isTestBackend);
                    cg4.b(n.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = q7d.a(mo2Var, queryParameter, currentDatacenterId, isTestBackend);
                        rhd rhdVar = new qe4(applicationContext, e65.c).i;
                        lge lgeVar = new lge(rhdVar, (String) mo2Var.e, "/tg-wear-auth/token", a);
                        rhdVar.b.d(0, lgeVar);
                        yrd.a(lgeVar, cm5.f).addOnSuccessListener(new o7d(mo2Var, o61Var3)).addOnFailureListener(new n7d(o61Var3, (byte) 1));
                        vy0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        cg4.g(e4, true);
                        new m41(vy0Var.E, vy0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = vy0Var.E;
                if (tL_error4 != null) {
                    ft8.v(frameLayout, vy0Var.H0, tL_error4, false);
                    return;
                } else {
                    new m41(frameLayout, vy0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public na5(o61 o61Var, vy0 vy0Var, int i, View view, mo2 mo2Var) {
        this.c = o61Var;
        this.d = vy0Var;
        this.b = i;
        this.e = view;
        this.f = mo2Var;
    }

    public na5(xc6 xc6Var, String str, String str2, String str3, int i) {
        this.c = xc6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public na5(Context context, int i, c cVar, cyb cybVar, qc6 qc6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = cybVar;
        this.f = qc6Var;
    }

    public na5(LaunchActivity launchActivity, u11 u11Var, oj7 oj7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = u11Var;
        this.e = oj7Var;
        this.b = i;
        this.f = user;
    }
}
