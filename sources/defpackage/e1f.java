package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class e1f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        z4e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(oye.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, kv4 kv4Var) {
        if (list instanceof RandomAccess) {
            return new uc6(list, kv4Var);
        }
        return new vc6(list, kv4Var);
    }
}
