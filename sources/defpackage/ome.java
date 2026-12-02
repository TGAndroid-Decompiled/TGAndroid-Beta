package defpackage;

import java.io.IOException;
public final class ome extends fud {
    private static volatile j4e zzbg;
    private static final ome zzbir;
    private wvd zzbiq = i5e.c;

    static {
        ome omeVar = new ome();
        zzbir = omeVar;
        fud.c(ome.class, omeVar);
    }

    public static ome f() {
        return zzbir;
    }

    public static ome g(byte[] bArr) {
        fud fudVar = (fud) zzbir.a(4);
        try {
            c5e c5eVar = c5e.c;
            c5eVar.getClass();
            c5eVar.a(fudVar.getClass()).c(fudVar, bArr, 0, bArr.length, new Object());
            c5eVar.a(fudVar.getClass()).b(fudVar);
            if (fudVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) fudVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = c5eVar.a(fudVar.getClass()).g(fudVar);
                        fudVar.a(2);
                    }
                }
                if (z) {
                    return (ome) fudVar;
                }
                throw new IOException(new pr2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof fwd) {
                throw ((fwd) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw fwd.a();
        }
    }

    @Override
    public final Object a(int i) {
        j4e j4eVar;
        switch (yme.a[i - 1]) {
            case 1:
                return new ome();
            case 2:
                return new dud(zzbir);
            case 3:
                return new o5e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", nme.class});
            case 4:
                return zzbir;
            case 5:
                j4e j4eVar2 = zzbg;
                if (j4eVar2 == null) {
                    synchronized (ome.class) {
                        j4e j4eVar3 = zzbg;
                        j4eVar = j4eVar3;
                        if (j4eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            j4eVar = obj;
                        }
                    }
                    return j4eVar;
                }
                return j4eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                h7d.b();
                break;
        }
        return null;
    }

    public final wvd e() {
        return this.zzbiq;
    }
}
