package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class a1f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        u4e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(kye.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, fv4 fv4Var) {
        if (list instanceof RandomAccess) {
            return new pc6(list, fv4Var);
        }
        return new qc6(list, fv4Var);
    }
}
