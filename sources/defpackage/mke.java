package defpackage;

import java.io.IOException;
public final class mke extends bsd {
    private static volatile g2e zzbg;
    private static final mke zzbir;
    private std zzbiq = f3e.c;

    static {
        mke mkeVar = new mke();
        zzbir = mkeVar;
        bsd.c(mke.class, mkeVar);
    }

    public static mke f() {
        return zzbir;
    }

    public static mke g(byte[] bArr) {
        bsd bsdVar = (bsd) zzbir.a(4);
        try {
            z2e z2eVar = z2e.c;
            z2eVar.getClass();
            z2eVar.a(bsdVar.getClass()).c(bsdVar, bArr, 0, bArr.length, new Object());
            z2eVar.a(bsdVar.getClass()).b(bsdVar);
            if (bsdVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) bsdVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = z2eVar.a(bsdVar.getClass()).g(bsdVar);
                        bsdVar.a(2);
                    }
                }
                if (z) {
                    return (mke) bsdVar;
                }
                throw new IOException(new jq2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof bud) {
                throw ((bud) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw bud.a();
        }
    }

    @Override
    public final Object a(int i) {
        g2e g2eVar;
        switch (wke.a[i - 1]) {
            case 1:
                return new mke();
            case 2:
                return new zrd(zzbir);
            case 3:
                return new l3e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", lke.class});
            case 4:
                return zzbir;
            case 5:
                g2e g2eVar2 = zzbg;
                if (g2eVar2 == null) {
                    synchronized (mke.class) {
                        g2e g2eVar3 = zzbg;
                        g2eVar = g2eVar3;
                        if (g2eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            g2eVar = obj;
                        }
                    }
                    return g2eVar;
                }
                return g2eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p4d.b();
                break;
        }
        return null;
    }

    public final std e() {
        return this.zzbiq;
    }
}
