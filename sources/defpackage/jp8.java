package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class jp8 extends rx4 {
    private static final jp8 DEFAULT_INSTANCE;
    private static volatile e38 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private fo6 preferences_ = fo6.b;

    static {
        jp8 jp8Var = new jp8();
        DEFAULT_INSTANCE = jp8Var;
        rx4.j(jp8.class, jp8Var);
    }

    public static hp8 n() {
        return (hp8) ((px4) DEFAULT_INSTANCE.c(5));
    }

    public static jp8 o(FileInputStream fileInputStream) {
        jp8 jp8Var = DEFAULT_INSTANCE;
        lm2 lm2Var = new lm2(fileInputStream);
        w94 a = w94.a();
        rx4 i = jp8Var.i();
        try {
            x19 x19Var = x19.c;
            x19Var.getClass();
            oz9 a2 = x19Var.a(i.getClass());
            zf0 zf0Var = lm2Var.b;
            if (zf0Var == null) {
                zf0Var = new zf0(lm2Var);
            }
            a2.h(i, zf0Var, a);
            a2.c(i);
            if (rx4.f(i, true)) {
                return (jp8) i;
            }
            throw new IOException(new efc().getMessage());
        } catch (efc e) {
            throw new IOException(e.getMessage());
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof vv5) {
                throw ((vv5) e2.getCause());
            }
            throw e2;
        } catch (vv5 e3) {
            if (e3.a) {
                throw new IOException(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof vv5) {
                throw ((vv5) e4.getCause());
            }
            throw new IOException(e4.getMessage(), e4);
        }
    }

    @Override
    public final Object c(int i) {
        e38 e38Var;
        switch (np8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new e89(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", ip8.a});
            case 3:
                return new jp8();
            case 4:
                return new px4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e38 e38Var2 = PARSER;
                if (e38Var2 == null) {
                    synchronized (jp8.class) {
                        e38 e38Var3 = PARSER;
                        e38Var = e38Var3;
                        if (e38Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            e38Var = obj;
                        }
                    }
                    return e38Var;
                }
                return e38Var2;
            default:
                g7d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final fo6 m() {
        fo6 fo6Var = this.preferences_;
        if (!fo6Var.a) {
            fo6 c = fo6Var.c();
            this.preferences_ = c;
            return c;
        }
        return fo6Var;
    }
}
