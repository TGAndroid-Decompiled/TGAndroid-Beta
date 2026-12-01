package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class sga extends alb implements hu4 {
    public final byte a;
    public boolean b;
    public final uga c;

    public sga(uga ugaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = ugaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        uga ugaVar = this.c;
        switch (b) {
            case 0:
                return new sga(ugaVar, dy2Var, (byte) 0);
            default:
                return new sga(ugaVar, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((sga) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
            default:
                return ((sga) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        uga ugaVar = this.c;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        l3f.b(obj);
                    } else {
                        qmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    l3f.b(obj);
                    mo4 data = ugaVar.b.getData();
                    final AtomicReference atomicReference = ugaVar.c;
                    no4 no4Var = new no4() {
                        @Override
                        public final Object c(Object obj2, dy2 dy2Var) {
                            atomicReference.set((iea) obj2);
                            return jec.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof no4) && (obj2 instanceof rga)) {
                                return new fa(atomicReference).equals(new fa(atomicReference));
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
                    if (data.k(no4Var, this) == zy2Var) {
                        return zy2Var;
                    }
                }
                return jec.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        l3f.b(obj);
                        return obj;
                    }
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l3f.b(obj);
                mo4 data2 = ugaVar.b.getData();
                this.b = true;
                Object a = rse.a(data2, this);
                if (a == zy2Var) {
                    return zy2Var;
                }
                return a;
        }
    }
}
