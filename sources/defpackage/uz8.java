package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class uz8 extends d35 {
    private static final uz8 DEFAULT_INSTANCE;
    private static volatile ld8 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private d36 strings_ = pc9.d;

    static {
        uz8 uz8Var = new uz8();
        DEFAULT_INSTANCE = uz8Var;
        d35.j(uz8.class, uz8Var);
    }

    public static uz8 m() {
        return DEFAULT_INSTANCE;
    }

    public static tz8 o() {
        return (tz8) ((b35) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        ld8 ld8Var;
        switch (wz8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new wi9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new uz8();
            case 4:
                return new b35(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ld8 ld8Var2 = PARSER;
                if (ld8Var2 == null) {
                    synchronized (uz8.class) {
                        ld8 ld8Var3 = PARSER;
                        ld8Var = ld8Var3;
                        if (ld8Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            ld8Var = obj;
                        }
                    }
                    return ld8Var;
                }
                return ld8Var2;
            default:
                hpd.a();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        d36 d36Var = this.strings_;
        boolean z = ((t3) d36Var).a;
        pc9 pc9Var = d36Var;
        if (!z) {
            int size = d36Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            pc9 j = ((pc9) d36Var).j(i);
            this.strings_ = j;
            pc9Var = j;
        }
        Charset charset = e36.a;
        if (pc9Var instanceof ArrayList) {
            ((ArrayList) pc9Var).ensureCapacity(set.size() + pc9Var.size());
        }
        int size2 = pc9Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (pc9Var.size() - size2) + " is null.";
                for (int size3 = pc9Var.size() - 1; size3 >= size2; size3--) {
                    pc9Var.remove(size3);
                }
                ild.c(str);
                return;
            }
            pc9Var.add(obj);
        }
    }

    public final d36 n() {
        return this.strings_;
    }
}
