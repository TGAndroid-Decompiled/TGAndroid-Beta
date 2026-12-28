package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class ts8 extends b05 {
    private static final ts8 DEFAULT_INSTANCE;
    private static volatile b78 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private oy5 strings_ = h59.d;

    static {
        ts8 ts8Var = new ts8();
        DEFAULT_INSTANCE = ts8Var;
        b05.j(ts8.class, ts8Var);
    }

    public static ts8 m() {
        return DEFAULT_INSTANCE;
    }

    public static ss8 o() {
        return (ss8) ((zz4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        b78 b78Var;
        switch (vs8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new kb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new ts8();
            case 4:
                return new zz4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                b78 b78Var2 = PARSER;
                if (b78Var2 == null) {
                    synchronized (ts8.class) {
                        b78 b78Var3 = PARSER;
                        b78Var = b78Var3;
                        if (b78Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            b78Var = obj;
                        }
                    }
                    return b78Var;
                }
                return b78Var2;
            default:
                i1g.a();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        oy5 oy5Var = this.strings_;
        boolean z = ((t3) oy5Var).a;
        h59 h59Var = oy5Var;
        if (!z) {
            int size = oy5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            h59 h = ((h59) oy5Var).h(i);
            this.strings_ = h;
            h59Var = h;
        }
        Charset charset = py5.a;
        if (h59Var instanceof ArrayList) {
            ((ArrayList) h59Var).ensureCapacity(set.size() + h59Var.size());
        }
        int size2 = h59Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (h59Var.size() - size2) + " is null.";
                for (int size3 = h59Var.size() - 1; size3 >= size2; size3--) {
                    h59Var.remove(size3);
                }
                i1g.h(str);
                return;
            }
            h59Var.add(obj);
        }
    }

    public final oy5 n() {
        return this.strings_;
    }
}
