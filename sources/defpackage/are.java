package defpackage;

import java.io.IOException;
public final class are extends ryd {
    private static volatile v8e zzbg;
    private static final are zzbir;
    private i0e zzbiq = u9e.c;

    static {
        are areVar = new are();
        zzbir = areVar;
        ryd.c(are.class, areVar);
    }

    public static are f() {
        return zzbir;
    }

    public static are g(byte[] bArr) {
        ryd rydVar = (ryd) zzbir.a(4);
        try {
            o9e o9eVar = o9e.c;
            o9eVar.getClass();
            o9eVar.a(rydVar.getClass()).c(rydVar, bArr, 0, bArr.length, new Object());
            o9eVar.a(rydVar.getClass()).b(rydVar);
            if (rydVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) rydVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = o9eVar.a(rydVar.getClass()).g(rydVar);
                        rydVar.a(2);
                    }
                }
                if (z) {
                    return (are) rydVar;
                }
                throw new IOException(new ks2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof r0e) {
                throw ((r0e) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw r0e.a();
        }
    }

    @Override
    public final Object a(int i) {
        v8e v8eVar;
        switch (kre.a[i - 1]) {
            case 1:
                return new are();
            case 2:
                return new pyd(zzbir);
            case 3:
                return new aae(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", zqe.class});
            case 4:
                return zzbir;
            case 5:
                v8e v8eVar2 = zzbg;
                if (v8eVar2 == null) {
                    synchronized (are.class) {
                        v8e v8eVar3 = zzbg;
                        v8eVar = v8eVar3;
                        if (v8eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            v8eVar = obj;
                        }
                    }
                    return v8eVar;
                }
                return v8eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                bbd.b();
                break;
        }
        return null;
    }

    public final i0e e() {
        return this.zzbiq;
    }
}
