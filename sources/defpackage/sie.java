package defpackage;

import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public abstract class sie {
    public static boolean a;
    public static boolean b;
    public static ArrayList c;
    public static LongSparseArray d;
    public static ArrayList e;

    public static ArrayList a(kyc kycVar) {
        boolean z;
        if (kycVar != null && !b) {
            ArrayList arrayList = e;
            if (arrayList == null) {
                arrayList = new ArrayList();
                e = arrayList;
            }
            arrayList.add(kycVar);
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

    public static void c(n31 n31Var) {
        if (n31Var != null && n31Var.d != null) {
            b();
            n31 n31Var2 = (n31) d.get(n31Var.a);
            if (n31Var2 != null) {
                n31Var2.d = n31Var.d;
            } else {
                c.add(n31Var);
                d.put(n31Var.a, n31Var);
            }
            cn.r(new wd((byte) 11));
            cn.h3(new wd((byte) 11), 1000L);
        }
    }
}
