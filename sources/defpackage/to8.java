package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class to8 extends xw4 {
    private static final to8 DEFAULT_INSTANCE;
    private static volatile l28 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private ou5 strings_ = e19.d;

    static {
        to8 to8Var = new to8();
        DEFAULT_INSTANCE = to8Var;
        xw4.j(to8.class, to8Var);
    }

    public static to8 m() {
        return DEFAULT_INSTANCE;
    }

    public static so8 o() {
        return (so8) ((vw4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        l28 l28Var;
        switch (vo8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new i79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new to8();
            case 4:
                return new vw4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                l28 l28Var2 = PARSER;
                if (l28Var2 == null) {
                    synchronized (to8.class) {
                        l28 l28Var3 = PARSER;
                        l28Var = l28Var3;
                        if (l28Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            l28Var = obj;
                        }
                    }
                    return l28Var;
                }
                return l28Var2;
            default:
                p5d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        ou5 ou5Var = this.strings_;
        boolean z = ((t3) ou5Var).a;
        e19 e19Var = ou5Var;
        if (!z) {
            int size = ou5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            e19 j = ((e19) ou5Var).j(i);
            this.strings_ = j;
            e19Var = j;
        }
        Charset charset = pu5.a;
        if (e19Var instanceof ArrayList) {
            ((ArrayList) e19Var).ensureCapacity(set.size() + e19Var.size());
        }
        int size2 = e19Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (e19Var.size() - size2) + " is null.";
                for (int size3 = e19Var.size() - 1; size3 >= size2; size3--) {
                    e19Var.remove(size3);
                }
                p5d.j(str);
                return;
            }
            e19Var.add(obj);
        }
    }

    public final ou5 n() {
        return this.strings_;
    }
}
