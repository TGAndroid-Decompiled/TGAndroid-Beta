package defpackage;

import j$.util.DesugarCollections;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Map;
public final class rs8 extends b05 {
    private static final rs8 DEFAULT_INSTANCE;
    private static volatile b78 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private br6 preferences_ = br6.b;

    static {
        rs8 rs8Var = new rs8();
        DEFAULT_INSTANCE = rs8Var;
        b05.j(rs8.class, rs8Var);
    }

    public static ps8 n() {
        return (ps8) ((zz4) DEFAULT_INSTANCE.c(5));
    }

    public static rs8 o(FileInputStream fileInputStream) {
        rs8 rs8Var = DEFAULT_INSTANCE;
        om2 om2Var = new om2(fileInputStream);
        mb4 a = mb4.a();
        b05 i = rs8Var.i();
        try {
            f59 f59Var = f59.c;
            f59Var.getClass();
            j2a a2 = f59Var.a(i.getClass());
            bh0 bh0Var = om2Var.b;
            if (bh0Var == null) {
                bh0Var = new bh0(om2Var);
            }
            a2.i(i, bh0Var, a);
            a2.c(i);
            if (b05.f(i, true)) {
                return (rs8) i;
            }
            throw new IOException(new i4f().getMessage());
        } catch (dz5 e) {
            if (e.a) {
                throw new IOException(e.getMessage(), e);
            }
            throw e;
        } catch (i4f e2) {
            throw new IOException(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof dz5) {
                throw ((dz5) e3.getCause());
            }
            throw new IOException(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof dz5) {
                throw ((dz5) e4.getCause());
            }
            throw e4;
        }
    }

    @Override
    public final Object c(int i) {
        b78 b78Var;
        switch (vs8.F(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new kb9(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", qs8.a});
            case 3:
                return new rs8();
            case 4:
                return new zz4(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                b78 b78Var2 = PARSER;
                if (b78Var2 == null) {
                    synchronized (rs8.class) {
                        b78 b78Var3 = PARSER;
                        b78Var = b78Var3;
                        if (b78Var3 == null) {
                            ?? obj = new Object();
                            PARSER = obj;
                            b78Var = obj;
                        }
                    }
                    return b78Var;
                }
                return b78Var2;
            default:
                i1g.a();
                return null;
        }
    }

    public final Map l() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public final br6 m() {
        br6 br6Var = this.preferences_;
        if (!br6Var.a) {
            br6 c = br6Var.c();
            this.preferences_ = c;
            return c;
        }
        return br6Var;
    }
}
