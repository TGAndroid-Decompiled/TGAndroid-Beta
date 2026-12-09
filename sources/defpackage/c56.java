package defpackage;

import java.util.Comparator;
import java.util.List;
public final class c56 implements Comparator {
    public final byte a;
    public final hh6 b;

    public c56(hh6 hh6Var, byte b) {
        this.a = b;
        this.b = hh6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        hh6 hh6Var = this.b;
        hh6 hh6Var2 = (hh6) obj;
        hh6 hh6Var3 = (hh6) obj2;
        switch (b) {
            case 0:
                if (hh6Var2 != hh6Var) {
                    if (hh6Var3 != hh6Var) {
                        int i = hh6Var2.k;
                        int i2 = hh6Var3.k;
                        if (i == i2) {
                            return hh6Var2.a.compareTo(hh6Var3.a);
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
                if (hh6Var2 != hh6Var) {
                    if (hh6Var3 != hh6Var) {
                        List list = ndc.O;
                        int indexOf = list.indexOf(hh6Var2.f);
                        int indexOf2 = list.indexOf(hh6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = hh6Var2.k;
                            int i4 = hh6Var3.k;
                            if (i3 == i4) {
                                return hh6Var2.a.compareTo(hh6Var3.a);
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
