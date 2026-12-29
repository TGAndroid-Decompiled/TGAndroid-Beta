package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class kwg {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(ubf ubfVar) {
        boolean z;
        if (ubfVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(ubfVar);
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
            Utilities.e.b(new sd((byte) 12));
        }
    }

    public static void c(g21 g21Var) {
        if (g21Var != null && g21Var.d != null) {
            b();
            g21 g21Var2 = (g21) d.get(g21Var.a);
            if (g21Var2 != null) {
                g21Var2.d = g21Var.d;
            } else {
                c.add(g21Var);
                d.put(g21Var.a, g21Var);
            }
            nm.r(new sd((byte) 11));
            nm.i3(new sd((byte) 11), 1000L);
        }
    }
}
