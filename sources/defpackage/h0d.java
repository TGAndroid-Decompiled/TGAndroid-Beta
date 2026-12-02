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
public abstract class h0d {
    public static DecimalFormat a;
    public static DecimalFormat b;

    public static FrameLayout a(Context context, int i, String str, String str2, atb atbVar) {
        FrameLayout frameLayout = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(i);
        int i2 = etb.G6;
        cub.s(imageView, i2, atbVar, PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, vxe.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, vxe.d(-1, -2.0f, 55, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        zo8.v(textView, 1, 15.0f);
        cub.X(textView, i2, atbVar);
        textView.setText(str);
        TextView m = zo8.m(linearLayout, textView, vxe.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        m.setTextSize(1, 14.0f);
        cub.X(m, etb.y6, atbVar);
        m.setText(str2);
        linearLayout.addView(m, vxe.o(-1, -2));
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
            return c.p("Grams", ue6.E(BigDecimal.valueOf(j, 9).setScale(0, RoundingMode.HALF_UP).longValue(), ','), 2131749253);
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
        zn2 zn2Var = new zn2(i, 2);
        zn2Var.d = z;
        zn2Var.c(gl.M(16.0f));
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) str);
        return spannableStringBuilder;
    }

    public static ImageView f(Context context, int i) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231130);
        imageView.setColorFilter(-1);
        imageView.setBackground(etb.L(gl.M(i), -11154873, -14175180));
        return imageView;
    }

    public static LinearLayout g(int i, atb atbVar, Context context) {
        LinearLayout i2 = nm9.i(context, 1);
        i2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        i2.addView(new jxc(110, context, false), vxe.t(110, 110, 1, 0, 16, 0, 8));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        et2.s(textView, 1, 24.0f);
        zo8.x(textView, etb.G6, atbVar, null, i);
        i2.addView(textView, vxe.k(8.0f, 0.0f, 8.0f, 24.0f, -1, -2));
        return i2;
    }

    public static void h(Context context, int i, atb atbVar, luc lucVar) {
        double d;
        CharSequence f2;
        yx0 h = nm9.h(1, atbVar, context, false);
        TL_wallet.walletStakingInfo b2 = e65.c(i).b();
        if (b2 != null) {
            d = b2.apr;
        } else {
            d = 0.0d;
        }
        String b3 = b(d);
        LinearLayout g = g(2131742576, atbVar, context);
        g.addView(a(context, 2131232502, ue6.M0(2131742598, null), ue6.a0(null, null, 2131742597, b3), atbVar), vxe.k(16.0f, 0.0f, 16.0f, 18.0f, -1, -2));
        g.addView(a(context, 2131231831, ue6.M0(2131742596, null), ue6.M0(2131742595, null), atbVar), vxe.k(16.0f, 0.0f, 16.0f, 8.0f, -1, -2));
        o51 i2 = psb.i(24, atbVar, context, true);
        if (lucVar != null) {
            f2 = ue6.M0(2131742599, null);
        } else {
            f2 = xza.f2(ue6.M0(2131743530, null));
        }
        i2.i(f2, false, true);
        i2.setOnClickListener(new hnb(h, lucVar, (byte) 24));
        g.addView(i2, vxe.t(-1, 48, 55, 8, 24, 8, 12));
        h.N = g;
        h.show();
    }

    public static SpannableStringBuilder i(int i, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("S");
        zn2 zn2Var = new zn2(2, new g0d(i, z));
        zn2Var.d = false;
        zn2Var.c(gl.M(18.0f));
        zn2Var.F = gl.M(23.67f);
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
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
