package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class rn8 extends bw4 {
    private static final rn8 DEFAULT_INSTANCE;
    private static volatile k18 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private rt5 strings_ = e09.d;

    static {
        rn8 rn8Var = new rn8();
        DEFAULT_INSTANCE = rn8Var;
        bw4.j(rn8.class, rn8Var);
    }

    public static rn8 m() {
        return DEFAULT_INSTANCE;
    }

    public static qn8 o() {
        return (qn8) ((zv4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        k18 k18Var;
        switch (tn8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new j69(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new rn8();
            case 4:
                return new zv4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                k18 k18Var2 = PARSER;
                if (k18Var2 == null) {
                    synchronized (rn8.class) {
                        k18 k18Var3 = PARSER;
                        k18Var = k18Var3;
                        if (k18Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            k18Var = obj;
                        }
                    }
                    return k18Var;
                }
                return k18Var2;
            default:
                p4d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        rt5 rt5Var = this.strings_;
        boolean z = ((t3) rt5Var).a;
        e09 e09Var = rt5Var;
        if (!z) {
            int size = rt5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            e09 j = ((e09) rt5Var).j(i);
            this.strings_ = j;
            e09Var = j;
        }
        Charset charset = st5.a;
        if (e09Var instanceof ArrayList) {
            ((ArrayList) e09Var).ensureCapacity(set.size() + e09Var.size());
        }
        int size2 = e09Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (e09Var.size() - size2) + " is null.";
                for (int size3 = e09Var.size() - 1; size3 >= size2; size3--) {
                    e09Var.remove(size3);
                }
                p4d.j(str);
                return;
            }
            e09Var.add(obj);
        }
    }

    public final rt5 n() {
        return this.strings_;
    }
}
