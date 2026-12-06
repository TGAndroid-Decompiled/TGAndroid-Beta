package defpackage;

import java.io.IOException;
public final class ioe extends zvd {
    private static volatile d6e zzbg;
    private static final ioe zzbir;
    private qxd zzbiq = c7e.c;

    static {
        ioe ioeVar = new ioe();
        zzbir = ioeVar;
        zvd.c(ioe.class, ioeVar);
    }

    public static ioe f() {
        return zzbir;
    }

    public static ioe g(byte[] bArr) {
        zvd zvdVar = (zvd) zzbir.a(4);
        try {
            w6e w6eVar = w6e.c;
            w6eVar.getClass();
            w6eVar.a(zvdVar.getClass()).c(zvdVar, bArr, 0, bArr.length, new Object());
            w6eVar.a(zvdVar.getClass()).b(zvdVar);
            if (zvdVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) zvdVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = w6eVar.a(zvdVar.getClass()).g(zvdVar);
                        zvdVar.a(2);
                    }
                }
                if (z) {
                    return (ioe) zvdVar;
                }
                throw new IOException(new ur2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof zxd) {
                throw ((zxd) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw zxd.a();
        }
    }

    @Override
    public final Object a(int i) {
        d6e d6eVar;
        switch (soe.a[i - 1]) {
            case 1:
                return new ioe();
            case 2:
                return new xvd(zzbir);
            case 3:
                return new i7e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", hoe.class});
            case 4:
                return zzbir;
            case 5:
                d6e d6eVar2 = zzbg;
                if (d6eVar2 == null) {
                    synchronized (ioe.class) {
                        d6e d6eVar3 = zzbg;
                        d6eVar = d6eVar3;
                        if (d6eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            d6eVar = obj;
                        }
                    }
                    return d6eVar;
                }
                return d6eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i8d.b();
                break;
        }
        return null;
    }

    public final qxd e() {
        return this.zzbiq;
    }
}
