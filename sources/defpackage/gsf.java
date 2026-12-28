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
public abstract class gsf {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, wie wieVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = aje.A6;
        cke.s(imageView, i2, wieVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, nqh.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, nqh.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        vs8.w(textView, 1, 15.0f);
        cke.X(textView, i2, wieVar);
        textView.setText(str);
        TextView l = g59.l(linearLayout, textView, nqh.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        l.setTextSize(1, 14.0f);
        cke.X(l, aje.s6, wieVar);
        l.setText(str2);
        linearLayout.addView(l, nqh.o(-1, -2));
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
            return c.r("Grams", ki6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749149);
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
        so2 so2Var = new so2(i, 2);
        so2Var.d = z;
        so2Var.c(nm.M(16.0f));
        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView g(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231131);
        imageView.setColorFilter(-1);
        imageView.setBackground(aje.J(nm.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout h(int i, wie wieVar, Context context) {
        LinearLayout j = g59.j(context, 1);
        j.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
        j.addView(new hpf(110, context, false), nqh.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        du2.t(textView, 1, 24.0f);
        vs8.y(textView, aje.A6, wieVar, null, i);
        j.addView(textView, nqh.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void i(Context context, int i, wie wieVar, Runnable runnable) {
        CharSequence k2;
        dz0 h = g59.h(1, wieVar, context, false);
        TL_wallet.walletStakingInfo d = za5.e(i).d();
        LinearLayout h2 = h(2131742377, wieVar, context);
        if (d != null) {
            h2.addView(a(context, 2131232513, ki6.M0(2131742402, null), ki6.a0(null, null, 2131742401, b(d.apr)), wieVar), nqh.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        }
        h2.addView(a(context, 2131231837, ki6.M0(2131742400, null), ki6.M0(2131742399, null), wieVar), nqh.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        v61 h3 = emb.h(24, wieVar, context, true);
        if (runnable != null) {
            k2 = ki6.M0(2131742403, null);
        } else {
            k2 = c3b.k2(ki6.M0(2131743337, null));
        }
        h3.i(k2, false, true);
        h3.setOnClickListener(new ho9(h, runnable, (byte) 2));
        h2.addView(h3, nqh.t(-1, 48, 55, 8, 24, 8, 12));
        h.Q = h2;
        h.show();
    }

    public static SpannableStringBuilder j(int i, SpannableStringBuilder spannableStringBuilder, long j, boolean z, wie wieVar) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        CharSequence s = c.F(i).s(Math.abs(j), z);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append(s);
            spannableStringBuilder2.setSpan(new at4(aje.t6, wieVar), length, spannableStringBuilder2.length(), 33);
        }
        return spannableStringBuilder2;
    }

    public static SpannableStringBuilder k(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        so2 so2Var = new so2(2, new fsf(i, z));
        so2Var.d = false;
        so2Var.c(nm.M(18.0f));
        so2Var.I = nm.M(23.67f);
        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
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
