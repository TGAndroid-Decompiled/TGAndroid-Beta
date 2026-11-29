package defpackage;

import java.io.IOException;
public final class gje extends vqd {
    private static volatile a1e zzbg;
    private static final gje zzbir;
    private msd zzbiq = z1e.c;

    static {
        gje gjeVar = new gje();
        zzbir = gjeVar;
        vqd.c(gje.class, gjeVar);
    }

    public static gje f() {
        return zzbir;
    }

    public static gje g(byte[] bArr) {
        vqd vqdVar = (vqd) zzbir.a(4);
        try {
            t1e t1eVar = t1e.c;
            t1eVar.getClass();
            t1eVar.a(vqdVar.getClass()).c(vqdVar, bArr, 0, bArr.length, new Object());
            t1eVar.a(vqdVar.getClass()).b(vqdVar);
            if (vqdVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) vqdVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = t1eVar.a(vqdVar.getClass()).g(vqdVar);
                        vqdVar.a(2);
                    }
                }
                if (z) {
                    return (gje) vqdVar;
                }
                throw new IOException(new fr2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof vsd) {
                throw ((vsd) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw vsd.a();
        }
    }

    @Override
    public final Object a(int i) {
        a1e a1eVar;
        switch (qje.a[i - 1]) {
            case 1:
                return new gje();
            case 2:
                return new tqd(zzbir);
            case 3:
                return new f2e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", fje.class});
            case 4:
                return zzbir;
            case 5:
                a1e a1eVar2 = zzbg;
                if (a1eVar2 == null) {
                    synchronized (gje.class) {
                        a1e a1eVar3 = zzbg;
                        a1eVar = a1eVar3;
                        if (a1eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            a1eVar = obj;
                        }
                    }
                    return a1eVar;
                }
                return a1eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                w3d.b();
                break;
        }
        return null;
    }

    public final msd e() {
        return this.zzbiq;
    }
}
