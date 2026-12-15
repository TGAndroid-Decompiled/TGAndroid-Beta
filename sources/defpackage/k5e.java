package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class k5e {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(cnc cncVar) {
        boolean z;
        if (cncVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(cncVar);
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

    public static void c(w11 w11Var) {
        if (w11Var != null && w11Var.d != null) {
            b();
            w11 w11Var2 = (w11) d.get(w11Var.a);
            if (w11Var2 != null) {
                w11Var2.d = w11Var.d;
            } else {
                c.add(w11Var);
                d.put(w11Var.a, w11Var);
            }
            bm.r(new vc((byte) 11));
            bm.g3(new vc((byte) 11), 1000L);
        }
    }
}
