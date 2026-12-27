package defpackage;

import java.util.Comparator;
import java.util.List;
public final class fc6 implements Comparator {
    public final byte a;
    public final no6 b;

    public fc6(no6 no6Var, byte b) {
        this.a = b;
        this.b = no6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        no6 no6Var = this.b;
        no6 no6Var2 = (no6) obj;
        no6 no6Var3 = (no6) obj2;
        switch (b) {
            case 0:
                if (no6Var2 != no6Var) {
                    if (no6Var3 != no6Var) {
                        int i = no6Var2.k;
                        int i2 = no6Var3.k;
                        if (i == i2) {
                            return no6Var2.a.compareTo(no6Var3.a);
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
                if (no6Var2 != no6Var) {
                    if (no6Var3 != no6Var) {
                        List list = l9e.S;
                        int indexOf = list.indexOf(no6Var2.f);
                        int indexOf2 = list.indexOf(no6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = no6Var2.k;
                            int i4 = no6Var3.k;
                            if (i3 == i4) {
                                return no6Var2.a.compareTo(no6Var3.a);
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
