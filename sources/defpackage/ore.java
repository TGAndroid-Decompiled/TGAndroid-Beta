package defpackage;

import java.io.IOException;
public final class ore extends mce {
    private static final ore zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private ote zzh;
    private int zzi;

    static {
        ore oreVar = new ore();
        zzb = oreVar;
        mce.k(ore.class, oreVar);
    }

    public static ore n(byte[] bArr, x7e x7eVar) {
        ore oreVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (mce) oreVar.d(4);
            try {
                kle a = ske.c.a(obj.getClass());
                ?? obj2 = new Object();
                x7eVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                oreVar = obj;
            } catch (dee e) {
                throw e;
            } catch (eoe e2) {
                u5d.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof dee) {
                    throw ((dee) e3.getCause());
                }
                throw new IOException(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                u5d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (oreVar != null && !mce.c(oreVar, true)) {
            u5d.n(new eoe().getMessage());
            return null;
        }
        return oreVar;
    }

    public static void p(ore oreVar, nue nueVar) {
        oreVar.zzi = nueVar.a;
        oreVar.zzd |= 4;
    }

    public static void q(ore oreVar, ote oteVar) {
        oreVar.zzh = oteVar;
        oreVar.zzd |= 2;
    }

    public static void r(ore oreVar, pye pyeVar) {
        oreVar.zzf = pyeVar;
        oreVar.zze = 7;
    }

    public static void s(ore oreVar, n1f n1fVar) {
        oreVar.zzf = n1fVar;
        oreVar.zze = 6;
    }

    public static void t(ore oreVar, int i) {
        oreVar.zzg = i - 1;
        oreVar.zzd |= 1;
    }

    public static cre u() {
        return (cre) zzb.f();
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new oae(zzb);
                }
                return new ore();
            }
            return new ele(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", h1e.c, "zzh", vwe.class, "zzi", h1e.e, n1f.class, pye.class});
        }
        return (byte) 1;
    }

    public final pye o() {
        if (this.zze == 7) {
            return (pye) this.zzf;
        }
        return pye.o();
    }
}
