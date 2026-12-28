package defpackage;

import java.util.Comparator;
import java.util.List;
public final class h66 implements Comparator {
    public final byte a;
    public final hi6 b;

    public h66(hi6 hi6Var, byte b) {
        this.a = b;
        this.b = hi6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        hi6 hi6Var = this.b;
        hi6 hi6Var2 = (hi6) obj;
        hi6 hi6Var3 = (hi6) obj2;
        switch (b) {
            case 0:
                if (hi6Var2 != hi6Var) {
                    if (hi6Var3 != hi6Var) {
                        int i = hi6Var2.k;
                        int i2 = hi6Var3.k;
                        if (i == i2) {
                            return hi6Var2.a.compareTo(hi6Var3.a);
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
                if (hi6Var2 != hi6Var) {
                    if (hi6Var3 != hi6Var) {
                        List list = i0f.S;
                        int indexOf = list.indexOf(hi6Var2.f);
                        int indexOf2 = list.indexOf(hi6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = hi6Var2.k;
                            int i4 = hi6Var3.k;
                            if (i3 == i4) {
                                return hi6Var2.a.compareTo(hi6Var3.a);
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
