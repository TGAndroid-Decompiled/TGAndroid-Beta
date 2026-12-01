package defpackage;

import java.util.Comparator;
import java.util.List;
public final class m26 implements Comparator {
    public final byte a;
    public final re6 b;

    public m26(re6 re6Var, byte b) {
        this.a = b;
        this.b = re6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        re6 re6Var = this.b;
        re6 re6Var2 = (re6) obj;
        re6 re6Var3 = (re6) obj2;
        switch (b) {
            case 0:
                if (re6Var2 != re6Var) {
                    if (re6Var3 != re6Var) {
                        int i = re6Var2.k;
                        int i2 = re6Var3.k;
                        if (i == i2) {
                            return re6Var2.a.compareTo(re6Var3.a);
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
                if (re6Var2 != re6Var) {
                    if (re6Var3 != re6Var) {
                        List list = aac.N;
                        int indexOf = list.indexOf(re6Var2.f);
                        int indexOf2 = list.indexOf(re6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = re6Var2.k;
                            int i4 = re6Var3.k;
                            if (i3 == i4) {
                                return re6Var2.a.compareTo(re6Var3.a);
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
