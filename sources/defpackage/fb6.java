package defpackage;

import java.util.Comparator;
import java.util.List;
public final class fb6 implements Comparator {
    public final byte a;
    public final ln6 b;

    public fb6(ln6 ln6Var, byte b) {
        this.a = b;
        this.b = ln6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ln6 ln6Var = this.b;
        ln6 ln6Var2 = (ln6) obj;
        ln6 ln6Var3 = (ln6) obj2;
        switch (b) {
            case 0:
                if (ln6Var2 != ln6Var) {
                    if (ln6Var3 != ln6Var) {
                        int i = ln6Var2.k;
                        int i2 = ln6Var3.k;
                        if (i == i2) {
                            return ln6Var2.a.compareTo(ln6Var3.a);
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
                if (ln6Var2 != ln6Var) {
                    if (ln6Var3 != ln6Var) {
                        List list = boc.R;
                        int indexOf = list.indexOf(ln6Var2.f);
                        int indexOf2 = list.indexOf(ln6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ln6Var2.k;
                            int i4 = ln6Var3.k;
                            if (i3 == i4) {
                                return ln6Var2.a.compareTo(ln6Var3.a);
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
