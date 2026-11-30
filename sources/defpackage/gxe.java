package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class gxe {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        x0e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(que.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, gt4 gt4Var) {
        if (list instanceof RandomAccess) {
            return new ma6(list, gt4Var);
        }
        return new na6(list, gt4Var);
    }
}
