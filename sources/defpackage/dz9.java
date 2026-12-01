package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class dz9 extends i33 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, j28 j28Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(j28Var.u()));
                                j28Var.O(2);
                                return date;
                            }
                            int E = j28Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(j28Var.A(), j28Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(j28Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(j28Var);
                        int A = j28Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, j28Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(j28Var);
                }
            } else {
                if (j28Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(j28Var.u()));
        }
    }

    public static HashMap i(j28 j28Var) {
        int E = j28Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(j28Var);
            Serializable h = h(j28Var.A(), j28Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(j28 j28Var) {
        int H = j28Var.H();
        int i = j28Var.b;
        j28Var.O(H);
        return new String(j28Var.a, i, H);
    }
}
