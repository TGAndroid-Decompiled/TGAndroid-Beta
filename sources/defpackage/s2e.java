package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class s2e {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(mkc mkcVar) {
        boolean z;
        if (mkcVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(mkcVar);
            z = true;
        } else {
            z = false;
        }
        b();
        if (z) {
            return null;
        }
        return c;
    }

    public static void b() {
        if (!a && !b) {
            a = true;
            c = new ArrayList();
            d = new LongSparseArray();
            Utilities.e.b(new uc((byte) 12));
        }
    }

    public static void c(r11 r11Var) {
        if (r11Var != null && r11Var.d != null) {
            b();
            r11 r11Var2 = (r11) d.get(r11Var.a);
            if (r11Var2 != null) {
                r11Var2.d = r11Var.d;
            } else {
                c.add(r11Var);
                d.put(r11Var.a, r11Var);
            }
            ul.r(new uc((byte) 11));
            ul.f3(new uc((byte) 11), 1000L);
        }
    }
}
