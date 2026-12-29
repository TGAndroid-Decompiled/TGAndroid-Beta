package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class m4a extends a43 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, r88 r88Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(r88Var.u()));
                                r88Var.O(2);
                                return date;
                            }
                            int E = r88Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(r88Var.A(), r88Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(r88Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(r88Var);
                        int A = r88Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, r88Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(r88Var);
                }
            } else {
                if (r88Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(r88Var.u()));
        }
    }

    public static HashMap i(r88 r88Var) {
        int E = r88Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(r88Var);
            Serializable h = h(r88Var.A(), r88Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(r88 r88Var) {
        int H = r88Var.H();
        int i = r88Var.b;
        r88Var.O(H);
        return new String(r88Var.a, i, H);
    }
}
