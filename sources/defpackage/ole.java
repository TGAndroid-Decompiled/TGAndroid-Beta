package defpackage;

import java.io.IOException;
public final class ole extends ftd {
    private static volatile i3e zzbg;
    private static final ole zzbir;
    private wud zzbiq = i4e.c;

    static {
        ole oleVar = new ole();
        zzbir = oleVar;
        ftd.c(ole.class, oleVar);
    }

    public static ole f() {
        return zzbir;
    }

    public static ole g(byte[] bArr) {
        ftd ftdVar = (ftd) zzbir.a(4);
        try {
            c4e c4eVar = c4e.c;
            c4eVar.getClass();
            c4eVar.a(ftdVar.getClass()).c(ftdVar, bArr, 0, bArr.length, new Object());
            c4eVar.a(ftdVar.getClass()).b(ftdVar);
            if (ftdVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) ftdVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = c4eVar.a(ftdVar.getClass()).g(ftdVar);
                        ftdVar.a(2);
                    }
                }
                if (z) {
                    return (ole) ftdVar;
                }
                throw new IOException(new cr2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof fvd) {
                throw ((fvd) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw fvd.a();
        }
    }

    @Override
    public final Object a(int i) {
        i3e i3eVar;
        switch (yle.a[i - 1]) {
            case 1:
                return new ole();
            case 2:
                return new dtd(zzbir);
            case 3:
                return new o4e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", nle.class});
            case 4:
                return zzbir;
            case 5:
                i3e i3eVar2 = zzbg;
                if (i3eVar2 == null) {
                    synchronized (ole.class) {
                        i3e i3eVar3 = zzbg;
                        i3eVar = i3eVar3;
                        if (i3eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            i3eVar = obj;
                        }
                    }
                    return i3eVar;
                }
                return i3eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                s5d.b();
                break;
        }
        return null;
    }

    public final wud e() {
        return this.zzbiq;
    }
}
