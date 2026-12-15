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
public final class la5 implements smc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public la5(de deVar, smc smcVar, b53 b53Var, Context context, int i) {
        this.d = deVar;
        this.e = smcVar;
        this.f = b53Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        fb5 fb5Var;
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
                ayb aybVar = (ayb) obj4;
                final oc6 oc6Var = (oc6) obj3;
                final bb5 bb5Var = (bb5) obj;
                String str2 = (String) obj2;
                if (bb5Var != null) {
                    int i12 = bb5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = bb5Var.a;
                    String str3 = bb5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.H1 || hoa.w || hoa.B || glc.t0 != i10) {
                            cVar.g.u(bb5Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final fb5 fb5Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(bb5Var.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            hr7 hr7Var = new hr7(context, aybVar, new View[0]);
                            hr7Var.z0(eyb.u0(eyb.U6, aybVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView k = jo4.k(context, 2131231247);
                            k.setScaleType(ImageView.ScaleType.CENTER);
                            gzb.s(k, eyb.A6, aybVar, PorterDuff.Mode.SRC_IN);
                            int i13 = eyb.c6;
                            xv9 c0 = eyb.c0(eyb.u0(i13, aybVar), 1, -1);
                            czb M = gzb.M(i13);
                            k.setBackground(c0);
                            gzb.j(k, c0, null, M, aybVar);
                            k.setContentDescription(ii6.M0(2131752000, null));
                            k.setOnClickListener(new eh3(bb5Var, hr7Var, (byte) 25));
                            linearLayout2.addView(k, j3f.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            mf0 mf0Var = new mf0(context);
                            mf0Var.setRoundRadius(bm.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                mf0Var.q(tt5.p(n8d.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(mf0Var, j3f.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = fb5.v(context, ii6.M0(2131742544, null), 18, aybVar);
                            v.setTypeface(bm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, j3f.o(-1, -2));
                            TextView v2 = fb5.v(context, bm.K0(tonconnectsession2.manifest.url, false), 14, aybVar);
                            int i14 = eyb.t6;
                            gzb.X(v2, i14, aybVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, j3f.o(-1, -2));
                            linearLayout2.addView(linearLayout3, j3f.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, j3f.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(bm.M(20.0f), bm.M(16.0f), bm.M(20.0f), bm.M(16.0f));
                            int M2 = bm.M(16.0f);
                            int i15 = eyb.X5;
                            ShapeDrawable Y = eyb.Y(M2, eyb.u0(i15, aybVar));
                            czb M3 = gzb.M(i15);
                            linearLayout4.setBackground(Y);
                            gzb.j(linearLayout4, Y, M3, null, aybVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = ii6.M0(2131742736, null);
                                i7 = 16;
                            }
                            TextView v3 = fb5.v(context, M0, i7, aybVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = fb5.v(context, ii6.M0(2131742543, null), 14, aybVar);
                                v4.setGravity(3);
                                v4.setTypeface(bm.o());
                                gzb.X(v4, eyb.F6, aybVar);
                                linearLayout4.addView(v4, j3f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = fb5.v(context, "!", 12, aybVar);
                                v5.setTypeface(bm.o());
                                v5.setTextColor(-1);
                                int M4 = bm.M(8.0f);
                                int i16 = eyb.k7;
                                ShapeDrawable Y2 = eyb.Y(M4, eyb.u0(i16, aybVar));
                                czb M5 = gzb.M(i16);
                                v5.setBackground(Y2);
                                gzb.j(v5, Y2, M5, null, aybVar);
                                linearLayout5.addView(v5, j3f.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = fb5.v(context, ii6.M0(2131742737, null), 14, aybVar);
                                v6.setGravity(3);
                                v6.setTypeface(bm.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, j3f.o(-1, -2));
                                linearLayout4.addView(linearLayout5, j3f.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, j3f.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new ux4(jSONObject, hr7Var, aybVar, (byte) 4));
                            }
                            ol3 ol3Var = new ol3(context, (byte) 1);
                            ol3Var.addView(linearLayout4);
                            linearLayout.addView(ol3Var, j3f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            gr7 gr7Var = new gr7(context);
                            gr7Var.getContent().addView(linearLayout, j3f.c(-2.0f, -1));
                            hr7Var.y0(gr7Var);
                            LinearLayout i17 = qs9.i(context, 1);
                            if (equals) {
                                TextView v7 = fb5.v(context, ii6.M0(2131742562, null), 14, aybVar);
                                v7.setGravity(3);
                                gzb.X(v7, i14, aybVar);
                                i17.addView(v7, j3f.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(bm.M(16.0f), bm.M(16.0f), bm.M(16.0f), bm.M(16.0f));
                            o61 o61Var = new o61(aybVar, context, true);
                            o61Var.setRoundRadius(24);
                            o61Var.e();
                            o61Var.setText(ii6.M0(2131752564, null));
                            o61 i18 = l4c.i(24, aybVar, context, true);
                            i18.setText(ii6.M0(2131742545, null));
                            i18.setEnabled(false);
                            linearLayout6.addView(o61Var, j3f.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i18, j3f.m(1.0f, 0, 44, 6, 0, 0));
                            i17.addView(linearLayout6);
                            hr7Var.A0(i17);
                            hr7Var.x0 = new qu(bb5Var, (byte) 1);
                            pj4 pj4Var = new pj4(ol3Var, bb5Var, i18, (byte) 14);
                            ol3Var.getViewTreeObserver().addOnScrollChangedListener(new od(pj4Var, (byte) 1));
                            ol3Var.getViewTreeObserver().addOnGlobalLayoutListener(new qa5(pj4Var, (byte) 0));
                            final ra5 ra5Var = new ra5(i18, o61Var, fb5Var2, bb5Var, hr7Var, aybVar, pj4Var);
                            i18.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ra5 ra5Var2 = ra5Var;
                                    switch (b2) {
                                        case 0:
                                            ra5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            ra5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            o61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    ra5 ra5Var2 = ra5Var;
                                    switch (b2) {
                                        case 0:
                                            ra5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            ra5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final za5 za5Var = new za5(zArr, bb5Var, hr7Var, (byte) 0);
                            bb5Var.r = new ll4(hr7Var, (byte) 29);
                            hr7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    oc6 oc6Var2 = oc6Var;
                                    bb5 bb5Var2 = bb5Var;
                                    fb5 fb5Var3 = fb5Var2;
                                    Runnable runnable = za5Var;
                                    boolean[] zArr2 = zArr;
                                    za5 za5Var2 = (za5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            bm.r(za5Var2);
                                            fb5Var3.u(bb5Var2);
                                            if (oc6Var2 != null) {
                                                oc6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            bm.r(za5Var2);
                                            fb5Var3.u(bb5Var2);
                                            if (oc6Var2 != null) {
                                                oc6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            hr7Var.show();
                            bm.g3(za5Var, Math.max(0L, i12 - fb5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            fb5Var2.u(bb5Var);
                            m41.c0(fb5.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    fb5 fb5Var3 = D.g;
                    eb5 eb5Var = bb5Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final hr7 hr7Var2 = new hr7(context, aybVar, new View[0]);
                    hr7Var2.z0(eyb.u0(eyb.U6, aybVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    mf0 mf0Var2 = new mf0(context);
                    mf0Var2.setRoundRadius(bm.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        fb5Var = fb5Var3;
                        i = i10;
                        z = equals2;
                        mf0Var2.q(tt5.p(n8d.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        fb5Var = fb5Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(mf0Var2, j3f.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742749;
                    } else {
                        i2 = 2131742748;
                    }
                    TextView v8 = fb5.v(context, ii6.V(null, null, i2, tonconnectsession2.manifest.name), 20, aybVar);
                    v8.setTypeface(bm.o());
                    linearLayout7.addView(v8, j3f.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = bm.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(fb5.g(context, K0, aybVar), j3f.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    w1d w1dVar = new w1d(context, 2131232845, 24);
                    w1dVar.getCardHolderView().setMaxLines(2);
                    w1dVar.getCardHolderView().setSingleLine(false);
                    List<db5> list = eb5Var.b;
                    long j = eb5Var.c;
                    w1dVar.setCardHolder(t3d.b0(((db5) list.get(0)).a));
                    w1dVar.getBalanceView().setText(fb5.j(j));
                    w1dVar.getUsdBalanceView().setText(D.q(j, false));
                    linearLayout7.addView(w1dVar, j3f.o(-1, -2));
                    w1dVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            hr7 hr7Var3 = hr7Var2;
                            switch (b2) {
                                case 0:
                                    rs1 rs1Var = hr7Var3.h1;
                                    if (1 < hr7Var3.i1.size() && 1 != rs1Var.getCurrentPosition()) {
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
                                    rs1 rs1Var2 = hr7Var3.h1;
                                    if (hr7Var3.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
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
                    gr7 gr7Var2 = new gr7(context);
                    gr7Var2.getContent().addView(linearLayout7, j3f.c(-2.0f, -1));
                    hr7Var2.y0(gr7Var2);
                    ViewGroup i19 = qs9.i(context, 1);
                    LinearLayout i20 = qs9.i(context, 0);
                    i19.addView(i20, j3f.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231246);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i21 = eyb.c6;
                    xv9 c02 = eyb.c0(eyb.u0(i21, aybVar), 1, -1);
                    czb M6 = gzb.M(i21);
                    imageView.setBackground(c02);
                    gzb.j(imageView, c02, null, M6, aybVar);
                    int i22 = eyb.A6;
                    gzb.s(imageView, i22, aybVar, PorterDuff.Mode.SRC_IN);
                    t9f.a(imageView);
                    i20.addView(imageView, j3f.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    mf0 mf0Var3 = new mf0(context);
                    mf0Var3.setRoundRadius(bm.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = i19;
                        mf0Var3.q(tt5.p(n8d.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = i19;
                    }
                    i20.addView(mf0Var3, j3f.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    i20.addView(linearLayout8, j3f.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(bm.o());
                    gzb.X(textView, i22, aybVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, j3f.o(-1, -2));
                    textView.setText(ii6.M0(2131742720, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        gzb.X(textView2, eyb.t6, aybVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, j3f.o(-1, -2));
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
                            hr7 hr7Var3 = hr7Var2;
                            switch (b2) {
                                case 0:
                                    rs1 rs1Var = hr7Var3.h1;
                                    if (1 < hr7Var3.i1.size() && 1 != rs1Var.getCurrentPosition()) {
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
                                    rs1 rs1Var2 = hr7Var3.h1;
                                    if (hr7Var3.i1.size() > 0 && rs1Var2.getCurrentPosition() != 0) {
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
                    LinearLayout F = fb5.F(context, ii6.M0(2131742584, null), aybVar);
                    String C = fb5.C(((db5) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = ii6.V(null, null, 2131742446, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = ii6.V(null, null, 2131742447, objArr2);
                    }
                    F.addView(fb5.b(context, w, V, null, null, aybVar), j3f.o(-1, -2));
                    linearLayout9.addView(F, j3f.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = fb5.F(context, ii6.M0(2131742760, null), aybVar);
                    for (db5 db5Var : list) {
                        if (db5Var.b != null && db5Var.d == null) {
                            i6 = 2131742706;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742452;
                        }
                        F2.addView(fb5.b(context, ii6.M0(i6, str), ii6.V(str, str, 2131742447, fb5.C(db5Var.a)), fb5.a(-db5Var.e), db5Var.d, aybVar), j3f.o(-1, -2));
                    }
                    linearLayout9.addView(F2, j3f.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    ol3 ol3Var2 = new ol3(context, (byte) 2);
                    ol3Var2.setFillViewport(false);
                    ol3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(ol3Var2, j3f.o(-1, -2));
                    gr7 gr7Var3 = new gr7(context);
                    gr7Var3.getContent().addView(viewGroup2, j3f.c(-2.0f, -1));
                    hr7Var2.y0(gr7Var3);
                    LinearLayout i23 = qs9.i(context, 1);
                    TextView v9 = fb5.v(context, null, 14, aybVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new rh6(bm.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(ii6.V(null, null, 2131742672, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    gzb.X(v9, eyb.t6, aybVar);
                    i23.addView(v9, j3f.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(16.0f));
                    o61 o61Var2 = new o61(aybVar, context, true);
                    o61Var2.setRoundRadius(24);
                    o61Var2.e();
                    o61Var2.setText(ii6.M0(2131742696, null));
                    linearLayout10.addView(o61Var2, j3f.m(1.0f, 0, 44, 0, 6, 0));
                    o61 i24 = l4c.i(24, aybVar, context, true);
                    if (z) {
                        i5 = 2131742545;
                    } else {
                        i5 = 2131742721;
                    }
                    i24.setText(ii6.M0(i5, null));
                    i24.setEnabled(false);
                    linearLayout10.addView(i24, j3f.m(1.0f, 0, 44, 6, 0, 0));
                    i23.addView(linearLayout10);
                    hr7Var2.A0(i23);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final fb5 fb5Var4 = fb5Var;
                    final na5 na5Var = new na5(bb5Var, zArr3, i24, o61Var2, fb5Var4, hr7Var2, zArr2, aybVar);
                    i24.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            na5 na5Var2 = na5Var;
                            switch (b2) {
                                case 0:
                                    na5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    na5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    o61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            na5 na5Var2 = na5Var;
                            switch (b2) {
                                case 0:
                                    na5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    na5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final za5 za5Var2 = new za5(zArr2, bb5Var, hr7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = eb5Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    bb5Var.r = new ll4(hr7Var2, (byte) 29);
                    hr7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            oc6 oc6Var2 = oc6Var;
                            bb5 bb5Var2 = bb5Var;
                            fb5 fb5Var32 = fb5Var4;
                            Runnable runnable = za5Var2;
                            boolean[] zArr22 = zArr2;
                            za5 za5Var22 = (za5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    bm.r(za5Var22);
                                    fb5Var32.u(bb5Var2);
                                    if (oc6Var2 != null) {
                                        oc6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    bm.r(za5Var22);
                                    fb5Var32.u(bb5Var2);
                                    if (oc6Var2 != null) {
                                        oc6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    hr7Var2.show();
                    bm.g3(za5Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    f92 f92Var = new f92(zArr2, bb5Var, zArr3, i24, z, D, v9, hr7Var2, aybVar);
                    WalletEngine2 walletEngine2 = fb5Var4.b.b;
                    if (!bb5Var.n && !fb5Var4.i(bb5Var) && fb5Var4.A(bb5Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(eb5Var, new rd(fb5Var4, bb5Var, f92Var, (byte) 23));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(eb5Var, new p(fb5Var4, bb5Var, f92Var, (byte) 21));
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
                mj7 mj7Var = (mj7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.D1;
                if (u11Var != null) {
                    u11Var.b();
                }
                if (user2 != null) {
                    mj7Var.j4(user2, false, false);
                    mj7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                vc6 vc6Var = (vc6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = vc6Var.a;
                vc6Var.h = -1;
                if (!vc6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        vc6Var.c();
                        if (vc6Var.a()) {
                            vc6.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(vc6Var.b).getCurrentTime()) {
                                    if (vc6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        vc6Var.c();
                                        fb5.q(vc6Var.a, vc6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new oc6(vc6Var, str7, (byte) 1));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i25 = this.b;
                    if (i25 < 10) {
                        be7 be7Var = new be7(vc6Var, str5, str6, str7, i25, (byte) 20);
                        vc6Var.j = be7Var;
                        bm.g3(be7Var, 500L);
                        return;
                    }
                    vc6Var.c();
                    if (vc6Var.a()) {
                        m41.c0(ii6.M0(2131742464, null));
                        return;
                    }
                    return;
                }
                vc6Var.c();
                return;
            case 3:
                smc smcVar = (smc) obj4;
                b53 b53Var = (b53) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((de) obj5).dismiss();
                if (tL_error3 != null) {
                    smcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        b53Var.c(context2, new m43(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new e88(new yo1(smcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        bm.f3(new d85(smcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    smcVar.a(null, e3.getMessage());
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
                        byte[] a = o7d.a(mo2Var, queryParameter, currentDatacenterId, isTestBackend);
                        phd phdVar = new qe4(applicationContext, c65.c).i;
                        jge jgeVar = new jge(phdVar, (String) mo2Var.e, "/tg-wear-auth/token", a);
                        phdVar.b.d(0, jgeVar);
                        wrd.a(jgeVar, am5.f).addOnSuccessListener(new m7d(mo2Var, o61Var3)).addOnFailureListener(new l7d(o61Var3, (byte) 1));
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
                    dt8.v(frameLayout, vy0Var.H0, tL_error4, false);
                    return;
                } else {
                    new m41(frameLayout, vy0Var.H0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public la5(o61 o61Var, vy0 vy0Var, int i, View view, mo2 mo2Var) {
        this.c = o61Var;
        this.d = vy0Var;
        this.b = i;
        this.e = view;
        this.f = mo2Var;
    }

    public la5(vc6 vc6Var, String str, String str2, String str3, int i) {
        this.c = vc6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public la5(Context context, int i, c cVar, ayb aybVar, oc6 oc6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = aybVar;
        this.f = oc6Var;
    }

    public la5(LaunchActivity launchActivity, u11 u11Var, mj7 mj7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = u11Var;
        this.e = mj7Var;
        this.b = i;
        this.f = user;
    }
}
