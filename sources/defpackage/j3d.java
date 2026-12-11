package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public abstract class j3d {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, ewb ewbVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = jwb.G6;
        hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, b1f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, b1f.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        zr8.v(textView, 1, 15.0f);
        hxb.X(textView, i2, ewbVar);
        textView.setText(str);
        TextView m = zr8.m(linearLayout, textView, b1f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        hxb.X(m, jwb.y6, ewbVar);
        m.setText(str2);
        linearLayout.addView(m, b1f.o(-1, -2));
        return frameLayout;
    }

    public static String b(double d) {
        if (a == null) {
            DecimalFormat decimalFormat = new DecimalFormat("0.#", new DecimalFormatSymbols(Locale.US));
            a = decimalFormat;
            decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        }
        return a.format(Math.max(0.0d, d) * 100.0d) + "%";
    }

    public static SpannableStringBuilder c(long j) {
        if (j >= 1000000000) {
            return c.p("Grams", jh6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749237);
        }
        return c.w(j, false);
    }

    public static String d(long j) {
        if (b == null) {
            DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
            b = decimalFormat;
            decimalFormat.setRoundingMode(RoundingMode.DOWN);
        }
        return b.format(BigDecimal.valueOf(j, 9));
    }

    public static SpannableStringBuilder e(String str, boolean z) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        if (z) {
            i = 2131231964;
        } else {
            i = 2131232854;
        }
        wo2 wo2Var = new wo2(i, 2);
        wo2Var.d = z;
        wo2Var.c(am.M(16.0f));
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView f(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231130);
        imageView.setColorFilter(-1);
        imageView.setBackground(jwb.L(am.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout g(int i, ewb ewbVar, Context context) {
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
        j.addView(new m0d(110, context, false), b1f.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        ku2.s(textView, 1, 24.0f);
        zr8.x(textView, jwb.G6, ewbVar, null, i);
        j.addView(textView, b1f.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void h(Context context, int i, ewb ewbVar, Runnable runnable) {
        double d;
        CharSequence h2;
        vy0 h = gp9.h(1, ewbVar, context, false);
        TL_wallet.walletStakingInfo b2 = s85.c(i).b();
        if (b2 != null) {
            d = b2.apr;
        } else {
            d = 0.0d;
        }
        String b3 = b(d);
        LinearLayout g = g(2131742508, ewbVar, context);
        g.addView(a(context, 2131232508, jh6.M0(2131742530, null), jh6.a0(null, null, 2131742529, b3), ewbVar), b1f.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        g.addView(a(context, 2131231832, jh6.M0(2131742528, null), jh6.M0(2131742527, null), ewbVar), b1f.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        l61 i2 = gwb.i(24, ewbVar, context, true);
        if (runnable != null) {
            h2 = jh6.M0(2131742531, null);
        } else {
            h2 = d3b.h2(jh6.M0(2131743462, null));
        }
        i2.i(h2, false, true);
        i2.setOnClickListener(new tn9(h, runnable, (byte) 2));
        g.addView(i2, b1f.t(-1, 48, 55, 8, 24, 8, 12));
        h.N = g;
        h.show();
    }

    public static SpannableStringBuilder i(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        wo2 wo2Var = new wo2(2, new i3d(i, z));
        wo2Var.d = false;
        wo2Var.c(am.M(18.0f));
        wo2Var.F = am.M(23.67f);
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static long j(double d, long j) {
        if (j <= 0 || d <= 0.0d || Double.isInfinite(d)) {
            return 0L;
        }
        return BigDecimal.valueOf(j).multiply(BigDecimal.valueOf(d)).setScale(0, RoundingMode.HALF_UP).longValue();
    }
}
