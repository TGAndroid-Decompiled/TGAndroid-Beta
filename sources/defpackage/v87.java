package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;
public final class v87 implements Comparator {
    public final ArrayList a;
    public final ArrayList b;

    public v87(ArrayList arrayList, ArrayList arrayList2) {
        this.a = arrayList;
        this.b = arrayList2;
    }

    public final int a(a97 a97Var) {
        TLRPC.Document document = a97Var.a;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i2 >= arrayList.size()) {
                while (true) {
                    ArrayList arrayList2 = this.b;
                    if (i < Math.min(20, arrayList2.size())) {
                        if (((TLRPC.Document) arrayList2.get(i)).id == document.id) {
                            return (arrayList2.size() - i) + 1000000;
                        }
                        i++;
                    } else {
                        return -1;
                    }
                }
            } else if (((TLRPC.Document) arrayList.get(i2)).id == document.id) {
                return i2 + 2000000;
            } else {
                i2++;
            }
        }
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        a97 a97Var = (a97) obj;
        a97 a97Var2 = (a97) obj2;
        boolean Q2 = fc7.Q2(a97Var.a, true);
        if (Q2 == fc7.Q2(a97Var2.a, true)) {
            int a = a(a97Var);
            int a2 = a(a97Var2);
            if (a <= a2) {
                if (a >= a2) {
                    return 0;
                }
            } else {
                return -1;
            }
        } else if (Q2) {
            return -1;
        }
        return 1;
    }
}
