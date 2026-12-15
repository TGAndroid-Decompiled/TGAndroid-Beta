package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class at8 extends zy4 {
    private static final at8 DEFAULT_INSTANCE;
    private static volatile u68 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private xx5 strings_ = u59.d;

    static {
        at8 at8Var = new at8();
        DEFAULT_INSTANCE = at8Var;
        zy4.j(at8.class, at8Var);
    }

    public static at8 m() {
        return DEFAULT_INSTANCE;
    }

    public static zs8 o() {
        return (zs8) ((xy4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        u68 u68Var;
        switch (ct8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new xb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new at8();
            case 4:
                return new xy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                u68 u68Var2 = PARSER;
                if (u68Var2 == null) {
                    synchronized (at8.class) {
                        u68 u68Var3 = PARSER;
                        u68Var = u68Var3;
                        if (u68Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            u68Var = obj;
                        }
                    }
                    return u68Var;
                }
                return u68Var2;
            default:
                xad.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        xx5 xx5Var = this.strings_;
        boolean z = ((t3) xx5Var).a;
        u59 u59Var = xx5Var;
        if (!z) {
            int size = xx5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            u59 j = ((u59) xx5Var).j(i);
            this.strings_ = j;
            u59Var = j;
        }
        Charset charset = yx5.a;
        if (u59Var instanceof ArrayList) {
            ((ArrayList) u59Var).ensureCapacity(set.size() + u59Var.size());
        }
        int size2 = u59Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (u59Var.size() - size2) + " is null.";
                for (int size3 = u59Var.size() - 1; size3 >= size2; size3--) {
                    u59Var.remove(size3);
                }
                xad.f(str);
                return;
            }
            u59Var.add(obj);
        }
    }

    public final xx5 n() {
        return this.strings_;
    }
}
