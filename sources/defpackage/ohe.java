package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class ohe {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(cxc cxcVar) {
        boolean z;
        if (cxcVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(cxcVar);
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

    public static void c(l31 l31Var) {
        if (l31Var != null && l31Var.d != null) {
            b();
            l31 l31Var2 = (l31) d.get(l31Var.a);
            if (l31Var2 != null) {
                l31Var2.d = l31Var.d;
            } else {
                c.add(l31Var);
                d.put(l31Var.a, l31Var);
            }
            cn.r(new wd((byte) 11));
            cn.h3(new wd((byte) 11), 1000L);
        }
    }
}
