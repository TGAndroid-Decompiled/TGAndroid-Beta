package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class vs8 extends xy4 {
    private static final vs8 DEFAULT_INSTANCE;
    private static volatile r68 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private xq6 preferences_ = xq6.b;

    static {
        vs8 vs8Var = new vs8();
        DEFAULT_INSTANCE = vs8Var;
        xy4.j(vs8.class, vs8Var);
    }

    public static ts8 n() {
        return (ts8) ((vy4) DEFAULT_INSTANCE.c(5));
    }

    public static vs8 o(FileInputStream fileInputStream) {
        vs8 vs8Var = DEFAULT_INSTANCE;
        gn2 gn2Var = new gn2(fileInputStream);
        ra4 a = ra4.a();
        xy4 i = vs8Var.i();
        try {
            q59 q59Var = q59.c;
            q59Var.getClass();
            z2a a2 = q59Var.a(i.getClass());
            lg0 lg0Var = gn2Var.b;
            if (lg0Var == null) {
                lg0Var = new lg0(gn2Var);
            }
            a2.h(i, lg0Var, a);
            a2.c(i);
            if (xy4.f(i, true)) {
                return (vs8) i;
            }
            throw new IOException(new ejc().getMessage());
        } catch (ejc e) {
            throw new IOException(e.getMessage());
        } catch (jy5 e2) {
            if (e2.a) {
                throw new IOException(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof jy5) {
                throw ((jy5) e3.getCause());
            }
            throw new IOException(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof jy5) {
                throw ((jy5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        r68 r68Var;
        switch (zs8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new ub9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", us8.a});
            case 3:
                return new vs8();
            case 4:
                return new vy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                r68 r68Var2 = PARSER;
                if (r68Var2 == null) {
                    synchronized (vs8.class) {
                        r68 r68Var3 = PARSER;
                        r68Var = r68Var3;
                        if (r68Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            r68Var = obj;
                        }
                    }
                    return r68Var;
                }
                return r68Var2;
            default:
                oad.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final xq6 m() {
        xq6 xq6Var = this.preferences_;
        if (!xq6Var.a) {
            xq6 c = xq6Var.c();
            this.preferences_ = c;
            return c;
        }
        return xq6Var;
    }
}
