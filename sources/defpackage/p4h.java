package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class p4h {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(yjf yjfVar) {
        boolean z;
        if (yjfVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(yjfVar);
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
            Utilities.e.b(new ud((byte) 12));
        }
    }

    public static void c(u11 u11Var) {
        if (u11Var != null && u11Var.d != null) {
            b();
            u11 u11Var2 = (u11) d.get(u11Var.a);
            if (u11Var2 != null) {
                u11Var2.d = u11Var.d;
            } else {
                c.add(u11Var);
                d.put(u11Var.a, u11Var);
            }
            pm.r(new ud((byte) 11));
            pm.i3(new ud((byte) 11), 1000L);
        }
    }
}
