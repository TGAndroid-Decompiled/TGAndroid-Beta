package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Random;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class qp8 {
    public static final int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 128, 129, 130, 131, 132, 133, 134, 135, 136, 137, 138};

    public static void A(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static boolean B(Object obj) {
        if (obj != null) {
            return true;
        }
        return false;
    }

    public static int C(float f, int i, int i2) {
        return i2 - (pm.M(f) + i);
    }

    public static int D(gm5 gm5Var, float f, int i) {
        gm5Var.getClass();
        return pm.M(f) + i;
    }

    public static int E(float f, int i, int i2) {
        return (i - pm.M(f)) / i2;
    }

    public static int F(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static int[] G(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static int a(ix ixVar) {
        int boundLeft = ixVar.getBoundLeft();
        int boundRight = ixVar.getBoundRight();
        if (boundLeft >= 0 && boundRight >= 0 && boundRight >= boundLeft) {
            return boundRight - boundLeft;
        }
        return -1;
    }

    public static Integer b(int i) {
        if (i == 0) {
            return null;
        }
        return Integer.valueOf(i - 1);
    }

    public static boolean c(int i, int i2) {
        if (i != 0) {
            if (i == i2) {
                return true;
            }
            return false;
        }
        throw null;
    }

    public static double d(double d, double d2, double d3) {
        return (Math.cos(d) * d2) + d3;
    }

    public static float e(TextView textView, TextPaint textPaint) {
        return textPaint.measureText(textView.getText().toString());
    }

    public static float f(Random random, float f, float f2) {
        return (random.nextFloat() * f) + f2;
    }

    public static int g(float f, int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(i - pm.M(f), i2);
    }

    public static int h(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static int i(gm5 gm5Var, float f, int i) {
        gm5Var.getClass();
        return i - pm.M(f);
    }

    public static sy0 j(Activity activity, boolean z, int i, wue wueVar) {
        sy0 sy0Var = new sy0(i, wueVar, activity, z);
        sy0Var.D();
        return sy0Var;
    }

    public static qs2 k(int i, int i2, int i3, oh2 oh2Var, String str) {
        ps2 b = os2.b();
        b.b = str;
        b.w(i);
        b.x(i2, i3);
        return b.v(oh2Var);
    }

    public static qs2 l(String str, String str2, int i, oh2 oh2Var) {
        ps2 b = os2.b();
        b.b = str;
        b.c = str2;
        b.w(i);
        return b.v(oh2Var);
    }

    public static TextView m(FrameLayout frameLayout, TextView textView, FrameLayout.LayoutParams layoutParams, Context context) {
        frameLayout.addView(textView, layoutParams);
        return new TextView(context);
    }

    public static String n(long j, String str, String str2) {
        return str + j + str2;
    }

    public static StringBuilder o(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder p(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void q(int i, String str, String str2) {
        log.g(str2, str + i);
    }

    public static void r(long j, StringBuilder sb) {
        sb.append(j);
        qe4.b(sb.toString());
    }

    public static void s(cn0 cn0Var, float f, float f2) {
        cn0Var.s(f);
        cn0Var.r(pm.M(f2));
    }

    public static void t(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void u(ViewPropertyAnimator viewPropertyAnimator, t43 t43Var, long j) {
        viewPropertyAnimator.setInterpolator(t43Var).setDuration(j).start();
    }

    public static void v(FrameLayout frameLayout, wue wueVar, jxb jxbVar, boolean z) {
        new j41(frameLayout, wueVar).f0(jxbVar, z);
    }

    public static void w(TextView textView, int i, float f) {
        textView.setTypeface(pm.o());
        textView.setTextSize(i, f);
    }

    public static void x(TextView textView, int i, float f, int i2, int i3) {
        textView.setTextSize(i, f);
        textView.setLines(i2);
        textView.setMaxLines(i3);
    }

    public static void y(TextView textView, int i, wue wueVar, String str, int i2) {
        bwe.X(textView, i, wueVar);
        textView.setText(rf6.M0(i2, str));
    }

    public static void z(String str, int i, AlertDialog$Builder alertDialog$Builder, te teVar) {
        alertDialog$Builder.g(rf6.M0(i, str), teVar);
        alertDialog$Builder.o();
    }
}
