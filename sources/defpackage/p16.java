package defpackage;

import java.util.Comparator;
import java.util.List;
public final class p16 implements Comparator {
    public final byte a;
    public final ud6 b;

    public p16(ud6 ud6Var, byte b) {
        this.a = b;
        this.b = ud6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ud6 ud6Var = this.b;
        ud6 ud6Var2 = (ud6) obj;
        ud6 ud6Var3 = (ud6) obj2;
        switch (b) {
            case 0:
                if (ud6Var2 != ud6Var) {
                    if (ud6Var3 != ud6Var) {
                        int i = ud6Var2.k;
                        int i2 = ud6Var3.k;
                        if (i == i2) {
                            return ud6Var2.a.compareTo(ud6Var3.a);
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
                if (ud6Var2 != ud6Var) {
                    if (ud6Var3 != ud6Var) {
                        List list = y8c.N;
                        int indexOf = list.indexOf(ud6Var2.f);
                        int indexOf2 = list.indexOf(ud6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ud6Var2.k;
                            int i4 = ud6Var3.k;
                            if (i3 == i4) {
                                return ud6Var2.a.compareTo(ud6Var3.a);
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
