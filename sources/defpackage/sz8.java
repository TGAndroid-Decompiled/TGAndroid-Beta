package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class sz8 extends d35 {
    private static final sz8 DEFAULT_INSTANCE;
    private static volatile ld8 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private kw6 preferences_ = kw6.b;

    static {
        sz8 sz8Var = new sz8();
        DEFAULT_INSTANCE = sz8Var;
        d35.j(sz8.class, sz8Var);
    }

    public static qz8 n() {
        return (qz8) ((b35) DEFAULT_INSTANCE.c(5));
    }

    public static sz8 o(FileInputStream fileInputStream) {
        sz8 sz8Var = DEFAULT_INSTANCE;
        jo2 jo2Var = new jo2(fileInputStream);
        ee4 a = ee4.a();
        d35 i = sz8Var.i();
        try {
            oc9 oc9Var = oc9.c;
            oc9Var.getClass();
            vaa a2 = oc9Var.a(i.getClass());
            wg0 wg0Var = jo2Var.b;
            if (wg0Var == null) {
                wg0Var = new wg0(jo2Var);
            }
            a2.i(i, wg0Var, a);
            a2.c(i);
            if (d35.f(i, true)) {
                return (sz8) i;
            }
            throw new IOException(new esc().getMessage());
        } catch (esc e) {
            throw new IOException(e.getMessage());
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof r36) {
                throw ((r36) e2.getCause());
            }
            throw e2;
        } catch (r36 e3) {
            if (e3.a) {
                throw new IOException(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof r36) {
                throw ((r36) e4.getCause());
            }
            throw new IOException(e4.getMessage(), e4);
        }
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
                return new wi9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", rz8.a});
            case 3:
                return new sz8();
            case 4:
                return new b35(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ld8 ld8Var2 = PARSER;
                if (ld8Var2 == null) {
                    synchronized (sz8.class) {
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

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final kw6 m() {
        kw6 kw6Var = this.preferences_;
        if (!kw6Var.a) {
            kw6 c = kw6Var.c();
            this.preferences_ = c;
            return c;
        }
        return kw6Var;
    }
}
