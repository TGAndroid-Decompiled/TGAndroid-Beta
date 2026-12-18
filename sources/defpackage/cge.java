package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class cge {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(yvc yvcVar) {
        boolean z;
        if (yvcVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(yvcVar);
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
            Utilities.e.b(new vc((byte) 12));
        }
    }

    public static void c(n21 n21Var) {
        if (n21Var != null && n21Var.d != null) {
            b();
            n21 n21Var2 = (n21) d.get(n21Var.a);
            if (n21Var2 != null) {
                n21Var2.d = n21Var.d;
            } else {
                c.add(n21Var);
                d.put(n21Var.a, n21Var);
            }
            cm.r(new vc((byte) 11));
            cm.g3(new vc((byte) 11), 1000L);
        }
    }
}
