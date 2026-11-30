package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
public final class ey9 extends o23 {
    public long b;
    public long[] c;
    public long[] d;

    public static Serializable h(int i, i18 i18Var) {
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
                                Date date = new Date((long) Double.longBitsToDouble(i18Var.u()));
                                i18Var.O(2);
                                return date;
                            }
                            int E = i18Var.E();
                            ArrayList arrayList = new ArrayList(E);
                            for (int i2 = 0; i2 < E; i2++) {
                                Serializable h = h(i18Var.A(), i18Var);
                                if (h != null) {
                                    arrayList.add(h);
                                }
                            }
                            return arrayList;
                        }
                        return i(i18Var);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j = j(i18Var);
                        int A = i18Var.A();
                        if (A == 9) {
                            return hashMap;
                        }
                        Serializable h2 = h(A, i18Var);
                        if (h2 != null) {
                            hashMap.put(j, h2);
                        }
                    }
                } else {
                    return j(i18Var);
                }
            } else {
                if (i18Var.A() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(i18Var.u()));
        }
    }

    public static HashMap i(i18 i18Var) {
        int E = i18Var.E();
        HashMap hashMap = new HashMap(E);
        for (int i = 0; i < E; i++) {
            String j = j(i18Var);
            Serializable h = h(i18Var.A(), i18Var);
            if (h != null) {
                hashMap.put(j, h);
            }
        }
        return hashMap;
    }

    public static String j(i18 i18Var) {
        int H = i18Var.H();
        int i = i18Var.b;
        i18Var.O(H);
        return new String(i18Var.a, i, H);
    }
}
