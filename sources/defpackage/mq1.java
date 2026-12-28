package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
public abstract class mq1 {
    public static boolean a(xa7 xa7Var) {
        if (xa7Var != null && xa7.E0(xa7Var.k) == 1271266957) {
            return true;
        }
        return false;
    }

    public static vt2 b() {
        return new xt2();
    }

    public static yt2 c() {
        ?? xt2Var = new xt2();
        xt2Var.e = -1.7976931348623157E308d;
        xt2Var.f = Double.MAX_VALUE;
        return xt2Var;
    }

    public static bu2 d() {
        return new xt2();
    }

    public static float e(float f, float f2, float f3) {
        return (nm.O(f) * f2) + f3;
    }

    public static float f(float f, float f2, float f3, float f4) {
        return f4 - ((f * f2) * f3);
    }

    public static float g(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) + f3) * f4) + f5;
    }

    public static int h(float f, int i, int i2) {
        return (i - nm.M(f)) + i2;
    }

    public static int i(int i, int i2, int i3, int i4) {
        return ((i - i2) * i3) + i4;
    }

    public static int j(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicHeight() / i) + i2;
    }

    public static yxa k(float f, float f2, float f3) {
        yxa yxaVar = new yxa(f);
        yxaVar.b(f2);
        yxaVar.a(f3);
        return yxaVar;
    }

    public static SharedPreferences l(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Integer m(int i, ArrayList arrayList, int i2, ArrayList arrayList2, int i3) {
        arrayList.add(ki6.M0(i, null));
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

    public static void q(fha fhaVar) {
        hk9.a().getClass();
        hk9.b(fhaVar);
    }

    public static void r(Paint paint, Paint.Style style, float f) {
        paint.setStyle(style);
        paint.setStrokeWidth(nm.O(f));
    }

    public static void s(String str, String str2, String str3) {
        cdg.g(str3, str + str2);
    }

    public static boolean t(s0c s0cVar) {
        if (s0cVar != null) {
            return true;
        }
        return false;
    }

    public static boolean u(String str) {
        return new File(str).exists();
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
