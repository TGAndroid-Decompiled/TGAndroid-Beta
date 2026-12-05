package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class vq8 extends by4 {
    private static final vq8 DEFAULT_INSTANCE;
    private static volatile n48 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private sv5 strings_ = g39.d;

    static {
        vq8 vq8Var = new vq8();
        DEFAULT_INSTANCE = vq8Var;
        by4.j(vq8.class, vq8Var);
    }

    public static vq8 m() {
        return DEFAULT_INSTANCE;
    }

    public static uq8 o() {
        return (uq8) ((zx4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        n48 n48Var;
        switch (xq8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new o99(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new vq8();
            case 4:
                return new zx4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                n48 n48Var2 = PARSER;
                if (n48Var2 == null) {
                    synchronized (vq8.class) {
                        n48 n48Var3 = PARSER;
                        n48Var = n48Var3;
                        if (n48Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            n48Var = obj;
                        }
                    }
                    return n48Var;
                }
                return n48Var2;
            default:
                b8d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        sv5 sv5Var = this.strings_;
        boolean z = ((t3) sv5Var).a;
        g39 g39Var = sv5Var;
        if (!z) {
            int size = sv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            g39 j = ((g39) sv5Var).j(i);
            this.strings_ = j;
            g39Var = j;
        }
        Charset charset = tv5.a;
        if (g39Var instanceof ArrayList) {
            ((ArrayList) g39Var).ensureCapacity(set.size() + g39Var.size());
        }
        int size2 = g39Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (g39Var.size() - size2) + " is null.";
                for (int size3 = g39Var.size() - 1; size3 >= size2; size3--) {
                    g39Var.remove(size3);
                }
                b8d.i(str);
                return;
            }
            g39Var.add(obj);
        }
    }

    public final sv5 n() {
        return this.strings_;
    }
}
