package defpackage;

import java.io.IOException;
public final class ang extends uuf {
    private static volatile x4g zzbg;
    private static final ang zzbir;
    private lwf zzbiq = w5g.c;

    static {
        ang angVar = new ang();
        zzbir = angVar;
        uuf.c(ang.class, angVar);
    }

    public static ang f() {
        return zzbir;
    }

    public static ang g(byte[] bArr) {
        uuf uufVar = (uuf) zzbir.a(4);
        try {
            q5g q5gVar = q5g.c;
            q5gVar.getClass();
            q5gVar.a(uufVar.getClass()).c(uufVar, bArr, 0, bArr.length, new Object());
            q5gVar.a(uufVar.getClass()).b(uufVar);
            if (uufVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) uufVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = q5gVar.a(uufVar.getClass()).g(uufVar);
                        uufVar.a(2);
                    }
                }
                if (z) {
                    return (ang) uufVar;
                }
                throw new IOException(new ku2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof uwf) {
                throw ((uwf) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw uwf.a();
        }
    }

    @Override
    public final Object a(int i) {
        x4g x4gVar;
        switch (kng.a[i - 1]) {
            case 1:
                return new ang();
            case 2:
                return new suf(zzbir);
            case 3:
                return new c6g(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", zmg.class});
            case 4:
                return zzbir;
            case 5:
                x4g x4gVar2 = zzbg;
                if (x4gVar2 == null) {
                    synchronized (ang.class) {
                        x4g x4gVar3 = zzbg;
                        x4gVar = x4gVar3;
                        if (x4gVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            x4gVar = obj;
                        }
                    }
                    return x4gVar;
                }
                return x4gVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                yaf.a();
                break;
        }
        return null;
    }

    public final lwf e() {
        return this.zzbiq;
    }
}
