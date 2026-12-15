package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class a4f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        u7e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(h1f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, dw4 dw4Var) {
        if (list instanceof RandomAccess) {
            return new xe6(list, dw4Var);
        }
        return new ye6(list, dw4Var);
    }
}
