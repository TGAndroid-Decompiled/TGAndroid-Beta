package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class o3f {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        i7e.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(v0f.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, aw4 aw4Var) {
        if (list instanceof RandomAccess) {
            return new ue6(list, aw4Var);
        }
        return new ve6(list, aw4Var);
    }
}
