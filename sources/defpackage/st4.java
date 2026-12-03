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
public abstract class st4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, rtb rtbVar) {
        int i2;
        int i3;
        String str2;
        String y;
        String f;
        String str3;
        String str4;
        sg sgVar;
        int i4;
        String y2;
        ky0 ky0Var = new ky0(1, rtbVar, (Context) activity, false);
        ky0Var.I(wtb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = ol.M(80.0f);
        int i5 = wtb.Fi;
        ShapeDrawable K = wtb.K(M, wtb.v0(i5, rtbVar));
        qub M2 = uub.M(i5);
        frameLayout.setBackground(K);
        uub.j(frameLayout, K, M2, null, rtbVar);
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
            imageView.setTranslationY(ol.M(2.0f));
        }
        frameLayout.addView((View) imageView, sye.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = lhc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e = aj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e2 = aj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = of6.a0(null, null, 2131750465, z00.i("@", str));
            String Q = of6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                y2 = "";
            } else {
                y2 = ig4.y("(", e, ")");
            }
            str3 = of6.a0(null, null, 2131750467, Q, e2, y2);
            f = my6.o(yg7.s1(xgc.t0).N2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            ec8 g = ec8.g();
            String a02 = of6.a0(null, null, 2131750469, g.f("+" + str));
            String Q2 = of6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                y = "";
            } else {
                y = ig4.y("(", e, ")");
            }
            String a03 = of6.a0(null, null, 2131750470, Q2, e2, y);
            ec8 g2 = ec8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            sgVar = new sg(f, i, ky0Var, rtbVar);
        } else {
            sgVar = null;
        }
        SpannableStringBuilder O2 = ol.O2(str4, -1, 0, sgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        mo2 mo2Var = new mo2(2131231962, 0);
        mo2Var.d = false;
        mo2Var.F = ol.M(13.0f);
        spannableString.setSpan(mo2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder H2 = ol.H2(ol.T2(str3), spannableString, "TON");
        ma6 ma6Var = new ma6(activity, null);
        ma6Var.setTypeface(ol.o());
        ma6Var.setGravity(17);
        int i6 = wtb.j5;
        uub.X(ma6Var, i6, rtbVar);
        uub.G(ma6Var, wtb.o6, rtbVar);
        ma6Var.setTextSize(1, 16.0f);
        ma6Var.setText(O2);
        linearLayout.addView(ma6Var, sye.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = ol.M(28.0f);
        int M4 = ol.M(28.0f);
        int i7 = wtb.Ti;
        ShapeDrawable c0 = wtb.c0(M3, M4, wtb.v0(i7, rtbVar));
        qub M5 = uub.M(i7);
        frameLayout2.setBackground(c0);
        uub.j(frameLayout2, c0, M5, null, rtbVar);
        af0 af0Var = new af0(activity);
        af0Var.setRoundRadius(ol.M(28.0f));
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.k(tLObject);
        af0Var.g(tLObject, oc0Var);
        frameLayout2.addView(af0Var, sye.e(28, 28, 51));
        TextView textView = new TextView(activity);
        uub.X(textView, i6, rtbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(sx3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, sye.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, sye.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        uub.X(textView2, i6, rtbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(H2);
        linearLayout.addView(textView2, sye.t(-1, -2, 1, 32, 0, 32, 19));
        a61 a61Var = new a61(rtbVar, activity, true);
        a61Var.setRoundRadius(24);
        a61Var.i(of6.M0(2131750466, null), false, true);
        a61Var.setOnClickListener(new ig3(activity, tL_collectibleInfo, (byte) 15));
        linearLayout.addView(a61Var, sye.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (sgVar != null) {
            a61 a61Var2 = new a61(rtbVar, activity, true);
            a61Var2.setRoundRadius(24);
            a61Var2.e();
            if (i == 0) {
                i4 = 2131750468;
            } else {
                i4 = 2131750471;
            }
            a61Var2.i(of6.M0(i4, null), false, true);
            a61Var2.setOnClickListener(new ig3(sgVar, ky0Var, (byte) 16));
            linearLayout.addView(a61Var2, sye.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        ky0Var.N = linearLayout;
        ky0Var.show();
    }
}
