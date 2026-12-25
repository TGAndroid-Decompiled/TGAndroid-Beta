package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class tta extends bzb implements o15 {
    public final byte a;
    public boolean b;
    public final vta c;

    public tta(vta vtaVar, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = vtaVar;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        vta vtaVar = this.c;
        switch (b) {
            case 0:
                return new tta(vtaVar, v13Var, (byte) 0);
            default:
                return new tta(vtaVar, v13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
            case 0:
                return ((tta) create(q23Var, v13Var)).invokeSuspend(etcVar);
            default:
                return ((tta) create(q23Var, v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        vta vtaVar = this.c;
        r23 r23Var = r23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        blf.b(obj);
                    } else {
                        qac.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    blf.b(obj);
                    gv4 data = vtaVar.b.getData();
                    final AtomicReference atomicReference = vtaVar.c;
                    hv4 hv4Var = new hv4() {
                        @Override
                        public final Object c(Object obj2, v13 v13Var) {
                            atomicReference.set((hra) obj2);
                            return etc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof hv4) && (obj2 instanceof sta)) {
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
                    if (data.e(hv4Var, this) == r23Var) {
                        return r23Var;
                    }
                }
                return etc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        blf.b(obj);
                        return obj;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                gv4 data2 = vtaVar.b.getData();
                this.b = true;
                Object a = gaf.a(data2, this);
                if (a == r23Var) {
                    return r23Var;
                }
                return a;
        }
    }
}
