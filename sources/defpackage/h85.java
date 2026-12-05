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
public final class h85 implements yjc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public h85(qd qdVar, yjc yjcVar, g43 g43Var, Context context, int i) {
        this.d = qdVar;
        this.e = yjcVar;
        this.f = g43Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        b95 b95Var;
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
                hvb hvbVar = (hvb) obj4;
                final fa6 fa6Var = (fa6) obj3;
                final x85 x85Var = (x85) obj;
                String str2 = (String) obj2;
                if (x85Var != null) {
                    int i12 = x85Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = x85Var.a;
                    String str3 = x85Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.G1 || tla.v || tla.A || nic.t0 != i10) {
                            cVar.g.u(x85Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final b95 b95Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(x85Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            gp7 gp7Var = new gp7(context, hvbVar, new View[0]);
                            gp7Var.z0(lvb.v0(lvb.a7, hvbVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = tg4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            jwb.s(k, lvb.G6, hvbVar, PorterDuff.Mode.SRC_IN);
                            int i13 = lvb.i6;
                            fg0 f0 = lvb.f0(lvb.v0(i13, hvbVar), 1, -1);
                            fwb M = jwb.M(i13);
                            k.setBackground(f0);
                            jwb.j(k, f0, null, M, hvbVar);
                            k.setContentDescription(ag6.M0(2131751998, null));
                            k.setOnClickListener(new ig3(x85Var, gp7Var, (byte) 23));
                            linearLayout2.addView(k, j0f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            bf0 bf0Var = new bf0(context);
                            bf0Var.setRoundRadius(pl.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                bf0Var.q(lr5.p(q5d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(bf0Var, j0f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = b95.v(context, ag6.M0(2131742583, null), 18, hvbVar);
                            v.setTypeface(pl.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, j0f.o(-1, -2));
                            TextView v2 = b95.v(context, pl.K0(tonconnectsession2.manifest.url, false), 14, hvbVar);
                            int i14 = lvb.z6;
                            jwb.X(v2, i14, hvbVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, j0f.o(-1, -2));
                            linearLayout2.addView(linearLayout3, j0f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, j0f.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(pl.M(20.0f), pl.M(16.0f), pl.M(20.0f), pl.M(16.0f));
                            int M2 = pl.M(16.0f);
                            int i15 = lvb.d6;
                            ShapeDrawable b0 = lvb.b0(M2, lvb.v0(i15, hvbVar));
                            fwb M3 = jwb.M(i15);
                            linearLayout4.setBackground(b0);
                            jwb.j(linearLayout4, b0, M3, null, hvbVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = ag6.M0(2131742775, null);
                                i7 = 16;
                            }
                            TextView v3 = b95.v(context, M0, i7, hvbVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = b95.v(context, ag6.M0(2131742582, null), 14, hvbVar);
                                v4.setGravity(3);
                                v4.setTypeface(pl.o());
                                jwb.X(v4, lvb.L6, hvbVar);
                                linearLayout4.addView(v4, j0f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = b95.v(context, "!", 12, hvbVar);
                                v5.setTypeface(pl.o());
                                v5.setTextColor(-1);
                                int M4 = pl.M(8.0f);
                                int i16 = lvb.q7;
                                ShapeDrawable b02 = lvb.b0(M4, lvb.v0(i16, hvbVar));
                                fwb M5 = jwb.M(i16);
                                v5.setBackground(b02);
                                jwb.j(v5, b02, M5, null, hvbVar);
                                linearLayout5.addView(v5, j0f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = b95.v(context, ag6.M0(2131742776, null), 14, hvbVar);
                                v6.setGravity(3);
                                v6.setTypeface(pl.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, j0f.o(-1, -2));
                                linearLayout4.addView(linearLayout5, j0f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, j0f.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new d05(jSONObject, gp7Var, hvbVar, (byte) 3));
                            }
                            rk3 rk3Var = new rk3(context, (byte) 1);
                            rk3Var.addView(linearLayout4);
                            linearLayout.addView(rk3Var, j0f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            fp7 fp7Var = new fp7(context);
                            fp7Var.getContent().addView(linearLayout, j0f.c(-2.0f, -1));
                            gp7Var.y0(fp7Var);
                            LinearLayout i17 = io9.i(context, 1);
                            if (equals) {
                                TextView v7 = b95.v(context, ag6.M0(2131742601, null), 14, hvbVar);
                                v7.setGravity(3);
                                jwb.X(v7, i14, hvbVar);
                                i17.addView(v7, j0f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                            b61 b61Var = new b61(hvbVar, context, true);
                            b61Var.setRoundRadius(24);
                            b61Var.e();
                            b61Var.setText(ag6.M0(2131752562, null));
                            b61 i18 = wub.i(24, hvbVar, context, true);
                            i18.setText(ag6.M0(2131742584, null));
                            i18.setEnabled(false);
                            linearLayout6.addView(b61Var, j0f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i18, j0f.m(1.0f, 0, 44, 6, 0, 0));
                            i17.addView(linearLayout6);
                            gp7Var.A0(i17);
                            gp7Var.x0 = new gu(x85Var, (byte) 1);
                            ai4 ai4Var = new ai4(rk3Var, x85Var, i18, (byte) 16);
                            rk3Var.getViewTreeObserver().addOnScrollChangedListener(new kd(ai4Var, (byte) 1));
                            rk3Var.getViewTreeObserver().addOnGlobalLayoutListener(new m85(ai4Var, (byte) 0));
                            final n85 n85Var = new n85(i18, b61Var, b95Var2, x85Var, gp7Var, hvbVar, ai4Var);
                            i18.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    n85 n85Var2 = n85Var;
                                    switch (b2) {
                                        case 0:
                                            n85Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            n85Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            b61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    n85 n85Var2 = n85Var;
                                    switch (b2) {
                                        case 0:
                                            n85Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            n85Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final v85 v85Var = new v85(zArr, x85Var, gp7Var, (byte) 0);
                            x85Var.r = new qk4(gp7Var, (byte) 28);
                            gp7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    fa6 fa6Var2 = fa6Var;
                                    x85 x85Var2 = x85Var;
                                    b95 b95Var3 = b95Var2;
                                    Runnable runnable = v85Var;
                                    boolean[] zArr2 = zArr;
                                    v85 v85Var2 = (v85) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            pl.r(v85Var2);
                                            b95Var3.u(x85Var2);
                                            if (fa6Var2 != null) {
                                                fa6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            pl.r(v85Var2);
                                            b95Var3.u(x85Var2);
                                            if (fa6Var2 != null) {
                                                fa6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            gp7Var.show();
                            pl.f3(v85Var, Math.max(0L, i12 - b95Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            b95Var2.u(x85Var);
                            c41.c0(b95.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    b95 b95Var3 = D.g;
                    a95 a95Var = x85Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final gp7 gp7Var2 = new gp7(context, hvbVar, new View[0]);
                    gp7Var2.z0(lvb.v0(lvb.a7, hvbVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    bf0 bf0Var2 = new bf0(context);
                    bf0Var2.setRoundRadius(pl.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        b95Var = b95Var3;
                        i = i10;
                        z = equals2;
                        bf0Var2.q(lr5.p(q5d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        b95Var = b95Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(bf0Var2, j0f.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742788;
                    } else {
                        i2 = 2131742787;
                    }
                    TextView v8 = b95.v(context, ag6.V(null, null, i2, tonconnectsession2.manifest.name), 20, hvbVar);
                    v8.setTypeface(pl.o());
                    linearLayout7.addView(v8, j0f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = pl.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(b95.g(context, K0, hvbVar), j0f.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    czc czcVar = new czc(context, 2131232842, 24);
                    czcVar.getCardHolderView().setMaxLines(2);
                    czcVar.getCardHolderView().setSingleLine(false);
                    List<z85> list = a95Var.b;
                    long j = a95Var.c;
                    czcVar.setCardHolder(w0d.a0(((z85) list.get(0)).a));
                    czcVar.getBalanceView().setText(b95.j(j));
                    czcVar.getUsdBalanceView().setText(D.q(j, false));
                    linearLayout7.addView(czcVar, j0f.o(-1, -2));
                    czcVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            gp7 gp7Var3 = gp7Var2;
                            switch (b2) {
                                case 0:
                                    is1 is1Var = gp7Var3.h1;
                                    if (1 < gp7Var3.i1.size() && 1 != is1Var.getCurrentPosition()) {
                                        for (View view2 : is1Var.getViewPages()) {
                                            if (view2 != null) {
                                                pl.v1(view2);
                                            }
                                        }
                                        is1Var.D(1);
                                        return;
                                    }
                                    return;
                                default:
                                    is1 is1Var2 = gp7Var3.h1;
                                    if (gp7Var3.i1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : is1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                pl.v1(view3);
                                            }
                                        }
                                        is1Var2.D(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    fp7 fp7Var2 = new fp7(context);
                    fp7Var2.getContent().addView(linearLayout7, j0f.c(-2.0f, -1));
                    gp7Var2.y0(fp7Var2);
                    ViewGroup i19 = io9.i(context, 1);
                    LinearLayout i20 = io9.i(context, 0);
                    i19.addView(i20, j0f.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i21 = lvb.i6;
                    fg0 f02 = lvb.f0(lvb.v0(i21, hvbVar), 1, -1);
                    fwb M6 = jwb.M(i21);
                    imageView.setBackground(f02);
                    jwb.j(imageView, f02, null, M6, hvbVar);
                    int i22 = lvb.G6;
                    jwb.s(imageView, i22, hvbVar, PorterDuff.Mode.SRC_IN);
                    x6f.a(imageView);
                    i20.addView(imageView, j0f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    bf0 bf0Var3 = new bf0(context);
                    bf0Var3.setRoundRadius(pl.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = i19;
                        bf0Var3.q(lr5.p(q5d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = i19;
                    }
                    i20.addView(bf0Var3, j0f.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    i20.addView(linearLayout8, j0f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(pl.o());
                    jwb.X(textView, i22, hvbVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, j0f.o(-1, -2));
                    textView.setText(ag6.M0(2131742759, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        jwb.X(textView2, lvb.z6, hvbVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, j0f.o(-1, -2));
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
                            gp7 gp7Var3 = gp7Var2;
                            switch (b2) {
                                case 0:
                                    is1 is1Var = gp7Var3.h1;
                                    if (1 < gp7Var3.i1.size() && 1 != is1Var.getCurrentPosition()) {
                                        for (View view2 : is1Var.getViewPages()) {
                                            if (view2 != null) {
                                                pl.v1(view2);
                                            }
                                        }
                                        is1Var.D(1);
                                        return;
                                    }
                                    return;
                                default:
                                    is1 is1Var2 = gp7Var3.h1;
                                    if (gp7Var3.i1.size() > 0 && is1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : is1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                pl.v1(view3);
                                            }
                                        }
                                        is1Var2.D(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F = b95.F(context, ag6.M0(2131742623, null), hvbVar);
                    String C = b95.C(((z85) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = ag6.V(null, null, 2131742488, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = ag6.V(null, null, 2131742489, objArr2);
                    }
                    F.addView(b95.b(context, w, V, null, null, hvbVar), j0f.o(-1, -2));
                    linearLayout9.addView(F, j0f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = b95.F(context, ag6.M0(2131742799, null), hvbVar);
                    for (z85 z85Var : list) {
                        if (z85Var.b != null && z85Var.d == null) {
                            i6 = 2131742745;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742494;
                        }
                        F2.addView(b95.b(context, ag6.M0(i6, str), ag6.V(str, str, 2131742489, b95.C(z85Var.a)), b95.a(-z85Var.e), z85Var.d, hvbVar), j0f.o(-1, -2));
                    }
                    linearLayout9.addView(F2, j0f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    rk3 rk3Var2 = new rk3(context, (byte) 2);
                    rk3Var2.setFillViewport(false);
                    rk3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(rk3Var2, j0f.o(-1, -2));
                    fp7 fp7Var3 = new fp7(context);
                    fp7Var3.getContent().addView(viewGroup2, j0f.c(-2.0f, -1));
                    gp7Var2.y0(fp7Var3);
                    LinearLayout i23 = io9.i(context, 1);
                    TextView v9 = b95.v(context, null, 14, hvbVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new jf6(pl.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(ag6.V(null, null, 2131742711, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    jwb.X(v9, lvb.z6, hvbVar);
                    i23.addView(v9, j0f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(pl.M(16.0f), 0, pl.M(16.0f), pl.M(16.0f));
                    b61 b61Var2 = new b61(hvbVar, context, true);
                    b61Var2.setRoundRadius(24);
                    b61Var2.e();
                    b61Var2.setText(ag6.M0(2131742735, null));
                    linearLayout10.addView(b61Var2, j0f.m(1.0f, 0, 44, 0, 6, 0));
                    b61 i24 = wub.i(24, hvbVar, context, true);
                    if (z) {
                        i5 = 2131742584;
                    } else {
                        i5 = 2131742760;
                    }
                    i24.setText(ag6.M0(i5, null));
                    i24.setEnabled(false);
                    linearLayout10.addView(i24, j0f.m(1.0f, 0, 44, 6, 0, 0));
                    i23.addView(linearLayout10);
                    gp7Var2.A0(i23);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final b95 b95Var4 = b95Var;
                    final j85 j85Var = new j85(x85Var, zArr3, i24, b61Var2, b95Var4, gp7Var2, zArr2, hvbVar);
                    i24.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            j85 j85Var2 = j85Var;
                            switch (b2) {
                                case 0:
                                    j85Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    j85Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    b61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            j85 j85Var2 = j85Var;
                            switch (b2) {
                                case 0:
                                    j85Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    j85Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final v85 v85Var2 = new v85(zArr2, x85Var, gp7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = a95Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    x85Var.r = new qk4(gp7Var2, (byte) 28);
                    gp7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            fa6 fa6Var2 = fa6Var;
                            x85 x85Var2 = x85Var;
                            b95 b95Var32 = b95Var4;
                            Runnable runnable = v85Var2;
                            boolean[] zArr22 = zArr2;
                            v85 v85Var22 = (v85) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    pl.r(v85Var22);
                                    b95Var32.u(x85Var2);
                                    if (fa6Var2 != null) {
                                        fa6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    pl.r(v85Var22);
                                    b95Var32.u(x85Var2);
                                    if (fa6Var2 != null) {
                                        fa6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    gp7Var2.show();
                    pl.f3(v85Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    y82 y82Var = new y82(zArr2, x85Var, zArr3, i24, z, D, v9, gp7Var2, hvbVar);
                    WalletEngine2 walletEngine2 = b95Var4.b.b;
                    if (!x85Var.n && !b95Var4.i(x85Var) && b95Var4.A(x85Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(a95Var, new tt(b95Var4, x85Var, y82Var, (byte) 22));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(a95Var, new p(b95Var4, x85Var, y82Var, (byte) 21));
                            return;
                        }
                    }
                    y82Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    c41.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                k11 k11Var = (k11) obj5;
                kh7 kh7Var = (kh7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.C1;
                if (k11Var != null) {
                    k11Var.b();
                }
                if (user2 != null) {
                    kh7Var.j4(user2, false, false);
                    kh7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                na6 na6Var = (na6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = na6Var.a;
                na6Var.h = -1;
                if (!na6Var.j && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        na6Var.c();
                        if (na6Var.a()) {
                            na6.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(na6Var.b).getCurrentTime()) {
                                    if (na6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        na6Var.c();
                                        b95.q(na6Var.a, na6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new fa6(na6Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i25 = this.b;
                    if (i25 < 10) {
                        zb7 zb7Var = new zb7(na6Var, str5, str6, str7, i25, (byte) 20);
                        na6Var.i = zb7Var;
                        pl.f3(zb7Var, 500L);
                        return;
                    }
                    na6Var.c();
                    if (na6Var.a()) {
                        c41.c0(ag6.M0(2131742506, null));
                        return;
                    }
                    return;
                }
                na6Var.c();
                return;
            case 3:
                yjc yjcVar = (yjc) obj4;
                g43 g43Var = (g43) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((qd) obj5).dismiss();
                if (tL_error3 != null) {
                    yjcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        g43Var.c(context2, new q33(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new y58(new so1(yjcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        ef4.g(e2, true);
                        pl.e3(new a65(yjcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    yjcVar.a(null, e3.getMessage());
                    return;
                }
            default:
                b61 b61Var3 = (b61) obj6;
                ly0 ly0Var = (ly0) obj5;
                View view = (View) obj4;
                rn2 rn2Var = (rn2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                b61Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new c41(ly0Var.E, ly0Var.H0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder o = zt2.o("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    o.append(isTestBackend);
                    ef4.b(o.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = q4d.a(rn2Var, queryParameter, currentDatacenterId, isTestBackend);
                        ued uedVar = new sd4(applicationContext, z35.c).i;
                        ode odeVar = new ode(uedVar, (String) rn2Var.e, "/tg-wear-auth/token", a);
                        uedVar.b.d(0, odeVar);
                        bpd.a(odeVar, tj5.f).addOnSuccessListener(new q3a(rn2Var, b61Var3, (byte) 27)).addOnFailureListener(new o4d(b61Var3, (byte) 1));
                        ly0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        ef4.g(e4, true);
                        new c41(ly0Var.E, ly0Var.H0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = ly0Var.E;
                if (tL_error4 != null) {
                    xq8.u(frameLayout, ly0Var.H0, tL_error4, false);
                    return;
                } else {
                    new c41(frameLayout, ly0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public h85(b61 b61Var, ly0 ly0Var, int i, View view, rn2 rn2Var) {
        this.c = b61Var;
        this.d = ly0Var;
        this.b = i;
        this.e = view;
        this.f = rn2Var;
    }

    public h85(na6 na6Var, String str, String str2, String str3, int i) {
        this.c = na6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public h85(Context context, int i, c cVar, hvb hvbVar, fa6 fa6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = hvbVar;
        this.f = fa6Var;
    }

    public h85(LaunchActivity launchActivity, k11 k11Var, kh7 kh7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = k11Var;
        this.e = kh7Var;
        this.b = i;
        this.f = user;
    }
}
