package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class d2g {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(qhe qheVar) {
        boolean z;
        if (qheVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(qheVar);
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
            Utilities.e.b(new wd((byte) 12));
        }
    }

    public static void c(h31 h31Var) {
        if (h31Var != null && h31Var.d != null) {
            b();
            h31 h31Var2 = (h31) d.get(h31Var.a);
            if (h31Var2 != null) {
                h31Var2.d = h31Var.d;
            } else {
                c.add(h31Var);
                d.put(h31Var.a, h31Var);
            }
            an.r(new wd((byte) 11));
            an.i3(new wd((byte) 11), 1000L);
        }
    }
}
