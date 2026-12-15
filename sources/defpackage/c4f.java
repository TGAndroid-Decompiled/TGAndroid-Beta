package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class c4f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        w7e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(j1f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, fw4 fw4Var) {
        if (list instanceof RandomAccess) {
            return new ze6(list, fw4Var);
        }
        return new af6(list, fw4Var);
    }
}
