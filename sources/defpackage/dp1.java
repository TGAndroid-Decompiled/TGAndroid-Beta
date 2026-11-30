package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public abstract class dp1 {
    public static int A(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }

    public static boolean a(y57 y57Var) {
        if (y57Var != null && y57.B0(y57Var.k) == 1271266957) {
            return true;
        }
        return false;
    }

    public static cs2 b() {
        return new es2();
    }

    public static fs2 c() {
        ?? es2Var = new es2();
        es2Var.e = -1.7976931348623157E308d;
        es2Var.f = Double.MAX_VALUE;
        return es2Var;
    }

    public static is2 d() {
        return new es2();
    }

    public static float e(float f, float f2, float f3) {
        return (gl.O(f) * f2) + f3;
    }

    public static float f(float f, float f2, float f3, float f4) {
        return Math.max(f4, (f - f2) / f3);
    }

    public static float g(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) + f3) * f4) + f5;
    }

    public static int h(int i, int i2, int i3, int i4) {
        return ((i - i2) * i3) + i4;
    }

    public static int i(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicHeight() / i) + i2;
    }

    public static isa j(float f, float f2, float f3) {
        isa isaVar = new isa(f);
        isaVar.b(f2);
        isaVar.a(f3);
        return isaVar;
    }

    public static SharedPreferences k(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Integer l(int i, ArrayList arrayList, int i2, ArrayList arrayList2, int i3) {
        arrayList.add(sc6.M0(i, null));
        arrayList2.add(Integer.valueOf(i2));
        return Integer.valueOf(i3);
    }

    public static Object m(int i, List list) {
        return list.get(list.size() - i);
    }

    public static String n(int i, String str) {
        return i + str;
    }

    public static void o(int i, String str, ArrayList arrayList) {
        arrayList.add(tac.u(sc6.M0(i, str)));
    }

    public static void p(int i, ArrayList arrayList, ArrayList arrayList2, Integer num) {
        arrayList.add(sc6.M0(i, null));
        arrayList2.add(num);
    }

    public static void q(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void r(i1d i1dVar) {
        je9.a().getClass();
        je9.b(i1dVar);
    }

    public static void s(String str, String str2, String str3) {
        bid.f(str3, str + str2);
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
        return f4 - ((f * f2) * f3);
    }

    public static int w(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicWidth() / i) + i2;
    }

    public static float x(float f, float f2, float f3, float f4) {
        return Math.max(f4, f3 - (f / f2));
    }

    public static int y(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicHeight() / i);
    }

    public static float z(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }
}
