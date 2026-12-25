package defpackage;

import java.io.IOException;
public final class l2f extends eae {
    private static volatile ike zzbg;
    private static final l2f zzbir;
    private vbe zzbiq = hle.c;

    static {
        l2f l2fVar = new l2f();
        zzbir = l2fVar;
        eae.c(l2f.class, l2fVar);
    }

    public static l2f f() {
        return zzbir;
    }

    public static l2f g(byte[] bArr) {
        eae eaeVar = (eae) zzbir.a(4);
        try {
            ble bleVar = ble.c;
            bleVar.getClass();
            bleVar.a(eaeVar.getClass()).c(eaeVar, bArr, 0, bArr.length, new Object());
            bleVar.a(eaeVar.getClass()).b(eaeVar);
            if (eaeVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) eaeVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = bleVar.a(eaeVar.getClass()).g(eaeVar);
                        eaeVar.a(2);
                    }
                }
                if (z) {
                    return (l2f) eaeVar;
                }
                throw new IOException(new qu2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof ece) {
                throw ((ece) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw ece.a();
        }
    }

    @Override
    public final Object a(int i) {
        ike ikeVar;
        switch (v2f.a[i - 1]) {
            case 1:
                return new l2f();
            case 2:
                return new cae(zzbir);
            case 3:
                return new nle(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", k2f.class});
            case 4:
                return zzbir;
            case 5:
                ike ikeVar2 = zzbg;
                if (ikeVar2 == null) {
                    synchronized (l2f.class) {
                        ike ikeVar3 = zzbg;
                        ikeVar = ikeVar3;
                        if (ikeVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            ikeVar = obj;
                        }
                    }
                    return ikeVar;
                }
                return ikeVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                pod.b();
                break;
        }
        return null;
    }

    public final vbe e() {
        return this.zzbiq;
    }
}
