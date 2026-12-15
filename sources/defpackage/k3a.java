package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class k3a extends x43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, s68 s68Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(s68Var.u()));
                                s68Var.O(2);
                                return date;
                            }
                            int E = s68Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(s68Var.A(), s68Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(s68Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(s68Var);
                        int A = s68Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, s68Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(s68Var);
                }
            } else {
                if (s68Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(s68Var.u()));
        }
    }

    public static HashMap i(s68 s68Var) {
        int E = s68Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(s68Var);
            Serializable h = h(s68Var.A(), s68Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(s68 s68Var) {
        int H = s68Var.H();
        int i = s68Var.b;
        s68Var.O(H);
        return new String(s68Var.a, i, H);
    }
}
