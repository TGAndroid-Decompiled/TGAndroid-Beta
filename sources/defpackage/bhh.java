package defpackage;

import java.io.IOException;
public final class bhh extends vog {
    private static volatile zyg zzbg;
    private static final bhh zzbir;
    private mqg zzbiq = xzg.c;

    static {
        bhh bhhVar = new bhh();
        zzbir = bhhVar;
        vog.c(bhh.class, bhhVar);
    }

    public static bhh f() {
        return zzbir;
    }

    public static bhh g(byte[] bArr) {
        vog vogVar = (vog) zzbir.a(4);
        try {
            rzg rzgVar = rzg.c;
            rzgVar.getClass();
            rzgVar.a(vogVar.getClass()).c(vogVar, bArr, 0, bArr.length, new Object());
            rzgVar.a(vogVar.getClass()).b(vogVar);
            if (vogVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) vogVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = rzgVar.a(vogVar.getClass()).g(vogVar);
                        vogVar.a(2);
                    }
                }
                if (z) {
                    return (bhh) vogVar;
                }
                throw new IOException(new wr2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof vqg) {
                throw ((vqg) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw vqg.a();
        }
    }

    @Override
    public final Object a(int i) {
        zyg zygVar;
        switch (lhh.a[i - 1]) {
            case 1:
                return new bhh();
            case 2:
                return new tog(zzbir);
            case 3:
                return new d0h(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", ahh.class});
            case 4:
                return zzbir;
            case 5:
                zyg zygVar2 = zzbg;
                if (zygVar2 == null) {
                    synchronized (bhh.class) {
                        zyg zygVar3 = zzbg;
                        zygVar = zygVar3;
                        if (zygVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            zygVar = obj;
                        }
                    }
                    return zygVar;
                }
                return zygVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i3g.b();
                break;
        }
        return null;
    }

    public final mqg e() {
        return this.zzbiq;
    }
}
