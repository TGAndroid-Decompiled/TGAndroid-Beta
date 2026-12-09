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
public abstract class lu4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, iwb iwbVar) {
        int i2;
        int i3;
        String str2;
        String y;
        String f;
        String str3;
        String str4;
        fh fhVar;
        int i4;
        String y2;
        vy0 vy0Var = new vy0(1, iwbVar, (Context) activity, false);
        vy0Var.I(nwb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i5 = nwb.Di;
        ShapeDrawable K = nwb.K(M, nwb.w0(i5, iwbVar));
        hxb M2 = lxb.M(i5);
        frameLayout.setBackground(K);
        lxb.j(frameLayout, K, M2, null, iwbVar);
        linearLayout.addView(frameLayout, k1f.t(80, 80, 1, 0, 16, 0, 16));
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
            imageView.setTranslationY(bm.M(2.0f));
        }
        frameLayout.addView((View) imageView, k1f.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = bkc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e = lj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e2 = lj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = kh6.a0(null, null, 2131750466, k10.i("@", str));
            String Q = kh6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                y2 = "";
            } else {
                y2 = bh4.y("(", e, ")");
            }
            str3 = kh6.a0(null, null, 2131750468, Q, e2, y2);
            f = j07.o(xi7.s1(njc.t0).P2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            ze8 g = ze8.g();
            String a02 = kh6.a0(null, null, 2131750470, g.f("+" + str));
            String Q2 = kh6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                y = "";
            } else {
                y = bh4.y("(", e, ")");
            }
            String a03 = kh6.a0(null, null, 2131750471, Q2, e2, y);
            ze8 g2 = ze8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            fhVar = new fh(f, i, vy0Var, iwbVar);
        } else {
            fhVar = null;
        }
        SpannableStringBuilder Q22 = bm.Q2(str4, -1, 0, fhVar, null);
        SpannableString spannableString = new SpannableString("TON");
        wo2 wo2Var = new wo2(2131231964, 0);
        wo2Var.d = false;
        wo2Var.F = bm.M(13.0f);
        spannableString.setSpan(wo2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder J2 = bm.J2(bm.V2(str3), spannableString, "TON");
        ic6 ic6Var = new ic6(activity, null);
        ic6Var.setTypeface(bm.o());
        ic6Var.setGravity(17);
        int i6 = nwb.j5;
        lxb.X(ic6Var, i6, iwbVar);
        lxb.G(ic6Var, nwb.o6, iwbVar);
        ic6Var.setTextSize(1, 16.0f);
        ic6Var.setText(Q22);
        linearLayout.addView(ic6Var, k1f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = bm.M(28.0f);
        int M4 = bm.M(28.0f);
        int i7 = nwb.Ri;
        ShapeDrawable c0 = nwb.c0(M3, M4, nwb.w0(i7, iwbVar));
        hxb M5 = lxb.M(i7);
        frameLayout2.setBackground(c0);
        lxb.j(frameLayout2, c0, M5, null, iwbVar);
        lf0 lf0Var = new lf0(activity);
        lf0Var.setRoundRadius(bm.M(28.0f));
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.k(tLObject);
        lf0Var.g(tLObject, zc0Var);
        frameLayout2.addView(lf0Var, k1f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        lxb.X(textView, i6, iwbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(dy3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, k1f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, k1f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        lxb.X(textView2, i6, iwbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(J2);
        linearLayout.addView(textView2, k1f.t(-1, -2, 1, 32, 0, 32, 19));
        l61 l61Var = new l61(iwbVar, activity, true);
        l61Var.setRoundRadius(24);
        l61Var.i(kh6.M0(2131750467, null), false, true);
        l61Var.setOnClickListener(new tg3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(l61Var, k1f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (fhVar != null) {
            l61 l61Var2 = new l61(iwbVar, activity, true);
            l61Var2.setRoundRadius(24);
            l61Var2.e();
            if (i == 0) {
                i4 = 2131750469;
            } else {
                i4 = 2131750472;
            }
            l61Var2.i(kh6.M0(i4, null), false, true);
            l61Var2.setOnClickListener(new tg3(fhVar, vy0Var, (byte) 17));
            linearLayout.addView(l61Var2, k1f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        vy0Var.N = linearLayout;
        vy0Var.show();
    }
}
