package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class mye {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        f2e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(wve.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, cu4 cu4Var) {
        if (list instanceof RandomAccess) {
            return new kb6(list, cu4Var);
        }
        return new lb6(list, cu4Var);
    }
}
