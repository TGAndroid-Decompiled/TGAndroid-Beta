package defpackage;
public abstract class jef {
    public void a(vcf vcfVar, vcf vcfVar2) {
        vcfVar.b = vcfVar2;
    }

    public void b(vcf vcfVar, Thread thread) {
        vcfVar.a = thread;
    }

    public boolean c(vhf vhfVar, cpe cpeVar, cpe cpeVar2) {
        synchronized (vhfVar) {
            if (vhfVar.b == cpeVar) {
                vhfVar.b = cpeVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(vhf vhfVar, Object obj, Object obj2) {
        synchronized (vhfVar) {
            if (vhfVar.a == obj) {
                vhfVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(vhf vhfVar, vcf vcfVar, vcf vcfVar2) {
        synchronized (vhfVar) {
            if (vhfVar.c == vcfVar) {
                vhfVar.c = vcfVar2;
                return true;
            }
            return false;
        }
    }
}
