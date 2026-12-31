package defpackage;

import android.os.Bundle;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import org.telegram.SQLite.SQLiteDatabase;
public abstract class os2 {
    public static void A(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
        sQLiteDatabase.executeFast(str4).stepThis().dispose();
    }

    public static float B(float f, float f2, float f3, float f4) {
        return f4 - ((f + f2) / f3);
    }

    public static float C(float f, float f2, float f3, float f4) {
        return Math.max(f4, (f - f2) / f3);
    }

    public static void D(jt3 jt3Var, jt3 jt3Var2) {
        if (jt3Var != jt3Var2) {
            if (jt3Var2 != null) {
                jt3Var2.d(null);
            }
            if (jt3Var != null) {
                jt3Var.c(null);
            }
        }
    }

    public static boolean a(int i, int i2, int i3) {
        switch (i) {
            case 1:
                if (((i2 + i3) & 1) == 0) {
                    return true;
                }
                return false;
            case 2:
                if ((i2 & 1) == 0) {
                    return true;
                }
                return false;
            case 3:
                if (i3 % 3 == 0) {
                    return true;
                }
                return false;
            case 4:
                if ((i2 + i3) % 3 == 0) {
                    return true;
                }
                return false;
            case 5:
                if ((((i3 / 3) + (i2 / 2)) & 1) == 0) {
                    return true;
                }
                return false;
            case 6:
                if ((i2 * i3) % 6 == 0) {
                    return true;
                }
                return false;
            case 7:
                if ((i2 * i3) % 6 < 3) {
                    return true;
                }
                return false;
            default:
                if (((((i2 * i3) % 3) + i2 + i3) & 1) == 0) {
                    return true;
                }
                return false;
        }
    }

    public static ps2 b() {
        ?? is2Var = new is2();
        is2Var.f = Integer.MIN_VALUE;
        is2Var.g = Integer.MAX_VALUE;
        return is2Var;
    }

    public static ss2 c() {
        ?? is2Var = new is2();
        is2Var.e = Long.MIN_VALUE;
        is2Var.f = Long.MAX_VALUE;
        return is2Var;
    }

    public static us2 d() {
        ?? is2Var = new is2();
        is2Var.d = Collections.EMPTY_SET;
        return is2Var;
    }

    public static xs2 e() {
        return new is2();
    }

    public static us2 f() {
        return new is2();
    }

    public static us2 g() {
        ?? is2Var = new is2();
        is2Var.d = Collections.EMPTY_SET;
        return is2Var;
    }

    public static byte h(int i) {
        byte b = 1;
        if (i != 1) {
            b = 2;
            if (i != 2) {
                b = 3;
                if (i != 3) {
                    if (i == 4) {
                        return (byte) 4;
                    }
                    throw null;
                }
            }
        }
        return b;
    }

    public static float i(float f, float f2, float f3, float f4) {
        return (f * f2) + f3 + f4;
    }

    public static float j(float f, float f2, float f3, float f4, float f5) {
        return Math.max(f5, Math.min(f4, (f - f2) / f3));
    }

    public static int k(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int l(int i, int i2, ArrayList arrayList) {
        return i2 - (arrayList.size() + i);
    }

    public static Bundle m(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        return bundle;
    }

    public static String n(int i, int i2, String str) {
        return str.substring(i2, str.length() - i);
    }

    public static String o(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static StringBuilder p(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static void q(float f, int i, int i2, TextView textView, String str) {
        textView.setTextSize(i, f);
        textView.setText(rf6.M0(i2, str));
    }

    public static void r(ul3 ul3Var, int i, ArrayList arrayList) {
        arrayList.add(new sl3(ul3Var, i));
    }

    public static void s(ww3 ww3Var) {
        if (ww3Var instanceof AutoCloseable) {
            ww3Var.close();
        } else if (!(ww3Var instanceof ExecutorService)) {
            h58.d();
        } else {
            throw null;
        }
    }

    public static void t(TextView textView, int i, float f) {
        textView.setTextSize(i, f);
        textView.setTypeface(pm.o());
    }

    public static void u(Object obj) {
        if (obj == null) {
            return;
        }
        v8f.e();
    }

    public static void v(String str, int i, j41 j41Var, int i2, int i3) {
        j41Var.Q(i2, i3, rf6.M0(i, str)).j();
    }

    public static void w(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void x(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
    }

    public static void y(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
    }

    public static void z(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
    }
}
