package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public abstract class j0h {
    public static ArrayList a(Object... objArr) {
        int length = objArr.length;
        u5g.b(length, "arraySize");
        ArrayList arrayList = new ArrayList(wxg.e(length + 5 + (length / 10)));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    public static AbstractList b(List list, g15 g15Var) {
        if (list instanceof RandomAccess) {
            return new gl6(list, g15Var);
        }
        return new hl6(list, g15Var);
    }
}
