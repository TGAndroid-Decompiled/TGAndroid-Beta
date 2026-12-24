package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class dna extends lsb implements ow4 {
    public final byte a;
    public boolean b;
    public final fna c;

    public dna(fna fnaVar, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.c = fnaVar;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        fna fnaVar = this.c;
        switch (b) {
            case 0:
                return new dna(fnaVar, nz2Var, (byte) 0);
            default:
                return new dna(fnaVar, nz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
            case 0:
                return ((dna) create(i03Var, nz2Var)).invokeSuspend(emcVar);
            default:
                return ((dna) create(i03Var, nz2Var)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        fna fnaVar = this.c;
        j03 j03Var = j03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        jcf.b(obj);
                    } else {
                        cub.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    jcf.b(obj);
                    jq4 data = fnaVar.b.getData();
                    final AtomicReference atomicReference = fnaVar.c;
                    kq4 kq4Var = new kq4() {
                        @Override
                        public final Object c(Object obj2, nz2 nz2Var) {
                            atomicReference.set((pka) obj2);
                            return emc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof kq4) && (obj2 instanceof cna)) {
                                return new ja(atomicReference).equals(new ja(atomicReference));
                            }
                            return false;
                        }

                        public final int hashCode() {
                            int i;
                            AtomicReference atomicReference2 = atomicReference;
                            if (atomicReference2 != null) {
                                i = atomicReference2.hashCode();
                            } else {
                                i = 0;
                            }
                            return ((((((((((AtomicReference.class.hashCode() + (i * 31)) * 31) + 113762) * 31) - 869290769) * 31) + 1237) * 31) + 2) * 31) + 2;
                        }
                    };
                    this.b = true;
                    if (data.e(kq4Var, this) == j03Var) {
                        return j03Var;
                    }
                }
                return emc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jcf.b(obj);
                        return obj;
                    }
                    cub.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jcf.b(obj);
                jq4 data2 = fnaVar.b.getData();
                this.b = true;
                Object a = k1f.a(data2, this);
                if (a == j03Var) {
                    return j03Var;
                }
                return a;
        }
    }
}
