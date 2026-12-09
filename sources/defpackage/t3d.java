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
public abstract class t3d {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, iwb iwbVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = nwb.G6;
        lxb.s(imageView, i2, iwbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, k1f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, k1f.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        js8.v(textView, 1, 15.0f);
        lxb.X(textView, i2, iwbVar);
        textView.setText(str);
        TextView m = js8.m(linearLayout, textView, k1f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        lxb.X(m, nwb.y6, iwbVar);
        m.setText(str2);
        linearLayout.addView(m, k1f.o(-1, -2));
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
            return c.p("Grams", kh6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749245);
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
        wo2Var.c(bm.M(16.0f));
        spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView f(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231130);
        imageView.setColorFilter(-1);
        imageView.setBackground(nwb.L(bm.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout g(int i, iwb iwbVar, Context context) {
        LinearLayout j = op9.j(context, 1);
        j.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        j.addView(new v0d(110, context, false), k1f.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        lu2.s(textView, 1, 24.0f);
        js8.x(textView, nwb.G6, iwbVar, null, i);
        j.addView(textView, k1f.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return j;
    }

    public static void h(Context context, int i, iwb iwbVar, wxc wxcVar) {
        double d;
        CharSequence f2;
        vy0 h = op9.h(1, iwbVar, context, false);
        TL_wallet.walletStakingInfo b2 = t85.c(i).b();
        if (b2 != null) {
            d = b2.apr;
        } else {
            d = 0.0d;
        }
        String b3 = b(d);
        LinearLayout g = g(2131742522, iwbVar, context);
        g.addView(a(context, 2131232508, kh6.M0(2131742544, null), kh6.a0(null, null, 2131742543, b3), iwbVar), k1f.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        g.addView(a(context, 2131231832, kh6.M0(2131742542, null), kh6.M0(2131742541, null), iwbVar), k1f.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        l61 i2 = kwb.i(24, iwbVar, context, true);
        if (wxcVar != null) {
            f2 = kh6.M0(2131742545, null);
        } else {
            f2 = h3b.f2(kh6.M0(2131743476, null));
        }
        i2.i(f2, false, true);
        i2.setOnClickListener(new ahb(h, wxcVar, (byte) 27));
        g.addView(i2, k1f.t(-1, 48, 55, 8, 24, 8, 12));
        h.N = g;
        h.show();
    }

    public static SpannableStringBuilder i(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        wo2 wo2Var = new wo2(2, new s3d(i, z));
        wo2Var.d = false;
        wo2Var.c(bm.M(18.0f));
        wo2Var.F = bm.M(23.67f);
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
