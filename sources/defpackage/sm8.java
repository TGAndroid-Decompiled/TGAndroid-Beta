package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class sm8 extends bw4 {
    private static final sm8 DEFAULT_INSTANCE;
    private static volatile p08 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private jt5 strings_ = ez8.d;

    static {
        sm8 sm8Var = new sm8();
        DEFAULT_INSTANCE = sm8Var;
        bw4.j(sm8.class, sm8Var);
    }

    public static sm8 m() {
        return DEFAULT_INSTANCE;
    }

    public static rm8 o() {
        return (rm8) ((zv4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        p08 p08Var;
        switch (um8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new k59(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new sm8();
            case 4:
                return new zv4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                p08 p08Var2 = PARSER;
                if (p08Var2 == null) {
                    synchronized (sm8.class) {
                        p08 p08Var3 = PARSER;
                        p08Var = p08Var3;
                        if (p08Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            p08Var = obj;
                        }
                    }
                    return p08Var;
                }
                return p08Var2;
            default:
                w3d.b();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        jt5 jt5Var = this.strings_;
        boolean z = ((t3) jt5Var).a;
        ez8 ez8Var = jt5Var;
        if (!z) {
            int size = jt5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            ez8 j = ((ez8) jt5Var).j(i);
            this.strings_ = j;
            ez8Var = j;
        }
        Charset charset = kt5.a;
        if (ez8Var instanceof ArrayList) {
            ((ArrayList) ez8Var).ensureCapacity(set.size() + ez8Var.size());
        }
        int size2 = ez8Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (ez8Var.size() - size2) + " is null.";
                for (int size3 = ez8Var.size() - 1; size3 >= size2; size3--) {
                    ez8Var.remove(size3);
                }
                w3d.j(str);
                return;
            }
            ez8Var.add(obj);
        }
    }

    public final jt5 n() {
        return this.strings_;
    }
}
