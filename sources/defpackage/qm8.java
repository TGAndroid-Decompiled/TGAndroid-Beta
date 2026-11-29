package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class qm8 extends bw4 {
    private static final qm8 DEFAULT_INSTANCE;
    private static volatile p08 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private gm6 preferences_ = gm6.b;

    static {
        qm8 qm8Var = new qm8();
        DEFAULT_INSTANCE = qm8Var;
        bw4.j(qm8.class, qm8Var);
    }

    public static om8 n() {
        return (om8) ((zv4) DEFAULT_INSTANCE.c(5));
    }

    public static qm8 o(FileInputStream fileInputStream) {
        qm8 qm8Var = DEFAULT_INSTANCE;
        bm2 bm2Var = new bm2(fileInputStream);
        y84 a = y84.a();
        bw4 i = qm8Var.i();
        try {
            dz8 dz8Var = dz8.c;
            dz8Var.getClass();
            yw9 a2 = dz8Var.a(i.getClass());
            cg0 cg0Var = bm2Var.b;
            if (cg0Var == null) {
                cg0Var = new cg0(bm2Var);
            }
            a2.i(i, cg0Var, a);
            a2.c(i);
            if (bw4.f(i, true)) {
                return (qm8) i;
            }
            throw new IOException(new hcc().getMessage());
        } catch (hcc e) {
            throw new IOException(e.getMessage());
        } catch (wt5 e2) {
            if (e2.a) {
                throw new IOException(e2.getMessage(), e2);
            }
            throw e2;
        } catch (IOException e3) {
            if (e3.getCause() instanceof wt5) {
                throw ((wt5) e3.getCause());
            }
            throw new IOException(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof wt5) {
                throw ((wt5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        p08 p08Var;
        switch (um8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new k59(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", pm8.a});
            case 3:
                return new qm8();
            case 4:
                return new zv4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                p08 p08Var2 = PARSER;
                if (p08Var2 == null) {
                    synchronized (qm8.class) {
                        p08 p08Var3 = PARSER;
                        p08Var = p08Var3;
                        if (p08Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            p08Var = obj;
                        }
                    }
                    return p08Var;
                }
                return p08Var2;
            default:
                w3d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final gm6 m() {
        gm6 gm6Var = this.preferences_;
        if (!gm6Var.a) {
            gm6 c = gm6Var.c();
            this.preferences_ = c;
            return c;
        }
        return gm6Var;
    }
}
