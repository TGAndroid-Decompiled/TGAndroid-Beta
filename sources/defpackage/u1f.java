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
public abstract class u1f {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, krd krdVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = ord.A6;
        qsd.s(imageView, i2, krdVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, tzg.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, tzg.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        g19.w(textView, 1, 15.0f);
        qsd.X(textView, i2, krdVar);
        textView.setText(str);
        TextView l = de9.l(linearLayout, textView, tzg.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        l.setTextSize(1, 14.0f);
        qsd.X(l, ord.s6, krdVar);
        l.setText(str2);
        linearLayout.addView(l, tzg.o(-1, -2));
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
            return c.r("Grams", qo6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749149);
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
            return w50.i("−", u);
        }
        if (z && i > 0) {
            return w50.i("+", u);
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
        hr2 hr2Var = new hr2(i, 2);
        hr2Var.d = z;
        hr2Var.c(an.M(16.0f));
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView g(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231131);
        imageView.setColorFilter(-1);
        imageView.setBackground(ord.J(an.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout h(int i, krd krdVar, Context context) {
        LinearLayout j = de9.j(context, 1);
        j.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        j.addView(new vye(110, context, false), tzg.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        sw2.t(textView, 1, 24.0f);
        g19.y(textView, ord.A6, krdVar, null, i);
        j.addView(textView, tzg.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void i(Context context, int i, krd krdVar, Runnable runnable) {
        CharSequence k2;
        d01 h = de9.h(1, krdVar, context, false);
        TL_wallet.walletStakingInfo d = df5.e(i).d();
        LinearLayout h2 = h(2131742377, krdVar, context);
        if (d != null) {
            h2.addView(a(context, 2131232513, qo6.M0(2131742402, null), qo6.a0(null, null, 2131742401, b(d.apr)), krdVar), tzg.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        }
        h2.addView(a(context, 2131231837, qo6.M0(2131742400, null), qo6.M0(2131742399, null), krdVar), tzg.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        z71 g = ayb.g(24, krdVar, context, true);
        if (runnable != null) {
            k2 = qo6.M0(2131742403, null);
        } else {
            k2 = geb.k2(qo6.M0(2131743337, null));
        }
        g.i(k2, false, true);
        g.setOnClickListener(new mx9(h, runnable, (byte) 2));
        h2.addView(g, tzg.t(-1, 48, 55, 8, 24, 8, 12));
        h.Q = h2;
        h.show();
    }

    public static SpannableStringBuilder j(int i, SpannableStringBuilder spannableStringBuilder, long j, boolean z, krd krdVar) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        CharSequence s = c.F(i).s(Math.abs(j), z);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append(s);
            spannableStringBuilder2.setSpan(new zw4(ord.t6, krdVar), length, spannableStringBuilder2.length(), 33);
        }
        return spannableStringBuilder2;
    }

    public static SpannableStringBuilder k(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        hr2 hr2Var = new hr2(2, new t1f(i, z));
        hr2Var.d = false;
        hr2Var.c(an.M(18.0f));
        hr2Var.I = an.M(23.67f);
        spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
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
