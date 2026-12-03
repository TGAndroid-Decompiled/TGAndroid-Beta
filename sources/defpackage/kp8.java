package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class kp8 extends tx4 {
    private static final kp8 DEFAULT_INSTANCE;
    private static volatile f38 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private ho6 preferences_ = ho6.b;

    static {
        kp8 kp8Var = new kp8();
        DEFAULT_INSTANCE = kp8Var;
        tx4.j(kp8.class, kp8Var);
    }

    public static ip8 n() {
        return (ip8) ((rx4) DEFAULT_INSTANCE.c(5));
    }

    public static kp8 o(FileInputStream fileInputStream) {
        kp8 kp8Var = DEFAULT_INSTANCE;
        mm2 mm2Var = new mm2(fileInputStream);
        x94 a = x94.a();
        tx4 i = kp8Var.i();
        try {
            y19 y19Var = y19.c;
            y19Var.getClass();
            pz9 a2 = y19Var.a(i.getClass());
            ag0 ag0Var = mm2Var.b;
            if (ag0Var == null) {
                ag0Var = new ag0(mm2Var);
            }
            a2.h(i, ag0Var, a);
            a2.c(i);
            if (tx4.f(i, true)) {
                return (kp8) i;
            }
            throw new IOException(new ffc().getMessage());
        } catch (ffc e) {
            throw new IOException(e.getMessage());
        } catch (IOException e2) {
            if (e2.getCause() instanceof xv5) {
                throw ((xv5) e2.getCause());
            }
            throw new IOException(e2.getMessage(), e2);
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof xv5) {
                throw ((xv5) e3.getCause());
            }
            throw e3;
        } catch (xv5 e4) {
            if (e4.a) {
                throw new IOException(e4.getMessage(), e4);
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        f38 f38Var;
        switch (op8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new f89(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", jp8.a});
            case 3:
                return new kp8();
            case 4:
                return new rx4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                f38 f38Var2 = PARSER;
                if (f38Var2 == null) {
                    synchronized (kp8.class) {
                        f38 f38Var3 = PARSER;
                        f38Var = f38Var3;
                        if (f38Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            f38Var = obj;
                        }
                    }
                    return f38Var;
                }
                return f38Var2;
            default:
                h7d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final ho6 m() {
        ho6 ho6Var = this.preferences_;
        if (!ho6Var.a) {
            ho6 c = ho6Var.c();
            this.preferences_ = c;
            return c;
        }
        return ho6Var;
    }
}
