package defpackage;

import java.io.IOException;
public final class u3f extends mbe {
    private static volatile rle zzbg;
    private static final u3f zzbir;
    private dde zzbiq = qme.c;

    static {
        u3f u3fVar = new u3f();
        zzbir = u3fVar;
        mbe.c(u3f.class, u3fVar);
    }

    public static u3f f() {
        return zzbir;
    }

    public static u3f g(byte[] bArr) {
        mbe mbeVar = (mbe) zzbir.a(4);
        try {
            kme kmeVar = kme.c;
            kmeVar.getClass();
            kmeVar.a(mbeVar.getClass()).c(mbeVar, bArr, 0, bArr.length, new Object());
            kmeVar.a(mbeVar.getClass()).b(mbeVar);
            if (mbeVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) mbeVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = kmeVar.a(mbeVar.getClass()).g(mbeVar);
                        mbeVar.a(2);
                    }
                }
                if (z) {
                    return (u3f) mbeVar;
                }
                throw new IOException(new su2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof nde) {
                throw ((nde) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw nde.a();
        }
    }

    @Override
    public final Object a(int i) {
        rle rleVar;
        switch (e4f.a[i - 1]) {
            case 1:
                return new u3f();
            case 2:
                return new kbe(zzbir);
            case 3:
                return new vme(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", t3f.class});
            case 4:
                return zzbir;
            case 5:
                rle rleVar2 = zzbg;
                if (rleVar2 == null) {
                    synchronized (u3f.class) {
                        rle rleVar3 = zzbg;
                        rleVar = rleVar3;
                        if (rleVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            rleVar = obj;
                        }
                    }
                    return rleVar;
                }
                return rleVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                uod.b();
                break;
        }
        return null;
    }

    public final dde e() {
        return this.zzbiq;
    }
}
