package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteDatabase;
public abstract class ht2 {
    public static void A(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
    }

    public static void B(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
        sQLiteDatabase.executeFast(str4).stepThis().dispose();
    }

    public static void C(rs3 rs3Var, rs3 rs3Var2) {
        if (rs3Var != rs3Var2) {
            if (rs3Var2 != null) {
                rs3Var2.d(null);
            }
            if (rs3Var != null) {
                rs3Var.c(null);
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

    public static it2 b() {
        ?? bt2Var = new bt2();
        bt2Var.f = Integer.MIN_VALUE;
        bt2Var.g = Integer.MAX_VALUE;
        return bt2Var;
    }

    public static lt2 c() {
        ?? bt2Var = new bt2();
        bt2Var.e = Long.MIN_VALUE;
        bt2Var.f = Long.MAX_VALUE;
        return bt2Var;
    }

    public static nt2 d() {
        ?? bt2Var = new bt2();
        bt2Var.d = Collections.EMPTY_SET;
        return bt2Var;
    }

    public static tt2 e() {
        return new bt2();
    }

    public static nt2 f() {
        return new bt2();
    }

    public static nt2 g() {
        ?? bt2Var = new bt2();
        bt2Var.d = Collections.EMPTY_SET;
        return bt2Var;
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

    public static int j(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int k(int i, int i2, ArrayList arrayList) {
        return i2 - (arrayList.size() + i);
    }

    public static Bundle l(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        return bundle;
    }

    public static LinearLayout m(Activity activity, int i) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(i);
        return linearLayout;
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

    public static void q() {
    }

    public static void r(float f, int i, int i2, TextView textView, String str) {
        textView.setTextSize(i, f);
        textView.setText(nd6.M0(i2, str));
    }

    public static void s(ml3 ml3Var, int i, ArrayList arrayList) {
        arrayList.add(new kl3(ml3Var, i));
    }

    public static void t(TextView textView, int i, float f) {
        textView.setTextSize(i, f);
        textView.setTypeface(hm.o());
    }

    public static void u(Object obj) {
        if (obj == null) {
            return;
        }
        xjc.d();
    }

    public static void v(String str, int i, d41 d41Var, int i2, int i3) {
        d41Var.Q(i2, i3, nd6.M0(i, str)).j();
    }

    public static void w(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void x(StringBuilder sb, String str, String str2) {
        sb.append(str);
        Log.d(str2, sb.toString());
    }

    public static void y(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
    }

    public static void z(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
    }
}
