package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class c19 extends c45 {
    private static final c19 DEFAULT_INSTANCE;
    private static volatile ve8 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private ox6 preferences_ = ox6.b;

    static {
        c19 c19Var = new c19();
        DEFAULT_INSTANCE = c19Var;
        c45.j(c19.class, c19Var);
    }

    public static a19 n() {
        return (a19) ((a45) DEFAULT_INSTANCE.c(5));
    }

    public static c19 o(FileInputStream fileInputStream) {
        c19 c19Var = DEFAULT_INSTANCE;
        dp2 dp2Var = new dp2(fileInputStream);
        bf4 a = bf4.a();
        c45 i = c19Var.i();
        try {
            ce9 ce9Var = ce9.c;
            ce9Var.getClass();
            bca a2 = ce9Var.a(i.getClass());
            uh0 uh0Var = dp2Var.b;
            if (uh0Var == null) {
                uh0Var = new uh0(dp2Var);
            }
            a2.i(i, uh0Var, a);
            a2.c(i);
            if (c45.f(i, true)) {
                return (c19) i;
            }
            throw new IOException(new qde().getMessage());
        } catch (IOException e) {
            if (e.getCause() instanceof r46) {
                throw ((r46) e.getCause());
            }
            throw new IOException(e.getMessage(), e);
        } catch (qde e2) {
            throw new IOException(e2.getMessage());
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof r46) {
                throw ((r46) e3.getCause());
            }
            throw e3;
        } catch (r46 e4) {
            if (e4.a) {
                throw new IOException(e4.getMessage(), e4);
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        ve8 ve8Var;
        switch (g19.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new lk9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b19.a});
            case 3:
                return new c19();
            case 4:
                return new a45(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ve8 ve8Var2 = PARSER;
                if (ve8Var2 == null) {
                    synchronized (c19.class) {
                        ve8 ve8Var3 = PARSER;
                        ve8Var = ve8Var3;
                        if (ve8Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            ve8Var = obj;
                        }
                    }
                    return ve8Var;
                }
                return ve8Var2;
            default:
                yaf.a();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final ox6 m() {
        ox6 ox6Var = this.preferences_;
        if (!ox6Var.a) {
            ox6 c = ox6Var.c();
            this.preferences_ = c;
            return c;
        }
        return ox6Var;
    }
}
