package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class fs8 extends ly4 {
    private static final fs8 DEFAULT_INSTANCE;
    private static volatile b68 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private eq6 preferences_ = eq6.b;

    static {
        fs8 fs8Var = new fs8();
        DEFAULT_INSTANCE = fs8Var;
        ly4.j(fs8.class, fs8Var);
    }

    public static ds8 n() {
        return (ds8) ((jy4) DEFAULT_INSTANCE.c(5));
    }

    public static fs8 o(FileInputStream fileInputStream) {
        fs8 fs8Var = DEFAULT_INSTANCE;
        um2 um2Var = new um2(fileInputStream);
        ea4 a = ea4.a();
        ly4 i = fs8Var.i();
        try {
            z49 z49Var = z49.c;
            z49Var.getClass();
            c2a a2 = z49Var.a(i.getClass());
            kg0 kg0Var = um2Var.b;
            if (kg0Var == null) {
                kg0Var = new kg0(um2Var);
            }
            a2.i(i, kg0Var, a);
            a2.c(i);
            if (ly4.f(i, true)) {
                return (fs8) i;
            }
            throw new IOException(new vhc().getMessage());
        } catch (px5 e) {
            if (e.a) {
                throw new IOException(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof px5) {
                throw ((px5) e2.getCause());
            }
            throw new IOException(e2.getMessage(), e2);
        } catch (vhc e3) {
            throw new IOException(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof px5) {
                throw ((px5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        b68 b68Var;
        switch (js8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new cb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", es8.a});
            case 3:
                return new fs8();
            case 4:
                return new jy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                b68 b68Var2 = PARSER;
                if (b68Var2 == null) {
                    synchronized (fs8.class) {
                        b68 b68Var3 = PARSER;
                        b68Var = b68Var3;
                        if (b68Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            b68Var = obj;
                        }
                    }
                    return b68Var;
                }
                return b68Var2;
            default:
                c9d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final eq6 m() {
        eq6 eq6Var = this.preferences_;
        if (!eq6Var.a) {
            eq6 c = eq6Var.c();
            this.preferences_ = c;
            return c;
        }
        return eq6Var;
    }
}
