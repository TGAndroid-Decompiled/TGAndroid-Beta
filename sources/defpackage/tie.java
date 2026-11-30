package defpackage;

import java.io.IOException;
public final class tie extends jqd {
    private static volatile n0e zzbg;
    private static final tie zzbir;
    private asd zzbiq = m1e.c;

    static {
        tie tieVar = new tie();
        zzbir = tieVar;
        jqd.c(tie.class, tieVar);
    }

    public static tie f() {
        return zzbir;
    }

    public static tie g(byte[] bArr) {
        jqd jqdVar = (jqd) zzbir.a(4);
        try {
            g1e g1eVar = g1e.c;
            g1eVar.getClass();
            g1eVar.a(jqdVar.getClass()).c(jqdVar, bArr, 0, bArr.length, new Object());
            g1eVar.a(jqdVar.getClass()).b(jqdVar);
            if (jqdVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) jqdVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = g1eVar.a(jqdVar.getClass()).g(jqdVar);
                        jqdVar.a(2);
                    }
                }
                if (z) {
                    return (tie) jqdVar;
                }
                throw new IOException(new iq2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof jsd) {
                throw ((jsd) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw jsd.a();
        }
    }

    @Override
    public final Object a(int i) {
        n0e n0eVar;
        switch (dje.a[i - 1]) {
            case 1:
                return new tie();
            case 2:
                return new hqd(zzbir);
            case 3:
                return new s1e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", sie.class});
            case 4:
                return zzbir;
            case 5:
                n0e n0eVar2 = zzbg;
                if (n0eVar2 == null) {
                    synchronized (tie.class) {
                        n0e n0eVar3 = zzbg;
                        n0eVar = n0eVar3;
                        if (n0eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            n0eVar = obj;
                        }
                    }
                    return n0eVar;
                }
                return n0eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                m6d.a();
                break;
        }
        return null;
    }

    public final asd e() {
        return this.zzbiq;
    }
}
