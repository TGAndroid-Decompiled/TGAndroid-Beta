package defpackage;
public final class rdf extends cpf {
    private static final rdf zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        rdf rdfVar = new rdf();
        zzb = rdfVar;
        cpf.e(rdf.class, rdfVar);
    }

    public static odf l() {
        return (odf) zzb.j();
    }

    public static void m(rdf rdfVar, String str) {
        str.getClass();
        rdfVar.zzd |= 1;
        rdfVar.zze = str;
    }

    public static void n(rdf rdfVar, String str) {
        str.getClass();
        rdfVar.zzd |= 2;
        rdfVar.zzf = str;
    }

    @Override
    public final Object h(int i, cpf cpfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new bpf(zzb);
                }
                return new rdf();
            }
            return new zqf(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        return (byte) 1;
    }
}
