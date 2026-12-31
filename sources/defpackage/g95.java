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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class g95 implements rjf {
    public final byte a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public g95(bf bfVar, rjf rjfVar, wk0 wk0Var, Context context, int i) {
        this.d = bfVar;
        this.e = rjfVar;
        this.f = wk0Var;
        this.c = context;
        this.b = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        aa5 aa5Var;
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
        u1d u1dVar;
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
                wue wueVar = (wue) obj4;
                final j96 j96Var = (j96) obj3;
                final x95 x95Var = (x95) obj;
                String str2 = (String) obj2;
                if (x95Var != null) {
                    int i12 = x95Var.c;
                    u1d u1dVar2 = x95Var.a;
                    String str3 = x95Var.e;
                    if (context instanceof Activity) {
                        Activity activity = (Activity) context;
                        if (activity.isFinishing() || activity.isDestroyed() || !LaunchActivity.M1 || oia.v || oia.A || zhf.w0 != i10) {
                            cVar.g.u(x95Var);
                            return;
                        }
                    }
                    if ("signData".equals(str3)) {
                        final aa5 aa5Var2 = c.F(i10).g;
                        try {
                            JSONObject c = l8i.c(x95Var.k);
                            boolean equals = "text".equals(c.optString("type"));
                            no7 no7Var = new no7(context, wueVar, new View[0]);
                            no7Var.z0(ave.u0(ave.U6, wueVar));
                            LinearLayout linearLayout = new LinearLayout(context);
                            linearLayout.setOrientation(1);
                            LinearLayout linearLayout2 = new LinearLayout(context);
                            linearLayout2.setGravity(16);
                            ImageView m = of4.m(context, 2131231250);
                            m.setScaleType(ImageView.ScaleType.CENTER);
                            bwe.s(m, ave.A6, wueVar, PorterDuff.Mode.SRC_IN);
                            int i13 = ave.c6;
                            rq9 d0 = ave.d0(ave.u0(i13, wueVar), 1, -1);
                            xve M = bwe.M(i13);
                            m.setBackground(d0);
                            bwe.j(m, d0, null, M, wueVar);
                            m.setContentDescription(rf6.M0(2131751964, null));
                            m.setOnClickListener(new ug3(x95Var, no7Var, (byte) 24));
                            linearLayout2.addView(m, g2i.q(48, 48, 0.0f, 16, 4, 0, 12, 0));
                            wf0 wf0Var = new wf0(context);
                            wf0Var.setRoundRadius(pm.M(22.0f));
                            ocd ocdVar = u1dVar2.manifest.icon;
                            if (ocdVar != null) {
                                wf0Var.q(tq5.p(o6g.c(ocdVar)), "44_44", null, u1dVar2.manifest);
                            }
                            linearLayout2.addView(wf0Var, g2i.q(44, 44, 0.0f, 16, 0, 0, 12, 0));
                            LinearLayout linearLayout3 = new LinearLayout(context);
                            linearLayout3.setOrientation(1);
                            TextView v = aa5.v(context, rf6.M0(2131742396, null), 18, wueVar);
                            v.setTypeface(pm.o());
                            v.setGravity(3);
                            linearLayout3.addView(v, g2i.o(-1, -2));
                            TextView v2 = aa5.v(context, pm.L0(u1dVar2.manifest.url, false), 14, wueVar);
                            int i14 = ave.t6;
                            bwe.X(v2, i14, wueVar);
                            v2.setGravity(3);
                            v2.setSingleLine(true);
                            v2.setEllipsize(TextUtils.TruncateAt.END);
                            linearLayout3.addView(v2, g2i.o(-1, -2));
                            linearLayout2.addView(linearLayout3, g2i.m(1.0f, 0, -2, 0, 16, 0));
                            linearLayout.addView(linearLayout2, g2i.o(-1, 56));
                            LinearLayout linearLayout4 = new LinearLayout(context);
                            linearLayout4.setOrientation(1);
                            linearLayout4.setPadding(pm.M(20.0f), pm.M(16.0f), pm.M(20.0f), pm.M(16.0f));
                            int M2 = pm.M(16.0f);
                            int i15 = ave.X5;
                            ShapeDrawable Z = ave.Z(M2, ave.u0(i15, wueVar));
                            xve M3 = bwe.M(i15);
                            linearLayout4.setBackground(Z);
                            bwe.j(linearLayout4, Z, M3, null, wueVar);
                            if (equals) {
                                M0 = c.optString("text");
                                i7 = 14;
                            } else {
                                M0 = rf6.M0(2131742590, null);
                                i7 = 16;
                            }
                            TextView v3 = aa5.v(context, M0, i7, wueVar);
                            v3.setGravity(3);
                            v3.setTextIsSelectable(equals);
                            if (equals) {
                                TextView v4 = aa5.v(context, rf6.M0(2131742395, null), 14, wueVar);
                                v4.setGravity(3);
                                v4.setTypeface(pm.o());
                                bwe.X(v4, ave.F6, wueVar);
                                linearLayout4.addView(v4, g2i.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
                                v3.setTypeface(Typeface.MONOSPACE);
                                i8 = -1;
                                i9 = -2;
                            } else {
                                LinearLayout linearLayout5 = new LinearLayout(context);
                                linearLayout5.setGravity(16);
                                TextView v5 = aa5.v(context, "!", 12, wueVar);
                                v5.setTypeface(pm.o());
                                v5.setTextColor(-1);
                                int M4 = pm.M(8.0f);
                                int i16 = ave.k7;
                                ShapeDrawable Z2 = ave.Z(M4, ave.u0(i16, wueVar));
                                xve M5 = bwe.M(i16);
                                v5.setBackground(Z2);
                                bwe.j(v5, Z2, M5, null, wueVar);
                                linearLayout5.addView(v5, g2i.q(16, 16, 0.0f, 16, 0, 0, 6, 0));
                                TextView v6 = aa5.v(context, rf6.M0(2131742591, null), 14, wueVar);
                                v6.setGravity(3);
                                v6.setTypeface(pm.o());
                                i8 = -1;
                                i9 = -2;
                                linearLayout5.addView(v6, g2i.o(-1, -2));
                                linearLayout4.addView(linearLayout5, g2i.k(0.0f, 0.0f, 0.0f, 4.0f, -1, -2));
                            }
                            linearLayout4.addView(v3, g2i.o(i8, i9));
                            if (equals) {
                                v3.setOnClickListener(new v05(c, no7Var, wueVar, (byte) 3));
                            }
                            mk3 mk3Var = new mk3(context, (byte) 1);
                            mk3Var.addView(linearLayout4);
                            linearLayout.addView(mk3Var, g2i.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
                            mo7 mo7Var = new mo7(context);
                            mo7Var.getContent().addView(linearLayout, g2i.c(-2.0f, -1));
                            no7Var.y0(mo7Var);
                            LinearLayout j = dd8.j(context, 1);
                            if (equals) {
                                TextView v7 = aa5.v(context, rf6.M0(2131742414, null), 14, wueVar);
                                v7.setGravity(3);
                                bwe.X(v7, i14, wueVar);
                                j.addView(v7, g2i.k(36.0f, 12.0f, 36.0f, 0.0f, -1, -2));
                            }
                            LinearLayout linearLayout6 = new LinearLayout(context);
                            linearLayout6.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                            k61 k61Var = new k61(wueVar, context, true);
                            k61Var.setRoundRadius(24);
                            k61Var.e();
                            k61Var.setText(rf6.M0(2131752532, null));
                            k61 i17 = loa.i(24, wueVar, context, true);
                            i17.setText(rf6.M0(2131742397, null));
                            i17.setEnabled(false);
                            linearLayout6.addView(k61Var, g2i.m(1.0f, 0, 44, 0, 6, 0));
                            linearLayout6.addView(i17, g2i.m(1.0f, 0, 44, 6, 0, 0));
                            j.addView(linearLayout6);
                            no7Var.A0(j);
                            no7Var.A0 = new dv(x95Var, (byte) 1);
                            ih4 ih4Var = new ih4(mk3Var, x95Var, i17, (byte) 17);
                            mk3Var.getViewTreeObserver().addOnScrollChangedListener(new ne(ih4Var, (byte) 1));
                            mk3Var.getViewTreeObserver().addOnGlobalLayoutListener(new l95(ih4Var, (byte) 0));
                            final m95 m95Var = new m95(i17, k61Var, aa5Var2, x95Var, no7Var, wueVar, ih4Var);
                            i17.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    m95 m95Var2 = m95Var;
                                    switch (b2) {
                                        case 0:
                                            m95Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            m95Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            k61Var.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public final void onClick(View view) {
                                    byte b2 = r2;
                                    m95 m95Var2 = m95Var;
                                    switch (b2) {
                                        case 0:
                                            m95Var2.a(Boolean.FALSE);
                                            return;
                                        default:
                                            m95Var2.a(Boolean.TRUE);
                                            return;
                                    }
                                }
                            });
                            final boolean[] zArr = {false};
                            final v95 v95Var = new v95(zArr, x95Var, no7Var, (byte) 0);
                            x95Var.r = new u65(no7Var, (byte) 5);
                            no7Var.setOnDismissListener(new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r6;
                                    j96 j96Var2 = j96Var;
                                    x95 x95Var2 = x95Var;
                                    aa5 aa5Var3 = aa5Var2;
                                    Runnable runnable = v95Var;
                                    boolean[] zArr2 = zArr;
                                    v95 v95Var2 = (v95) runnable;
                                    switch (b2) {
                                        case 0:
                                            zArr2[0] = true;
                                            pm.r(v95Var2);
                                            aa5Var3.u(x95Var2);
                                            if (j96Var2 != null) {
                                                j96Var2.run();
                                                return;
                                            }
                                            return;
                                        default:
                                            zArr2[0] = true;
                                            pm.r(v95Var2);
                                            aa5Var3.u(x95Var2);
                                            if (j96Var2 != null) {
                                                j96Var2.run();
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                            no7Var.show();
                            pm.i3(v95Var, Math.max(0L, i12 - aa5Var2.f.getCurrentTime()) * 1000);
                            return;
                        } catch (JSONException e) {
                            aa5Var2.u(x95Var);
                            j41.d0(aa5.h("display signing data", e));
                            return;
                        }
                    }
                    c F = c.F(i10);
                    aa5 aa5Var3 = F.g;
                    z95 z95Var = x95Var.f;
                    boolean equals2 = "signMessage".equals(str3);
                    final no7 no7Var2 = new no7(context, wueVar, new View[0]);
                    no7Var2.z0(ave.u0(ave.U6, wueVar));
                    LinearLayout linearLayout7 = new LinearLayout(context);
                    linearLayout7.setOrientation(1);
                    wf0 wf0Var2 = new wf0(context);
                    wf0Var2.setRoundRadius(pm.M(38.0f));
                    ocd ocdVar2 = u1dVar2.manifest.icon;
                    if (ocdVar2 != null) {
                        aa5Var = aa5Var3;
                        i = i10;
                        z = equals2;
                        wf0Var2.q(tq5.p(o6g.c(ocdVar2)), "76_76", null, u1dVar2.manifest);
                    } else {
                        aa5Var = aa5Var3;
                        i = i10;
                        z = equals2;
                    }
                    linearLayout7.addView(wf0Var2, g2i.t(76, 76, 1, 0, 24, 0, 0));
                    if (z) {
                        i2 = 2131742603;
                    } else {
                        i2 = 2131742602;
                    }
                    TextView v8 = aa5.v(context, rf6.V(null, null, i2, u1dVar2.manifest.name), 20, wueVar);
                    v8.setTypeface(pm.o());
                    linearLayout7.addView(v8, g2i.k(24.0f, 12.0f, 24.0f, 0.0f, -1, -2));
                    String L0 = pm.L0(u1dVar2.manifest.url, false);
                    if (!TextUtils.isEmpty(L0)) {
                        linearLayout7.addView(aa5.g(context, L0, wueVar), g2i.t(-2, -2, 1, 36, 6, 36, 12));
                    }
                    i0g i0gVar = new i0g(context, 2131232850, 24);
                    i0gVar.getCardHolderView().setMaxLines(2);
                    i0gVar.getCardHolderView().setSingleLine(false);
                    List<y95> list = z95Var.b;
                    long j2 = z95Var.c;
                    i0gVar.setCardHolder(c2g.f0(((y95) list.get(0)).a));
                    i0gVar.getBalanceView().setText(aa5.j(j2));
                    i0gVar.getUsdBalanceView().setText(F.s(j2, false));
                    linearLayout7.addView(i0gVar, g2i.o(-1, -2));
                    i0gVar.setCardOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            View[] viewPages;
                            View[] viewPages2;
                            byte b2 = r2;
                            no7 no7Var3 = no7Var2;
                            switch (b2) {
                                case 0:
                                    tr1 tr1Var = no7Var3.k1;
                                    if (1 < no7Var3.l1.size() && 1 != tr1Var.getCurrentPosition()) {
                                        for (View view2 : tr1Var.getViewPages()) {
                                            if (view2 != null) {
                                                pm.x1(view2);
                                            }
                                        }
                                        tr1Var.C(1);
                                        return;
                                    }
                                    return;
                                default:
                                    tr1 tr1Var2 = no7Var3.k1;
                                    if (no7Var3.l1.size() > 0 && tr1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : tr1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                pm.x1(view3);
                                            }
                                        }
                                        tr1Var2.C(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    mo7 mo7Var2 = new mo7(context);
                    mo7Var2.getContent().addView(linearLayout7, g2i.c(-2.0f, -1));
                    no7Var2.y0(mo7Var2);
                    ViewGroup j3 = dd8.j(context, 1);
                    LinearLayout j4 = dd8.j(context, 0);
                    j3.addView(j4, g2i.o(-1, 56));
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(2131231249);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i18 = ave.c6;
                    rq9 d02 = ave.d0(ave.u0(i18, wueVar), 1, -1);
                    xve M6 = bwe.M(i18);
                    imageView.setBackground(d02);
                    bwe.j(imageView, d02, null, M6, wueVar);
                    int i19 = ave.A6;
                    bwe.s(imageView, i19, wueVar, PorterDuff.Mode.SRC_IN);
                    u8i.a(imageView);
                    j4.addView(imageView, g2i.q(48, 48, 0.0f, 19, 4, 0, 0, 0));
                    wf0 wf0Var3 = new wf0(context);
                    wf0Var3.setRoundRadius(pm.M(22.0f));
                    ocd ocdVar3 = u1dVar2.manifest.icon;
                    if (ocdVar3 != null) {
                        viewGroup = j3;
                        wf0Var3.q(tq5.p(o6g.c(ocdVar3)), "44_44", null, u1dVar2.manifest);
                    } else {
                        viewGroup = j3;
                    }
                    j4.addView(wf0Var3, g2i.t(44, 44, 19, 12, 0, 11, 0));
                    LinearLayout linearLayout8 = new LinearLayout(context);
                    linearLayout8.setOrientation(1);
                    j4.addView(linearLayout8, g2i.q(0, 44, 1.0f, 23, 0, 0, 12, 0));
                    TextView textView = new TextView(context);
                    textView.setTypeface(pm.o());
                    bwe.X(textView, i19, wueVar);
                    textView.setTextSize(1, 18.0f);
                    linearLayout8.addView(textView, g2i.o(-1, -2));
                    textView.setText(rf6.M0(2131742573, null));
                    if (!TextUtils.isEmpty(L0)) {
                        TextView textView2 = new TextView(context);
                        bwe.X(textView2, ave.t6, wueVar);
                        i3 = 1;
                        textView2.setTextSize(1, 14.0f);
                        linearLayout8.addView(textView2, g2i.o(-1, -2));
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
                            no7 no7Var3 = no7Var2;
                            switch (b2) {
                                case 0:
                                    tr1 tr1Var = no7Var3.k1;
                                    if (1 < no7Var3.l1.size() && 1 != tr1Var.getCurrentPosition()) {
                                        for (View view2 : tr1Var.getViewPages()) {
                                            if (view2 != null) {
                                                pm.x1(view2);
                                            }
                                        }
                                        tr1Var.C(1);
                                        return;
                                    }
                                    return;
                                default:
                                    tr1 tr1Var2 = no7Var3.k1;
                                    if (no7Var3.l1.size() > 0 && tr1Var2.getCurrentPosition() != 0) {
                                        for (View view3 : tr1Var2.getViewPages()) {
                                            if (view3 != null) {
                                                pm.x1(view3);
                                            }
                                        }
                                        tr1Var2.C(0);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout9 = new LinearLayout(context);
                    linearLayout9.setOrientation(i3);
                    LinearLayout F2 = aa5.F(context, rf6.M0(2131742437, null), wueVar);
                    String C = aa5.C(((y95) list.get(0)).a);
                    SpannableStringBuilder y = c.y(j2, i3);
                    if (list.size() > i3) {
                        Integer valueOf = Integer.valueOf(list.size() - i3);
                        Object[] objArr = new Object[2];
                        objArr[0] = C;
                        objArr[i3] = valueOf;
                        V = rf6.V(null, null, 2131742298, objArr);
                    } else {
                        Object[] objArr2 = new Object[i3];
                        objArr2[0] = C;
                        V = rf6.V(null, null, 2131742299, objArr2);
                    }
                    F2.addView(aa5.b(context, y, V, null, null, wueVar), g2i.o(-1, -2));
                    linearLayout9.addView(F2, g2i.k(12.0f, 4.0f, 12.0f, 6.0f, -1, -2));
                    LinearLayout F3 = aa5.F(context, rf6.M0(2131742614, null), wueVar);
                    for (y95 y95Var : list) {
                        if (y95Var.b != null && y95Var.d == null) {
                            i6 = 2131742559;
                            str = null;
                        } else {
                            str = null;
                            i6 = 2131742304;
                        }
                        F3.addView(aa5.b(context, rf6.M0(i6, str), rf6.V(str, str, 2131742299, aa5.C(y95Var.a)), aa5.a(-y95Var.e), y95Var.d, wueVar), g2i.o(-1, -2));
                    }
                    linearLayout9.addView(F3, g2i.k(12.0f, 6.0f, 12.0f, 12.0f, -1, -2));
                    mk3 mk3Var2 = new mk3(context, (byte) 2);
                    mk3Var2.setFillViewport(false);
                    mk3Var2.addView(linearLayout9);
                    ViewGroup viewGroup2 = viewGroup;
                    viewGroup2.addView(mk3Var2, g2i.o(-1, -2));
                    mo7 mo7Var3 = new mo7(context);
                    mo7Var3.getContent().addView(viewGroup2, g2i.c(-2.0f, -1));
                    no7Var2.y0(mo7Var3);
                    LinearLayout j5 = dd8.j(context, 1);
                    TextView v9 = aa5.v(context, null, 14, wueVar);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                    spannableStringBuilder.setSpan(new je6(pm.M(80.0f), v9), 0, spannableStringBuilder.length(), 33);
                    v9.setText(rf6.V(null, null, 2131742525, spannableStringBuilder));
                    if (z) {
                        i4 = 8;
                    } else {
                        i4 = 0;
                    }
                    v9.setVisibility(i4);
                    bwe.X(v9, ave.t6, wueVar);
                    j5.addView(v9, g2i.k(20.0f, 16.0f, 20.0f, 16.0f, -1, -2));
                    LinearLayout linearLayout10 = new LinearLayout(context);
                    linearLayout10.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(16.0f));
                    k61 k61Var2 = new k61(wueVar, context, true);
                    k61Var2.setRoundRadius(24);
                    k61Var2.e();
                    k61Var2.setText(rf6.M0(2131742549, null));
                    linearLayout10.addView(k61Var2, g2i.m(1.0f, 0, 44, 0, 6, 0));
                    k61 i20 = loa.i(24, wueVar, context, true);
                    if (z) {
                        i5 = 2131742397;
                    } else {
                        i5 = 2131742574;
                    }
                    i20.setText(rf6.M0(i5, null));
                    i20.setEnabled(false);
                    linearLayout10.addView(i20, g2i.m(1.0f, 0, 44, 6, 0, 0));
                    j5.addView(linearLayout10);
                    no7Var2.A0(j5);
                    final boolean[] zArr2 = {false};
                    boolean[] zArr3 = {false};
                    final aa5 aa5Var4 = aa5Var;
                    final i95 i95Var = new i95(x95Var, zArr3, i20, k61Var2, aa5Var4, no7Var2, zArr2, wueVar);
                    i20.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            i95 i95Var2 = i95Var;
                            switch (b2) {
                                case 0:
                                    i95Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    i95Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    k61Var2.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view) {
                            byte b2 = r2;
                            i95 i95Var2 = i95Var;
                            switch (b2) {
                                case 0:
                                    i95Var2.a(Boolean.FALSE);
                                    return;
                                default:
                                    i95Var2.a(Boolean.TRUE);
                                    return;
                            }
                        }
                    });
                    final v95 v95Var2 = new v95(zArr2, x95Var, no7Var2, (byte) 1);
                    long j6 = i12;
                    long j7 = z95Var.a;
                    if (j7 == 0) {
                        j7 = Long.MAX_VALUE;
                    }
                    x95Var.r = new u65(no7Var2, (byte) 5);
                    no7Var2.setOnDismissListener(new DialogInterface.OnDismissListener() {
                        @Override
                        public final void onDismiss(DialogInterface dialogInterface) {
                            byte b2 = r6;
                            j96 j96Var2 = j96Var;
                            x95 x95Var2 = x95Var;
                            aa5 aa5Var32 = aa5Var4;
                            Runnable runnable = v95Var2;
                            boolean[] zArr22 = zArr2;
                            v95 v95Var22 = (v95) runnable;
                            switch (b2) {
                                case 0:
                                    zArr22[0] = true;
                                    pm.r(v95Var22);
                                    aa5Var32.u(x95Var2);
                                    if (j96Var2 != null) {
                                        j96Var2.run();
                                        return;
                                    }
                                    return;
                                default:
                                    zArr22[0] = true;
                                    pm.r(v95Var22);
                                    aa5Var32.u(x95Var2);
                                    if (j96Var2 != null) {
                                        j96Var2.run();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    no7Var2.show();
                    pm.i3(v95Var2, Math.max(0L, Math.min(j6, j7) - ConnectionsManager.getInstance(i).getCurrentTime()) * 1000);
                    s72 s72Var = new s72(zArr2, x95Var, zArr3, i20, z, F, v9, no7Var2, wueVar);
                    WalletEngine2 walletEngine2 = aa5Var4.b.b;
                    if (!x95Var.n && !aa5Var4.i(x95Var) && aa5Var4.A(x95Var) && walletEngine2 != null) {
                        if ("signMessage".equals(str3)) {
                            walletEngine2.previewSignMessage(z95Var, new se7(aa5Var4, x95Var, s72Var, (byte) 25));
                            return;
                        } else {
                            walletEngine2.previewTonConnect(z95Var, new p(aa5Var4, x95Var, s72Var, (byte) 21));
                            return;
                        }
                    }
                    s72Var.a(null, "Request expired, was processed, or the wallet changed");
                    return;
                } else if (str2 != null) {
                    j41.d0(str2);
                    return;
                } else {
                    return;
                }
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj6;
                t11 t11Var = (t11) obj5;
                gg7 gg7Var = (gg7) obj4;
                s8d s8dVar = (s8d) obj3;
                s8d s8dVar2 = (s8d) obj;
                jxb jxbVar = (jxb) obj2;
                String str4 = LaunchActivity.I1;
                if (t11Var != null) {
                    t11Var.b();
                }
                if (s8dVar2 != null) {
                    gg7Var.n4(s8dVar2, false, false);
                    gg7Var.i3(s8dVar2, 0, true, null);
                }
                launchActivity.n0(i10, s8dVar.id, jxbVar);
                return;
            case 2:
                p96 p96Var = (p96) obj6;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                String str7 = (String) obj3;
                fvd fvdVar = (fvd) obj;
                jxb jxbVar2 = (jxb) obj2;
                LaunchActivity launchActivity2 = p96Var.a;
                p96Var.h = -1;
                if (!p96Var.k && !launchActivity2.isFinishing() && !launchActivity2.isDestroyed()) {
                    if (jxbVar2 != null) {
                        p96Var.c();
                        if (p96Var.a()) {
                            p96.d().f0(jxbVar2, false);
                            return;
                        }
                        return;
                    }
                    if (fvdVar != null && (u1dVar = fvdVar.session) != null && !u1dVar.closed && !u1dVar.closing && !u1dVar.pending && str5.equals(u1dVar.dapp_client_id)) {
                        ArrayList<t1d> arrayList = fvdVar.requests;
                        int size = arrayList.size();
                        while (true) {
                            if (i11 < size) {
                                t1d t1dVar = arrayList.get(i11);
                                i11++;
                                t1d t1dVar2 = t1dVar;
                                if (str6.equals(t1dVar2.trace_id) && t1dVar2.session_id == fvdVar.session.id && t1dVar2.expires > ConnectionsManager.getInstance(p96Var.b).getCurrentTime()) {
                                    if (p96Var.a() && (T = LaunchActivity.T()) != null && T.getContext() != null) {
                                        p96Var.c();
                                        aa5.q(p96Var.a, p96Var.b, t1dVar2.session_id, t1dVar2.msg_id, T.getResourceProvider(), new j96(p96Var, str7, (byte) 1));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    int i21 = this.b;
                    if (i21 < 10) {
                        ua7 ua7Var = new ua7(p96Var, str5, str6, str7, i21, (byte) 20);
                        p96Var.j = ua7Var;
                        pm.i3(ua7Var, 500L);
                        return;
                    }
                    p96Var.c();
                    if (p96Var.a()) {
                        j41.d0(rf6.M0(2131742316, null));
                        return;
                    }
                    return;
                }
                p96Var.c();
                return;
            case 3:
                rjf rjfVar = (rjf) obj4;
                wk0 wk0Var = (wk0) obj3;
                Context context2 = (Context) obj6;
                jed jedVar = (jed) obj;
                jxb jxbVar3 = (jxb) obj2;
                ((bf) obj5).dismiss();
                if (jxbVar3 != null) {
                    rjfVar.a(null, jxbVar3.text);
                    return;
                }
                try {
                    try {
                        wk0Var.b(context2, new b23(new JSONObject(jedVar.options.data).getJSONObject("publicKey").toString()), new p58(new jo1(rjfVar, context2, i10, (byte) 3)));
                        return;
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        pm.h3(new z65(rjfVar, e2, (byte) 2));
                        return;
                    }
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    rjfVar.a(null, e3.getMessage());
                    return;
                }
            default:
                k61 k61Var3 = (k61) obj6;
                sy0 sy0Var = (sy0) obj5;
                View view = (View) obj4;
                hm2 hm2Var = (hm2) obj3;
                o8d o8dVar = (o8d) obj;
                jxb jxbVar4 = (jxb) obj2;
                k61Var3.setLoading(false);
                if (o8dVar instanceof p8d) {
                    Uri parse = Uri.parse(((p8d) o8dVar).url);
                    String queryParameter = Uri.parse("?" + parse.getFragment()).getQueryParameter("tgWebAuthToken");
                    if (queryParameter == null) {
                        new j41(sy0Var.H, sy0Var.K0).g0("NO_TOKEN", false);
                        return;
                    }
                    int currentDatacenterId = ConnectionsManager.getInstance(i10).getCurrentDatacenterId();
                    boolean isTestBackend = ConnectionsManager.getInstance(i10).isTestBackend();
                    StringBuilder p = os2.p("wear-auth: sending /token account=", i10, " dcId=", currentDatacenterId, " isTest=");
                    p.append(isTestBackend);
                    qe4.b(p.toString());
                    Context applicationContext = view.getContext().getApplicationContext();
                    try {
                        byte[] a = s5g.a(hm2Var, queryParameter, currentDatacenterId, isTestBackend);
                        rfg rfgVar = new fd4(applicationContext, y45.c).i;
                        ceh cehVar = new ceh(rfgVar, (String) hm2Var.e, "/tg-wear-auth/token", a);
                        rfgVar.b.d(0, cehVar);
                        zpg.a(cehVar, ojh.f).addOnSuccessListener(new vtf(hm2Var, k61Var3, (byte) 4)).addOnFailureListener(new q5g(k61Var3, (byte) 1));
                        sy0Var.dismiss();
                        return;
                    } catch (Exception e4) {
                        qe4.g(e4, true);
                        new j41(sy0Var.H, sy0Var.K0).g0(e4.getMessage(), false);
                        return;
                    }
                }
                FrameLayout frameLayout = sy0Var.H;
                if (jxbVar4 != null) {
                    qp8.v(frameLayout, sy0Var.K0, jxbVar4, false);
                    return;
                } else {
                    new j41(frameLayout, sy0Var.K0).g0("NO_TOKEN", false);
                    return;
                }
        }
    }

    public g95(k61 k61Var, sy0 sy0Var, int i, View view, hm2 hm2Var) {
        this.c = k61Var;
        this.d = sy0Var;
        this.b = i;
        this.e = view;
        this.f = hm2Var;
    }

    public g95(p96 p96Var, String str, String str2, String str3, int i) {
        this.c = p96Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.b = i;
    }

    public g95(Context context, int i, c cVar, wue wueVar, j96 j96Var) {
        this.c = context;
        this.b = i;
        this.d = cVar;
        this.e = wueVar;
        this.f = j96Var;
    }

    public g95(LaunchActivity launchActivity, t11 t11Var, gg7 gg7Var, int i, s8d s8dVar) {
        this.c = launchActivity;
        this.d = t11Var;
        this.e = gg7Var;
        this.b = i;
        this.f = s8dVar;
    }
}
