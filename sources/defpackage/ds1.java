package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public abstract class ds1 {
    public static boolean a(fi7 fi7Var) {
        if (fi7Var != null && fi7.E0(fi7Var.k) == 1271266957) {
            return true;
        }
        return false;
    }

    public static sw2 b() {
        return new uw2();
    }

    public static vw2 c() {
        ?? uw2Var = new uw2();
        uw2Var.e = -1.7976931348623157E308d;
        uw2Var.f = Double.MAX_VALUE;
        return uw2Var;
    }

    public static yw2 d() {
        return new uw2();
    }

    public static float e(float f, float f2, float f3) {
        return (cn.O(f) * f2) + f3;
    }

    public static float f(float f, float f2, float f3, float f4) {
        return f4 - ((f * f2) * f3);
    }

    public static float g(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) + f3) * f4) + f5;
    }

    public static int h(float f, int i, int i2) {
        return (i - cn.M(f)) + i2;
    }

    public static int i(int i, int i2, int i3, int i4) {
        return ((i - i2) * i3) + i4;
    }

    public static int j(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicHeight() / i) + i2;
    }

    public static h9b k(float f, float f2, float f3) {
        h9b h9bVar = new h9b(f);
        h9bVar.b(f2);
        h9bVar.a(f3);
        return h9bVar;
    }

    public static SharedPreferences l(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Integer m(int i, ArrayList arrayList, int i2, ArrayList arrayList2, int i3) {
        arrayList.add(xo6.M0(i, null));
        arrayList2.add(Integer.valueOf(i2));
        return Integer.valueOf(i3);
    }

    public static Object n(int i, List list) {
        return list.get(list.size() - i);
    }

    public static String o(int i, String str) {
        return i + str;
    }

    public static void p(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void q(qra qraVar) {
        st9.a().getClass();
        st9.b(qraVar);
    }

    public static void r(Paint paint, Paint.Style style, float f) {
        paint.setStyle(style);
        paint.setStrokeWidth(cn.O(f));
    }

    public static void s(String str, String str2, String str3) {
        j3e.g(str3, str + str2);
    }

    public static boolean t(String str) {
        return new File(str).exists();
    }

    public static boolean u(TLRPC.TL_game tL_game) {
        if (tL_game != null) {
            return true;
        }
        return false;
    }

    public static float v(float f, float f2, float f3, float f4) {
        return Math.max(f4, f3 - (f / f2));
    }

    public static int w(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicWidth() / i) + i2;
    }

    public static float x(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static int y(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicHeight() / i);
    }

    public static int z(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }
}
