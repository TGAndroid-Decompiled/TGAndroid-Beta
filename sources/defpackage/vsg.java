package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class vsg {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(d8f d8fVar) {
        boolean z;
        if (d8fVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(d8fVar);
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

    public static void c(f21 f21Var) {
        if (f21Var != null && f21Var.d != null) {
            b();
            f21 f21Var2 = (f21) d.get(f21Var.a);
            if (f21Var2 != null) {
                f21Var2.d = f21Var.d;
            } else {
                c.add(f21Var);
                d.put(f21Var.a, f21Var);
            }
            nm.r(new sd((byte) 11));
            nm.i3(new sd((byte) 11), 1000L);
        }
    }
}
