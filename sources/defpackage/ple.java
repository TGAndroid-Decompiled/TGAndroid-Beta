package defpackage;

import java.io.IOException;
public final class ple extends gtd {
    private static volatile j3e zzbg;
    private static final ple zzbir;
    private xud zzbiq = j4e.c;

    static {
        ple pleVar = new ple();
        zzbir = pleVar;
        gtd.c(ple.class, pleVar);
    }

    public static ple f() {
        return zzbir;
    }

    public static ple g(byte[] bArr) {
        gtd gtdVar = (gtd) zzbir.a(4);
        try {
            d4e d4eVar = d4e.c;
            d4eVar.getClass();
            d4eVar.a(gtdVar.getClass()).c(gtdVar, bArr, 0, bArr.length, new Object());
            d4eVar.a(gtdVar.getClass()).b(gtdVar);
            if (gtdVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) gtdVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = d4eVar.a(gtdVar.getClass()).g(gtdVar);
                        gtdVar.a(2);
                    }
                }
                if (z) {
                    return (ple) gtdVar;
                }
                throw new IOException(new cr2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof gvd) {
                throw ((gvd) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw gvd.a();
        }
    }

    @Override
    public final Object a(int i) {
        j3e j3eVar;
        switch (zle.a[i - 1]) {
            case 1:
                return new ple();
            case 2:
                return new etd(zzbir);
            case 3:
                return new p4e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", ole.class});
            case 4:
                return zzbir;
            case 5:
                j3e j3eVar2 = zzbg;
                if (j3eVar2 == null) {
                    synchronized (ple.class) {
                        j3e j3eVar3 = zzbg;
                        j3eVar = j3eVar3;
                        if (j3eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            j3eVar = obj;
                        }
                    }
                    return j3eVar;
                }
                return j3eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                u5d.b();
                break;
        }
        return null;
    }

    public final xud e() {
        return this.zzbiq;
    }
}
