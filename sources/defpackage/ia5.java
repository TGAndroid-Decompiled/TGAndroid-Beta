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
public final class ia5 implements jmc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ia5(de deVar, jmc jmcVar, b53 b53Var, Context context, int i) {
        this.d = deVar;
        this.e = jmcVar;
        this.f = b53Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        cb5 cb5Var;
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
                rxb rxbVar = (rxb) obj4;
                final lc6 lc6Var = (lc6) obj3;
                final ya5 ya5Var = (ya5) obj;
                String str2 = (String) obj2;
                if (ya5Var != null) {
                    int i12 = ya5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = ya5Var.a;
                    String str3 = ya5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.H1 || doa.w || doa.B || wkc.t0 != i10) {
                            cVar.g.u(ya5Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final cb5 cb5Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(ya5Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            dr7 dr7Var = new dr7(context, rxbVar, new View[0]);
                            dr7Var.z0(vxb.u0(vxb.U6, rxbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = go4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            xyb.s(k, vxb.A6, rxbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = vxb.c6;
                            tv9 c0 = vxb.c0(vxb.u0(i13, rxbVar), 1, -1);
                            tyb M = xyb.M(i13);
                            k.setBackground(c0);
                            xyb.j(k, c0, null, M, rxbVar);
                            k.setContentDescription(fi6.M0(2131752000, null));
                            k.setOnClickListener(new eh3(ya5Var, dr7Var, (byte) 25));
                            linearLayout2.addView(k, x2f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            mf0 mf0Var = new mf0(context);
                            mf0Var.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                mf0Var.q(qt5.p(b8d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(mf0Var, x2f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = cb5.v(context, fi6.M0(2131742544, null), 18, rxbVar);
                            v.setTypeface(bm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, x2f.o(-1, -2));
                            TextView v2 = cb5.v(context, bm.K0(tonconnectsession2.manifest.url, false), 14, rxbVar);
                            int i14 = vxb.t6;
                            xyb.X(v2, i14, rxbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, x2f.o(-1, -2));
                            linearLayout2.addView(linearLayout3, x2f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, x2f.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M2 = bm.M(16.0f);
                            int i15 = vxb.X5;
                            ShapeDrawable Y = vxb.Y(M2, vxb.u0(i15, rxbVar));
                            tyb M3 = xyb.M(i15);
                            linearLayout4.setBackground(Y);
                            xyb.j(linearLayout4, Y, M3, null, rxbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = fi6.M0(2131742736, null);
                                i7 = 16;
                            }
                            TextView v3 = cb5.v(context, M0, i7, rxbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = cb5.v(context, fi6.M0(2131742543, null), 14, rxbVar);
                                v4.setGravity(3);
                                v4.setTypeface(bm.o());
                                xyb.X(v4, vxb.F6, rxbVar);
                                linearLayout4.addView(v4, x2f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = cb5.v(context, "!", 12, rxbVar);
                                v5.setTypeface(bm.o());
                                v5.setTextColor(-1);
                                int M4 = bm.M(8.0f);
                                int i16 = vxb.k7;
                                ShapeDrawable Y2 = vxb.Y(M4, vxb.u0(i16, rxbVar));
                                tyb M5 = xyb.M(i16);
                                v5.setBackground(Y2);
                                xyb.j(v5, Y2, M5, null, rxbVar);
                                linearLayout5.addView(v5, x2f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = cb5.v(context, fi6.M0(2131742737, null), 14, rxbVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, x2f.o(-1, -2));
                                linearLayout4.addView(linearLayout5, x2f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, x2f.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new rx4(jSONObject, dr7Var, rxbVar, (byte) 4));
                            }
                            nl3 nl3Var = new nl3(context, (byte) 1);
                            nl3Var.addView(linearLayout4);
                            linearLayout.addView(nl3Var, x2f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            cr7 cr7Var = new cr7(context);
                            cr7Var.getContent().addView(linearLayout, x2f.c(-2.0f, -1));
                            dr7Var.y0(cr7Var);
                            LinearLayout i17 = ms9.i(context, 1);
                            if (equals) {
                                TextView v7 = cb5.v(context, fi6.M0(2131742562, null), 14, rxbVar);
                                v7.setGravity(3);
                                xyb.X(v7, i14, rxbVar);
                                i17.addView(v7, x2f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            o61 o61Var = new o61(rxbVar, context, true);
                            o61Var.setRoundRadius(24);
                            o61Var.e();
                            o61Var.setText(fi6.M0(2131752564, null));
                            o61 i18 = c4c.i(24, rxbVar, context, true);
                            i18.setText(fi6.M0(2131742545, null));
                            i18.setEnabled(false);
                            linearLayout6.addView(o61Var, x2f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i18, x2f.m(1.0f, 0, 44, 6, 0, 0));
                            i17.addView(linearLayout6);
                            dr7Var.A0(i17);
                            dr7Var.x0 = new qu(ya5Var, (byte) 1);
                            mj4 mj4Var = new mj4(nl3Var, ya5Var, i18, (byte) 14);
                            nl3Var.getViewTreeObserver().addOnScrollChangedListener(new od(mj4Var, (byte) 1));
                            nl3Var.getViewTreeObserver().addOnGlobalLayoutListener(new na5(mj4Var, (byte) 0));
                            final oa5 oa5Var = new oa5(i18, o61Var, cb5Var2, ya5Var, dr7Var, rxbVar, mj4Var);
                            i18.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    oa5 oa5Var2 = oa5Var;
                                    switch (b2) {
                                        case 0:
                                            oa5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            oa5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            o61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    oa5 oa5Var2 = oa5Var;
                                    switch (b2) {
                                        case 0:
                                            oa5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            oa5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final wa5 wa5Var = new wa5(zArr, ya5Var, dr7Var, (byte) 0);
                            ya5Var.r = new il4(dr7Var, (byte) 29);
                            dr7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    lc6 lc6Var2 = lc6Var;
                                    ya5 ya5Var2 = ya5Var;
                                    cb5 cb5Var3 = cb5Var2;
                                    Runnable runnable = wa5Var;
                                    boolean[] zArr2 = zArr;
                                    wa5 wa5Var2 = (wa5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            bm.r(wa5Var2);
                                            cb5Var3.u(ya5Var2);
                                            if (lc6Var2 != null) {
                                                lc6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            bm.r(wa5Var2);
                                            cb5Var3.u(ya5Var2);
                                            if (lc6Var2 != null) {
                                                lc6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            dr7Var.show();
                            bm.g3(wa5Var, Math.max(0L, i12 - cb5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            cb5Var2.u(ya5Var);
                            m41.c0(cb5.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    cb5 cb5Var3 = D.g;
                    bb5 bb5Var = ya5Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final dr7 dr7Var2 = new dr7(context, rxbVar, new View[0]);
                    dr7Var2.z0(vxb.u0(vxb.U6, rxbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    mf0 mf0Var2 = new mf0(context);
                    mf0Var2.setRoundRadius(bm.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        cb5Var = cb5Var3;
                        i = i10;
                        z = equals2;
                        mf0Var2.q(qt5.p(b8d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        cb5Var = cb5Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(mf0Var2, x2f.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742749;
                    } else {
                        i2 = 2131742748;
                    }
                    TextView v8 = cb5.v(context, fi6.V(null, null, i2, tonconnectsession2.manifest.name), 20, rxbVar);
                    v8.setTypeface(bm.o());
                    linearLayout7.addView(v8, x2f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = bm.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(cb5.g(context, K0, rxbVar), x2f.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    l1d l1dVar = new l1d(context, 2131232845, 24);
                    l1dVar.getCardHolderView().setMaxLines(2);
                    l1dVar.getCardHolderView().setSingleLine(false);
                    List<ab5> list = bb5Var.b;
                    long j = bb5Var.c;
                    l1dVar.setCardHolder(h3d.b0(((ab5) list.get(0)).a));
                    l1dVar.getBalanceView().setText(cb5.j(j));
                    l1dVar.getUsdBalanceView().setText(D.q(j, false));
                    linearLayout7.addView(l1dVar, x2f.o(-1, -2));
                    l1dVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            dr7 dr7Var3 = dr7Var2;
                            switch (b2) {
                                case 0:
                                    rs1 rs1Var = dr7Var3.h1;
                                    if (1 < dr7Var3.i1.size() && 1 != rs1Var.getCurrentPosition()) {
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
                                    rs1 rs1Var2 = dr7Var3.h1;
                                    if (dr7Var3.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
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
                    cr7 cr7Var2 = new cr7(context);
                    cr7Var2.getContent().addView(linearLayout7, x2f.c(-2.0f, -1));
                    dr7Var2.y0(cr7Var2);
                    ViewGroup i19 = ms9.i(context, 1);
                    LinearLayout i20 = ms9.i(context, 0);
                    i19.addView(i20, x2f.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i21 = vxb.c6;
                    tv9 c02 = vxb.c0(vxb.u0(i21, rxbVar), 1, -1);
                    tyb M6 = xyb.M(i21);
                    imageView.setBackground(c02);
                    xyb.j(imageView, c02, null, M6, rxbVar);
                    int i22 = vxb.A6;
                    xyb.s(imageView, i22, rxbVar, PorterDuff.Mode.SRC_IN);
                    h9f.a(imageView);
                    i20.addView(imageView, x2f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    mf0 mf0Var3 = new mf0(context);
                    mf0Var3.setRoundRadius(bm.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = i19;
                        mf0Var3.q(qt5.p(b8d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = i19;
                    }
                    i20.addView(mf0Var3, x2f.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    i20.addView(linearLayout8, x2f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    xyb.X(textView, i22, rxbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, x2f.o(-1, -2));
                    textView.setText(fi6.M0(2131742720, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        xyb.X(textView2, vxb.t6, rxbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, x2f.o(-1, -2));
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
                            dr7 dr7Var3 = dr7Var2;
                            switch (b2) {
                                case 0:
                                    rs1 rs1Var = dr7Var3.h1;
                                    if (1 < dr7Var3.i1.size() && 1 != rs1Var.getCurrentPosition()) {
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
                                    rs1 rs1Var2 = dr7Var3.h1;
                                    if (dr7Var3.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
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
                    LinearLayout F = cb5.F(context, fi6.M0(2131742584, null), rxbVar);
                    String C = cb5.C(((ab5) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = fi6.V(null, null, 2131742446, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = fi6.V(null, null, 2131742447, objArr2);
                    }
                    F.addView(cb5.b(context, w, V, null, null, rxbVar), x2f.o(-1, -2));
                    linearLayout9.addView(F, x2f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = cb5.F(context, fi6.M0(2131742760, null), rxbVar);
                    for (ab5 ab5Var : list) {
                        if (ab5Var.b != null && ab5Var.d == null) {
                            i6 = 2131742706;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742452;
                        }
                        F2.addView(cb5.b(context, fi6.M0(i6, str), fi6.V(str, str, 2131742447, cb5.C(ab5Var.a)), cb5.a(-ab5Var.e), ab5Var.d, rxbVar), x2f.o(-1, -2));
                    }
                    linearLayout9.addView(F2, x2f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    nl3 nl3Var2 = new nl3(context, (byte) 2);
                    nl3Var2.setFillViewport(false);
                    nl3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(nl3Var2, x2f.o(-1, -2));
                    cr7 cr7Var3 = new cr7(context);
                    cr7Var3.getContent().addView(viewGroup2, x2f.c(-2.0f, -1));
                    dr7Var2.y0(cr7Var3);
                    LinearLayout i23 = ms9.i(context, 1);
                    TextView v9 = cb5.v(context, null, 14, rxbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new oh6(bm.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(fi6.V(null, null, 2131742672, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    xyb.X(v9, vxb.t6, rxbVar);
                    i23.addView(v9, x2f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                    o61 o61Var2 = new o61(rxbVar, context, true);
                    o61Var2.setRoundRadius(24);
                    o61Var2.e();
                    o61Var2.setText(fi6.M0(2131742696, null));
                    linearLayout10.addView(o61Var2, x2f.m(1.0f, 0, 44, 0, 6, 0));
                    o61 i24 = c4c.i(24, rxbVar, context, true);
                    if (z) {
                        i5 = 2131742545;
                    } else {
                        i5 = 2131742721;
                    }
                    i24.setText(fi6.M0(i5, null));
                    i24.setEnabled(false);
                    linearLayout10.addView(i24, x2f.m(1.0f, 0, 44, 6, 0, 0));
                    i23.addView(linearLayout10);
                    dr7Var2.A0(i23);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final cb5 cb5Var4 = cb5Var;
                    final ka5 ka5Var = new ka5(ya5Var, zArr3, i24, o61Var2, cb5Var4, dr7Var2, zArr2, rxbVar);
                    i24.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            ka5 ka5Var2 = ka5Var;
                            switch (b2) {
                                case 0:
                                    ka5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    ka5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    o61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            ka5 ka5Var2 = ka5Var;
                            switch (b2) {
                                case 0:
                                    ka5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    ka5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final wa5 wa5Var2 = new wa5(zArr2, ya5Var, dr7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = bb5Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    ya5Var.r = new il4(dr7Var2, (byte) 29);
                    dr7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            lc6 lc6Var2 = lc6Var;
                            ya5 ya5Var2 = ya5Var;
                            cb5 cb5Var32 = cb5Var4;
                            Runnable runnable = wa5Var2;
                            boolean[] zArr22 = zArr2;
                            wa5 wa5Var22 = (wa5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    bm.r(wa5Var22);
                                    cb5Var32.u(ya5Var2);
                                    if (lc6Var2 != null) {
                                        lc6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    bm.r(wa5Var22);
                                    cb5Var32.u(ya5Var2);
                                    if (lc6Var2 != null) {
                                        lc6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    dr7Var2.show();
                    bm.g3(wa5Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    f92 f92Var = new f92(zArr2, ya5Var, zArr3, i24, z, D, v9, dr7Var2, rxbVar);
                    WalletEngine2 walletEngine2 = cb5Var4.b.b;
                    if (!ya5Var.n && !cb5Var4.i(ya5Var) && cb5Var4.A(ya5Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(bb5Var, new rd(cb5Var4, ya5Var, f92Var, (byte) 23));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(bb5Var, new p(cb5Var4, ya5Var, f92Var, (byte) 21));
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
                ij7 ij7Var = (ij7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (user2 != null) {
                    ij7Var.j4(user2, false, false);
                    ij7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                sc6 sc6Var = (sc6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = sc6Var.a;
                sc6Var.h = -1;
                if (!sc6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        sc6Var.c();
                        if (sc6Var.a()) {
                            sc6.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(sc6Var.b).getCurrentTime()) {
                                    if (sc6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        sc6Var.c();
                                        cb5.q(sc6Var.a, sc6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new lc6(sc6Var, str7, (byte) 1));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i25 = this.b;
                    if (i25 < 10) {
                        xd7 xd7Var = new xd7(sc6Var, str5, str6, str7, i25, (byte) 20);
                        sc6Var.j = xd7Var;
                        bm.g3(xd7Var, 500L);
                        return;
                    }
                    sc6Var.c();
                    if (sc6Var.a()) {
                        m41.c0(fi6.M0(2131742464, null));
                        return;
                    }
                    return;
                }
                sc6Var.c();
                return;
            case 3:
                jmc jmcVar = (jmc) obj4;
                b53 b53Var = (b53) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    jmcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        b53Var.c(context2, new m43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new a88(new yo1(jmcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        bm.f3(new a85(jmcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    zf4.g(e3, true);
                    jmcVar.a(null, e3.getMessage());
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
                    zf4.b(n.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = c7d.a(mo2Var, queryParameter, currentDatacenterId, isTestBackend);
                        ehd ehdVar = new ne4(applicationContext, z55.c).i;
                        xfe xfeVar = new xfe(ehdVar, (String) mo2Var.e, "/tg-wear-auth/token", a);
                        ehdVar.b.d(0, xfeVar);
                        krd.a(xfeVar, xl5.f).addOnSuccessListener(new a7d(mo2Var, o61Var3)).addOnFailureListener(new z6d(o61Var3, (byte) 1));
                        vy0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                        new m41(vy0Var.E, vy0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = vy0Var.E;
                if (tL_error4 != null) {
                    zs8.v(frameLayout, vy0Var.H0, tL_error4, false);
                    return;
                } else {
                    new m41(frameLayout, vy0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public ia5(o61 o61Var, vy0 vy0Var, int i, View view, mo2 mo2Var) {
        this.c = o61Var;
        this.d = vy0Var;
        this.b = i;
        this.e = view;
        this.f = mo2Var;
    }

    public ia5(sc6 sc6Var, String str, String str2, String str3, int i) {
        this.c = sc6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public ia5(Context context, int i, c cVar, rxb rxbVar, lc6 lc6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = rxbVar;
        this.f = lc6Var;
    }

    public ia5(LaunchActivity launchActivity, u11 u11Var, ij7 ij7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = u11Var;
        this.e = ij7Var;
        this.b = i;
        this.f = user;
    }
}
