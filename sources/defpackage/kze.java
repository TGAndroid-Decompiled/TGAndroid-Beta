package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class kze {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        f3e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(uwe.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, wu4 wu4Var) {
        if (list instanceof RandomAccess) {
            return new ec6(list, wu4Var);
        }
        return new fc6(list, wu4Var);
    }
}
