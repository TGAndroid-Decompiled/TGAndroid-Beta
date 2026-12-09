package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class k2a extends m43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, z58 z58Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(z58Var.u()));
                                z58Var.O(2);
                                return date;
                            }
                            int E = z58Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(z58Var.A(), z58Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(z58Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(z58Var);
                        int A = z58Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, z58Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(z58Var);
                }
            } else {
                if (z58Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(z58Var.u()));
        }
    }

    public static HashMap i(z58 z58Var) {
        int E = z58Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(z58Var);
            Serializable h = h(z58Var.A(), z58Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(z58 z58Var) {
        int H = z58Var.H();
        int i = z58Var.b;
        z58Var.O(H);
        return new String(z58Var.a, i, H);
    }
}
