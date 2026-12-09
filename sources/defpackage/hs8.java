package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class hs8 extends ly4 {
    private static final hs8 DEFAULT_INSTANCE;
    private static volatile b68 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private bx5 strings_ = a59.d;

    static {
        hs8 hs8Var = new hs8();
        DEFAULT_INSTANCE = hs8Var;
        ly4.j(hs8.class, hs8Var);
    }

    public static hs8 m() {
        return DEFAULT_INSTANCE;
    }

    public static gs8 o() {
        return (gs8) ((jy4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        b68 b68Var;
        switch (js8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new cb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new hs8();
            case 4:
                return new jy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                b68 b68Var2 = PARSER;
                if (b68Var2 == null) {
                    synchronized (hs8.class) {
                        b68 b68Var3 = PARSER;
                        b68Var = b68Var3;
                        if (b68Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            b68Var = obj;
                        }
                    }
                    return b68Var;
                }
                return b68Var2;
            default:
                c9d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        bx5 bx5Var = this.strings_;
        boolean z = ((t3) bx5Var).a;
        a59 a59Var = bx5Var;
        if (!z) {
            int size = bx5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            a59 j = ((a59) bx5Var).j(i);
            this.strings_ = j;
            a59Var = j;
        }
        Charset charset = cx5.a;
        if (a59Var instanceof ArrayList) {
            ((ArrayList) a59Var).ensureCapacity(set.size() + a59Var.size());
        }
        int size2 = a59Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (a59Var.size() - size2) + " is null.";
                for (int size3 = a59Var.size() - 1; size3 >= size2; size3--) {
                    a59Var.remove(size3);
                }
                c9d.i(str);
                return;
            }
            a59Var.add(obj);
        }
    }

    public final bx5 n() {
        return this.strings_;
    }
}
