package defpackage;

import java.util.Comparator;
import java.util.List;
public final class kc6 implements Comparator {
    public final byte a;
    public final ro6 b;

    public kc6(ro6 ro6Var, byte b) {
        this.a = b;
        this.b = ro6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ro6 ro6Var = this.b;
        ro6 ro6Var2 = (ro6) obj;
        ro6 ro6Var3 = (ro6) obj2;
        switch (b) {
            case 0:
                if (ro6Var2 != ro6Var) {
                    if (ro6Var3 != ro6Var) {
                        int i = ro6Var2.k;
                        int i2 = ro6Var3.k;
                        if (i == i2) {
                            return ro6Var2.a.compareTo(ro6Var3.a);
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
                if (ro6Var2 != ro6Var) {
                    if (ro6Var3 != ro6Var) {
                        List list = yoc.R;
                        int indexOf = list.indexOf(ro6Var2.f);
                        int indexOf2 = list.indexOf(ro6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ro6Var2.k;
                            int i4 = ro6Var3.k;
                            if (i3 == i4) {
                                return ro6Var2.a.compareTo(ro6Var3.a);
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
