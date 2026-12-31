package defpackage;

import java.io.IOException;
public final class poh extends kwg {
    private static volatile n6h zzbg;
    private static final poh zzbir;
    private ayg zzbiq = l7h.c;

    static {
        poh pohVar = new poh();
        zzbir = pohVar;
        kwg.c(poh.class, pohVar);
    }

    public static poh f() {
        return zzbir;
    }

    public static poh g(byte[] bArr) {
        kwg kwgVar = (kwg) zzbir.a(4);
        try {
            f7h f7hVar = f7h.c;
            f7hVar.getClass();
            f7hVar.a(kwgVar.getClass()).c(kwgVar, bArr, 0, bArr.length, new Object());
            f7hVar.a(kwgVar.getClass()).b(kwgVar);
            if (kwgVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) kwgVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = f7hVar.a(kwgVar.getClass()).g(kwgVar);
                        kwgVar.a(2);
                    }
                }
                if (z) {
                    return (poh) kwgVar;
                }
                throw new IOException(new gq2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof jyg) {
                throw ((jyg) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw jyg.a();
        }
    }

    @Override
    public final Object a(int i) {
        n6h n6hVar;
        switch (zoh.a[i - 1]) {
            case 1:
                return new poh();
            case 2:
                return new iwg(zzbir);
            case 3:
                return new r7h(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", ooh.class});
            case 4:
                return zzbir;
            case 5:
                n6h n6hVar2 = zzbg;
                if (n6hVar2 == null) {
                    synchronized (poh.class) {
                        n6h n6hVar3 = zzbg;
                        n6hVar = n6hVar3;
                        if (n6hVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            n6hVar = obj;
                        }
                    }
                    return n6hVar;
                }
                return n6hVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                scg.a();
                break;
        }
        return null;
    }

    public final ayg e() {
        return this.zzbiq;
    }
}
