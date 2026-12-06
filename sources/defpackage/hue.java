package defpackage;

import java.io.IOException;
public final class hue extends ffe {
    private static final hue zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private hwe zzh;
    private int zzi;

    static {
        hue hueVar = new hue();
        zzb = hueVar;
        ffe.k(hue.class, hueVar);
    }

    public static hue n(byte[] bArr, qae qaeVar) {
        hue hueVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (ffe) hueVar.d(4);
            try {
                doe a = lne.c.a(obj.getClass());
                ?? obj2 = new Object();
                qaeVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                hueVar = obj;
            } catch (IOException e) {
                if (e.getCause() instanceof wge) {
                    throw ((wge) e.getCause());
                }
                throw new IOException(e.getMessage(), e);
            } catch (IndexOutOfBoundsException unused) {
                i8d.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (wge e2) {
                throw e2;
            } catch (xqe e3) {
                i8d.m(e3.getMessage());
                return null;
            }
        }
        if (hueVar != null && !ffe.c(hueVar, true)) {
            i8d.m(new xqe().getMessage());
            return null;
        }
        return hueVar;
    }

    public static void p(hue hueVar, fxe fxeVar) {
        hueVar.zzi = fxeVar.a;
        hueVar.zzd |= 4;
    }

    public static void q(hue hueVar, hwe hweVar) {
        hueVar.zzh = hweVar;
        hueVar.zzd |= 2;
    }

    public static void r(hue hueVar, h1f h1fVar) {
        hueVar.zzf = h1fVar;
        hueVar.zze = 7;
    }

    public static void s(hue hueVar, f4f f4fVar) {
        hueVar.zzf = f4fVar;
        hueVar.zze = 6;
    }

    public static void t(hue hueVar, int i) {
        hueVar.zzg = i - 1;
        hueVar.zzd |= 1;
    }

    public static vte u() {
        return (vte) zzb.f();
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
                    return new hde(zzb);
                }
                return new hue();
            }
            return new xne(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", b4e.c, "zzh", nze.class, "zzi", b4e.e, f4f.class, h1f.class});
        }
        return (byte) 1;
    }

    public final h1f o() {
        if (this.zze == 7) {
            return (h1f) this.zzf;
        }
        return h1f.o();
    }
}
