package defpackage;

import java.util.Comparator;
import java.util.List;
public final class nc6 implements Comparator {
    public final byte a;
    public final uo6 b;

    public nc6(uo6 uo6Var, byte b) {
        this.a = b;
        this.b = uo6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        uo6 uo6Var = this.b;
        uo6 uo6Var2 = (uo6) obj;
        uo6 uo6Var3 = (uo6) obj2;
        switch (b) {
            case 0:
                if (uo6Var2 != uo6Var) {
                    if (uo6Var3 != uo6Var) {
                        int i = uo6Var2.k;
                        int i2 = uo6Var3.k;
                        if (i == i2) {
                            return uo6Var2.a.compareTo(uo6Var3.a);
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
                if (uo6Var2 != uo6Var) {
                    if (uo6Var3 != uo6Var) {
                        List list = hqc.R;
                        int indexOf = list.indexOf(uo6Var2.f);
                        int indexOf2 = list.indexOf(uo6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = uo6Var2.k;
                            int i4 = uo6Var3.k;
                            if (i3 == i4) {
                                return uo6Var2.a.compareTo(uo6Var3.a);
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
