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
import org.telegram.ui.Wallet.c;
public abstract class vei {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, wue wueVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = ave.A6;
        bwe.s(imageView, i2, wueVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, g2i.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, g2i.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        qp8.w(textView, 1, 15.0f);
        bwe.X(textView, i2, wueVar);
        textView.setText(str);
        TextView l = dd8.l(linearLayout, textView, g2i.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        l.setTextSize(1, 14.0f);
        bwe.X(l, ave.s6, wueVar);
        l.setText(str2);
        linearLayout.addView(l, g2i.o(-1, -2));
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
            return c.r("Grams", rf6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749149);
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
            return c50.i("−", u);
        }
        if (z && i > 0) {
            return c50.i("+", u);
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
        fn2 fn2Var = new fn2(i, 2);
        fn2Var.d = z;
        fn2Var.c(pm.M(16.0f));
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView g(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231131);
        imageView.setColorFilter(-1);
        imageView.setBackground(ave.J(pm.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout h(int i, wue wueVar, Context context) {
        LinearLayout j = dd8.j(context, 1);
        j.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        j.addView(new b1g(110, context, false), g2i.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        os2.t(textView, 1, 24.0f);
        qp8.y(textView, ave.A6, wueVar, null, i);
        j.addView(textView, g2i.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void i(Context context, int i, wue wueVar, Runnable runnable) {
        CharSequence l2;
        sy0 g = dd8.g(1, wueVar, context, false);
        avd d = h85.e(i).d();
        LinearLayout h = h(2131742340, wueVar, context);
        if (d != null) {
            h.addView(a(context, 2131232513, rf6.M0(2131742365, null), rf6.a0(null, null, 2131742364, b(d.apr)), wueVar), g2i.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        }
        h.addView(a(context, 2131231837, rf6.M0(2131742363, null), rf6.M0(2131742362, null), wueVar), g2i.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        k61 i2 = loa.i(24, wueVar, context, true);
        if (runnable != null) {
            l2 = rf6.M0(2131742366, null);
        } else {
            l2 = zxa.l2(rf6.M0(2131743301, null));
        }
        i2.i(l2, false, true);
        i2.setOnClickListener(new kk9(g, runnable, (byte) 2));
        h.addView(i2, g2i.t(-1, 48, 55, 8, 24, 8, 12));
        g.Q = h;
        g.show();
    }

    public static SpannableStringBuilder j(int i, SpannableStringBuilder spannableStringBuilder, long j, boolean z, wue wueVar) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        CharSequence s = c.F(i).s(Math.abs(j), z);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append(s);
            spannableStringBuilder2.setSpan(new nq4(ave.t6, wueVar), length, spannableStringBuilder2.length(), 33);
        }
        return spannableStringBuilder2;
    }

    public static SpannableStringBuilder k(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        fn2 fn2Var = new fn2(2, new u3g(i, z));
        fn2Var.d = false;
        fn2Var.c(pm.M(18.0f));
        fn2Var.I = pm.M(23.67f);
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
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
