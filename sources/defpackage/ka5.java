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
public final class ka5 implements qmc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ka5(de deVar, qmc qmcVar, b53 b53Var, Context context, int i) {
        this.d = deVar;
        this.e = qmcVar;
        this.f = b53Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        eb5 eb5Var;
        int i;
        boolean z;
        int i2;
        ViewGroup viewGroup;
        final int i3;
        CharSequence V;
        int i4;
        int i5;
        String str;
        int i6;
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
                yxb yxbVar = (yxb) obj4;
                final nc6 nc6Var = (nc6) obj3;
                final ab5 ab5Var = (ab5) obj;
                String str2 = (String) obj2;
                if (ab5Var != null) {
                    int i12 = ab5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = ab5Var.a;
                    String str3 = ab5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.H1 || goa.w || goa.B || dlc.t0 != i10) {
                            cVar.g.u(ab5Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final eb5 eb5Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(ab5Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            gr7 gr7Var = new gr7(context, yxbVar, new View[0]);
                            gr7Var.z0(cyb.u0(cyb.U6, yxbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = io4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            ezb.s(k, cyb.A6, yxbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = cyb.c6;
                            wv9 c0 = cyb.c0(cyb.u0(i13, yxbVar), 1, -1);
                            azb M = ezb.M(i13);
                            k.setBackground(c0);
                            ezb.j(k, c0, null, M, yxbVar);
                            k.setContentDescription(hi6.M0(2131752000, null));
                            k.setOnClickListener(new eh3(ab5Var, gr7Var, (byte) 25));
                            linearLayout2.addView(k, h3f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            mf0 mf0Var = new mf0(context);
                            mf0Var.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                mf0Var.q(st5.p(k8d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(mf0Var, h3f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = eb5.v(context, hi6.M0(2131742544, null), 18, yxbVar);
                            v.setTypeface(bm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, h3f.o(-1, -2));
                            TextView v2 = eb5.v(context, bm.K0(tonconnectsession2.manifest.url, false), 14, yxbVar);
                            int i14 = cyb.t6;
                            ezb.X(v2, i14, yxbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, h3f.o(-1, -2));
                            linearLayout2.addView(linearLayout3, h3f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, h3f.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M2 = bm.M(16.0f);
                            int i15 = cyb.X5;
                            ShapeDrawable Y = cyb.Y(M2, cyb.u0(i15, yxbVar));
                            azb M3 = ezb.M(i15);
                            linearLayout4.setBackground(Y);
                            ezb.j(linearLayout4, Y, M3, null, yxbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = hi6.M0(2131742736, null);
                                i7 = 16;
                            }
                            TextView v3 = eb5.v(context, M0, i7, yxbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = eb5.v(context, hi6.M0(2131742543, null), 14, yxbVar);
                                v4.setGravity(3);
                                v4.setTypeface(bm.o());
                                ezb.X(v4, cyb.F6, yxbVar);
                                linearLayout4.addView(v4, h3f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = eb5.v(context, "!", 12, yxbVar);
                                v5.setTypeface(bm.o());
                                v5.setTextColor(-1);
                                int M4 = bm.M(8.0f);
                                int i16 = cyb.k7;
                                ShapeDrawable Y2 = cyb.Y(M4, cyb.u0(i16, yxbVar));
                                azb M5 = ezb.M(i16);
                                v5.setBackground(Y2);
                                ezb.j(v5, Y2, M5, null, yxbVar);
                                linearLayout5.addView(v5, h3f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = eb5.v(context, hi6.M0(2131742737, null), 14, yxbVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, h3f.o(-1, -2));
                                linearLayout4.addView(linearLayout5, h3f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, h3f.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new tx4(jSONObject, gr7Var, yxbVar, (byte) 4));
                            }
                            ol3 ol3Var = new ol3(context, (byte) 1);
                            ol3Var.addView(linearLayout4);
                            linearLayout.addView(ol3Var, h3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            fr7 fr7Var = new fr7(context);
                            fr7Var.getContent().addView(linearLayout, h3f.c(-2.0f, -1));
                            gr7Var.y0(fr7Var);
                            LinearLayout i17 = ps9.i(context, 1);
                            if (equals) {
                                TextView v7 = eb5.v(context, hi6.M0(2131742562, null), 14, yxbVar);
                                v7.setGravity(3);
                                ezb.X(v7, i14, yxbVar);
                                i17.addView(v7, h3f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            o61 o61Var = new o61(yxbVar, context, true);
                            o61Var.setRoundRadius(24);
                            o61Var.e();
                            o61Var.setText(hi6.M0(2131752564, null));
                            o61 i18 = j4c.i(24, yxbVar, context, true);
                            i18.setText(hi6.M0(2131742545, null));
                            i18.setEnabled(false);
                            linearLayout6.addView(o61Var, h3f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i18, h3f.m(1.0f, 0, 44, 6, 0, 0));
                            i17.addView(linearLayout6);
                            gr7Var.A0(i17);
                            gr7Var.x0 = new qu(ab5Var, (byte) 1);
                            oj4 oj4Var = new oj4(ol3Var, ab5Var, i18, (byte) 14);
                            ol3Var.getViewTreeObserver().addOnScrollChangedListener(new od(oj4Var, (byte) 1));
                            ol3Var.getViewTreeObserver().addOnGlobalLayoutListener(new pa5(oj4Var, (byte) 0));
                            final qa5 qa5Var = new qa5(i18, o61Var, eb5Var2, ab5Var, gr7Var, yxbVar, oj4Var);
                            i18.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    qa5 qa5Var2 = qa5Var;
                                    switch (b2) {
                                        case 0:
                                            qa5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            qa5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            o61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    qa5 qa5Var2 = qa5Var;
                                    switch (b2) {
                                        case 0:
                                            qa5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            qa5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final ya5 ya5Var = new ya5(zArr, ab5Var, gr7Var, (byte) 0);
                            ab5Var.r = new kl4(gr7Var, (byte) 29);
                            gr7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    nc6 nc6Var2 = nc6Var;
                                    ab5 ab5Var2 = ab5Var;
                                    eb5 eb5Var3 = eb5Var2;
                                    Runnable runnable = ya5Var;
                                    boolean[] zArr2 = zArr;
                                    ya5 ya5Var2 = (ya5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            bm.r(ya5Var2);
                                            eb5Var3.u(ab5Var2);
                                            if (nc6Var2 != null) {
                                                nc6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            bm.r(ya5Var2);
                                            eb5Var3.u(ab5Var2);
                                            if (nc6Var2 != null) {
                                                nc6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            gr7Var.show();
                            bm.g3(ya5Var, Math.max(0L, i12 - eb5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            eb5Var2.u(ab5Var);
                            m41.c0(eb5.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    eb5 eb5Var3 = D.g;
                    db5 db5Var = ab5Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final gr7 gr7Var2 = new gr7(context, yxbVar, new View[0]);
                    gr7Var2.z0(cyb.u0(cyb.U6, yxbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    mf0 mf0Var2 = new mf0(context);
                    mf0Var2.setRoundRadius(bm.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        eb5Var = eb5Var3;
                        i = i10;
                        z = equals2;
                        mf0Var2.q(st5.p(k8d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        eb5Var = eb5Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(mf0Var2, h3f.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742749;
                    } else {
                        i2 = 2131742748;
                    }
                    TextView v8 = eb5.v(context, hi6.V(null, null, i2, tonconnectsession2.manifest.name), 20, yxbVar);
                    v8.setTypeface(bm.o());
                    linearLayout7.addView(v8, h3f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = bm.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(eb5.g(context, K0, yxbVar), h3f.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    u1d u1dVar = new u1d(context, 2131232845, 24);
                    u1dVar.getCardHolderView().setMaxLines(2);
                    u1dVar.getCardHolderView().setSingleLine(false);
                    List<cb5> list = db5Var.b;
                    long j = db5Var.c;
                    u1dVar.setCardHolder(r3d.b0(((cb5) list.get(0)).a));
                    u1dVar.getBalanceView().setText(eb5.j(j));
                    u1dVar.getUsdBalanceView().setText(D.q(j, false));
                    linearLayout7.addView(u1dVar, h3f.o(-1, -2));
                    u1dVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            gr7 gr7Var3 = gr7Var2;
                            switch (b2) {
                                case 0:
                                    rs1 rs1Var = gr7Var3.h1;
                                    if (1 < gr7Var3.i1.size() && 1 != rs1Var.getCurrentPosition()) {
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
                                    rs1 rs1Var2 = gr7Var3.h1;
                                    if (gr7Var3.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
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
                    fr7 fr7Var2 = new fr7(context);
                    fr7Var2.getContent().addView(linearLayout7, h3f.c(-2.0f, -1));
                    gr7Var2.y0(fr7Var2);
                    ViewGroup i19 = ps9.i(context, 1);
                    LinearLayout i20 = ps9.i(context, 0);
                    i19.addView(i20, h3f.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i21 = cyb.c6;
                    wv9 c02 = cyb.c0(cyb.u0(i21, yxbVar), 1, -1);
                    azb M6 = ezb.M(i21);
                    imageView.setBackground(c02);
                    ezb.j(imageView, c02, null, M6, yxbVar);
                    int i22 = cyb.A6;
                    ezb.s(imageView, i22, yxbVar, PorterDuff.Mode.SRC_IN);
                    r9f.a(imageView);
                    i20.addView(imageView, h3f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    mf0 mf0Var3 = new mf0(context);
                    mf0Var3.setRoundRadius(bm.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = i19;
                        mf0Var3.q(st5.p(k8d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = i19;
                    }
                    i20.addView(mf0Var3, h3f.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    i20.addView(linearLayout8, h3f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    ezb.X(textView, i22, yxbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, h3f.o(-1, -2));
                    textView.setText(hi6.M0(2131742720, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        ezb.X(textView2, cyb.t6, yxbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, h3f.o(-1, -2));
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
                            gr7 gr7Var3 = gr7Var2;
                            switch (b2) {
                                case 0:
                                    rs1 rs1Var = gr7Var3.h1;
                                    if (1 < gr7Var3.i1.size() && 1 != rs1Var.getCurrentPosition()) {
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
                                    rs1 rs1Var2 = gr7Var3.h1;
                                    if (gr7Var3.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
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
                    LinearLayout F = eb5.F(context, hi6.M0(2131742584, null), yxbVar);
                    String C = eb5.C(((cb5) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = hi6.V(null, null, 2131742446, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = hi6.V(null, null, 2131742447, objArr2);
                    }
                    F.addView(eb5.b(context, w, V, null, null, yxbVar), h3f.o(-1, -2));
                    linearLayout9.addView(F, h3f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = eb5.F(context, hi6.M0(2131742760, null), yxbVar);
                    for (cb5 cb5Var : list) {
                        if (cb5Var.b != null && cb5Var.d == null) {
                            i6 = 2131742706;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742452;
                        }
                        F2.addView(eb5.b(context, hi6.M0(i6, str), hi6.V(str, str, 2131742447, eb5.C(cb5Var.a)), eb5.a(-cb5Var.e), cb5Var.d, yxbVar), h3f.o(-1, -2));
                    }
                    linearLayout9.addView(F2, h3f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    ol3 ol3Var2 = new ol3(context, (byte) 2);
                    ol3Var2.setFillViewport(false);
                    ol3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(ol3Var2, h3f.o(-1, -2));
                    fr7 fr7Var3 = new fr7(context);
                    fr7Var3.getContent().addView(viewGroup2, h3f.c(-2.0f, -1));
                    gr7Var2.y0(fr7Var3);
                    LinearLayout i23 = ps9.i(context, 1);
                    TextView v9 = eb5.v(context, null, 14, yxbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new qh6(bm.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(hi6.V(null, null, 2131742672, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    ezb.X(v9, cyb.t6, yxbVar);
                    i23.addView(v9, h3f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                    o61 o61Var2 = new o61(yxbVar, context, true);
                    o61Var2.setRoundRadius(24);
                    o61Var2.e();
                    o61Var2.setText(hi6.M0(2131742696, null));
                    linearLayout10.addView(o61Var2, h3f.m(1.0f, 0, 44, 0, 6, 0));
                    o61 i24 = j4c.i(24, yxbVar, context, true);
                    if (z) {
                        i5 = 2131742545;
                    } else {
                        i5 = 2131742721;
                    }
                    i24.setText(hi6.M0(i5, null));
                    i24.setEnabled(false);
                    linearLayout10.addView(i24, h3f.m(1.0f, 0, 44, 6, 0, 0));
                    i23.addView(linearLayout10);
                    gr7Var2.A0(i23);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final eb5 eb5Var4 = eb5Var;
                    final ma5 ma5Var = new ma5(ab5Var, zArr3, i24, o61Var2, eb5Var4, gr7Var2, zArr2, yxbVar);
                    i24.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            ma5 ma5Var2 = ma5Var;
                            switch (b2) {
                                case 0:
                                    ma5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    ma5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    o61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            ma5 ma5Var2 = ma5Var;
                            switch (b2) {
                                case 0:
                                    ma5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    ma5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final ya5 ya5Var2 = new ya5(zArr2, ab5Var, gr7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = db5Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    ab5Var.r = new kl4(gr7Var2, (byte) 29);
                    gr7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            nc6 nc6Var2 = nc6Var;
                            ab5 ab5Var2 = ab5Var;
                            eb5 eb5Var32 = eb5Var4;
                            Runnable runnable = ya5Var2;
                            boolean[] zArr22 = zArr2;
                            ya5 ya5Var22 = (ya5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    bm.r(ya5Var22);
                                    eb5Var32.u(ab5Var2);
                                    if (nc6Var2 != null) {
                                        nc6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    bm.r(ya5Var22);
                                    eb5Var32.u(ab5Var2);
                                    if (nc6Var2 != null) {
                                        nc6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    gr7Var2.show();
                    bm.g3(ya5Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    f92 f92Var = new f92(zArr2, ab5Var, zArr3, i24, z, D, v9, gr7Var2, yxbVar);
                    WalletEngine2 walletEngine2 = eb5Var4.b.b;
                    if (!ab5Var.n && !eb5Var4.i(ab5Var) && eb5Var4.A(ab5Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(db5Var, new rd(eb5Var4, ab5Var, f92Var, (byte) 23));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(db5Var, new p(eb5Var4, ab5Var, f92Var, (byte) 21));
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
                lj7 lj7Var = (lj7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (user2 != null) {
                    lj7Var.j4(user2, false, false);
                    lj7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                uc6 uc6Var = (uc6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = uc6Var.a;
                uc6Var.h = -1;
                if (!uc6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        uc6Var.c();
                        if (uc6Var.a()) {
                            uc6.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(uc6Var.b).getCurrentTime()) {
                                    if (uc6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        uc6Var.c();
                                        eb5.q(uc6Var.a, uc6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new nc6(uc6Var, str7, (byte) 1));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i25 = this.b;
                    if (i25 < 10) {
                        ae7 ae7Var = new ae7(uc6Var, str5, str6, str7, i25, (byte) 20);
                        uc6Var.j = ae7Var;
                        bm.g3(ae7Var, 500L);
                        return;
                    }
                    uc6Var.c();
                    if (uc6Var.a()) {
                        m41.c0(hi6.M0(2131742464, null));
                        return;
                    }
                    return;
                }
                uc6Var.c();
                return;
            case 3:
                qmc qmcVar = (qmc) obj4;
                b53 b53Var = (b53) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    qmcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        b53Var.c(context2, new m43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new d88(new yo1(qmcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        bg4.g(e2, true);
                        bm.f3(new c85(qmcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    bg4.g(e3, true);
                    qmcVar.a(null, e3.getMessage());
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
                    bg4.b(n.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = m7d.a(mo2Var, queryParameter, currentDatacenterId, isTestBackend);
                        nhd nhdVar = new pe4(applicationContext, b65.c).i;
                        hge hgeVar = new hge(nhdVar, (String) mo2Var.e, "/tg-wear-auth/token", a);
                        nhdVar.b.d(0, hgeVar);
                        urd.a(hgeVar, zl5.f).addOnSuccessListener(new k7d(mo2Var, o61Var3)).addOnFailureListener(new j7d(o61Var3, (byte) 1));
                        vy0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        bg4.g(e4, true);
                        new m41(vy0Var.E, vy0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = vy0Var.E;
                if (tL_error4 != null) {
                    ct8.v(frameLayout, vy0Var.H0, tL_error4, false);
                    return;
                } else {
                    new m41(frameLayout, vy0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public ka5(o61 o61Var, vy0 vy0Var, int i, View view, mo2 mo2Var) {
        this.c = o61Var;
        this.d = vy0Var;
        this.b = i;
        this.e = view;
        this.f = mo2Var;
    }

    public ka5(uc6 uc6Var, String str, String str2, String str3, int i) {
        this.c = uc6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public ka5(Context context, int i, c cVar, yxb yxbVar, nc6 nc6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = yxbVar;
        this.f = nc6Var;
    }

    public ka5(LaunchActivity launchActivity, u11 u11Var, lj7 lj7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = u11Var;
        this.e = lj7Var;
        this.b = i;
        this.f = user;
    }
}
