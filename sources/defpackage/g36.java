package defpackage;

import java.util.Comparator;
import java.util.List;
public final class g36 implements Comparator {
    public final byte a;
    public final lf6 b;

    public g36(lf6 lf6Var, byte b) {
        this.a = b;
        this.b = lf6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        lf6 lf6Var = this.b;
        lf6 lf6Var2 = (lf6) obj;
        lf6 lf6Var3 = (lf6) obj2;
        switch (b) {
            case 0:
                if (lf6Var2 != lf6Var) {
                    if (lf6Var3 != lf6Var) {
                        int i = lf6Var2.k;
                        int i2 = lf6Var3.k;
                        if (i == i2) {
                            return lf6Var2.a.compareTo(lf6Var3.a);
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
                if (lf6Var2 != lf6Var) {
                    if (lf6Var3 != lf6Var) {
                        List list = yac.N;
                        int indexOf = list.indexOf(lf6Var2.f);
                        int indexOf2 = list.indexOf(lf6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = lf6Var2.k;
                            int i4 = lf6Var3.k;
                            if (i3 == i4) {
                                return lf6Var2.a.compareTo(lf6Var3.a);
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
