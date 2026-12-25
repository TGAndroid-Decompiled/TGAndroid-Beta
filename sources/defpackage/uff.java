package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class uff {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        fle.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(hdf.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, k15 k15Var) {
        if (list instanceof RandomAccess) {
            return new kl6(list, k15Var);
        }
        return new ll6(list, k15Var);
    }
}
