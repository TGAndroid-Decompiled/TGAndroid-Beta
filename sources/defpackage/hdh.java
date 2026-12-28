package defpackage;

import java.io.IOException;
public final class hdh extends blg {
    private static volatile evg zzbg;
    private static final hdh zzbir;
    private smg zzbiq = dwg.c;

    static {
        hdh hdhVar = new hdh();
        zzbir = hdhVar;
        blg.c(hdh.class, hdhVar);
    }

    public static hdh f() {
        return zzbir;
    }

    public static hdh g(byte[] bArr) {
        blg blgVar = (blg) zzbir.a(4);
        try {
            xvg xvgVar = xvg.c;
            xvgVar.getClass();
            xvgVar.a(blgVar.getClass()).c(blgVar, bArr, 0, bArr.length, new Object());
            xvgVar.a(blgVar.getClass()).b(blgVar);
            if (blgVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) blgVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = xvgVar.a(blgVar.getClass()).g(blgVar);
                        blgVar.a(2);
                    }
                }
                if (z) {
                    return (hdh) blgVar;
                }
                throw new IOException(new vr2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof bng) {
                throw ((bng) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw bng.a();
        }
    }

    @Override
    public final Object a(int i) {
        evg evgVar;
        switch (rdh.a[i - 1]) {
            case 1:
                return new hdh();
            case 2:
                return new zkg(zzbir);
            case 3:
                return new jwg(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", gdh.class});
            case 4:
                return zzbir;
            case 5:
                evg evgVar2 = zzbg;
                if (evgVar2 == null) {
                    synchronized (hdh.class) {
                        evg evgVar3 = zzbg;
                        evgVar = evgVar3;
                        if (evgVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            evgVar = obj;
                        }
                    }
                    return evgVar;
                }
                return evgVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i1g.a();
                break;
        }
        return null;
    }

    public final smg e() {
        return this.zzbiq;
    }
}
