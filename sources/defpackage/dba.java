package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class dba extends b63 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, jd8 jd8Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(jd8Var.u()));
                                jd8Var.O(2);
                                return date;
                            }
                            int E = jd8Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(jd8Var.A(), jd8Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(jd8Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(jd8Var);
                        int A = jd8Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, jd8Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(jd8Var);
                }
            } else {
                if (jd8Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(jd8Var.u()));
        }
    }

    public static HashMap i(jd8 jd8Var) {
        int E = jd8Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(jd8Var);
            Serializable h = h(jd8Var.A(), jd8Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(jd8 jd8Var) {
        int H = jd8Var.H();
        int i = jd8Var.b;
        jd8Var.O(H);
        return new String(jd8Var.a, i, H);
    }
}
