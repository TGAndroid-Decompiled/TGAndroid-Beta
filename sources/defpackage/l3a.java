package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class l3a extends x43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, t68 t68Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(t68Var.u()));
                                t68Var.O(2);
                                return date;
                            }
                            int E = t68Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(t68Var.A(), t68Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(t68Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(t68Var);
                        int A = t68Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, t68Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(t68Var);
                }
            } else {
                if (t68Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(t68Var.u()));
        }
    }

    public static HashMap i(t68 t68Var) {
        int E = t68Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(t68Var);
            Serializable h = h(t68Var.A(), t68Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(t68 t68Var) {
        int H = t68Var.H();
        int i = t68Var.b;
        t68Var.O(H);
        return new String(t68Var.a, i, H);
    }
}
