package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class ro8 extends xw4 {
    private static final ro8 DEFAULT_INSTANCE;
    private static volatile l28 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private mn6 preferences_ = mn6.b;

    static {
        ro8 ro8Var = new ro8();
        DEFAULT_INSTANCE = ro8Var;
        xw4.j(ro8.class, ro8Var);
    }

    public static po8 n() {
        return (po8) ((vw4) DEFAULT_INSTANCE.c(5));
    }

    public static ro8 o(FileInputStream fileInputStream) {
        ro8 ro8Var = DEFAULT_INSTANCE;
        xl2 xl2Var = new xl2(fileInputStream);
        b94 a = b94.a();
        xw4 i = ro8Var.i();
        try {
            d19 d19Var = d19.c;
            d19Var.getClass();
            vy9 a2 = d19Var.a(i.getClass());
            mf0 mf0Var = xl2Var.b;
            if (mf0Var == null) {
                mf0Var = new mf0(xl2Var);
            }
            a2.h(i, mf0Var, a);
            a2.c(i);
            if (xw4.f(i, true)) {
                return (ro8) i;
            }
            throw new IOException(new fec().getMessage());
        } catch (bv5 e) {
            if (e.a) {
                throw new IOException(e.getMessage(), e);
            }
            throw e;
        } catch (fec e2) {
            throw new IOException(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof bv5) {
                throw ((bv5) e3.getCause());
            }
            throw new IOException(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof bv5) {
                throw ((bv5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        l28 l28Var;
        switch (vo8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new i79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", qo8.a});
            case 3:
                return new ro8();
            case 4:
                return new vw4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                l28 l28Var2 = PARSER;
                if (l28Var2 == null) {
                    synchronized (ro8.class) {
                        l28 l28Var3 = PARSER;
                        l28Var = l28Var3;
                        if (l28Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            l28Var = obj;
                        }
                    }
                    return l28Var;
                }
                return l28Var2;
            default:
                p5d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final mn6 m() {
        mn6 mn6Var = this.preferences_;
        if (!mn6Var.a) {
            mn6 c = mn6Var.c();
            this.preferences_ = c;
            return c;
        }
        return mn6Var;
    }
}
