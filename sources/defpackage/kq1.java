package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public abstract class kq1 {
    public static int A(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }

    public static boolean a(ca7 ca7Var) {
        if (ca7Var != null && ca7.B0(ca7Var.k) == 1271266957) {
            return true;
        }
        return false;
    }

    public static xt2 b() {
        return new zt2();
    }

    public static au2 c() {
        ?? zt2Var = new zt2();
        zt2Var.e = -1.7976931348623157E308d;
        zt2Var.f = Double.MAX_VALUE;
        return zt2Var;
    }

    public static du2 d() {
        return new zt2();
    }

    public static fu2 e() {
        ?? zt2Var = new zt2();
        zt2Var.f = Integer.MIN_VALUE;
        zt2Var.g = Integer.MAX_VALUE;
        return zt2Var;
    }

    public static iu2 f() {
        ?? zt2Var = new zt2();
        zt2Var.e = Long.MIN_VALUE;
        zt2Var.f = Long.MAX_VALUE;
        return zt2Var;
    }

    public static float g(float f, float f2, float f3) {
        return (am.O(f) * f2) + f3;
    }

    public static float h(float f, float f2, float f3, float f4) {
        return f4 - ((f * f2) * f3);
    }

    public static float i(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) + f3) * f4) + f5;
    }

    public static int j(int i, int i2, int i3, int i4) {
        return ((i - i2) * i3) + i4;
    }

    public static int k(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicHeight() / i) + i2;
    }

    public static aya l(float f, float f2, float f3) {
        aya ayaVar = new aya(f);
        ayaVar.b(f2);
        ayaVar.a(f3);
        return ayaVar;
    }

    public static SharedPreferences m(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Integer n(int i, ArrayList arrayList, int i2, ArrayList arrayList2, int i3) {
        arrayList.add(jh6.M0(i, null));
        arrayList2.add(Integer.valueOf(i2));
        return Integer.valueOf(i3);
    }

    public static Object o(int i, List list) {
        return list.get(list.size() - i);
    }

    public static String p(int i, String str) {
        return i + str;
    }

    public static void q(int i, ArrayList arrayList, ArrayList arrayList2, Integer num) {
        arrayList.add(jh6.M0(i, null));
        arrayList2.add(num);
    }

    public static void r(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void s(mga mgaVar) {
        xj9.a().getClass();
        xj9.b(mgaVar);
    }

    public static void t(String str, String str2, String str3) {
        hod.f(str3, str + str2);
    }

    public static boolean u(String str) {
        return new File(str).exists();
    }

    public static boolean v(TLRPC.TL_game tL_game) {
        if (tL_game != null) {
            return true;
        }
        return false;
    }

    public static float w(float f, float f2, float f3, float f4) {
        return Math.max(f4, f3 - (f / f2));
    }

    public static int x(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicWidth() / i) + i2;
    }

    public static float y(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static int z(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicHeight() / i);
    }
}
