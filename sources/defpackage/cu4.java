package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public abstract class cu4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, hvb hvbVar) {
        int i2;
        int i3;
        String str2;
        String o;
        String f;
        String str3;
        String str4;
        tg tgVar;
        int i4;
        String o2;
        ly0 ly0Var = new ly0(1, hvbVar, (Context) activity, false);
        ly0Var.H(lvb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pl.M(80.0f);
        int i5 = lvb.Fi;
        ShapeDrawable K = lvb.K(M, lvb.v0(i5, hvbVar));
        fwb M2 = jwb.M(i5);
        frameLayout.setBackground(K);
        jwb.j(frameLayout, K, M2, null, hvbVar);
        linearLayout.addView(frameLayout, j0f.t(80, 80, 1, 0, 16, 0, 16));
        ?? imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = 2131624031;
        } else {
            i2 = 78;
            i3 = 2131624030;
        }
        imageView.f(i3, i2, i2, null);
        imageView.d();
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            imageView.setScaleX(0.86f);
            imageView.setScaleY(0.86f);
        } else {
            imageView.setTranslationY(pl.M(2.0f));
        }
        frameLayout.addView((View) imageView, j0f.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = bjc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e = bj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e2 = bj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = ag6.a0(null, null, 2131750465, a10.i("@", str));
            String Q = ag6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                o2 = "";
            } else {
                o2 = wx6.o("(", e, ")");
            }
            str3 = ag6.a0(null, null, 2131750467, Q, e2, o2);
            f = wx6.p(kh7.s1(nic.t0).P2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            nd8 g = nd8.g();
            String a02 = ag6.a0(null, null, 2131750469, g.f("+" + str));
            String Q2 = ag6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                o = "";
            } else {
                o = wx6.o("(", e, ")");
            }
            String a03 = ag6.a0(null, null, 2131750470, Q2, e2, o);
            nd8 g2 = nd8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            tgVar = new tg(f, i, ly0Var, hvbVar);
        } else {
            tgVar = null;
        }
        SpannableStringBuilder P2 = pl.P2(str4, -1, 0, tgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        no2 no2Var = new no2(2131231962, 0);
        no2Var.d = false;
        no2Var.F = pl.M(13.0f);
        spannableString.setSpan(no2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder I2 = pl.I2(pl.U2(str3), spannableString, "TON");
        ya6 ya6Var = new ya6(activity, null);
        ya6Var.setTypeface(pl.o());
        ya6Var.setGravity(17);
        int i6 = lvb.j5;
        jwb.X(ya6Var, i6, hvbVar);
        jwb.G(ya6Var, lvb.o6, hvbVar);
        ya6Var.setTextSize(1, 16.0f);
        ya6Var.setText(P2);
        linearLayout.addView(ya6Var, j0f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = pl.M(28.0f);
        int M4 = pl.M(28.0f);
        int i7 = lvb.Ti;
        ShapeDrawable c0 = lvb.c0(M3, M4, lvb.v0(i7, hvbVar));
        fwb M5 = jwb.M(i7);
        frameLayout2.setBackground(c0);
        jwb.j(frameLayout2, c0, M5, null, hvbVar);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setRoundRadius(pl.M(28.0f));
        pc0 pc0Var = new pc0((hvb) null);
        pc0Var.k(tLObject);
        bf0Var.g(tLObject, pc0Var);
        frameLayout2.addView(bf0Var, j0f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        jwb.X(textView, i6, hvbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(ux3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, j0f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, j0f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        jwb.X(textView2, i6, hvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(I2);
        linearLayout.addView(textView2, j0f.t(-1, -2, 1, 32, 0, 32, 19));
        b61 b61Var = new b61(hvbVar, activity, true);
        b61Var.setRoundRadius(24);
        b61Var.i(ag6.M0(2131750466, null), false, true);
        b61Var.setOnClickListener(new ig3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(b61Var, j0f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (tgVar != null) {
            b61 b61Var2 = new b61(hvbVar, activity, true);
            b61Var2.setRoundRadius(24);
            b61Var2.e();
            if (i == 0) {
                i4 = 2131750468;
            } else {
                i4 = 2131750471;
            }
            b61Var2.i(ag6.M0(i4, null), false, true);
            b61Var2.setOnClickListener(new ig3(tgVar, ly0Var, (byte) 17));
            linearLayout.addView(b61Var2, j0f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        ly0Var.N = linearLayout;
        ly0Var.show();
    }
}
