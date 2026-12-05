package defpackage;

import java.io.IOException;
public final class cue extends afe {
    private static final cue zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private cwe zzh;
    private int zzi;

    static {
        cue cueVar = new cue();
        zzb = cueVar;
        afe.k(cue.class, cueVar);
    }

    public static cue n(byte[] bArr, lae laeVar) {
        cue cueVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (afe) cueVar.d(4);
            try {
                xne a = fne.c.a(obj.getClass());
                ?? obj2 = new Object();
                laeVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                cueVar = obj;
            } catch (rge e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof rge) {
                    throw ((rge) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                b8d.l("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (sqe e3) {
                b8d.l(e3.getMessage());
                return null;
            }
        }
        if (cueVar != null && !afe.c(cueVar, true)) {
            b8d.l(new sqe().getMessage());
            return null;
        }
        return cueVar;
    }

    public static void p(cue cueVar, bxe bxeVar) {
        cueVar.zzi = bxeVar.a;
        cueVar.zzd |= 4;
    }

    public static void q(cue cueVar, cwe cweVar) {
        cueVar.zzh = cweVar;
        cueVar.zzd |= 2;
    }

    public static void r(cue cueVar, d1f d1fVar) {
        cueVar.zzf = d1fVar;
        cueVar.zze = 7;
    }

    public static void s(cue cueVar, b4f b4fVar) {
        cueVar.zzf = b4fVar;
        cueVar.zze = 6;
    }

    public static void t(cue cueVar, int i) {
        cueVar.zzg = i - 1;
        cueVar.zzd |= 1;
    }

    public static qte u() {
        return (qte) zzb.f();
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
                    return new cde(zzb);
                }
                return new cue();
            }
            return new rne(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", w3e.c, "zzh", jze.class, "zzi", w3e.e, b4f.class, d1f.class});
        }
        return (byte) 1;
    }

    public final d1f o() {
        if (this.zze == 7) {
            return (d1f) this.zzf;
        }
        return d1f.o();
    }
}
