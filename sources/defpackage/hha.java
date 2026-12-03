package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class hha extends tlb implements zu4 {
    public final byte a;
    public boolean b;
    public final jha c;

    public hha(jha jhaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = jhaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        jha jhaVar = this.c;
        switch (b) {
            case 0:
                return new hha(jhaVar, wy2Var, (byte) 0);
            default:
                return new hha(jhaVar, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((hha) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
            default:
                return ((hha) create(rz2Var, wy2Var)).invokeSuspend(ffcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        jha jhaVar = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                    } else {
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    j4f.b(obj);
                    ep4 data = jhaVar.b.getData();
                    final AtomicReference atomicReference = jhaVar.c;
                    fp4 fp4Var = new fp4() {
                        @Override
                        public final Object c(Object obj2, wy2 wy2Var) {
                            atomicReference.set((xea) obj2);
                            return ffc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof fp4) && (obj2 instanceof gha)) {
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
                    if (data.k(fp4Var, this) == sz2Var) {
                        return sz2Var;
                    }
                }
                return ffc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        j4f.b(obj);
                        return obj;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                ep4 data2 = jhaVar.b.getData();
                this.b = true;
                Object a = qte.a(data2, this);
                if (a == sz2Var) {
                    return sz2Var;
                }
                return a;
        }
    }
}
