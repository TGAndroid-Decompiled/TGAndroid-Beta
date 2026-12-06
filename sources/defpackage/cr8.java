package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class cr8 extends hy4 {
    private static final cr8 DEFAULT_INSTANCE;
    private static volatile t48 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private xv5 strings_ = p39.d;

    static {
        cr8 cr8Var = new cr8();
        DEFAULT_INSTANCE = cr8Var;
        hy4.j(cr8.class, cr8Var);
    }

    public static cr8 m() {
        return DEFAULT_INSTANCE;
    }

    public static br8 o() {
        return (br8) ((fy4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        t48 t48Var;
        switch (er8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new x99(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new cr8();
            case 4:
                return new fy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                t48 t48Var2 = PARSER;
                if (t48Var2 == null) {
                    synchronized (cr8.class) {
                        t48 t48Var3 = PARSER;
                        t48Var = t48Var3;
                        if (t48Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            t48Var = obj;
                        }
                    }
                    return t48Var;
                }
                return t48Var2;
            default:
                i8d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        xv5 xv5Var = this.strings_;
        boolean z = ((t3) xv5Var).a;
        p39 p39Var = xv5Var;
        if (!z) {
            int size = xv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            p39 j = ((p39) xv5Var).j(i);
            this.strings_ = j;
            p39Var = j;
        }
        Charset charset = yv5.a;
        if (p39Var instanceof ArrayList) {
            ((ArrayList) p39Var).ensureCapacity(set.size() + p39Var.size());
        }
        int size2 = p39Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (p39Var.size() - size2) + " is null.";
                for (int size3 = p39Var.size() - 1; size3 >= size2; size3--) {
                    p39Var.remove(size3);
                }
                i8d.i(str);
                return;
            }
            p39Var.add(obj);
        }
    }

    public final xv5 n() {
        return this.strings_;
    }
}
