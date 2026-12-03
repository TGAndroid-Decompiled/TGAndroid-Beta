package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class lp8 extends rx4 {
    private static final lp8 DEFAULT_INSTANCE;
    private static volatile e38 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private iv5 strings_ = y19.d;

    static {
        lp8 lp8Var = new lp8();
        DEFAULT_INSTANCE = lp8Var;
        rx4.j(lp8.class, lp8Var);
    }

    public static lp8 m() {
        return DEFAULT_INSTANCE;
    }

    public static kp8 o() {
        return (kp8) ((px4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        e38 e38Var;
        switch (np8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new e89(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new lp8();
            case 4:
                return new px4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e38 e38Var2 = PARSER;
                if (e38Var2 == null) {
                    synchronized (lp8.class) {
                        e38 e38Var3 = PARSER;
                        e38Var = e38Var3;
                        if (e38Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            e38Var = obj;
                        }
                    }
                    return e38Var;
                }
                return e38Var2;
            default:
                g7d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        iv5 iv5Var = this.strings_;
        boolean z = ((t3) iv5Var).a;
        y19 y19Var = iv5Var;
        if (!z) {
            int size = iv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            y19 j = ((y19) iv5Var).j(i);
            this.strings_ = j;
            y19Var = j;
        }
        Charset charset = jv5.a;
        if (y19Var instanceof ArrayList) {
            ((ArrayList) y19Var).ensureCapacity(set.size() + y19Var.size());
        }
        int size2 = y19Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (y19Var.size() - size2) + " is null.";
                for (int size3 = y19Var.size() - 1; size3 >= size2; size3--) {
                    y19Var.remove(size3);
                }
                g7d.j(str);
                return;
            }
            y19Var.add(obj);
        }
    }

    public final iv5 n() {
        return this.strings_;
    }
}
