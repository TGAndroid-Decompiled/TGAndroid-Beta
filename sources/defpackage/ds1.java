package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public abstract class ds1 {
    public static int A(int i, int i2, Drawable drawable) {
        return i2 - (drawable.getIntrinsicWidth() / i);
    }

    public static boolean a(db7 db7Var) {
        if (db7Var != null && db7.B0(db7Var.k) == 1271266957) {
            return true;
        }
        return false;
    }

    public static ju2 b() {
        return new lu2();
    }

    public static mu2 c() {
        ?? lu2Var = new lu2();
        lu2Var.e = -1.7976931348623157E308d;
        lu2Var.f = Double.MAX_VALUE;
        return lu2Var;
    }

    public static pu2 d() {
        return new lu2();
    }

    public static ru2 e() {
        ?? lu2Var = new lu2();
        lu2Var.f = Integer.MIN_VALUE;
        lu2Var.g = Integer.MAX_VALUE;
        return lu2Var;
    }

    public static uu2 f() {
        ?? lu2Var = new lu2();
        lu2Var.e = Long.MIN_VALUE;
        lu2Var.f = Long.MAX_VALUE;
        return lu2Var;
    }

    public static wu2 g() {
        ?? lu2Var = new lu2();
        lu2Var.d = Collections.EMPTY_SET;
        return lu2Var;
    }

    public static float h(float f, float f2, float f3) {
        return (bm.O(f) * f2) + f3;
    }

    public static float i(float f, float f2, float f3, float f4) {
        return f4 - ((f * f2) * f3);
    }

    public static float j(float f, float f2, float f3, float f4, float f5) {
        return (((f * f2) + f3) * f4) + f5;
    }

    public static int k(float f, int i, int i2) {
        return (i - bm.M(f)) + i2;
    }

    public static int l(int i, int i2, int i3, int i4) {
        return ((i - i2) * i3) + i4;
    }

    public static int m(int i, int i2, Drawable drawable) {
        return (drawable.getIntrinsicHeight() / i) + i2;
    }

    public static qza n(float f, float f2, float f3) {
        qza qzaVar = new qza(f);
        qzaVar.b(f2);
        qzaVar.a(f3);
        return qzaVar;
    }

    public static SharedPreferences o(StringBuilder sb, int i, Context context, int i2) {
        sb.append(i);
        return context.getSharedPreferences(sb.toString(), i2);
    }

    public static Object p(int i, List list) {
        return list.get(list.size() - i);
    }

    public static String q(int i, String str) {
        return i + str;
    }

    public static void r(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    public static void s(cia ciaVar) {
        el9.a().getClass();
        el9.b(ciaVar);
    }

    public static void t(String str, String str2, String str3) {
        nqd.f(str3, str + str2);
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
