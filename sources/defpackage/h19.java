package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class h19 extends h45 {
    private static final h19 DEFAULT_INSTANCE;
    private static volatile af8 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private k46 strings_ = he9.d;

    static {
        h19 h19Var = new h19();
        DEFAULT_INSTANCE = h19Var;
        h45.j(h19.class, h19Var);
    }

    public static h19 m() {
        return DEFAULT_INSTANCE;
    }

    public static g19 o() {
        return (g19) ((f45) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        af8 af8Var;
        switch (j19.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new rk9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new h19();
            case 4:
                return new f45(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                af8 af8Var2 = PARSER;
                if (af8Var2 == null) {
                    synchronized (h19.class) {
                        af8 af8Var3 = PARSER;
                        af8Var = af8Var3;
                        if (af8Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            af8Var = obj;
                        }
                    }
                    return af8Var;
                }
                return af8Var2;
            default:
                uod.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        k46 k46Var = this.strings_;
        boolean z = ((t3) k46Var).a;
        he9 he9Var = k46Var;
        if (!z) {
            int size = k46Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            he9 h = ((he9) k46Var).h(i);
            this.strings_ = h;
            he9Var = h;
        }
        Charset charset = l46.a;
        if (he9Var instanceof ArrayList) {
            ((ArrayList) he9Var).ensureCapacity(set.size() + he9Var.size());
        }
        int size2 = he9Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (he9Var.size() - size2) + " is null.";
                for (int size3 = he9Var.size() - 1; size3 >= size2; size3--) {
                    he9Var.remove(size3);
                }
                uod.j(str);
                return;
            }
            he9Var.add(obj);
        }
    }

    public final k46 n() {
        return this.strings_;
    }
}
