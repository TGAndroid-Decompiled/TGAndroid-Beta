package defpackage;

import java.util.Comparator;
import java.util.List;
public final class m06 implements Comparator {
    public final byte a;
    public final qc6 b;

    public m06(qc6 qc6Var, byte b) {
        this.a = b;
        this.b = qc6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        qc6 qc6Var = this.b;
        qc6 qc6Var2 = (qc6) obj;
        qc6 qc6Var3 = (qc6) obj2;
        switch (b) {
            case 0:
                if (qc6Var2 != qc6Var) {
                    if (qc6Var3 != qc6Var) {
                        int i = qc6Var2.k;
                        int i2 = qc6Var3.k;
                        if (i == i2) {
                            return qc6Var2.a.compareTo(qc6Var3.a);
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
                if (qc6Var2 != qc6Var) {
                    if (qc6Var3 != qc6Var) {
                        List list = r7c.N;
                        int indexOf = list.indexOf(qc6Var2.f);
                        int indexOf2 = list.indexOf(qc6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = qc6Var2.k;
                            int i4 = qc6Var3.k;
                            if (i3 == i4) {
                                return qc6Var2.a.compareTo(qc6Var3.a);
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
