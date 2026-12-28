package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class r2a extends z33 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, z68 z68Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(z68Var.u()));
                                z68Var.O(2);
                                return date;
                            }
                            int E = z68Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(z68Var.A(), z68Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(z68Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(z68Var);
                        int A = z68Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, z68Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(z68Var);
                }
            } else {
                if (z68Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(z68Var.u()));
        }
    }

    public static HashMap i(z68 z68Var) {
        int E = z68Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(z68Var);
            Serializable h = h(z68Var.A(), z68Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(z68 z68Var) {
        int H = z68Var.H();
        int i = z68Var.b;
        z68Var.O(H);
        return new String(z68Var.a, i, H);
    }
}
