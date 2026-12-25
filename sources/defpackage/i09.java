package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class i09 extends f45 {
    private static final i09 DEFAULT_INSTANCE;
    private static volatile ae8 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private h46 strings_ = id9.d;

    static {
        i09 i09Var = new i09();
        DEFAULT_INSTANCE = i09Var;
        f45.j(i09.class, i09Var);
    }

    public static i09 m() {
        return DEFAULT_INSTANCE;
    }

    public static h09 o() {
        return (h09) ((d45) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        ae8 ae8Var;
        switch (k09.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new qj9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new i09();
            case 4:
                return new d45(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ae8 ae8Var2 = PARSER;
                if (ae8Var2 == null) {
                    synchronized (i09.class) {
                        ae8 ae8Var3 = PARSER;
                        ae8Var = ae8Var3;
                        if (ae8Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            ae8Var = obj;
                        }
                    }
                    return ae8Var;
                }
                return ae8Var2;
            default:
                pod.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        h46 h46Var = this.strings_;
        boolean z = ((t3) h46Var).a;
        id9 id9Var = h46Var;
        if (!z) {
            int size = h46Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            id9 h = ((id9) h46Var).h(i);
            this.strings_ = h;
            id9Var = h;
        }
        Charset charset = i46.a;
        if (id9Var instanceof ArrayList) {
            ((ArrayList) id9Var).ensureCapacity(set.size() + id9Var.size());
        }
        int size2 = id9Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (id9Var.size() - size2) + " is null.";
                for (int size3 = id9Var.size() - 1; size3 >= size2; size3--) {
                    id9Var.remove(size3);
                }
                pod.j(str);
                return;
            }
            id9Var.add(obj);
        }
    }

    public final h46 n() {
        return this.strings_;
    }
}
