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
public final class bf5 implements rvc {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bf5(ee eeVar, rvc rvcVar, f63 f63Var, Context context, int i) {
        this.d = eeVar;
        this.e = rvcVar;
        this.f = f63Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        sf5 sf5Var;
        int i;
        wf5 wf5Var;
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
                f6c f6cVar = (f6c) obj4;
                final uh6 uh6Var = (uh6) obj3;
                final sf5 sf5Var2 = (sf5) obj;
                String str2 = (String) obj2;
                if (sf5Var2 != null) {
                    int i12 = sf5Var2.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = sf5Var2.a;
                    String str3 = sf5Var2.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.K1 || hwa.w || hwa.B || ztc.w0 != i10) {
                            cVar.g.u(sf5Var2);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final wf5 wf5Var2 = c.D(i10).g;
                        try {
                            JSONObject jSONObject = new JSONObject(sf5Var2.k);
                            boolean equals = "text".equals(jSONObject.optString("type"));
                            mx7 mx7Var = new mx7(context, f6cVar, new View[0]);
                            mx7Var.y0(j6c.u0(j6c.U6, f6cVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView l = nk4.l(context, 2131231249);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            m7c.s(l, j6c.A6, f6cVar, PorterDuff.Mode.SRC_IN);
                            int i13 = j6c.c6;
                            w2a c0 = j6c.c0(j6c.u0(i13, f6cVar), 1, -1);
                            i7c M = m7c.M(i13);
                            l.setBackground(c0);
                            m7c.j(l, c0, null, M, f6cVar);
                            l.setContentDescription(on6.M0(2131752000, null));
                            l.setOnClickListener(new tj3(sf5Var2, mx7Var, (byte) 25));
                            linearLayout2.addView(l, zdf.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            xf0 xf0Var = new xf0(context);
                            xf0Var.setRoundRadius(cm.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                xf0Var.q(qy5.p(vid.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(xf0Var, zdf.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = wf5.v(context, on6.M0(2131742506, null), 18, f6cVar);
                            v.setTypeface(cm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, zdf.o(-1, -2));
                            TextView v2 = wf5.v(context, cm.K0(tonconnectsession2.manifest.url, false), 14, f6cVar);
                            int i14 = j6c.t6;
                            m7c.X(v2, i14, f6cVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, zdf.o(-1, -2));
                            linearLayout2.addView(linearLayout3, zdf.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, zdf.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(cm.M(20.0f), cm.M(16.0f), cm.M(20.0f), cm.M(16.0f));
                            int M2 = cm.M(16.0f);
                            int i15 = j6c.X5;
                            ShapeDrawable Y = j6c.Y(M2, j6c.u0(i15, f6cVar));
                            i7c M3 = m7c.M(i15);
                            linearLayout4.setBackground(Y);
                            m7c.j(linearLayout4, Y, M3, null, f6cVar);
                            if (equals) {
                                M0 = jSONObject.optString("text");
                                i7 = 14;
                            } else {
                                M0 = on6.M0(2131742700, null);
                                i7 = 16;
                            }
                            TextView v3 = wf5.v(context, M0, i7, f6cVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = wf5.v(context, on6.M0(2131742505, null), 14, f6cVar);
                                v4.setGravity(3);
                                v4.setTypeface(cm.o());
                                m7c.X(v4, j6c.F6, f6cVar);
                                linearLayout4.addView(v4, zdf.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = wf5.v(context, "!", 12, f6cVar);
                                v5.setTypeface(cm.o());
                                v5.setTextColor(-1);
                                int M4 = cm.M(8.0f);
                                int i16 = j6c.k7;
                                ShapeDrawable Y2 = j6c.Y(M4, j6c.u0(i16, f6cVar));
                                i7c M5 = m7c.M(i16);
                                v5.setBackground(Y2);
                                m7c.j(v5, Y2, M5, null, f6cVar);
                                linearLayout5.addView(v5, zdf.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = wf5.v(context, on6.M0(2131742701, null), 14, f6cVar);
                                v6.setGravity(3);
                                v6.setTypeface(cm.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, zdf.o(-1, -2));
                                linearLayout4.addView(linearLayout5, zdf.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, zdf.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new i65(jSONObject, mx7Var, f6cVar, (byte) 3));
                            }
                            bo3 bo3Var = new bo3(context, (byte) 1);
                            bo3Var.addView(linearLayout4);
                            linearLayout.addView(bo3Var, zdf.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            lx7 lx7Var = new lx7(context);
                            lx7Var.getContent().addView(linearLayout, zdf.c(-2.0f, -1));
                            mx7Var.x0(lx7Var);
                            LinearLayout k = le9.k(context, 1);
                            if (equals) {
                                TextView v7 = wf5.v(context, on6.M0(2131742524, null), 14, f6cVar);
                                v7.setGravity(3);
                                m7c.X(v7, i14, f6cVar);
                                k.addView(v7, zdf.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                            f71 f71Var = new f71(f6cVar, context, true);
                            f71Var.setRoundRadius(24);
                            f71Var.e();
                            f71Var.setText(on6.M0(2131752564, null));
                            f71 f = cyb.f(24, f6cVar, context, true);
                            f.setText(on6.M0(2131742507, null));
                            f.setEnabled(false);
                            linearLayout6.addView(f71Var, zdf.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(f, zdf.m(1.0f, 0, 44, 6, 0, 0));
                            k.addView(linearLayout6);
                            mx7Var.A0(k);
                            mx7Var.A0 = new su(sf5Var2, (byte) 1);
                            dn4 dn4Var = new dn4(bo3Var, sf5Var2, f, (byte) 14);
                            bo3Var.getViewTreeObserver().addOnScrollChangedListener(new pd(dn4Var, (byte) 1));
                            bo3Var.getViewTreeObserver().addOnGlobalLayoutListener(new hf5(dn4Var, (byte) 0));
                            final if5 if5Var = new if5(f, f71Var, wf5Var2, sf5Var2, mx7Var, f6cVar, dn4Var);
                            f.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    if5 if5Var2 = if5Var;
                                    switch (b2) {
                                        case 0:
                                            if5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            if5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            f71Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    if5 if5Var2 = if5Var;
                                    switch (b2) {
                                        case 0:
                                            if5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            if5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final qf5 qf5Var = new qf5(zArr, sf5Var2, mx7Var, (byte) 0);
                            sf5Var2.r = new ff5(mx7Var, (byte) 0);
                            mx7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    uh6 uh6Var2 = uh6Var;
                                    sf5 sf5Var3 = sf5Var2;
                                    wf5 wf5Var3 = wf5Var2;
                                    Runnable runnable = qf5Var;
                                    boolean[] zArr2 = zArr;
                                    qf5 qf5Var2 = (qf5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            cm.r(qf5Var2);
                                            wf5Var3.u(sf5Var3);
                                            if (uh6Var2 != null) {
                                                uh6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            cm.r(qf5Var2);
                                            wf5Var3.u(sf5Var3);
                                            if (uh6Var2 != null) {
                                                uh6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            mx7Var.show();
                            cm.g3(qf5Var, Math.max(0L, i12 - wf5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            wf5Var2.u(sf5Var2);
                            d51.c0(wf5.h("display signing data", e));
                            return;
                        }
                    }
                    c D = c.D(i10);
                    wf5 wf5Var3 = D.g;
                    vf5 vf5Var = sf5Var2.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final mx7 mx7Var2 = new mx7(context, f6cVar, new View[0]);
                    mx7Var2.y0(j6c.u0(j6c.U6, f6cVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    xf0 xf0Var2 = new xf0(context);
                    xf0Var2.setRoundRadius(cm.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        sf5Var = sf5Var2;
                        i = i10;
                        wf5Var = wf5Var3;
                        xf0Var2.q(qy5.p(vid.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        sf5Var = sf5Var2;
                        i = i10;
                        wf5Var = wf5Var3;
                    }
                    linearLayout7.addView(xf0Var2, zdf.t(76, 76, 1, 0, 24, 0, 0));
                    if (equals2) {
                        i2 = 2131742713;
                    } else {
                        i2 = 2131742712;
                    }
                    TextView v8 = wf5.v(context, on6.V(null, null, i2, tonconnectsession2.manifest.name), 20, f6cVar);
                    v8.setTypeface(cm.o());
                    linearLayout7.addView(v8, zdf.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String K0 = cm.K0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(K0)) {
                        linearLayout7.addView(wf5.g(context, K0, f6cVar), zdf.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    hcd hcdVar = new hcd(context, 2131232849, 24);
                    hcdVar.getCardHolderView().setMaxLines(2);
                    hcdVar.getCardHolderView().setSingleLine(false);
                    List<uf5> list = vf5Var.b;
                    long j = vf5Var.c;
                    hcdVar.setCardHolder(ced.h0(((uf5) list.get(0)).a));
                    hcdVar.getBalanceView().setText(wf5.j(j));
                    hcdVar.getUsdBalanceView().setText(D.q(j, false));
                    linearLayout7.addView(hcdVar, zdf.o(-1, -2));
                    hcdVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            mx7 mx7Var3 = mx7Var2;
                            switch (b2) {
                                case 0:
                                    jt1 jt1Var = mx7Var3.k1;
                                    if (1 < mx7Var3.l1.size() && 1 != jt1Var.getCurrentPosition()) {
                                        for (View view2 : jt1Var.getViewPages()) {
                                            if (view2 != null) {
                                                cm.w1(view2);
                                            }
                                        }
                                        jt1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    jt1 jt1Var2 = mx7Var3.k1;
                                    if (mx7Var3.l1.size() > 0 && jt1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : jt1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                cm.w1(view3);
                                            }
                                        }
                                        jt1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    lx7 lx7Var2 = new lx7(context);
                    lx7Var2.getContent().addView(linearLayout7, zdf.c(-2.0f, -1));
                    mx7Var2.x0(lx7Var2);
                    ViewGroup k2 = le9.k(context, 1);
                    LinearLayout k3 = le9.k(context, 0);
                    k2.addView(k3, zdf.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231248);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i17 = j6c.c6;
                    w2a c02 = j6c.c0(j6c.u0(i17, f6cVar), 1, -1);
                    i7c M6 = m7c.M(i17);
                    imageView.setBackground(c02);
                    m7c.j(imageView, c02, null, M6, f6cVar);
                    int i18 = j6c.A6;
                    m7c.s(imageView, i18, f6cVar, PorterDuff.Mode.SRC_IN);
                    nkf.a(imageView);
                    k3.addView(imageView, zdf.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    xf0 xf0Var3 = new xf0(context);
                    xf0Var3.setRoundRadius(cm.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = k2;
                        xf0Var3.q(qy5.p(vid.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = k2;
                    }
                    k3.addView(xf0Var3, zdf.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    k3.addView(linearLayout8, zdf.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(cm.o());
                    m7c.X(textView, i18, f6cVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, zdf.o(-1, -2));
                    textView.setText(on6.M0(2131742683, null));
                    if (!TextUtils.isEmpty(K0)) {
                        TextView textView2 = new TextView(context);
                        m7c.X(textView2, j6c.t6, f6cVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, zdf.o(-1, -2));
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
                            mx7 mx7Var3 = mx7Var2;
                            switch (b2) {
                                case 0:
                                    jt1 jt1Var = mx7Var3.k1;
                                    if (1 < mx7Var3.l1.size() && 1 != jt1Var.getCurrentPosition()) {
                                        for (View view2 : jt1Var.getViewPages()) {
                                            if (view2 != null) {
                                                cm.w1(view2);
                                            }
                                        }
                                        jt1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    jt1 jt1Var2 = mx7Var3.k1;
                                    if (mx7Var3.l1.size() > 0 && jt1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : jt1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                cm.w1(view3);
                                            }
                                        }
                                        jt1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F = wf5.F(context, on6.M0(2131742547, null), f6cVar);
                    String C = wf5.C(((uf5) list.get(0)).a);
                    SpannableStringBuilder w = c.w(j, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = on6.V(null, null, 2131742408, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = on6.V(null, null, 2131742409, objArr2);
                    }
                    F.addView(wf5.b(context, w, V, null, null, f6cVar), zdf.o(-1, -2));
                    linearLayout9.addView(F, zdf.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F2 = wf5.F(context, on6.M0(2131742724, null), f6cVar);
                    for (uf5 uf5Var : list) {
                        if (uf5Var.b != null && uf5Var.d == null) {
                            i6 = 2131742669;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742414;
                        }
                        F2.addView(wf5.b(context, on6.M0(i6, str), on6.V(str, str, 2131742409, wf5.C(uf5Var.a)), wf5.a(-uf5Var.e), uf5Var.d, f6cVar), zdf.o(-1, -2));
                    }
                    linearLayout9.addView(F2, zdf.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    bo3 bo3Var2 = new bo3(context, (byte) 2);
                    bo3Var2.setFillViewport(false);
                    bo3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(bo3Var2, zdf.o(-1, -2));
                    lx7 lx7Var3 = new lx7(context);
                    lx7Var3.getContent().addView(viewGroup2, zdf.c(-2.0f, -1));
                    mx7Var2.x0(lx7Var3);
                    LinearLayout k4 = le9.k(context, 1);
                    TextView v9 = wf5.v(context, null, 14, f6cVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new xm6(cm.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(on6.V(null, null, 2131742635, spannableStringBuilder));
                    if (equals2) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    m7c.X(v9, j6c.t6, f6cVar);
                    k4.addView(v9, zdf.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(cm.M(16.0f), 0, cm.M(16.0f), cm.M(16.0f));
                    f71 f71Var2 = new f71(f6cVar, context, true);
                    f71Var2.setRoundRadius(24);
                    f71Var2.e();
                    f71Var2.setText(on6.M0(2131742659, null));
                    linearLayout10.addView(f71Var2, zdf.m(1.0f, 0, 44, 0, 6, 0));
                    f71 f2 = cyb.f(24, f6cVar, context, true);
                    if (equals2) {
                        i5 = 2131742507;
                    } else {
                        i5 = 2131742684;
                    }
                    f2.setText(on6.M0(i5, null));
                    f2.setEnabled(false);
                    linearLayout10.addView(f2, zdf.m(1.0f, 0, 44, 6, 0, 0));
                    k4.addView(linearLayout10);
                    mx7Var2.A0(k4);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final sf5 sf5Var3 = sf5Var;
                    final wf5 wf5Var4 = wf5Var;
                    final df5 df5Var = new df5(sf5Var3, zArr3, f2, f71Var2, wf5Var4, mx7Var2, zArr2, f6cVar);
                    f2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            df5 df5Var2 = df5Var;
                            switch (b2) {
                                case 0:
                                    df5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    df5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    f71Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            df5 df5Var2 = df5Var;
                            switch (b2) {
                                case 0:
                                    df5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    df5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final qf5 qf5Var2 = new qf5(zArr2, sf5Var3, mx7Var2, (byte) 1);
                    long j2 = i12;
                    long j3 = vf5Var.a;
                    if (j3 == 0) {
                        j3 = Long.MAX_VALUE;
                    }
                    sf5Var3.r = new ff5(mx7Var2, (byte) 0);
                    mx7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            uh6 uh6Var2 = uh6Var;
                            sf5 sf5Var32 = sf5Var3;
                            wf5 wf5Var32 = wf5Var4;
                            Runnable runnable = qf5Var2;
                            boolean[] zArr22 = zArr2;
                            qf5 qf5Var22 = (qf5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    cm.r(qf5Var22);
                                    wf5Var32.u(sf5Var32);
                                    if (uh6Var2 != null) {
                                        uh6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    cm.r(qf5Var22);
                                    wf5Var32.u(sf5Var32);
                                    if (uh6Var2 != null) {
                                        uh6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    mx7Var2.show();
                    cm.g3(qf5Var2, Math.max(0L, Math.min(j2, j3) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    ia2 ia2Var = new ia2(zArr2, sf5Var3, zArr3, f2, equals2, D, v9, mx7Var2, f6cVar);
                    WalletEngine2 walletEngine2 = wf5Var4.b.b;
                    if (!sf5Var3.n && !wf5Var4.i(sf5Var3) && wf5Var4.A(sf5Var3) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(vf5Var, new sd(wf5Var4, sf5Var3, ia2Var, (byte) 23));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(vf5Var, new o(wf5Var4, sf5Var3, ia2Var, (byte) 21));
                            return;
                        }
                    }
                    ia2Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    d51.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                k21 k21Var = (k21) obj5;
                ep7 ep7Var = (ep7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.G1;
                if (k21Var != null) {
                    k21Var.b();
                }
                if (user2 != null) {
                    ep7Var.j4(user2, false, false);
                    ep7Var.f3(user2, 0, true, null);
                }
                launchActivity.m0(i10, user.id, tL_error);
                return;
            case 2:
                bi6 bi6Var = (bi6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = bi6Var.a;
                bi6Var.h = -1;
                if (!bi6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        bi6Var.c();
                        if (bi6Var.a()) {
                            bi6.d().g0(tL_error2, false);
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
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == tonconnectpending.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(bi6Var.b).getCurrentTime()) {
                                    if (bi6Var.a() && (S = LaunchActivity.S()) != null && S.getContext() != null) {
                                        bi6Var.c();
                                        wf5.q(bi6Var.a, bi6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, S.getResourceProvider(), new uh6(bi6Var, str7, (byte) 1));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i19 = this.b;
                    if (i19 < 10) {
                        tj7 tj7Var = new tj7(bi6Var, str5, str6, str7, i19, (byte) 20);
                        bi6Var.j = tj7Var;
                        cm.g3(tj7Var, 500L);
                        return;
                    }
                    bi6Var.c();
                    if (bi6Var.a()) {
                        d51.c0(on6.M0(2131742426, null));
                        return;
                    }
                    return;
                }
                bi6Var.c();
                return;
            case 3:
                rvc rvcVar = (rvc) obj4;
                f63 f63Var = (f63) obj3;
                Context context2 = (Context) obj6;
                TL_account.passkeyRegistrationOptions passkeyregistrationoptions = (TL_account.passkeyRegistrationOptions) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((ee) obj5).dismiss();
                if (tL_error3 != null) {
                    rvcVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        f63Var.c(context2, new q53(new JSONObject(passkeyregistrationoptions.options.data).getJSONObject("publicKey").toString()), new ve8(new pp1(rvcVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                        cm.f3(new tc5(rvcVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    rvcVar.a(null, e3.getMessage());
                    return;
                }
            default:
                f71 f71Var3 = (f71) obj6;
                jz0 jz0Var = (jz0) obj5;
                View view = (View) obj4;
                pp2 pp2Var = (pp2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                f71Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new d51(jz0Var.H, jz0Var.K0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder p = xv2.p("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    p.append(isTestBackend);
                    pj4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = xhd.a(pp2Var, queryParameter, currentDatacenterId, isTestBackend);
                        esd esdVar = new di4(applicationContext, sa5.c).i;
                        rqe rqeVar = new rqe(esdVar, (String) pp2Var.e, "/tg-wear-auth/token", a);
                        esdVar.b.d(0, rqeVar);
                        g2e.a(rqeVar, ewe.e).addOnSuccessListener(new fed(pp2Var, f71Var3, (byte) 2)).addOnFailureListener(new vhd(f71Var3, (byte) 1));
                        jz0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        pj4.g(e4, true);
                        new d51(jz0Var.H, jz0Var.K0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = jz0Var.H;
                if (tL_error4 != null) {
                    wz8.v(frameLayout, jz0Var.K0, tL_error4, false);
                    return;
                } else {
                    new d51(frameLayout, jz0Var.K0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public bf5(f71 f71Var, jz0 jz0Var, int i, View view, pp2 pp2Var) {
        this.c = f71Var;
        this.d = jz0Var;
        this.b = i;
        this.e = view;
        this.f = pp2Var;
    }

    public bf5(bi6 bi6Var, String str, String str2, String str3, int i) {
        this.c = bi6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public bf5(Context context, int i, c cVar, f6c f6cVar, uh6 uh6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = f6cVar;
        this.f = uh6Var;
    }

    public bf5(LaunchActivity launchActivity, k21 k21Var, ep7 ep7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = k21Var;
        this.e = ep7Var;
        this.b = i;
        this.f = user;
    }
}
