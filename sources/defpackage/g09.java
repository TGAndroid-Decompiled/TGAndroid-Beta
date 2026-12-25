package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class g09 extends f45 {
    private static final g09 DEFAULT_INSTANCE;
    private static volatile ae8 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private rx6 preferences_ = rx6.b;

    static {
        g09 g09Var = new g09();
        DEFAULT_INSTANCE = g09Var;
        f45.j(g09.class, g09Var);
    }

    public static e09 n() {
        return (e09) ((d45) DEFAULT_INSTANCE.c(5));
    }

    public static g09 o(FileInputStream fileInputStream) {
        g09 g09Var = DEFAULT_INSTANCE;
        jp2 jp2Var = new jp2(fileInputStream);
        gf4 a = gf4.a();
        f45 i = g09Var.i();
        try {
            gd9 gd9Var = gd9.c;
            gd9Var.getClass();
            jba a2 = gd9Var.a(i.getClass());
            xh0 xh0Var = jp2Var.b;
            if (xh0Var == null) {
                xh0Var = new xh0(jp2Var);
            }
            a2.i(i, xh0Var, a);
            a2.c(i);
            if (f45.f(i, true)) {
                return (g09) i;
            }
            throw new IOException(new dtc().getMessage());
        } catch (dtc e) {
            throw new IOException(e.getMessage());
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof w46) {
                throw ((w46) e2.getCause());
            }
            throw e2;
        } catch (w46 e3) {
            if (e3.a) {
                throw new IOException(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof w46) {
                throw ((w46) e4.getCause());
            }
            throw new IOException(e4.getMessage(), e4);
        }
    }

    @Override
    public final Object c(int i) {
        ae8 ae8Var;
        switch (k09.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new qj9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", f09.a});
            case 3:
                return new g09();
            case 4:
                return new d45(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                ae8 ae8Var2 = PARSER;
                if (ae8Var2 == null) {
                    synchronized (g09.class) {
                        ae8 ae8Var3 = PARSER;
                        ae8Var = ae8Var3;
                        if (ae8Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            ae8Var = obj;
                        }
                    }
                    return ae8Var;
                }
                return ae8Var2;
            default:
                pod.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final rx6 m() {
        rx6 rx6Var = this.preferences_;
        if (!rx6Var.a) {
            rx6 c = rx6Var.c();
            this.preferences_ = c;
            return c;
        }
        return rx6Var;
    }
}
