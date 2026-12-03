package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class jze {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        e3e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(twe.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, vu4 vu4Var) {
        if (list instanceof RandomAccess) {
            return new dc6(list, vu4Var);
        }
        return new ec6(list, vu4Var);
    }
}
