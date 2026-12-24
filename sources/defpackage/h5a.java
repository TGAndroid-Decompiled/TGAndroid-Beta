package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class h5a extends t43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, m88 m88Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(m88Var.u()));
                                m88Var.O(2);
                                return date;
                            }
                            int E = m88Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(m88Var.A(), m88Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(m88Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(m88Var);
                        int A = m88Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, m88Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(m88Var);
                }
            } else {
                if (m88Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(m88Var.u()));
        }
    }

    public static HashMap i(m88 m88Var) {
        int E = m88Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(m88Var);
            Serializable h = h(m88Var.A(), m88Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(m88 m88Var) {
        int H = m88Var.H();
        int i = m88Var.b;
        m88Var.O(H);
        return new String(m88Var.a, i, H);
    }
}
