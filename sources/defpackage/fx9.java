package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class fx9 extends k33 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, n08 n08Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(n08Var.u()));
                                n08Var.O(2);
                                return date;
                            }
                            int E = n08Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(n08Var.A(), n08Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(n08Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(n08Var);
                        int A = n08Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, n08Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(n08Var);
                }
            } else {
                if (n08Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(n08Var.u()));
        }
    }

    public static HashMap i(n08 n08Var) {
        int E = n08Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(n08Var);
            Serializable h = h(n08Var.A(), n08Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(n08 n08Var) {
        int H = n08Var.H();
        int i = n08Var.b;
        n08Var.O(H);
        return new String(n08Var.a, i, H);
    }
}
