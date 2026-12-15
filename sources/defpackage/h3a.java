package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class h3a extends x43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, p68 p68Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(p68Var.u()));
                                p68Var.O(2);
                                return date;
                            }
                            int E = p68Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(p68Var.A(), p68Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(p68Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(p68Var);
                        int A = p68Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, p68Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(p68Var);
                }
            } else {
                if (p68Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(p68Var.u()));
        }
    }

    public static HashMap i(p68 p68Var) {
        int E = p68Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(p68Var);
            Serializable h = h(p68Var.A(), p68Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(p68 p68Var) {
        int H = p68Var.H();
        int i = p68Var.b;
        p68Var.O(H);
        return new String(p68Var.a, i, H);
    }
}
