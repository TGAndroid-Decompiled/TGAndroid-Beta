package defpackage;

import java.io.IOException;
public final class g1f extends x8e {
    private static volatile bje zzbg;
    private static final g1f zzbir;
    private oae zzbiq = ake.c;

    static {
        g1f g1fVar = new g1f();
        zzbir = g1fVar;
        x8e.c(g1f.class, g1fVar);
    }

    public static g1f f() {
        return zzbir;
    }

    public static g1f g(byte[] bArr) {
        x8e x8eVar = (x8e) zzbir.a(4);
        try {
            uje ujeVar = uje.c;
            ujeVar.getClass();
            ujeVar.a(x8eVar.getClass()).c(x8eVar, bArr, 0, bArr.length, new Object());
            ujeVar.a(x8eVar.getClass()).b(x8eVar);
            if (x8eVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) x8eVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = ujeVar.a(x8eVar.getClass()).g(x8eVar);
                        x8eVar.a(2);
                    }
                }
                if (z) {
                    return (g1f) x8eVar;
                }
                throw new IOException(new pt2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof xae) {
                throw ((xae) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw xae.a();
        }
    }

    @Override
    public final Object a(int i) {
        bje bjeVar;
        switch (q1f.a[i - 1]) {
            case 1:
                return new g1f();
            case 2:
                return new v8e(zzbir);
            case 3:
                return new fke(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", f1f.class});
            case 4:
                return zzbir;
            case 5:
                bje bjeVar2 = zzbg;
                if (bjeVar2 == null) {
                    synchronized (g1f.class) {
                        bje bjeVar3 = zzbg;
                        bjeVar = bjeVar3;
                        if (bjeVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            bjeVar = obj;
                        }
                    }
                    return bjeVar;
                }
                return bjeVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hpd.a();
                break;
        }
        return null;
    }

    public final oae e() {
        return this.zzbiq;
    }
}
