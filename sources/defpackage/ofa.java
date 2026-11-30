package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class ofa extends vjb implements kt4 {
    public final byte a;
    public boolean b;
    public final qfa c;

    public ofa(qfa qfaVar, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.c = qfaVar;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        qfa qfaVar = this.c;
        switch (b) {
            case 0:
                return new ofa(qfaVar, kx2Var, (byte) 0);
            default:
                return new ofa(qfaVar, kx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
            case 0:
                return ((ofa) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
            default:
                return ((ofa) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qfa qfaVar = this.c;
        gy2 gy2Var = gy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e2f.b(obj);
                    } else {
                        llb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e2f.b(obj);
                    on4 data = qfaVar.b.getData();
                    final AtomicReference atomicReference = qfaVar.c;
                    pn4 pn4Var = new pn4() {
                        @Override
                        public final Object c(Object obj2, kx2 kx2Var) {
                            atomicReference.set((eda) obj2);
                            return edc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof pn4) && (obj2 instanceof nfa)) {
                                return new ga(atomicReference).equals(new ga(atomicReference));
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
                    if (data.j(pn4Var, this) == gy2Var) {
                        return gy2Var;
                    }
                }
                return edc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e2f.b(obj);
                        return obj;
                    }
                    llb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e2f.b(obj);
                on4 data2 = qfaVar.b.getData();
                this.b = true;
                Object a = ore.a(data2, this);
                if (a == gy2Var) {
                    return gy2Var;
                }
                return a;
        }
    }
}
