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
public abstract class ut4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, stb stbVar) {
        int i2;
        int i3;
        String str2;
        String x;
        String f;
        String str3;
        String str4;
        tg tgVar;
        int i4;
        String x2;
        ly0 ly0Var = new ly0(1, stbVar, (Context) activity, false);
        ly0Var.I(wtb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pl.M(80.0f);
        int i5 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i5, stbVar));
        qub M2 = uub.M(i5);
        frameLayout.setBackground(K);
        uub.j(frameLayout, K, M2, null, stbVar);
        linearLayout.addView(frameLayout, sye.t(80, 80, 1, 0, 16, 0, 16));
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
        frameLayout.addView((View) imageView, sye.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = mhc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e = bj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e2 = bj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = qf6.a0(null, null, 2131750465, a10.i("@", str));
            String Q = qf6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                x2 = "";
            } else {
                x2 = en4.x("(", e, ")");
            }
            str3 = qf6.a0(null, null, 2131750467, Q, e2, x2);
            f = x07.o(ah7.s1(ygc.t0).P2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            fc8 g = fc8.g();
            String a02 = qf6.a0(null, null, 2131750469, g.f("+" + str));
            String Q2 = qf6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                x = "";
            } else {
                x = en4.x("(", e, ")");
            }
            String a03 = qf6.a0(null, null, 2131750470, Q2, e2, x);
            fc8 g2 = fc8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            tgVar = new tg(f, i, ly0Var, stbVar);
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
        oa6 oa6Var = new oa6(activity, null);
        oa6Var.setTypeface(pl.o());
        oa6Var.setGravity(17);
        int i6 = wtb.j5;
        uub.X(oa6Var, i6, stbVar);
        uub.G(oa6Var, wtb.o6, stbVar);
        oa6Var.setTextSize(1, 16.0f);
        oa6Var.setText(P2);
        linearLayout.addView(oa6Var, sye.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = pl.M(28.0f);
        int M4 = pl.M(28.0f);
        int i7 = wtb.Ti;
        ShapeDrawable c0 = wtb.c0(M3, M4, wtb.v0(i7, stbVar));
        qub M5 = uub.M(i7);
        frameLayout2.setBackground(c0);
        uub.j(frameLayout2, c0, M5, null, stbVar);
        bf0 bf0Var = new bf0(activity);
        bf0Var.setRoundRadius(pl.M(28.0f));
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.k(tLObject);
        bf0Var.g(tLObject, pc0Var);
        frameLayout2.addView(bf0Var, sye.e(28, 28, 51));
        TextView textView = new TextView(activity);
        uub.X(textView, i6, stbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(tx3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, sye.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, sye.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        uub.X(textView2, i6, stbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(I2);
        linearLayout.addView(textView2, sye.t(-1, -2, 1, 32, 0, 32, 19));
        b61 b61Var = new b61(stbVar, activity, true);
        b61Var.setRoundRadius(24);
        b61Var.i(qf6.M0(2131750466, null), false, true);
        b61Var.setOnClickListener(new jg3(activity, tL_collectibleInfo, (byte) 15));
        linearLayout.addView(b61Var, sye.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (tgVar != null) {
            b61 b61Var2 = new b61(stbVar, activity, true);
            b61Var2.setRoundRadius(24);
            b61Var2.e();
            if (i == 0) {
                i4 = 2131750468;
            } else {
                i4 = 2131750471;
            }
            b61Var2.i(qf6.M0(i4, null), false, true);
            b61Var2.setOnClickListener(new jg3(tgVar, ly0Var, (byte) 16));
            linearLayout.addView(b61Var2, sye.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        ly0Var.N = linearLayout;
        ly0Var.show();
    }
}
