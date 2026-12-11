package defpackage;

import java.io.IOException;
public final class toe extends lwd {
    private static volatile p6e zzbg;
    private static final toe zzbir;
    private cyd zzbiq = o7e.c;

    static {
        toe toeVar = new toe();
        zzbir = toeVar;
        lwd.c(toe.class, toeVar);
    }

    public static toe f() {
        return zzbir;
    }

    public static toe g(byte[] bArr) {
        lwd lwdVar = (lwd) zzbir.a(4);
        try {
            i7e i7eVar = i7e.c;
            i7eVar.getClass();
            i7eVar.a(lwdVar.getClass()).c(lwdVar, bArr, 0, bArr.length, new Object());
            i7eVar.a(lwdVar.getClass()).b(lwdVar);
            if (lwdVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) lwdVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = i7eVar.a(lwdVar.getClass()).g(lwdVar);
                        lwdVar.a(2);
                    }
                }
                if (z) {
                    return (toe) lwdVar;
                }
                throw new IOException(new yr2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof lyd) {
                throw ((lyd) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw lyd.a();
        }
    }

    @Override
    public final Object a(int i) {
        p6e p6eVar;
        switch (dpe.a[i - 1]) {
            case 1:
                return new toe();
            case 2:
                return new jwd(zzbir);
            case 3:
                return new u7e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", soe.class});
            case 4:
                return zzbir;
            case 5:
                p6e p6eVar2 = zzbg;
                if (p6eVar2 == null) {
                    synchronized (toe.class) {
                        p6e p6eVar3 = zzbg;
                        p6eVar = p6eVar3;
                        if (p6eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            p6eVar = obj;
                        }
                    }
                    return p6eVar;
                }
                return p6eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                t8d.b();
                break;
        }
        return null;
    }

    public final cyd e() {
        return this.zzbiq;
    }
}
