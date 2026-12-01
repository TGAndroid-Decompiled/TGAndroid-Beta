package defpackage;

import java.util.Comparator;
import java.util.List;
public final class n26 implements Comparator {
    public final byte a;
    public final se6 b;

    public n26(se6 se6Var, byte b) {
        this.a = b;
        this.b = se6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        se6 se6Var = this.b;
        se6 se6Var2 = (se6) obj;
        se6 se6Var3 = (se6) obj2;
        switch (b) {
            case 0:
                if (se6Var2 != se6Var) {
                    if (se6Var3 != se6Var) {
                        int i = se6Var2.k;
                        int i2 = se6Var3.k;
                        if (i == i2) {
                            return se6Var2.a.compareTo(se6Var3.a);
                        }
                        if (i <= i2) {
                            if (i >= i2) {
                                return 0;
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            default:
                if (se6Var2 != se6Var) {
                    if (se6Var3 != se6Var) {
                        List list = dac.N;
                        int indexOf = list.indexOf(se6Var2.f);
                        int indexOf2 = list.indexOf(se6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = se6Var2.k;
                            int i4 = se6Var3.k;
                            if (i3 == i4) {
                                return se6Var2.a.compareTo(se6Var3.a);
                            }
                            if (i3 <= i4) {
                                if (i3 >= i4) {
                                    return 0;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return -1;
        }
    }
}
