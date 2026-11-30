package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class mwd {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(gfc gfcVar) {
        boolean z;
        if (gfcVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(gfcVar);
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
            Utilities.e.c(new jc((byte) 12));
        }
    }

    public static void c(o01 o01Var) {
        if (o01Var != null && o01Var.d != null) {
            b();
            o01 o01Var2 = (o01) d.get(o01Var.a);
            if (o01Var2 != null) {
                o01Var2.d = o01Var.d;
            } else {
                c.add(o01Var);
                d.put(o01Var.a, o01Var);
            }
            gl.r(new jc((byte) 11));
            gl.e3(new jc((byte) 11), 1000L);
        }
    }
}
