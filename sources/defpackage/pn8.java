package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class pn8 extends bw4 {
    private static final pn8 DEFAULT_INSTANCE;
    private static volatile k18 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private pm6 preferences_ = pm6.b;

    static {
        pn8 pn8Var = new pn8();
        DEFAULT_INSTANCE = pn8Var;
        bw4.j(pn8.class, pn8Var);
    }

    public static nn8 n() {
        return (nn8) ((zv4) DEFAULT_INSTANCE.c(5));
    }

    public static pn8 o(FileInputStream fileInputStream) {
        pn8 pn8Var = DEFAULT_INSTANCE;
        el2 el2Var = new el2(fileInputStream);
        g84 a = g84.a();
        bw4 i = pn8Var.i();
        try {
            d09 d09Var = d09.c;
            d09Var.getClass();
            wx9 a2 = d09Var.a(i.getClass());
            cf0 cf0Var = el2Var.b;
            if (cf0Var == null) {
                cf0Var = new cf0(el2Var);
            }
            a2.i(i, cf0Var, a);
            a2.c(i);
            if (bw4.f(i, true)) {
                return (pn8) i;
            }
            throw new IOException(new ddc().getMessage());
        } catch (ddc e) {
            throw new IOException(e.getMessage());
        } catch (eu5 e2) {
            if (e2.a) {
                throw new IOException(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof eu5) {
                throw ((eu5) e3.getCause());
            }
            throw new IOException(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof eu5) {
                throw ((eu5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        k18 k18Var;
        switch (tn8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new j69(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", on8.a});
            case 3:
                return new pn8();
            case 4:
                return new zv4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                k18 k18Var2 = PARSER;
                if (k18Var2 == null) {
                    synchronized (pn8.class) {
                        k18 k18Var3 = PARSER;
                        k18Var = k18Var3;
                        if (k18Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            k18Var = obj;
                        }
                    }
                    return k18Var;
                }
                return k18Var2;
            default:
                p4d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final pm6 m() {
        pm6 pm6Var = this.preferences_;
        if (!pm6Var.a) {
            pm6 c = pm6Var.c();
            this.preferences_ = c;
            return c;
        }
        return pm6Var;
    }
}
