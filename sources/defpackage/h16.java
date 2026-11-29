package defpackage;

import java.util.Comparator;
import java.util.List;
public final class h16 implements Comparator {
    public final byte a;
    public final ld6 b;

    public h16(ld6 ld6Var, byte b) {
        this.a = b;
        this.b = ld6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ld6 ld6Var = this.b;
        ld6 ld6Var2 = (ld6) obj;
        ld6 ld6Var3 = (ld6) obj2;
        switch (b) {
            case 0:
                if (ld6Var2 != ld6Var) {
                    if (ld6Var3 != ld6Var) {
                        int i = ld6Var2.k;
                        int i2 = ld6Var3.k;
                        if (i == i2) {
                            return ld6Var2.a.compareTo(ld6Var3.a);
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
                if (ld6Var2 != ld6Var) {
                    if (ld6Var3 != ld6Var) {
                        List list = b8c.N;
                        int indexOf = list.indexOf(ld6Var2.f);
                        int indexOf2 = list.indexOf(ld6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ld6Var2.k;
                            int i4 = ld6Var3.k;
                            if (i3 == i4) {
                                return ld6Var2.a.compareTo(ld6Var3.a);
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
