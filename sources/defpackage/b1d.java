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
public abstract class b1d {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, rtb rtbVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = wtb.G6;
        uub.s(imageView, i2, rtbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, sye.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, sye.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        np8.v(textView, 1, 15.0f);
        uub.X(textView, i2, rtbVar);
        textView.setText(str);
        TextView m = np8.m(linearLayout, textView, sye.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        uub.X(m, wtb.y6, rtbVar);
        m.setText(str2);
        linearLayout.addView(m, sye.o(-1, -2));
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
            return c.p("Grams", of6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749253);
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
            i = 2131232847;
        }
        mo2 mo2Var = new mo2(i, 2);
        mo2Var.d = z;
        mo2Var.c(ol.M(16.0f));
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView f(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231130);
        imageView.setColorFilter(-1);
        imageView.setBackground(wtb.L(ol.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout g(int i, rtb rtbVar, Context context) {
        LinearLayout j = cn9.j(context, 1);
        j.setPadding(ol.M(8.0f), 0, ol.M(8.0f), 0);
        j.addView(new eyc(110, context, false), sye.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        wt2.t(textView, 1, 24.0f);
        np8.x(textView, wtb.G6, rtbVar, null, i);
        j.addView(textView, sye.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void h(Context context, int i, rtb rtbVar, fvc fvcVar) {
        double d;
        CharSequence f2;
        ky0 h = cn9.h(1, rtbVar, context, false);
        TL_wallet.walletStakingInfo b2 = y65.c(i).b();
        if (b2 != null) {
            d = b2.apr;
        } else {
            d = 0.0d;
        }
        String b3 = b(d);
        LinearLayout g = g(2131742575, rtbVar, context);
        g.addView(a(context, 2131232502, of6.M0(2131742597, null), of6.a0(null, null, 2131742596, b3), rtbVar), sye.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        g.addView(a(context, 2131231831, of6.M0(2131742595, null), of6.M0(2131742594, null), rtbVar), sye.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        a61 i2 = ttb.i(24, rtbVar, context, true);
        if (fvcVar != null) {
            f2 = of6.M0(2131742598, null);
        } else {
            f2 = p0b.f2(of6.M0(2131743529, null));
        }
        i2.i(f2, false, true);
        i2.setOnClickListener(new znb(h, fvcVar, (byte) 24));
        g.addView(i2, sye.t(-1, 48, 55, 8, 24, 8, 12));
        h.N = g;
        h.show();
    }

    public static SpannableStringBuilder i(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        mo2 mo2Var = new mo2(2, new a1d(i, z));
        mo2Var.d = false;
        mo2Var.c(ol.M(18.0f));
        mo2Var.F = ol.M(23.67f);
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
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
