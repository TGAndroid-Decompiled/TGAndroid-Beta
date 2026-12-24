package defpackage;

import java.util.Comparator;
import java.util.List;
public final class m66 implements Comparator {
    public final byte a;
    public final ti6 b;

    public m66(ti6 ti6Var, byte b) {
        this.a = b;
        this.b = ti6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ti6 ti6Var = this.b;
        ti6 ti6Var2 = (ti6) obj;
        ti6 ti6Var3 = (ti6) obj2;
        switch (b) {
            case 0:
                if (ti6Var2 != ti6Var) {
                    if (ti6Var3 != ti6Var) {
                        int i = ti6Var2.k;
                        int i2 = ti6Var3.k;
                        if (i == i2) {
                            return ti6Var2.a.compareTo(ti6Var3.a);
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
                if (ti6Var2 != ti6Var) {
                    if (ti6Var3 != ti6Var) {
                        List list = aic.O;
                        int indexOf = list.indexOf(ti6Var2.f);
                        int indexOf2 = list.indexOf(ti6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ti6Var2.k;
                            int i4 = ti6Var3.k;
                            if (i3 == i4) {
                                return ti6Var2.a.compareTo(ti6Var3.a);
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
