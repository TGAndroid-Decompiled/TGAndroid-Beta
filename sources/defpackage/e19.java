package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class e19 extends c45 {
    private static final e19 DEFAULT_INSTANCE;
    private static volatile ve8 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private c46 strings_ = ee9.d;

    static {
        e19 e19Var = new e19();
        DEFAULT_INSTANCE = e19Var;
        c45.j(e19.class, e19Var);
    }

    public static e19 m() {
        return DEFAULT_INSTANCE;
    }

    public static d19 o() {
        return (d19) ((a45) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        ve8 ve8Var;
        switch (g19.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new lk9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new e19();
            case 4:
                return new a45(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ve8 ve8Var2 = PARSER;
                if (ve8Var2 == null) {
                    synchronized (e19.class) {
                        ve8 ve8Var3 = PARSER;
                        ve8Var = ve8Var3;
                        if (ve8Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            ve8Var = obj;
                        }
                    }
                    return ve8Var;
                }
                return ve8Var2;
            default:
                yaf.a();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        c46 c46Var = this.strings_;
        boolean z = ((t3) c46Var).a;
        ee9 ee9Var = c46Var;
        if (!z) {
            int size = c46Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            ee9 h = ((ee9) c46Var).h(i);
            this.strings_ = h;
            ee9Var = h;
        }
        Charset charset = d46.a;
        if (ee9Var instanceof ArrayList) {
            ((ArrayList) ee9Var).ensureCapacity(set.size() + ee9Var.size());
        }
        int size2 = ee9Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (ee9Var.size() - size2) + " is null.";
                for (int size3 = ee9Var.size() - 1; size3 >= size2; size3--) {
                    ee9Var.remove(size3);
                }
                yaf.i(str);
                return;
            }
            ee9Var.add(obj);
        }
    }

    public final c46 n() {
        return this.strings_;
    }
}
