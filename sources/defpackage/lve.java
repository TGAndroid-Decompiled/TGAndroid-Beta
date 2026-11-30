package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class lve {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        xyd.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(vse.d(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, bt4 bt4Var) {
        if (list instanceof RandomAccess) {
            return new j96(list, bt4Var);
        }
        return new k96(list, bt4Var);
    }
}
