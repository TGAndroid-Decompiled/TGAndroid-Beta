package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class rca extends f73 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, ye8 ye8Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(ye8Var.u()));
                                ye8Var.O(2);
                                return date;
                            }
                            int E = ye8Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(ye8Var.A(), ye8Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(ye8Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(ye8Var);
                        int A = ye8Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, ye8Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(ye8Var);
                }
            } else {
                if (ye8Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(ye8Var.u()));
        }
    }

    public static HashMap i(ye8 ye8Var) {
        int E = ye8Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(ye8Var);
            Serializable h = h(ye8Var.A(), ye8Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(ye8 ye8Var) {
        int H = ye8Var.H();
        int i = ye8Var.b;
        ye8Var.O(H);
        return new String(ye8Var.a, i, H);
    }
}
