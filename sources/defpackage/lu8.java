package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class lu8 extends c05 {
    private static final lu8 DEFAULT_INSTANCE;
    private static volatile t88 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private py5 strings_ = z69.d;

    static {
        lu8 lu8Var = new lu8();
        DEFAULT_INSTANCE = lu8Var;
        c05.j(lu8.class, lu8Var);
    }

    public static lu8 m() {
        return DEFAULT_INSTANCE;
    }

    public static ku8 o() {
        return (ku8) ((a05) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        t88 t88Var;
        switch (nu8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new dd9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new lu8();
            case 4:
                return new a05(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                t88 t88Var2 = PARSER;
                if (t88Var2 == null) {
                    synchronized (lu8.class) {
                        t88 t88Var3 = PARSER;
                        t88Var = t88Var3;
                        if (t88Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            t88Var = obj;
                        }
                    }
                    return t88Var;
                }
                return t88Var2;
            default:
                i3g.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        py5 py5Var = this.strings_;
        boolean z = ((t3) py5Var).a;
        z69 z69Var = py5Var;
        if (!z) {
            int size = py5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            z69 h = ((z69) py5Var).h(i);
            this.strings_ = h;
            z69Var = h;
        }
        Charset charset = qy5.a;
        if (z69Var instanceof ArrayList) {
            ((ArrayList) z69Var).ensureCapacity(set.size() + z69Var.size());
        }
        int size2 = z69Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (z69Var.size() - size2) + " is null.";
                for (int size3 = z69Var.size() - 1; size3 >= size2; size3--) {
                    z69Var.remove(size3);
                }
                i3g.j(str);
                return;
            }
            z69Var.add(obj);
        }
    }

    public final py5 n() {
        return this.strings_;
    }
}
