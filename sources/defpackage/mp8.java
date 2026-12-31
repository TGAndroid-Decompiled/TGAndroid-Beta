package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class mp8 extends mx4 {
    private static final mp8 DEFAULT_INSTANCE;
    private static volatile j48 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private eo6 preferences_ = eo6.b;

    static {
        mp8 mp8Var = new mp8();
        DEFAULT_INSTANCE = mp8Var;
        mx4.j(mp8.class, mp8Var);
    }

    public static kp8 n() {
        return (kp8) ((kx4) DEFAULT_INSTANCE.c(5));
    }

    public static mp8 o(FileInputStream fileInputStream) {
        mp8 mp8Var = DEFAULT_INSTANCE;
        cl2 cl2Var = new cl2(fileInputStream);
        m94 a = m94.a();
        mx4 i = mp8Var.i();
        try {
            q19 q19Var = q19.c;
            q19Var.getClass();
            gy9 a2 = q19Var.a(i.getClass());
            vg0 vg0Var = cl2Var.b;
            if (vg0Var == null) {
                vg0Var = new vg0(cl2Var);
            }
            a2.i(i, vg0Var, a);
            a2.c(i);
            if (mx4.f(i, true)) {
                return (mp8) i;
            }
            throw new IOException(new egf().getMessage());
        } catch (egf e) {
            throw new IOException(e.getMessage());
        } catch (IOException e2) {
            if (e2.getCause() instanceof sv5) {
                throw ((sv5) e2.getCause());
            }
            throw new IOException(e2.getMessage(), e2);
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof sv5) {
                throw ((sv5) e3.getCause());
            }
            throw e3;
        } catch (sv5 e4) {
            if (e4.a) {
                throw new IOException(e4.getMessage(), e4);
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        j48 j48Var;
        switch (qp8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new v79(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", lp8.a});
            case 3:
                return new mp8();
            case 4:
                return new kx4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                j48 j48Var2 = PARSER;
                if (j48Var2 == null) {
                    synchronized (mp8.class) {
                        j48 j48Var3 = PARSER;
                        j48Var = j48Var3;
                        if (j48Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            j48Var = obj;
                        }
                    }
                    return j48Var;
                }
                return j48Var2;
            default:
                scg.a();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final eo6 m() {
        eo6 eo6Var = this.preferences_;
        if (!eo6Var.a) {
            eo6 c = eo6Var.c();
            this.preferences_ = c;
            return c;
        }
        return eo6Var;
    }
}
