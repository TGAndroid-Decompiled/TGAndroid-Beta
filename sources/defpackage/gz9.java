package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class gz9 extends i33 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, m28 m28Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(m28Var.u()));
                                m28Var.O(2);
                                return date;
                            }
                            int E = m28Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(m28Var.A(), m28Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(m28Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(m28Var);
                        int A = m28Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, m28Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(m28Var);
                }
            } else {
                if (m28Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(m28Var.u()));
        }
    }

    public static HashMap i(m28 m28Var) {
        int E = m28Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(m28Var);
            Serializable h = h(m28Var.A(), m28Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(m28 m28Var) {
        int H = m28Var.H();
        int i = m28Var.b;
        m28Var.O(H);
        return new String(m28Var.a, i, H);
    }
}
