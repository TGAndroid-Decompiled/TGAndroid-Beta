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
public abstract class dzc {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, trb trbVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = xrb.G6;
        vsb.s(imageView, i2, trbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, rwe.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, rwe.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        tn8.v(textView, 1, 15.0f);
        vsb.X(textView, i2, trbVar);
        textView.setText(str);
        TextView m = tn8.m(linearLayout, textView, rwe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        vsb.X(m, xrb.y6, trbVar);
        m.setText(str2);
        linearLayout.addView(m, rwe.o(-1, -2));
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
            return c.p("Grams", xd6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749253);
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
            i = 2131232846;
        }
        gn2 gn2Var = new gn2(i, 2);
        gn2Var.d = z;
        gn2Var.c(hl.M(16.0f));
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView f(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231130);
        imageView.setColorFilter(-1);
        imageView.setBackground(xrb.L(hl.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout g(int i, trb trbVar, Context context) {
        LinearLayout i2 = jl9.i(context, 1);
        i2.setPadding(hl.M(8.0f), 0, hl.M(8.0f), 0);
        i2.addView(new ewc(110, context, false), rwe.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        ls2.s(textView, 1, 24.0f);
        tn8.x(textView, xrb.G6, trbVar, null, i);
        i2.addView(textView, rwe.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return i2;
    }

    public static void h(Context context, int i, trb trbVar, gtc gtcVar) {
        double d;
        int i2;
        nx0 h = jl9.h(1, trbVar, context, false);
        TL_wallet.walletStakingInfo b2 = h55.c(i).b();
        if (b2 != null) {
            d = b2.apr;
        } else {
            d = 0.0d;
        }
        String b3 = b(d);
        LinearLayout g = g(2131742581, trbVar, context);
        g.addView(a(context, 2131232501, xd6.M0(2131742603, null), xd6.a0(null, null, 2131742602, b3), trbVar), rwe.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        g.addView(a(context, 2131231831, xd6.M0(2131742601, null), xd6.M0(2131742600, null), trbVar), rwe.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        d51 i3 = irb.i(24, trbVar, context, true);
        if (gtcVar != null) {
            i2 = 2131742604;
        } else {
            i2 = 2131743535;
        }
        i3.i(xd6.M0(i2, null), false, true);
        i3.setOnClickListener(new anb(h, gtcVar, (byte) 23));
        g.addView(i3, rwe.t(-1, 48, 55, 8, 24, 8, 12));
        h.O = g;
        h.show();
    }

    public static SpannableStringBuilder i(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S  ");
        gn2 gn2Var = new gn2(2, new czc(i, z));
        gn2Var.d = false;
        gn2Var.c(hl.M(20.0f));
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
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
