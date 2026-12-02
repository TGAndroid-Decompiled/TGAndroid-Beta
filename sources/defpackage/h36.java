package defpackage;

import java.util.Comparator;
import java.util.List;
public final class h36 implements Comparator {
    public final byte a;
    public final mf6 b;

    public h36(mf6 mf6Var, byte b) {
        this.a = b;
        this.b = mf6Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        mf6 mf6Var = this.b;
        mf6 mf6Var2 = (mf6) obj;
        mf6 mf6Var3 = (mf6) obj2;
        switch (b) {
            case 0:
                if (mf6Var2 != mf6Var) {
                    if (mf6Var3 != mf6Var) {
                        int i = mf6Var2.k;
                        int i2 = mf6Var3.k;
                        if (i == i2) {
                            return mf6Var2.a.compareTo(mf6Var3.a);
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
                if (mf6Var2 != mf6Var) {
                    if (mf6Var3 != mf6Var) {
                        List list = zac.N;
                        int indexOf = list.indexOf(mf6Var2.f);
                        int indexOf2 = list.indexOf(mf6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                return indexOf - indexOf2;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = mf6Var2.k;
                            int i4 = mf6Var3.k;
                            if (i3 == i4) {
                                return mf6Var2.a.compareTo(mf6Var3.a);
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
