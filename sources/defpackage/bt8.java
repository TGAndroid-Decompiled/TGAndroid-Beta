package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class bt8 extends cz4 {
    private static final bt8 DEFAULT_INSTANCE;
    private static volatile x68 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private cr6 preferences_ = cr6.b;

    static {
        bt8 bt8Var = new bt8();
        DEFAULT_INSTANCE = bt8Var;
        cz4.j(bt8.class, bt8Var);
    }

    public static zs8 n() {
        return (zs8) ((az4) DEFAULT_INSTANCE.c(5));
    }

    public static bt8 o(FileInputStream fileInputStream) {
        bt8 bt8Var = DEFAULT_INSTANCE;
        gn2 gn2Var = new gn2(fileInputStream);
        ua4 a = ua4.a();
        cz4 i = bt8Var.i();
        try {
            w59 w59Var = w59.c;
            w59Var.getClass();
            f3a a2 = w59Var.a(i.getClass());
            lg0 lg0Var = gn2Var.b;
            if (lg0Var == null) {
                lg0Var = new lg0(gn2Var);
            }
            a2.h(i, lg0Var, a);
            a2.c(i);
            if (cz4.f(i, true)) {
                return (bt8) i;
            }
            throw new IOException(new pjc().getMessage());
        } catch (pjc e) {
            throw new IOException(e.getMessage());
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof oy5) {
                throw ((oy5) e2.getCause());
            }
            throw e2;
        } catch (oy5 e3) {
            if (e3.a) {
                throw new IOException(e3.getMessage(), e3);
            }
            throw e3;
        } catch (IOException e4) {
            if (e4.getCause() instanceof oy5) {
                throw ((oy5) e4.getCause());
            }
            throw new IOException(e4.getMessage(), e4);
        }
    }

    @Override
    public final Object c(int i) {
        x68 x68Var;
        switch (ft8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new ac9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", at8.a});
            case 3:
                return new bt8();
            case 4:
                return new az4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                x68 x68Var2 = PARSER;
                if (x68Var2 == null) {
                    synchronized (bt8.class) {
                        x68 x68Var3 = PARSER;
                        x68Var = x68Var3;
                        if (x68Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            x68Var = obj;
                        }
                    }
                    return x68Var;
                }
                return x68Var2;
            default:
                bbd.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final cr6 m() {
        cr6 cr6Var = this.preferences_;
        if (!cr6Var.a) {
            cr6 c = cr6Var.c();
            this.preferences_ = c;
            return c;
        }
        return cr6Var;
    }
}
