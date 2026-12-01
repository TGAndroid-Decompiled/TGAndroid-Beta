package defpackage;

import java.io.IOException;
public final class kre extends ice {
    private static final kre zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private kte zzh;
    private int zzi;

    static {
        kre kreVar = new kre();
        zzb = kreVar;
        ice.k(kre.class, kreVar);
    }

    public static kre n(byte[] bArr, t7e t7eVar) {
        kre kreVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (ice) kreVar.d(4);
            try {
                gle a = oke.c.a(obj.getClass());
                ?? obj2 = new Object();
                t7eVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                kreVar = obj;
            } catch (aoe e) {
                p5d.n(e.getMessage());
                return null;
            } catch (IOException e2) {
                if (e2.getCause() instanceof zde) {
                    throw ((zde) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                p5d.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (zde e3) {
                throw e3;
            }
        }
        if (kreVar != null && !ice.c(kreVar, true)) {
            p5d.n(new aoe().getMessage());
            return null;
        }
        return kreVar;
    }

    public static void p(kre kreVar, jue jueVar) {
        kreVar.zzi = jueVar.a;
        kreVar.zzd |= 4;
    }

    public static void q(kre kreVar, kte kteVar) {
        kreVar.zzh = kteVar;
        kreVar.zzd |= 2;
    }

    public static void r(kre kreVar, lye lyeVar) {
        kreVar.zzf = lyeVar;
        kreVar.zze = 7;
    }

    public static void s(kre kreVar, j1f j1fVar) {
        kreVar.zzf = j1fVar;
        kreVar.zze = 6;
    }

    public static void t(kre kreVar, int i) {
        kreVar.zzg = i - 1;
        kreVar.zzd |= 1;
    }

    public static yqe u() {
        return (yqe) zzb.f();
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
                    return new kae(zzb);
                }
                return new kre();
            }
            return new ale(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", d1e.c, "zzh", rwe.class, "zzi", d1e.e, j1f.class, lye.class});
        }
        return (byte) 1;
    }

    public final lye o() {
        if (this.zze == 7) {
            return (lye) this.zzf;
        }
        return lye.o();
    }
}
