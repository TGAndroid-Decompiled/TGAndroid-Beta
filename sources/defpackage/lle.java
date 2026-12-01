package defpackage;

import java.io.IOException;
public final class lle extends ctd {
    private static volatile f3e zzbg;
    private static final lle zzbir;
    private tud zzbiq = f4e.c;

    static {
        lle lleVar = new lle();
        zzbir = lleVar;
        ctd.c(lle.class, lleVar);
    }

    public static lle f() {
        return zzbir;
    }

    public static lle g(byte[] bArr) {
        ctd ctdVar = (ctd) zzbir.a(4);
        try {
            z3e z3eVar = z3e.c;
            z3eVar.getClass();
            z3eVar.a(ctdVar.getClass()).c(ctdVar, bArr, 0, bArr.length, new Object());
            z3eVar.a(ctdVar.getClass()).b(ctdVar);
            if (ctdVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) ctdVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = z3eVar.a(ctdVar.getClass()).g(ctdVar);
                        ctdVar.a(2);
                    }
                }
                if (z) {
                    return (lle) ctdVar;
                }
                throw new IOException(new cr2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof cvd) {
                throw ((cvd) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw cvd.a();
        }
    }

    @Override
    public final Object a(int i) {
        f3e f3eVar;
        switch (vle.a[i - 1]) {
            case 1:
                return new lle();
            case 2:
                return new atd(zzbir);
            case 3:
                return new l4e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", kle.class});
            case 4:
                return zzbir;
            case 5:
                f3e f3eVar2 = zzbg;
                if (f3eVar2 == null) {
                    synchronized (lle.class) {
                        f3e f3eVar3 = zzbg;
                        f3eVar = f3eVar3;
                        if (f3eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            f3eVar = obj;
                        }
                    }
                    return f3eVar;
                }
                return f3eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p5d.b();
                break;
        }
        return null;
    }

    public final tud e() {
        return this.zzbiq;
    }
}
