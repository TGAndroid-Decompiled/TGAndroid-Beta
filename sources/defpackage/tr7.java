package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
public final class tr7 {
    public final ArrayList a;
    public final String[] b;
    public final HashSet c = new HashSet();
    public int d;
    public boolean e;

    public tr7(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = new String[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            HashSet hashSet = this.c;
            String[] strArr = this.b;
            String a = xr7.a((fac) arrayList.get(i), str);
            strArr[i] = a;
            hashSet.add(a);
        }
    }
}
