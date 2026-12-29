package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class suh {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        seh.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(xsh.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, hx4 hx4Var) {
        if (list instanceof RandomAccess) {
            return new ff6(list, hx4Var);
        }
        return new gf6(list, hx4Var);
    }
}
