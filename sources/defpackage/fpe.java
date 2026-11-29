package defpackage;

import java.io.IOException;
public final class fpe extends dae {
    private static final fpe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private fre zzh;
    private int zzi;

    static {
        fpe fpeVar = new fpe();
        zzb = fpeVar;
        dae.k(fpe.class, fpeVar);
    }

    public static fpe n(byte[] bArr, n5e n5eVar) {
        fpe fpeVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (dae) fpeVar.d(4);
            try {
                bje a = jie.c.a(obj.getClass());
                ?? obj2 = new Object();
                n5eVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                fpeVar = obj;
            } catch (ube e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof ube) {
                    throw ((ube) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                w3d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (vle e3) {
                w3d.n(e3.getMessage());
                return null;
            }
        }
        if (fpeVar != null && !dae.c(fpeVar, true)) {
            w3d.n(new vle().getMessage());
            return null;
        }
        return fpeVar;
    }

    public static void p(fpe fpeVar, dse dseVar) {
        fpeVar.zzi = dseVar.a;
        fpeVar.zzd |= 4;
    }

    public static void q(fpe fpeVar, fre freVar) {
        fpeVar.zzh = freVar;
        fpeVar.zzd |= 2;
    }

    public static void r(fpe fpeVar, fwe fweVar) {
        fpeVar.zzf = fweVar;
        fpeVar.zze = 7;
    }

    public static void s(fpe fpeVar, dze dzeVar) {
        fpeVar.zzf = dzeVar;
        fpeVar.zze = 6;
    }

    public static void t(fpe fpeVar, int i) {
        fpeVar.zzg = i - 1;
        fpeVar.zzd |= 1;
    }

    public static toe u() {
        return (toe) zzb.f();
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
                    return new f8e(zzb);
                }
                return new fpe();
            }
            return new vie(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", yyd.c, "zzh", lue.class, "zzi", yyd.e, dze.class, fwe.class});
        }
        return (byte) 1;
    }

    public final fwe o() {
        if (this.zze == 7) {
            return (fwe) this.zzf;
        }
        return fwe.o();
    }
}
