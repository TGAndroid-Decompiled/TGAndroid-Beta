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
public abstract class r2d {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, hvb hvbVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = lvb.G6;
        jwb.s(imageView, i2, hvbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, j0f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, j0f.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        xq8.v(textView, 1, 15.0f);
        jwb.X(textView, i2, hvbVar);
        textView.setText(str);
        TextView m = xq8.m(linearLayout, textView, j0f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        jwb.X(m, lvb.y6, hvbVar);
        m.setText(str2);
        linearLayout.addView(m, j0f.o(-1, -2));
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
            return c.p("Grams", ag6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749253);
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
            i = 2131231962;
        } else {
            i = 2131232851;
        }
        no2 no2Var = new no2(i, 2);
        no2Var.d = z;
        no2Var.c(pl.M(16.0f));
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView f(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231130);
        imageView.setColorFilter(-1);
        imageView.setBackground(lvb.L(pl.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout g(int i, hvb hvbVar, Context context) {
        LinearLayout i2 = io9.i(context, 1);
        i2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
        i2.addView(new vzc(110, context, false), j0f.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        zt2.s(textView, 1, 24.0f);
        xq8.x(textView, lvb.G6, hvbVar, null, i);
        i2.addView(textView, j0f.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return i2;
    }

    public static void h(Context context, int i, hvb hvbVar, wwc wwcVar) {
        double d;
        CharSequence f2;
        ly0 h = io9.h(1, hvbVar, context, false);
        TL_wallet.walletStakingInfo b2 = i75.c(i).b();
        if (b2 != null) {
            d = b2.apr;
        } else {
            d = 0.0d;
        }
        String b3 = b(d);
        LinearLayout g = g(2131742530, hvbVar, context);
        g.addView(a(context, 2131232506, ag6.M0(2131742552, null), ag6.a0(null, null, 2131742551, b3), hvbVar), j0f.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        g.addView(a(context, 2131231831, ag6.M0(2131742550, null), ag6.M0(2131742549, null), hvbVar), j0f.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        b61 i2 = wub.i(24, hvbVar, context, true);
        if (wwcVar != null) {
            f2 = ag6.M0(2131742553, null);
        } else {
            f2 = d2b.f2(ag6.M0(2131743484, null));
        }
        i2.i(f2, false, true);
        i2.setOnClickListener(new npb(h, wwcVar, (byte) 25));
        g.addView(i2, j0f.t(-1, 48, 55, 8, 24, 8, 12));
        h.N = g;
        h.show();
    }

    public static SpannableStringBuilder i(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        no2 no2Var = new no2(2, new q2d(i, z));
        no2Var.d = false;
        no2Var.c(pl.M(18.0f));
        no2Var.F = pl.M(23.67f);
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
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
