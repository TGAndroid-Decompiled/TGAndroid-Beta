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

    public static AbstractList b(List list, xu4 xu4Var) {
        if (list instanceof RandomAccess) {
            return new fc6(list, xu4Var);
        }
        return new gc6(list, xu4Var);
    }
}
