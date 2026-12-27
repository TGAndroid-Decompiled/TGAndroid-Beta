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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class dg5 implements jhe {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public dg5(df dfVar, jhe jheVar, om0 om0Var, Context context, int i) {
        this.d = dfVar;
        this.e = jheVar;
        this.f = om0Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        wg5 wg5Var;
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
        e T;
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
                krd krdVar = (krd) obj4;
                final xi6 xi6Var = (xi6) obj3;
                final tg5 tg5Var = (tg5) obj;
                String str2 = (String) obj2;
                if (tg5Var != null) {
                    int i12 = tg5Var.c;
                    TL_wallet.tonConnectSession tonconnectsession2 = tg5Var.a;
                    String str3 = tg5Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || pxa.v || pxa.A || mfe.w0 != i10) {
                            cVar.g.u(tg5Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final wg5 wg5Var2 = c.F(i10).g;
                        try {
                            JSONObject c = d6h.c(tg5Var.k);
                            boolean equals = "text".equals(c.optString("type"));
                            uy7 uy7Var = new uy7(context, krdVar, new View[0]);
                            uy7Var.A0(ord.u0(ord.U6, krdVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView l = kl4.l(context, 2131231250);
                            l.setScaleType(ImageView.ScaleType.CENTER);
                            qsd.s(l, ord.A6, krdVar, PorterDuff.Mode.SRC_IN);
                            int i13 = ord.c6;
                            e4a d0 = ord.d0(ord.u0(i13, krdVar), 1, -1);
                            msd M = qsd.M(i13);
                            l.setBackground(d0);
                            qsd.j(l, d0, null, M, krdVar);
                            l.setContentDescription(qo6.M0(2131751964, null));
                            l.setOnClickListener(new qk3(tg5Var, uy7Var, (byte) 25));
                            linearLayout2.addView(l, tzg.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            vg0 vg0Var = new vg0(context);
                            vg0Var.setRoundRadius(an.M(22.0f));
                            TLRPC.WebDocument webDocument = tonconnectsession2.manifest.icon;
                            if (webDocument != null) {
                                vg0Var.q(oz5.p(r4f.c(webDocument)), "44_44", null, tonconnectsession2.manifest);
                            }
                            linearLayout2.addView(vg0Var, tzg.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = wg5.v(context, qo6.M0(2131742433, null), 18, krdVar);
                            v.setTypeface(an.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, tzg.o(-1, -2));
                            TextView v2 = wg5.v(context, an.L0(tonconnectsession2.manifest.url, false), 14, krdVar);
                            int i14 = ord.t6;
                            qsd.X(v2, i14, krdVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, tzg.o(-1, -2));
                            linearLayout2.addView(linearLayout3, tzg.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, tzg.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(an.M(20.0f), an.M(16.0f), an.M(20.0f), an.M(16.0f));
                            int M2 = an.M(16.0f);
                            int i15 = ord.X5;
                            ShapeDrawable Z = ord.Z(M2, ord.u0(i15, krdVar));
                            msd M3 = qsd.M(i15);
                            linearLayout4.setBackground(Z);
                            qsd.j(linearLayout4, Z, M3, null, krdVar);
                            if (equals) {
                                M0 = c.optString("text");
                                i7 = 14;
                            } else {
                                M0 = qo6.M0(2131742627, null);
                                i7 = 16;
                            }
                            TextView v3 = wg5.v(context, M0, i7, krdVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = wg5.v(context, qo6.M0(2131742432, null), 14, krdVar);
                                v4.setGravity(3);
                                v4.setTypeface(an.o());
                                qsd.X(v4, ord.F6, krdVar);
                                linearLayout4.addView(v4, tzg.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = wg5.v(context, "!", 12, krdVar);
                                v5.setTypeface(an.o());
                                v5.setTextColor(-1);
                                int M4 = an.M(8.0f);
                                int i16 = ord.k7;
                                ShapeDrawable Z2 = ord.Z(M4, ord.u0(i16, krdVar));
                                msd M5 = qsd.M(i16);
                                v5.setBackground(Z2);
                                qsd.j(v5, Z2, M5, null, krdVar);
                                linearLayout5.addView(v5, tzg.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = wg5.v(context, qo6.M0(2131742628, null), 14, krdVar);
                                v6.setGravity(3);
                                v6.setTypeface(an.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, tzg.o(-1, -2));
                                linearLayout4.addView(linearLayout5, tzg.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, tzg.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new l75(c, uy7Var, krdVar, (byte) 3));
                            }
                            zo3 zo3Var = new zo3(context, (byte) 1);
                            zo3Var.addView(linearLayout4);
                            linearLayout.addView(zo3Var, tzg.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            ty7 ty7Var = new ty7(context);
                            ty7Var.getContent().addView(linearLayout, tzg.c(-2.0f, -1));
                            uy7Var.z0(ty7Var);
                            LinearLayout j = de9.j(context, 1);
                            if (equals) {
                                TextView v7 = wg5.v(context, qo6.M0(2131742451, null), 14, krdVar);
                                v7.setGravity(3);
                                qsd.X(v7, i14, krdVar);
                                j.addView(v7, tzg.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                            z71 z71Var = new z71(krdVar, context, true);
                            z71Var.setRoundRadius(24);
                            z71Var.e();
                            z71Var.setText(qo6.M0(2131752532, null));
                            z71 g = ayb.g(24, krdVar, context, true);
                            g.setText(qo6.M0(2131742434, null));
                            g.setEnabled(false);
                            linearLayout6.addView(z71Var, tzg.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(g, tzg.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            uy7Var.B0(j);
                            uy7Var.A0 = new qv(tg5Var, (byte) 1);
                            jn4 jn4Var = new jn4(zo3Var, tg5Var, g, (byte) 16);
                            zo3Var.getViewTreeObserver().addOnScrollChangedListener(new pe(jn4Var, (byte) 1));
                            zo3Var.getViewTreeObserver().addOnGlobalLayoutListener(new ig5(jn4Var, (byte) 0));
                            final jg5 jg5Var = new jg5(g, z71Var, wg5Var2, tg5Var, uy7Var, krdVar, jn4Var);
                            g.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    jg5 jg5Var2 = jg5Var;
                                    switch (b2) {
                                        case 0:
                                            jg5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            jg5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            z71Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    jg5 jg5Var2 = jg5Var;
                                    switch (b2) {
                                        case 0:
                                            jg5Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            jg5Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final rg5 rg5Var = new rg5(zArr, tg5Var, uy7Var, (byte) 0);
                            tg5Var.r = new lb5(uy7Var, (byte) 6);
                            uy7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    xi6 xi6Var2 = xi6Var;
                                    tg5 tg5Var2 = tg5Var;
                                    wg5 wg5Var3 = wg5Var2;
                                    Runnable runnable = rg5Var;
                                    boolean[] zArr2 = zArr;
                                    rg5 rg5Var2 = (rg5) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            an.r(rg5Var2);
                                            wg5Var3.u(tg5Var2);
                                            if (xi6Var2 != null) {
                                                xi6Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            an.r(rg5Var2);
                                            wg5Var3.u(tg5Var2);
                                            if (xi6Var2 != null) {
                                                xi6Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            uy7Var.show();
                            an.i3(rg5Var, Math.max(0L, i12 - wg5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            wg5Var2.u(tg5Var);
                            x51.c0(wg5.h("display signing data", e));
                            return;
                        }
                    }
                    c F = c.F(i10);
                    wg5 wg5Var3 = F.g;
                    vg5 vg5Var = tg5Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final uy7 uy7Var2 = new uy7(context, krdVar, new View[0]);
                    uy7Var2.A0(ord.u0(ord.U6, krdVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    vg0 vg0Var2 = new vg0(context);
                    vg0Var2.setRoundRadius(an.M(38.0f));
                    TLRPC.WebDocument webDocument2 = tonconnectsession2.manifest.icon;
                    if (webDocument2 != null) {
                        wg5Var = wg5Var3;
                        i = i10;
                        z = equals2;
                        vg0Var2.q(oz5.p(r4f.c(webDocument2)), "76_76", null, tonconnectsession2.manifest);
                    } else {
                        wg5Var = wg5Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(vg0Var2, tzg.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742640;
                    } else {
                        i2 = 2131742639;
                    }
                    TextView v8 = wg5.v(context, qo6.V(null, null, i2, tonconnectsession2.manifest.name), 20, krdVar);
                    v8.setTypeface(an.o());
                    linearLayout7.addView(v8, tzg.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String L0 = an.L0(tonconnectsession2.manifest.url, false);
                    if (!TextUtils.isEmpty(L0)) {
                        linearLayout7.addView(wg5.g(context, L0, krdVar), tzg.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    cye cyeVar = new cye(context, 2131232850, 24);
                    cyeVar.getCardHolderView().setMaxLines(2);
                    cyeVar.getCardHolderView().setSingleLine(false);
                    List<ug5> list = vg5Var.b;
                    long j2 = vg5Var.c;
                    cyeVar.setCardHolder(yze.i0(((ug5) list.get(0)).a));
                    cyeVar.getBalanceView().setText(wg5.j(j2));
                    cyeVar.getUsdBalanceView().setText(F.s(j2, false));
                    linearLayout7.addView(cyeVar, tzg.o(-1, -2));
                    cyeVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            uy7 uy7Var3 = uy7Var2;
                            switch (b2) {
                                case 0:
                                    zt1 zt1Var = uy7Var3.k1;
                                    if (1 < uy7Var3.l1.size() && 1 != zt1Var.getCurrentPosition()) {
                                        for (View view2 : zt1Var.getViewPages()) {
                                            if (view2 != null) {
                                                an.x1(view2);
                                            }
                                        }
                                        zt1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    zt1 zt1Var2 = uy7Var3.k1;
                                    if (uy7Var3.l1.size() > 0 && zt1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : zt1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                an.x1(view3);
                                            }
                                        }
                                        zt1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ty7 ty7Var2 = new ty7(context);
                    ty7Var2.getContent().addView(linearLayout7, tzg.c(-2.0f, -1));
                    uy7Var2.z0(ty7Var2);
                    ViewGroup j3 = de9.j(context, 1);
                    LinearLayout j4 = de9.j(context, 0);
                    j3.addView(j4, tzg.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231249);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i17 = ord.c6;
                    e4a d02 = ord.d0(ord.u0(i17, krdVar), 1, -1);
                    msd M6 = qsd.M(i17);
                    imageView.setBackground(d02);
                    qsd.j(imageView, d02, null, M6, krdVar);
                    int i18 = ord.A6;
                    qsd.s(imageView, i18, krdVar, PorterDuff.Mode.SRC_IN);
                    m6h.a(imageView);
                    j4.addView(imageView, tzg.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    vg0 vg0Var3 = new vg0(context);
                    vg0Var3.setRoundRadius(an.M(22.0f));
                    TLRPC.WebDocument webDocument3 = tonconnectsession2.manifest.icon;
                    if (webDocument3 != null) {
                        viewGroup = j3;
                        vg0Var3.q(oz5.p(r4f.c(webDocument3)), "44_44", null, tonconnectsession2.manifest);
                    } else {
                        viewGroup = j3;
                    }
                    j4.addView(vg0Var3, tzg.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, tzg.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(an.o());
                    qsd.X(textView, i18, krdVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, tzg.o(-1, -2));
                    textView.setText(qo6.M0(2131742610, null));
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(context);
                        qsd.X(textView2, ord.t6, krdVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, tzg.o(-1, -2));
                        textView2.setText(L0);
                    } else {
                        i3 = 1;
                    }
                    imageView.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = i3;
                            uy7 uy7Var3 = uy7Var2;
                            switch (b2) {
                                case 0:
                                    zt1 zt1Var = uy7Var3.k1;
                                    if (1 < uy7Var3.l1.size() && 1 != zt1Var.getCurrentPosition()) {
                                        for (View view2 : zt1Var.getViewPages()) {
                                            if (view2 != null) {
                                                an.x1(view2);
                                            }
                                        }
                                        zt1Var.E(1);
                                        return;
                                    }
                                    return;
                                default:
                                    zt1 zt1Var2 = uy7Var3.k1;
                                    if (uy7Var3.l1.size() > 0 && zt1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : zt1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                an.x1(view3);
                                            }
                                        }
                                        zt1Var2.E(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F2 = wg5.F(context, qo6.M0(2131742474, null), krdVar);
                    String C = wg5.C(((ug5) list.get(0)).a);
                    SpannableStringBuilder y = c.y(j2, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = qo6.V(null, null, 2131742335, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = qo6.V(null, null, 2131742336, objArr2);
                    }
                    F2.addView(wg5.b(context, y, V, null, null, krdVar), tzg.o(-1, -2));
                    linearLayout9.addView(F2, tzg.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F3 = wg5.F(context, qo6.M0(2131742651, null), krdVar);
                    for (ug5 ug5Var : list) {
                        if (ug5Var.b != null && ug5Var.d == null) {
                            i6 = 2131742596;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742341;
                        }
                        F3.addView(wg5.b(context, qo6.M0(i6, str), qo6.V(str, str, 2131742336, wg5.C(ug5Var.a)), wg5.a(-ug5Var.e), ug5Var.d, krdVar), tzg.o(-1, -2));
                    }
                    linearLayout9.addView(F3, tzg.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    zo3 zo3Var2 = new zo3(context, (byte) 2);
                    zo3Var2.setFillViewport(false);
                    zo3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(zo3Var2, tzg.o(-1, -2));
                    ty7 ty7Var3 = new ty7(context);
                    ty7Var3.getContent().addView(viewGroup2, tzg.c(-2.0f, -1));
                    uy7Var2.z0(ty7Var3);
                    LinearLayout j5 = de9.j(context, 1);
                    TextView v9 = wg5.v(context, null, 14, krdVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new zn6(an.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(qo6.V(null, null, 2131742562, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    qsd.X(v9, ord.t6, krdVar);
                    j5.addView(v9, tzg.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(16.0f));
                    z71 z71Var2 = new z71(krdVar, context, true);
                    z71Var2.setRoundRadius(24);
                    z71Var2.e();
                    z71Var2.setText(qo6.M0(2131742586, null));
                    linearLayout10.addView(z71Var2, tzg.m(1.0f, 0, 44, 0, 6, 0));
                    z71 g2 = ayb.g(24, krdVar, context, true);
                    if (z) {
                        i5 = 2131742434;
                    } else {
                        i5 = 2131742611;
                    }
                    g2.setText(qo6.M0(i5, null));
                    g2.setEnabled(false);
                    linearLayout10.addView(g2, tzg.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    uy7Var2.B0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final wg5 wg5Var4 = wg5Var;
                    final fg5 fg5Var = new fg5(tg5Var, zArr3, g2, z71Var2, wg5Var4, uy7Var2, zArr2, krdVar);
                    g2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            fg5 fg5Var2 = fg5Var;
                            switch (b2) {
                                case 0:
                                    fg5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    fg5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    z71Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            fg5 fg5Var2 = fg5Var;
                            switch (b2) {
                                case 0:
                                    fg5Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    fg5Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final rg5 rg5Var2 = new rg5(zArr2, tg5Var, uy7Var2, (byte) 1);
                    long j6 = i12;
                    long j7 = vg5Var.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    tg5Var.r = new lb5(uy7Var2, (byte) 6);
                    uy7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            xi6 xi6Var2 = xi6Var;
                            tg5 tg5Var2 = tg5Var;
                            wg5 wg5Var32 = wg5Var4;
                            Runnable runnable = rg5Var2;
                            boolean[] zArr22 = zArr2;
                            rg5 rg5Var22 = (rg5) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    an.r(rg5Var22);
                                    wg5Var32.u(tg5Var2);
                                    if (xi6Var2 != null) {
                                        xi6Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    an.r(rg5Var22);
                                    wg5Var32.u(tg5Var2);
                                    if (xi6Var2 != null) {
                                        xi6Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    uy7Var2.show();
                    an.i3(rg5Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    ya2 ya2Var = new ya2(zArr2, tg5Var, zArr3, g2, z, F, v9, uy7Var2, krdVar);
                    WalletEngine2 walletEngine2 = wg5Var4.b.b;
                    if (!tg5Var.n && !wg5Var4.i(tg5Var) && wg5Var4.A(tg5Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(vg5Var, new vo7(wg5Var4, tg5Var, ya2Var, (byte) 24));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(vg5Var, new o(wg5Var4, tg5Var, ya2Var, (byte) 21));
                            return;
                        }
                    }
                    ya2Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    x51.c0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                f31 f31Var = (f31) obj5;
                kq7 kq7Var = (kq7) obj4;
                TLRPC.User user = (TLRPC.User) obj3;
                TLRPC.User user2 = (TLRPC.User) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str4 = LaunchActivity.I1;
                if (f31Var != null) {
                    f31Var.b();
                }
                if (user2 != null) {
                    kq7Var.p4(user2, false, false);
                    kq7Var.k3(user2, 0, true, null);
                }
                launchActivity.n0(i10, user.id, tL_error);
                return;
            case 2:
                ej6 ej6Var = (ej6) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                arc arcVar = (arc) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LaunchActivity launchActivity2 = ej6Var.a;
                ej6Var.h = -1;
                if (!ej6Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (tL_error2 != null) {
                        ej6Var.c();
                        if (ej6Var.a()) {
                            ej6.d().g0(tL_error2, false);
                            return;
                        }
                        return;
                    }
                    if (arcVar != null && (tonconnectsession = arcVar.session) != null && !tonconnectsession.closed && !tonconnectsession.closing && !tonconnectsession.pending && str5.equals(tonconnectsession.dapp_client_id)) {
                        ArrayList<TL_wallet.tonConnectRequest> arrayList = arcVar.requests;
                        int size = arrayList.size();
                        while (true) {
                            if (i11 < size) {
                                TL_wallet.tonConnectRequest tonconnectrequest = arrayList.get(i11);
                                i11++;
                                TL_wallet.tonConnectRequest tonconnectrequest2 = tonconnectrequest;
                                if (str6.equals(tonconnectrequest2.trace_id) && tonconnectrequest2.session_id == arcVar.session.id && tonconnectrequest2.expires > ConnectionsManager.getInstance(ej6Var.b).getCurrentTime()) {
                                    if (ej6Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                        ej6Var.c();
                                        wg5.q(ej6Var.a, ej6Var.b, tonconnectrequest2.session_id, tonconnectrequest2.msg_id, T.getResourceProvider(), new xi6(ej6Var, str7, (byte) 3));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i19 = this.b;
                    if (i19 < 10) {
                        tk7 tk7Var = new tk7(ej6Var, str5, str6, str7, i19, (byte) 20);
                        ej6Var.j = tk7Var;
                        an.i3(tk7Var, 500L);
                        return;
                    }
                    ej6Var.c();
                    if (ej6Var.a()) {
                        x51.c0(qo6.M0(2131742353, null));
                        return;
                    }
                    return;
                }
                ej6Var.c();
                return;
            case 3:
                jhe jheVar = (jhe) obj4;
                om0 om0Var = (om0) obj3;
                Context context2 = (Context) obj6;
                fhc fhcVar = (fhc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                ((df) obj5).dismiss();
                if (tL_error3 != null) {
                    jheVar.a(null, tL_error3.text);
                    return;
                }
                try {
                    try {
                        om0Var.c(context2, new l63(new JSONObject(fhcVar.options.data).getJSONObject("publicKey").toString()), new eg8(new hq1(jheVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                        an.h3(new vd5(jheVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    jheVar.a(null, e3.getMessage());
                    return;
                }
            default:
                z71 z71Var3 = (z71) obj6;
                d01 d01Var = (d01) obj5;
                View view = (View) obj4;
                jq2 jq2Var = (jq2) obj3;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                z71Var3.setLoading(false);
                if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
                    Uri parse = Uri.parse(((TLRPC.TL_urlAuthResultAccepted) urlAuthResult).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new x51(d01Var.H, d01Var.K0).f0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder p = sw2.p("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    p.append(isTestBackend);
                    mk4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = s3f.a(jq2Var, queryParameter, currentDatacenterId, isTestBackend);
                        xdf xdfVar = new aj4(applicationContext, ub5.c).i;
                        mcg mcgVar = new mcg(xdfVar, (String) jq2Var.e, "/tg-wear-auth/token", a);
                        xdfVar.b.d(0, mcgVar);
                        gof.a(mcgVar, yhg.e).addOnSuccessListener(new ire(jq2Var, z71Var3, (byte) 4)).addOnFailureListener(new q3f(z71Var3, (byte) 1));
                        d01Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        mk4.g(e4, true);
                        new x51(d01Var.H, d01Var.K0).f0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = d01Var.H;
                if (tL_error4 != null) {
                    g19.v(frameLayout, d01Var.K0, tL_error4, false);
                    return;
                } else {
                    new x51(frameLayout, d01Var.K0).f0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public dg5(z71 z71Var, d01 d01Var, int i, View view, jq2 jq2Var) {
        this.c = z71Var;
        this.d = d01Var;
        this.b = i;
        this.e = view;
        this.f = jq2Var;
    }

    public dg5(ej6 ej6Var, String str, String str2, String str3, int i) {
        this.c = ej6Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public dg5(Context context, int i, c cVar, krd krdVar, xi6 xi6Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = krdVar;
        this.f = xi6Var;
    }

    public dg5(LaunchActivity launchActivity, f31 f31Var, kq7 kq7Var, int i, TLRPC.User user) {
        this.c = launchActivity;
        this.d = f31Var;
        this.e = kq7Var;
        this.b = i;
        this.f = user;
    }
}
