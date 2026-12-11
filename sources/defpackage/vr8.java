package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class vr8 extends jy4 {
    private static final vr8 DEFAULT_INSTANCE;
    private static volatile q58 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private dq6 preferences_ = dq6.b;

    static {
        vr8 vr8Var = new vr8();
        DEFAULT_INSTANCE = vr8Var;
        jy4.j(vr8.class, vr8Var);
    }

    public static tr8 n() {
        return (tr8) ((hy4) DEFAULT_INSTANCE.c(5));
    }

    public static vr8 o(FileInputStream fileInputStream) {
        vr8 vr8Var = DEFAULT_INSTANCE;
        um2 um2Var = new um2(fileInputStream);
        da4 a = da4.a();
        jy4 i = vr8Var.i();
        try {
            o49 o49Var = o49.c;
            o49Var.getClass();
            t1a a2 = o49Var.a(i.getClass());
            kg0 kg0Var = um2Var.b;
            if (kg0Var == null) {
                kg0Var = new kg0(um2Var);
            }
            a2.h(i, kg0Var, a);
            a2.c(i);
            if (jy4.f(i, true)) {
                return (vr8) i;
            }
            throw new IOException(new lhc().getMessage());
        } catch (nx5 e) {
            if (e.a) {
                throw new IOException(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof nx5) {
                throw ((nx5) e2.getCause());
            }
            throw new IOException(e2.getMessage(), e2);
        } catch (lhc e3) {
            throw new IOException(e3.getMessage());
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof nx5) {
                throw ((nx5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        q58 q58Var;
        switch (zr8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new ta9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", ur8.a});
            case 3:
                return new vr8();
            case 4:
                return new hy4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                q58 q58Var2 = PARSER;
                if (q58Var2 == null) {
                    synchronized (vr8.class) {
                        q58 q58Var3 = PARSER;
                        q58Var = q58Var3;
                        if (q58Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            q58Var = obj;
                        }
                    }
                    return q58Var;
                }
                return q58Var2;
            default:
                t8d.b();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final dq6 m() {
        dq6 dq6Var = this.preferences_;
        if (!dq6Var.a) {
            dq6 c = dq6Var.c();
            this.preferences_ = c;
            return c;
        }
        return dq6Var;
    }
}
