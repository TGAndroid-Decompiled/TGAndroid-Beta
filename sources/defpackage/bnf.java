package defpackage;
public final class bnf extends xxf {
    private static final bnf zzb;
    private fyf zzA;
    private fyf zzB;
    private fyf zzC;
    private ctf zzD;
    private int zzE;
    private int zzF;
    private jpf zzG;
    private int zzH;
    private ymf zzI;
    private fyf zzJ;
    private jpf zzK;
    private int zzL;
    private int zzM;
    private int zzN;
    private int zzO;
    private int zzP;
    private int zzQ;
    private xtf zzR;
    private omf zzS;
    private nnf zzT;
    private jlf zzU;
    private drf zzV;
    private zsf zzW;
    private jrf zzX;
    private fyf zzY;
    private int zzZ;
    private vrf zzaa;
    private fyf zzab;
    private boolean zzac;
    private boolean zzad;
    private int zzae;
    private slf zzaf;
    private ssf zzag;
    private uqf zzah;
    private sof zzai;
    private srf zzaj;
    private ltf zzak;
    private uof zzal;
    private int zzam;
    private int zzan;
    private int zzao;
    private fyf zzap;
    private muf zzaq;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private dqf zzi;
    private fsf zzj;
    private aqf zzk;
    private tpf zzl;
    private umf zzm;
    private csf zzn;
    private gmf zzo;
    private utf zzp;
    private qpf zzr;
    private zte zzs;
    private int zzv;
    private prf zzw;
    private fyf zzz;
    private byte zzar = 2;
    private String zzq = "";
    private String zzt = "";
    private String zzu = "";
    private String zzx = "";
    private ayf zzy = yxf.d;

    static {
        bnf bnfVar = new bnf();
        zzb = bnfVar;
        xxf.e(bnf.class, bnfVar);
    }

    public bnf() {
        tzf tzfVar = tzf.d;
        this.zzz = tzfVar;
        this.zzA = tzfVar;
        this.zzB = tzfVar;
        this.zzC = tzfVar;
        this.zzJ = tzfVar;
        this.zzY = tzfVar;
        this.zzab = tzfVar;
        this.zzap = tzfVar;
    }

    public static zmf m() {
        return (zmf) zzb.j();
    }

    public static zmf n(bnf bnfVar) {
        wxf j = zzb.j();
        xxf xxfVar = j.a;
        if (!xxfVar.equals(bnfVar)) {
            if (!j.b.g()) {
                xxf xxfVar2 = (xxf) xxfVar.h(4, null);
                szf.c.a(xxfVar2.getClass()).c(xxfVar2, j.b);
                j.b = xxfVar2;
            }
            xxf xxfVar3 = j.b;
            szf.c.a(xxfVar3.getClass()).c(xxfVar3, bnfVar);
        }
        return (zmf) j;
    }

    public static void o(bnf bnfVar, int i) {
        bnfVar.zzd |= Integer.MIN_VALUE;
        bnfVar.zzQ = i;
    }

    public static void p(bnf bnfVar, omf omfVar) {
        bnfVar.zzS = omfVar;
        bnfVar.zze |= 2;
    }

    public static void q(bnf bnfVar, nnf nnfVar) {
        bnfVar.zzT = nnfVar;
        bnfVar.zze |= 4;
    }

    public static void r(bnf bnfVar, lmf lmfVar) {
        fyf fyfVar = bnfVar.zzY;
        if (!((nwf) fyfVar).a) {
            fyfVar = xxf.b(fyfVar);
            bnfVar.zzY = fyfVar;
        }
        fyfVar.add(lmfVar);
    }

    public static void s(bnf bnfVar, slf slfVar) {
        bnfVar.zzaf = slfVar;
        bnfVar.zze |= 4096;
    }

    public static void t(bnf bnfVar, long j) {
        bnfVar.zzd |= 2;
        bnfVar.zzg = j;
    }

    public static void u(bnf bnfVar, String str) {
        bnfVar.zzd |= 2048;
        bnfVar.zzq = str;
    }

    public static void v(bnf bnfVar, String str) {
        str.getClass();
        bnfVar.zzd |= 16384;
        bnfVar.zzt = str;
    }

    public static void w(bnf bnfVar, String str) {
        str.getClass();
        bnfVar.zzd |= 32768;
        bnfVar.zzu = str;
    }

    public static void x(bnf bnfVar, int i) {
        bnfVar.zzd |= 65536;
        bnfVar.zzv = i;
    }

    public static void y(bnf bnfVar, String str) {
        bnfVar.zzd |= 262144;
        bnfVar.zzx = str;
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            byte b = 1;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (xxfVar == null) {
                                b = 0;
                            }
                            this.zzar = b;
                            return null;
                        }
                        return zzb;
                    }
                    return new wxf(zzb);
                }
                return new bnf();
            }
            return new uzf(zzb, "\u0001@\u0000\u0002\u0001@@\u0000\t\u0001\u0001ဂ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဈ\u000e\nဉ\b\u000bဉ\t\fဉ\n\rဈ\u000b\u000eဉ\f\u000fဉ\r\u0010ဉ\u0011\u0011ဈ\u0012\u0012\u0016\u0013\u001b\u0014\u001b\u0015\u001b\u0016\u001b\u0017᠌\u0014\u0018ဉ\u0018\u0019\u001b\u001aဉ\u0019\u001b᠌\u001b\u001cင\u001c\u001dင\u001d\u001eင\u001e\u001fဆ\u001f ဉ !ဉ!\"ဉ##᠌\u0015$ဉ\u0016%ᐉ$&ဉ%'ဉ&(\u001b)᠌'*ဉ(+\u001b,᠌\u001a-ဇ).ဇ*/᠌+0ဉ,1င\u00172ဉ-3ဉ.4ဉ05ဉ16ဉ27᠌38᠌49᠌5:\u001b;ဈ\u000f<ဉ6=ဉ/>ဉ\u0013?ဉ\"@င\u0010", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", gpe.w, "zzi", "zzj", "zzk", "zzl", "zzm", "zzt", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzw", "zzx", "zzy", "zzz", gqf.class, "zzA", xqf.class, "zzB", zof.class, "zzC", ftf.class, "zzE", qof.x, "zzI", "zzJ", jpf.class, "zzK", "zzM", eyf.w, "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzU", "zzF", kif.x, "zzG", "zzV", "zzW", "zzX", "zzY", lmf.class, "zzZ", klf.x, "zzaa", "zzab", rmf.class, "zzL", gxf.r, "zzac", "zzad", "zzae", kif.s, "zzaf", "zzH", "zzag", "zzah", "zzaj", "zzak", "zzal", "zzam", nm5.n, "zzan", klf.w, "zzao", bm2.n, "zzap", otf.class, "zzu", "zzaq", "zzai", "zzD", "zzT", "zzv"});
        }
        return Byte.valueOf(this.zzar);
    }

    public final omf l() {
        omf omfVar = this.zzS;
        if (omfVar == null) {
            return omf.n();
        }
        return omfVar;
    }
}
