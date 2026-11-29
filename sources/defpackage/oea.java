package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class oea extends yib implements kt4 {
    public final byte a;
    public boolean b;
    public final qea c;

    public oea(qea qeaVar, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = qeaVar;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        qea qeaVar = this.c;
        switch (b) {
            case 0:
                return new oea(qeaVar, fy2Var, (byte) 0);
            default:
                return new oea(qeaVar, fy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
            case 0:
                return ((oea) create(az2Var, fy2Var)).invokeSuspend(iccVar);
            default:
                return ((oea) create(az2Var, fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qea qeaVar = this.c;
        bz2 bz2Var = bz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w0f.b(obj);
                    } else {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    w0f.b(obj);
                    pn4 data = qeaVar.b.getData();
                    final AtomicReference atomicReference = qeaVar.c;
                    qn4 qn4Var = new qn4() {
                        @Override
                        public final Object c(Object obj2, fy2 fy2Var) {
                            atomicReference.set((eca) obj2);
                            return icc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof qn4) && (obj2 instanceof nea)) {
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
                    if (data.j(qn4Var, this) == bz2Var) {
                        return bz2Var;
                    }
                }
                return icc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w0f.b(obj);
                        return obj;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                pn4 data2 = qeaVar.b.getData();
                this.b = true;
                Object a = cqe.a(data2, this);
                if (a == bz2Var) {
                    return bz2Var;
                }
                return a;
        }
    }
}
