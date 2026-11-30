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
public abstract class ds4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, trb trbVar) {
        int i2;
        int i3;
        String str2;
        String o;
        String e;
        String str3;
        String str4;
        lg lgVar;
        int i4;
        String o2;
        nx0 nx0Var = new nx0(1, trbVar, (Context) activity, false);
        nx0Var.L(xrb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = hl.M(80.0f);
        int i5 = xrb.Fi;
        ShapeDrawable K = xrb.K(M, xrb.v0(i5, trbVar));
        rsb M2 = vsb.M(i5);
        frameLayout.setBackground(K);
        vsb.j(frameLayout, K, M2, null, trbVar);
        linearLayout.addView(frameLayout, rwe.t(80, 80, 1, 0, 16, 0, 16));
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
            imageView.setTranslationY(hl.M(2.0f));
        }
        frameLayout.addView((View) imageView, rwe.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = jfc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e2 = di0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e3 = di0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = xd6.a0(null, null, 2131750465, b00.i("@", str));
            String Q = xd6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e2)) {
                o2 = "";
            } else {
                o2 = uv6.o("(", e2, ")");
            }
            str3 = xd6.a0(null, null, 2131750467, Q, e3, o2);
            e = uv6.p(ef7.s1(wec.t0).N2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            ka8 f = ka8.f();
            String a02 = xd6.a0(null, null, 2131750469, f.e("+" + str));
            String Q2 = xd6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e2)) {
                o = "";
            } else {
                o = uv6.o("(", e2, ")");
            }
            String a03 = xd6.a0(null, null, 2131750470, Q2, e3, o);
            ka8 f2 = ka8.f();
            e = f2.e("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (e != null) {
            lgVar = new lg(e, i, nx0Var, trbVar);
        } else {
            lgVar = null;
        }
        SpannableStringBuilder O2 = hl.O2(str4, -1, 0, lgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        gn2 gn2Var = new gn2(2131231962, 0);
        gn2Var.d = false;
        gn2Var.F = hl.M(13.0f);
        spannableString.setSpan(gn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder H2 = hl.H2(hl.T2(str3), spannableString, "TON");
        v86 v86Var = new v86(activity, null);
        v86Var.setTypeface(hl.o());
        v86Var.setGravity(17);
        int i6 = xrb.j5;
        vsb.X(v86Var, i6, trbVar);
        vsb.G(v86Var, xrb.o6, trbVar);
        v86Var.setTextSize(1, 16.0f);
        v86Var.setText(O2);
        linearLayout.addView(v86Var, rwe.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = hl.M(28.0f);
        int M4 = hl.M(28.0f);
        int i7 = xrb.Ti;
        ShapeDrawable c0 = xrb.c0(M3, M4, xrb.v0(i7, trbVar));
        rsb M5 = vsb.M(i7);
        frameLayout2.setBackground(c0);
        vsb.j(frameLayout2, c0, M5, null, trbVar);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(hl.M(28.0f));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(tLObject);
        de0Var.g(tLObject, rb0Var);
        frameLayout2.addView(de0Var, rwe.e(28, 28, 51));
        TextView textView = new TextView(activity);
        vsb.X(textView, i6, trbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(bw3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, rwe.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, rwe.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        vsb.X(textView2, i6, trbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(H2);
        linearLayout.addView(textView2, rwe.t(-1, -2, 1, 32, 0, 32, 19));
        d51 d51Var = new d51(trbVar, activity, true);
        d51Var.setRoundRadius(24);
        d51Var.i(xd6.M0(2131750466, null), false, true);
        d51Var.setOnClickListener(new ve3(activity, tL_collectibleInfo, (byte) 15));
        linearLayout.addView(d51Var, rwe.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (lgVar != null) {
            d51 d51Var2 = new d51(trbVar, activity, true);
            d51Var2.setRoundRadius(24);
            d51Var2.e();
            if (i == 0) {
                i4 = 2131750468;
            } else {
                i4 = 2131750471;
            }
            d51Var2.i(xd6.M0(i4, null), false, true);
            d51Var2.setOnClickListener(new ve3(lgVar, nx0Var, (byte) 16));
            linearLayout.addView(d51Var2, rwe.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        nx0Var.O = linearLayout;
        nx0Var.show();
    }
}
