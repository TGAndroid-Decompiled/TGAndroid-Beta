package defpackage;

import java.util.Comparator;
import java.util.List;
public final class r36 implements Comparator {
    public final byte a;
    public final xf6 b;

    public r36(xf6 xf6Var, byte b) {
        this.a = b;
        this.b = xf6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        xf6 xf6Var = this.b;
        xf6 xf6Var2 = (xf6) obj;
        xf6 xf6Var3 = (xf6) obj2;
        switch (b) {
            case 0:
                if (xf6Var2 != xf6Var) {
                    if (xf6Var3 != xf6Var) {
                        int i = xf6Var2.k;
                        int i2 = xf6Var3.k;
                        if (i == i2) {
                            return xf6Var2.a.compareTo(xf6Var3.a);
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
                if (xf6Var2 != xf6Var) {
                    if (xf6Var3 != xf6Var) {
                        List list = ncc.O;
                        int indexOf = list.indexOf(xf6Var2.f);
                        int indexOf2 = list.indexOf(xf6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = xf6Var2.k;
                            int i4 = xf6Var3.k;
                            if (i3 == i4) {
                                return xf6Var2.a.compareTo(xf6Var3.a);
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
