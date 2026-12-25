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
public abstract class dhd {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, z6c z6cVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = d7c.A6;
        f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, eff.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, eff.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        k09.w(textView, 1, 15.0f);
        f8c.X(textView, i2, z6cVar);
        textView.setText(str);
        TextView l = hd9.l(linearLayout, textView, eff.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        l.setTextSize(1, 14.0f);
        f8c.X(l, d7c.s6, z6cVar);
        l.setText(str2);
        linearLayout.addView(l, eff.o(-1, -2));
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
            return c.r("Grams", uo6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749149);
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
            return y50.i("−", u);
        }
        if (z && i > 0) {
            return y50.i("+", u);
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
        nr2 nr2Var = new nr2(i, 2);
        nr2Var.d = z;
        nr2Var.c(cn.M(16.0f));
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView g(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231131);
        imageView.setColorFilter(-1);
        imageView.setBackground(d7c.J(cn.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout h(int i, z6c z6cVar, Context context) {
        LinearLayout j = hd9.j(context, 1);
        j.setPadding(cn.M(8.0f), 0, cn.M(8.0f), 0);
        j.addView(new ded(110, context, false), eff.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        yw2.t(textView, 1, 24.0f);
        k09.y(textView, d7c.A6, z6cVar, null, i);
        j.addView(textView, eff.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void i(Context context, int i, z6c z6cVar, Runnable runnable) {
        CharSequence k2;
        h01 h = hd9.h(1, z6cVar, context, false);
        TL_wallet.walletStakingInfo d = hf5.e(i).d();
        LinearLayout h2 = h(2131742377, z6cVar, context);
        if (d != null) {
            h2.addView(a(context, 2131232513, uo6.M0(2131742402, null), uo6.a0(null, null, 2131742401, b(d.apr)), z6cVar), eff.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        }
        h2.addView(a(context, 2131231837, uo6.M0(2131742400, null), uo6.M0(2131742399, null), z6cVar), eff.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        d81 g = bxb.g(24, z6cVar, context, true);
        if (runnable != null) {
            k2 = uo6.M0(2131742403, null);
        } else {
            k2 = ndb.k2(uo6.M0(2131743337, null));
        }
        g.i(k2, false, true);
        g.setOnClickListener(new tw9(h, runnable, (byte) 2));
        h2.addView(g, eff.t(-1, 48, 55, 8, 24, 8, 12));
        h.Q = h2;
        h.show();
    }

    public static SpannableStringBuilder j(int i, SpannableStringBuilder spannableStringBuilder, long j, boolean z, z6c z6cVar) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        CharSequence s = c.F(i).s(Math.abs(j), z);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder2.length();
            spannableStringBuilder2.append((CharSequence) " ≈").append(s);
            spannableStringBuilder2.setSpan(new dx4(d7c.t6, z6cVar), length, spannableStringBuilder2.length(), 33);
        }
        return spannableStringBuilder2;
    }

    public static SpannableStringBuilder k(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        nr2 nr2Var = new nr2(2, new chd(i, z));
        nr2Var.d = false;
        nr2Var.c(cn.M(18.0f));
        nr2Var.I = cn.M(23.67f);
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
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
