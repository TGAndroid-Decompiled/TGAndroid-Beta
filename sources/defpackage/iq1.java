package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public abstract class iq1 {
    public static int A(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }

    public static boolean a(k97 k97Var) {
        if (k97Var != null && k97.B0(k97Var.k) == 1271266957) {
            return true;
        }
        return false;
    }

    public static tt2 b() {
        return new vt2();
    }

    public static wt2 c() {
        ?? vt2Var = new vt2();
        vt2Var.e = -1.7976931348623157E308d;
        vt2Var.f = Double.MAX_VALUE;
        return vt2Var;
    }

    public static zt2 d() {
        return new vt2();
    }

    public static bu2 e() {
        ?? vt2Var = new vt2();
        vt2Var.f = Integer.MIN_VALUE;
        vt2Var.g = Integer.MAX_VALUE;
        return vt2Var;
    }

    public static eu2 f() {
        ?? vt2Var = new vt2();
        vt2Var.e = Long.MIN_VALUE;
        vt2Var.f = Long.MAX_VALUE;
        return vt2Var;
    }

    public static float g(float f, float f2, float f3) {
        return (ul.O(f) * f2) + f3;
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

    public static kxa l(float f, float f2, float f3) {
        kxa kxaVar = new kxa(f);
        kxaVar.b(f2);
        kxaVar.a(f3);
        return kxaVar;
    }

    public static SharedPreferences m(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Integer n(int i, ArrayList arrayList, int i2, ArrayList arrayList2, int i3) {
        arrayList.add(fg6.M0(i, null));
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
        arrayList.add(fg6.M0(i, null));
        arrayList2.add(num);
    }

    public static void r(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void s(z6d z6dVar) {
        bj9.a().getClass();
        bj9.b(z6dVar);
    }

    public static void t(String str, String str2, String str3) {
        vnd.f(str3, str + str2);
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
