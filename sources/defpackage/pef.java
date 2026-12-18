package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class pef {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        sje.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(bcf.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, h05 h05Var) {
        if (list instanceof RandomAccess) {
            return new dk6(list, h05Var);
        }
        return new ek6(list, h05Var);
    }
}
