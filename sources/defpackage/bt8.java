package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class bt8 extends az4 {
    private static final bt8 DEFAULT_INSTANCE;
    private static volatile v68 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private yx5 strings_ = v59.d;

    static {
        bt8 bt8Var = new bt8();
        DEFAULT_INSTANCE = bt8Var;
        az4.j(bt8.class, bt8Var);
    }

    public static bt8 m() {
        return DEFAULT_INSTANCE;
    }

    public static at8 o() {
        return (at8) ((yy4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        v68 v68Var;
        switch (dt8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new yb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new bt8();
            case 4:
                return new yy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                v68 v68Var2 = PARSER;
                if (v68Var2 == null) {
                    synchronized (bt8.class) {
                        v68 v68Var3 = PARSER;
                        v68Var = v68Var3;
                        if (v68Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            v68Var = obj;
                        }
                    }
                    return v68Var;
                }
                return v68Var2;
            default:
                zad.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        yx5 yx5Var = this.strings_;
        boolean z = ((t3) yx5Var).a;
        v59 v59Var = yx5Var;
        if (!z) {
            int size = yx5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            v59 j = ((v59) yx5Var).j(i);
            this.strings_ = j;
            v59Var = j;
        }
        Charset charset = zx5.a;
        if (v59Var instanceof ArrayList) {
            ((ArrayList) v59Var).ensureCapacity(set.size() + v59Var.size());
        }
        int size2 = v59Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (v59Var.size() - size2) + " is null.";
                for (int size3 = v59Var.size() - 1; size3 >= size2; size3--) {
                    v59Var.remove(size3);
                }
                zad.f(str);
                return;
            }
            v59Var.add(obj);
        }
    }

    public final yx5 n() {
        return this.strings_;
    }
}
