package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class dt8 extends cz4 {
    private static final dt8 DEFAULT_INSTANCE;
    private static volatile x68 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private ay5 strings_ = x59.d;

    static {
        dt8 dt8Var = new dt8();
        DEFAULT_INSTANCE = dt8Var;
        cz4.j(dt8.class, dt8Var);
    }

    public static dt8 m() {
        return DEFAULT_INSTANCE;
    }

    public static ct8 o() {
        return (ct8) ((az4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        x68 x68Var;
        switch (ft8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new ac9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new dt8();
            case 4:
                return new az4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                x68 x68Var2 = PARSER;
                if (x68Var2 == null) {
                    synchronized (dt8.class) {
                        x68 x68Var3 = PARSER;
                        x68Var = x68Var3;
                        if (x68Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            x68Var = obj;
                        }
                    }
                    return x68Var;
                }
                return x68Var2;
            default:
                bbd.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        ay5 ay5Var = this.strings_;
        boolean z = ((t3) ay5Var).a;
        x59 x59Var = ay5Var;
        if (!z) {
            int size = ay5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            x59 j = ((x59) ay5Var).j(i);
            this.strings_ = j;
            x59Var = j;
        }
        Charset charset = by5.a;
        if (x59Var instanceof ArrayList) {
            ((ArrayList) x59Var).ensureCapacity(set.size() + x59Var.size());
        }
        int size2 = x59Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (x59Var.size() - size2) + " is null.";
                for (int size3 = x59Var.size() - 1; size3 >= size2; size3--) {
                    x59Var.remove(size3);
                }
                bbd.f(str);
                return;
            }
            x59Var.add(obj);
        }
    }

    public final ay5 n() {
        return this.strings_;
    }
}
