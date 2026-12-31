package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;
public final class op8 extends mx4 {
    private static final op8 DEFAULT_INSTANCE;
    private static volatile j48 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private fv5 strings_ = r19.d;

    static {
        op8 op8Var = new op8();
        DEFAULT_INSTANCE = op8Var;
        mx4.j(op8.class, op8Var);
    }

    public static op8 m() {
        return DEFAULT_INSTANCE;
    }

    public static np8 o() {
        return (np8) ((kx4) DEFAULT_INSTANCE.c(5));
    }

    @Override
    public final Object c(int i) {
        j48 j48Var;
        switch (qp8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new v79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 3:
                return new op8();
            case 4:
                return new kx4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                j48 j48Var2 = PARSER;
                if (j48Var2 == null) {
                    synchronized (op8.class) {
                        j48 j48Var3 = PARSER;
                        j48Var = j48Var3;
                        if (j48Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            j48Var = obj;
                        }
                    }
                    return j48Var;
                }
                return j48Var2;
            default:
                scg.a();
                return null;
        }
    }

    public final void l(Set set) {
        int i;
        fv5 fv5Var = this.strings_;
        boolean z = ((u3) fv5Var).a;
        r19 r19Var = fv5Var;
        if (!z) {
            int size = fv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            r19 h = ((r19) fv5Var).h(i);
            this.strings_ = h;
            r19Var = h;
        }
        Charset charset = gv5.a;
        if (r19Var instanceof ArrayList) {
            ((ArrayList) r19Var).ensureCapacity(set.size() + r19Var.size());
        }
        int size2 = r19Var.size();
        for (Object obj : set) {
            if (obj == null) {
                String str = "Element at index " + (r19Var.size() - size2) + " is null.";
                for (int size3 = r19Var.size() - 1; size3 >= size2; size3--) {
                    r19Var.remove(size3);
                }
                scg.i(str);
                return;
            }
            r19Var.add(obj);
        }
    }

    public final fv5 n() {
        return this.strings_;
    }
}
