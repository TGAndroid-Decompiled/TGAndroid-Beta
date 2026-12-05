package defpackage;

import java.io.IOException;
public final class coe extends uvd {
    private static volatile y5e zzbg;
    private static final coe zzbir;
    private lxd zzbiq = x6e.c;

    static {
        coe coeVar = new coe();
        zzbir = coeVar;
        uvd.c(coe.class, coeVar);
    }

    public static coe f() {
        return zzbir;
    }

    public static coe g(byte[] bArr) {
        uvd uvdVar = (uvd) zzbir.a(4);
        try {
            r6e r6eVar = r6e.c;
            r6eVar.getClass();
            r6eVar.a(uvdVar.getClass()).c(uvdVar, bArr, 0, bArr.length, new Object());
            r6eVar.a(uvdVar.getClass()).b(uvdVar);
            if (uvdVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) uvdVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = r6eVar.a(uvdVar.getClass()).g(uvdVar);
                        uvdVar.a(2);
                    }
                }
                if (z) {
                    return (coe) uvdVar;
                }
                throw new IOException(new qr2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof uxd) {
                throw ((uxd) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw uxd.a();
        }
    }

    @Override
    public final Object a(int i) {
        y5e y5eVar;
        switch (moe.a[i - 1]) {
            case 1:
                return new coe();
            case 2:
                return new svd(zzbir);
            case 3:
                return new d7e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", boe.class});
            case 4:
                return zzbir;
            case 5:
                y5e y5eVar2 = zzbg;
                if (y5eVar2 == null) {
                    synchronized (coe.class) {
                        y5e y5eVar3 = zzbg;
                        y5eVar = y5eVar3;
                        if (y5eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            y5eVar = obj;
                        }
                    }
                    return y5eVar;
                }
                return y5eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                b8d.b();
                break;
        }
        return null;
    }

    public final lxd e() {
        return this.zzbiq;
    }
}
