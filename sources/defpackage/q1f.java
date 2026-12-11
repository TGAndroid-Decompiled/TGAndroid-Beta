package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class q1f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        l5e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(aze.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, nv4 nv4Var) {
        if (list instanceof RandomAccess) {
            return new yd6(list, nv4Var);
        }
        return new zd6(list, nv4Var);
    }
}
