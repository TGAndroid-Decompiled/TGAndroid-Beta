package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class chf {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        ime.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(oef.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, m15 m15Var) {
        if (list instanceof RandomAccess) {
            return new ml6(list, m15Var);
        }
        return new nl6(list, m15Var);
    }
}
