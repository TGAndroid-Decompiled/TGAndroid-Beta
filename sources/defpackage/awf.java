package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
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
public abstract class awf {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, ule uleVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = yle.A6;
        ane.s(imageView, i2, uleVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, euh.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, euh.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        nu8.w(textView, 1, 15.0f);
        ane.X(textView, i2, uleVar);
        textView.setText(str);
        TextView l = y69.l(linearLayout, textView, euh.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        l.setTextSize(1, 14.0f);
        ane.X(l, yle.s6, uleVar);
        l.setText(str2);
        linearLayout.addView(l, euh.o(-1, -2));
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
            return c.r("Grams", fj6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749149);
        }
        return c.y(j, false);
    }

    public static String d(long j) {
        if (b == null) {
            DecimalFormat decimalFormat = new DecimalFormat("#,##0.##", new DecimalFormatSymbols(Locale.US));
            b = decimalFormat;
            decimalFormat.setRoundingMode(RoundingMode.DOWN);
        }
        return b.format(BigDecimal.valueOf(j, 9));
    }

    public static String e(long j, boolean z) {
        String u;
        long abs = Math.abs(j);
        if (abs >= 10000000) {
            u = d(abs);
        } else {
            u = c.u(abs, false);
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i < 0) {
            return h50.i("−", u);
        }
        if (z && i > 0) {
            return h50.i("+", u);
        }
        return u;
    }

    public static SpannableStringBuilder f(String str, boolean z) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        if (z) {
            i = 2131231969;
        } else {
            i = 2131232859;
        }
        to2 to2Var = new to2(i, 2);
        to2Var.d = z;
        to2Var.c(nm.M(16.0f));
        spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView g(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231131);
        imageView.setColorFilter(-1);
        imageView.setBackground(yle.J(nm.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout h(int i, ule uleVar, Context context) {
        LinearLayout j = y69.j(context, 1);
        j.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        j.addView(new btf(110, context, false), euh.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        eu2.t(textView, 1, 24.0f);
        nu8.y(textView, yle.A6, uleVar, null, i);
        j.addView(textView, euh.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void i(Context context, int i, ule uleVar, Runnable runnable) {
        CharSequence k2;
        dz0 h = y69.h(1, uleVar, context, false);
        TL_wallet.walletStakingInfo d = bb5.e(i).d();
        LinearLayout h2 = h(2131742342, uleVar, context);
        if (d != null) {
            h2.addView(a(context, 2131232513, fj6.M0(2131742367, null), fj6.a0(null, null, 2131742366, b(d.apr)), uleVar), euh.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        }
        h2.addView(a(context, 2131231837, fj6.M0(2131742365, null), fj6.M0(2131742364, null), uleVar), euh.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        w61 h3 = mob.h(24, uleVar, context, true);
        if (runnable != null) {
            k2 = fj6.M0(2131742368, null);
        } else {
            k2 = v4b.k2(fj6.M0(2131743303, null));
        }
        h3.i(k2, false, true);
        h3.setOnClickListener(new aq9(h, runnable, (byte) 2));
        h2.addView(h3, euh.t(-1, 48, 55, 8, 24, 8, 12));
        h.Q = h2;
        h.show();
    }

    public static SpannableStringBuilder j(int i, SpannableStringBuilder spannableStringBuilder, long j, boolean z, ule uleVar) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        CharSequence s = c.F(i).s(Math.abs(j), z);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append(s);
            spannableStringBuilder2.setSpan(new bt4(yle.t6, uleVar), length, spannableStringBuilder2.length(), 33);
        }
        return spannableStringBuilder2;
    }

    public static SpannableStringBuilder k(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        to2 to2Var = new to2(2, new zvf(i, z));
        to2Var.d = false;
        to2Var.c(nm.M(18.0f));
        to2Var.I = nm.M(23.67f);
        spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static long l(double d, long j) {
        if (j <= 0 || d <= 0.0d || Double.isInfinite(d)) {
            return 0L;
        }
        return BigDecimal.valueOf(j).multiply(BigDecimal.valueOf(d)).setScale(0, RoundingMode.HALF_UP).longValue();
    }
}
