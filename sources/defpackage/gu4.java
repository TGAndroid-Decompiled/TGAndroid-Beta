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
public abstract class gu4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, nvb nvbVar) {
        int i2;
        int i3;
        String str2;
        String y;
        String f;
        String str3;
        String str4;
        zg zgVar;
        int i4;
        String y2;
        qy0 qy0Var = new qy0(1, nvbVar, (Context) activity, false);
        qy0Var.H(svb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = ul.M(80.0f);
        int i5 = svb.Di;
        ShapeDrawable K = svb.K(M, svb.w0(i5, nvbVar));
        mwb M2 = qwb.M(i5);
        frameLayout.setBackground(K);
        qwb.j(frameLayout, K, M2, null, nvbVar);
        linearLayout.addView(frameLayout, n0f.t(80, 80, 1, 0, 16, 0, 16));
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
            imageView.setTranslationY(ul.M(2.0f));
        }
        frameLayout.addView((View) imageView, n0f.r(-1, -1, 17));
        if (tLObject instanceof TLRPC.User) {
            str2 = ijc.r((TLRPC.User) tLObject);
        } else if (!(tLObject instanceof TLRPC.Chat)) {
            str2 = "";
        } else {
            str2 = ((TLRPC.Chat) tLObject).title;
        }
        String e = gj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str5 = str2;
        String e2 = gj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = fg6.a0(null, null, 2131750466, f10.i("@", str));
            String Q = fg6.Q(tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                y2 = "";
            } else {
                y2 = xg4.y("(", e, ")");
            }
            str3 = fg6.a0(null, null, 2131750468, Q, e2, y2);
            f = ez6.o(qh7.s1(uic.t0).P2, "/", str, new StringBuilder());
            str4 = a0;
        } else if (i == 1) {
            ud8 g = ud8.g();
            String a02 = fg6.a0(null, null, 2131750470, g.f("+" + str));
            String Q2 = fg6.Q((long) tL_collectibleInfo.purchase_date);
            if (TextUtils.isEmpty(e)) {
                y = "";
            } else {
                y = xg4.y("(", e, ")");
            }
            String a03 = fg6.a0(null, null, 2131750471, Q2, e2, y);
            ud8 g2 = ud8.g();
            f = g2.f("+" + str);
            str3 = a03;
            str4 = a02;
        } else {
            return;
        }
        if (f != null) {
            zgVar = new zg(f, i, qy0Var, nvbVar);
        } else {
            zgVar = null;
        }
        SpannableStringBuilder P2 = ul.P2(str4, -1, 0, zgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        ro2 ro2Var = new ro2(2131231962, 0);
        ro2Var.d = false;
        ro2Var.F = ul.M(13.0f);
        spannableString.setSpan(ro2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder I2 = ul.I2(ul.U2(str3), spannableString, "TON");
        db6 db6Var = new db6(activity, null);
        db6Var.setTypeface(ul.o());
        db6Var.setGravity(17);
        int i6 = svb.j5;
        qwb.X(db6Var, i6, nvbVar);
        qwb.G(db6Var, svb.o6, nvbVar);
        db6Var.setTextSize(1, 16.0f);
        db6Var.setText(P2);
        linearLayout.addView(db6Var, n0f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = ul.M(28.0f);
        int M4 = ul.M(28.0f);
        int i7 = svb.Ri;
        ShapeDrawable c0 = svb.c0(M3, M4, svb.w0(i7, nvbVar));
        mwb M5 = qwb.M(i7);
        frameLayout2.setBackground(c0);
        qwb.j(frameLayout2, c0, M5, null, nvbVar);
        gf0 gf0Var = new gf0(activity);
        gf0Var.setRoundRadius(ul.M(28.0f));
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.k(tLObject);
        gf0Var.g(tLObject, uc0Var);
        frameLayout2.addView(gf0Var, n0f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        qwb.X(textView, i6, nvbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(yx3.m(str5, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, n0f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, n0f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        qwb.X(textView2, i6, nvbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(I2);
        linearLayout.addView(textView2, n0f.t(-1, -2, 1, 32, 0, 32, 19));
        g61 g61Var = new g61(nvbVar, activity, true);
        g61Var.setRoundRadius(24);
        g61Var.i(fg6.M0(2131750467, null), false, true);
        g61Var.setOnClickListener(new og3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(g61Var, n0f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (zgVar != null) {
            g61 g61Var2 = new g61(nvbVar, activity, true);
            g61Var2.setRoundRadius(24);
            g61Var2.e();
            if (i == 0) {
                i4 = 2131750469;
            } else {
                i4 = 2131750472;
            }
            g61Var2.i(fg6.M0(i4, null), false, true);
            g61Var2.setOnClickListener(new og3(zgVar, qy0Var, (byte) 17));
            linearLayout.addView(g61Var2, n0f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        qy0Var.N = linearLayout;
        qy0Var.show();
    }
}
