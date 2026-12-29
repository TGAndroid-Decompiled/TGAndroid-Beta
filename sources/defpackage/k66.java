package defpackage;

import java.util.Comparator;
import java.util.List;
public final class k66 implements Comparator {
    public final byte a;
    public final cj6 b;

    public k66(cj6 cj6Var, byte b) {
        this.a = b;
        this.b = cj6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        cj6 cj6Var = this.b;
        cj6 cj6Var2 = (cj6) obj;
        cj6 cj6Var3 = (cj6) obj2;
        switch (b) {
            case 0:
                if (cj6Var2 != cj6Var) {
                    if (cj6Var3 != cj6Var) {
                        int i = cj6Var2.k;
                        int i2 = cj6Var3.k;
                        if (i == i2) {
                            return cj6Var2.a.compareTo(cj6Var3.a);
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
                if (cj6Var2 != cj6Var) {
                    if (cj6Var3 != cj6Var) {
                        List list = x3f.W;
                        int indexOf = list.indexOf(cj6Var2.f);
                        int indexOf2 = list.indexOf(cj6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = cj6Var2.k;
                            int i4 = cj6Var3.k;
                            if (i3 == i4) {
                                return cj6Var2.a.compareTo(cj6Var3.a);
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
