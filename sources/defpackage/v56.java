package defpackage;

import java.util.Comparator;
import java.util.List;
public final class v56 implements Comparator {
    public final byte a;
    public final ci6 b;

    public v56(ci6 ci6Var, byte b) {
        this.a = b;
        this.b = ci6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ci6 ci6Var = this.b;
        ci6 ci6Var2 = (ci6) obj;
        ci6 ci6Var3 = (ci6) obj2;
        switch (b) {
            case 0:
                if (ci6Var2 != ci6Var) {
                    if (ci6Var3 != ci6Var) {
                        int i = ci6Var2.k;
                        int i2 = ci6Var3.k;
                        if (i == i2) {
                            return ci6Var2.a.compareTo(ci6Var3.a);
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
                if (ci6Var2 != ci6Var) {
                    if (ci6Var3 != ci6Var) {
                        List list = afc.O;
                        int indexOf = list.indexOf(ci6Var2.f);
                        int indexOf2 = list.indexOf(ci6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ci6Var2.k;
                            int i4 = ci6Var3.k;
                            if (i3 == i4) {
                                return ci6Var2.a.compareTo(ci6Var3.a);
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
