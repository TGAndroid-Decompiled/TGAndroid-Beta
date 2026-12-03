package defpackage;

import java.util.Comparator;
import java.util.List;
public final class i36 implements Comparator {
    public final byte a;
    public final nf6 b;

    public i36(nf6 nf6Var, byte b) {
        this.a = b;
        this.b = nf6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        nf6 nf6Var = this.b;
        nf6 nf6Var2 = (nf6) obj;
        nf6 nf6Var3 = (nf6) obj2;
        switch (b) {
            case 0:
                if (nf6Var2 != nf6Var) {
                    if (nf6Var3 != nf6Var) {
                        int i = nf6Var2.k;
                        int i2 = nf6Var3.k;
                        if (i == i2) {
                            return nf6Var2.a.compareTo(nf6Var3.a);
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
                if (nf6Var2 != nf6Var) {
                    if (nf6Var3 != nf6Var) {
                        List list = zac.N;
                        int indexOf = list.indexOf(nf6Var2.f);
                        int indexOf2 = list.indexOf(nf6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = nf6Var2.k;
                            int i4 = nf6Var3.k;
                            if (i3 == i4) {
                                return nf6Var2.a.compareTo(nf6Var3.a);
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
