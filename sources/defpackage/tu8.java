package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class tu8 extends gz4 {
    private static final tu8 DEFAULT_INSTANCE;
    private static volatile o88 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private ly5 strings_ = r79.d;

    static {
        tu8 tu8Var = new tu8();
        DEFAULT_INSTANCE = tu8Var;
        gz4.j(tu8.class, tu8Var);
    }

    public static tu8 m() {
        return DEFAULT_INSTANCE;
    }

    public static su8 o() {
        return (su8) ((ez4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        o88 o88Var;
        switch (vu8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new wd9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new tu8();
            case 4:
                return new ez4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                o88 o88Var2 = PARSER;
                if (o88Var2 == null) {
                    synchronized (tu8.class) {
                        o88 o88Var3 = PARSER;
                        o88Var = o88Var3;
                        if (o88Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            o88Var = obj;
                        }
                    }
                    return o88Var;
                }
                return o88Var2;
            default:
                hed.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        ly5 ly5Var = this.strings_;
        boolean z = ((t3) ly5Var).a;
        r79 r79Var = ly5Var;
        if (!z) {
            int size = ly5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            r79 j = ((r79) ly5Var).j(i);
            this.strings_ = j;
            r79Var = j;
        }
        Charset charset = my5.a;
        if (r79Var instanceof ArrayList) {
            ((ArrayList) r79Var).ensureCapacity(set.size() + r79Var.size());
        }
        int size2 = r79Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (r79Var.size() - size2) + " is null.";
                for (int size3 = r79Var.size() - 1; size3 >= size2; size3--) {
                    r79Var.remove(size3);
                }
                hed.f(str);
                return;
            }
            r79Var.add(obj);
        }
    }

    public final ly5 n() {
        return this.strings_;
    }
}
