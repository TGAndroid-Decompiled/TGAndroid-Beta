package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class p1a extends g43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, r48 r48Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(r48Var.u()));
                                r48Var.O(2);
                                return date;
                            }
                            int E = r48Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(r48Var.A(), r48Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(r48Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(r48Var);
                        int A = r48Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, r48Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(r48Var);
                }
            } else {
                if (r48Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(r48Var.u()));
        }
    }

    public static HashMap i(r48 r48Var) {
        int E = r48Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(r48Var);
            Serializable h = h(r48Var.A(), r48Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(r48 r48Var) {
        int H = r48Var.H();
        int i = r48Var.b;
        r48Var.O(H);
        return new String(r48Var.a, i, H);
    }
}
