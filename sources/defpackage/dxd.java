package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class dxd {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(rfc rfcVar) {
        boolean z;
        if (rfcVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(rfcVar);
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
            Utilities.e.c(new kd((byte) 12));
        }
    }

    public static void c(n11 n11Var) {
        if (n11Var != null && n11Var.d != null) {
            b();
            n11 n11Var2 = (n11) d.get(n11Var.a);
            if (n11Var2 != null) {
                n11Var2.d = n11Var.d;
            } else {
                c.add(n11Var);
                d.put(n11Var.a, n11Var);
            }
            hm.r(new kd((byte) 11));
            hm.d3(new kd((byte) 11), 1000L);
        }
    }
}
