package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class jca extends x63 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, te8 te8Var) {
        if (i != 0) {
            boolean z = false;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 8) {
                            if (i != 10) {
                                if (i != 11) {
                                    return null;
                                }
                                Date date = new Date((long) Double.longBitsToDouble(te8Var.u()));
                                te8Var.O(2);
                                return date;
                            }
                            int E = te8Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(te8Var.A(), te8Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(te8Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(te8Var);
                        int A = te8Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, te8Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(te8Var);
                }
            } else {
                if (te8Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(te8Var.u()));
        }
    }

    public static HashMap i(te8 te8Var) {
        int E = te8Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(te8Var);
            Serializable h = h(te8Var.A(), te8Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(te8 te8Var) {
        int H = te8Var.H();
        int i = te8Var.b;
        te8Var.O(H);
        return new String(te8Var.a, i, H);
    }
}
