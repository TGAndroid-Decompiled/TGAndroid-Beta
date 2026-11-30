package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class im8 extends gv4 {
    private static final im8 DEFAULT_INSTANCE;
    private static volatile d08 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private os5 strings_ = vy8.d;

    static {
        im8 im8Var = new im8();
        DEFAULT_INSTANCE = im8Var;
        gv4.j(im8.class, im8Var);
    }

    public static im8 m() {
        return DEFAULT_INSTANCE;
    }

    public static hm8 o() {
        return (hm8) ((ev4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        d08 d08Var;
        switch (km8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new d59(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new im8();
            case 4:
                return new ev4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                d08 d08Var2 = PARSER;
                if (d08Var2 == null) {
                    synchronized (im8.class) {
                        d08 d08Var3 = PARSER;
                        d08Var = d08Var3;
                        if (d08Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            d08Var = obj;
                        }
                    }
                    return d08Var;
                }
                return d08Var2;
            default:
                m6d.a();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        os5 os5Var = this.strings_;
        boolean z = ((t3) os5Var).a;
        vy8 vy8Var = os5Var;
        if (!z) {
            int size = os5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            vy8 j = ((vy8) os5Var).j(i);
            this.strings_ = j;
            vy8Var = j;
        }
        Charset charset = ps5.a;
        if (vy8Var instanceof ArrayList) {
            ((ArrayList) vy8Var).ensureCapacity(set.size() + vy8Var.size());
        }
        int size2 = vy8Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (vy8Var.size() - size2) + " is null.";
                for (int size3 = vy8Var.size() - 1; size3 >= size2; size3--) {
                    vy8Var.remove(size3);
                }
                m6d.h(str);
                return;
            }
            vy8Var.add(obj);
        }
    }

    public final os5 n() {
        return this.strings_;
    }
}
