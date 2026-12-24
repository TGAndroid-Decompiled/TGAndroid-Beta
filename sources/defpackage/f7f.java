package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class f7f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        uae.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(p4f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, kw4 kw4Var) {
        if (list instanceof RandomAccess) {
            return new lf6(list, kw4Var);
        }
        return new mf6(list, kw4Var);
    }
}
