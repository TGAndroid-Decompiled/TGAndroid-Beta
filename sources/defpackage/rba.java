package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class rba extends d73 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, yd8 yd8Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(yd8Var.u()));
                                yd8Var.O(2);
                                return date;
                            }
                            int E = yd8Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(yd8Var.A(), yd8Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(yd8Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(yd8Var);
                        int A = yd8Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, yd8Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(yd8Var);
                }
            } else {
                if (yd8Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(yd8Var.u()));
        }
    }

    public static HashMap i(yd8 yd8Var) {
        int E = yd8Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(yd8Var);
            Serializable h = h(yd8Var.A(), yd8Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(yd8 yd8Var) {
        int H = yd8Var.H();
        int i = yd8Var.b;
        yd8Var.O(H);
        return new String(yd8Var.a, i, H);
    }
}
