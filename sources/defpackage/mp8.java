package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class mp8 extends tx4 {
    private static final mp8 DEFAULT_INSTANCE;
    private static volatile f38 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private kv5 strings_ = z19.d;

    static {
        mp8 mp8Var = new mp8();
        DEFAULT_INSTANCE = mp8Var;
        tx4.j(mp8.class, mp8Var);
    }

    public static mp8 m() {
        return DEFAULT_INSTANCE;
    }

    public static lp8 o() {
        return (lp8) ((rx4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        f38 f38Var;
        switch (op8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new f89(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new mp8();
            case 4:
                return new rx4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                f38 f38Var2 = PARSER;
                if (f38Var2 == null) {
                    synchronized (mp8.class) {
                        f38 f38Var3 = PARSER;
                        f38Var = f38Var3;
                        if (f38Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            f38Var = obj;
                        }
                    }
                    return f38Var;
                }
                return f38Var2;
            default:
                h7d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        kv5 kv5Var = this.strings_;
        boolean z = ((t3) kv5Var).a;
        z19 z19Var = kv5Var;
        if (!z) {
            int size = kv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            z19 j = ((z19) kv5Var).j(i);
            this.strings_ = j;
            z19Var = j;
        }
        Charset charset = lv5.a;
        if (z19Var instanceof ArrayList) {
            ((ArrayList) z19Var).ensureCapacity(set.size() + z19Var.size());
        }
        int size2 = z19Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (z19Var.size() - size2) + " is null.";
                for (int size3 = z19Var.size() - 1; size3 >= size2; size3--) {
                    z19Var.remove(size3);
                }
                h7d.j(str);
                return;
            }
            z19Var.add(obj);
        }
    }

    public final kv5 n() {
        return this.strings_;
    }
}
