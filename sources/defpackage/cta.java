package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class cta extends gyb implements l05 {
    public final byte a;
    public boolean b;
    public final eta c;

    public cta(eta etaVar, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = etaVar;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        eta etaVar = this.c;
        switch (b) {
            case 0:
                return new cta(etaVar, v03Var, (byte) 0);
            default:
                return new cta(etaVar, v03Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
            case 0:
                return ((cta) create(q13Var, v03Var)).invokeSuspend(fscVar);
            default:
                return ((cta) create(q13Var, v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        eta etaVar = this.c;
        r13 r13Var = r13.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wjf.b(obj);
                    } else {
                        wzb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wjf.b(obj);
                    du4 data = etaVar.b.getData();
                    final AtomicReference atomicReference = etaVar.c;
                    eu4 eu4Var = new eu4() {
                        @Override
                        public final Object c(Object obj2, v03 v03Var) {
                            atomicReference.set((qqa) obj2);
                            return fsc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof eu4) && (obj2 instanceof bta)) {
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
                    if (data.d(eu4Var, this) == r13Var) {
                        return r13Var;
                    }
                }
                return fsc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wjf.b(obj);
                        return obj;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                du4 data2 = etaVar.b.getData();
                this.b = true;
                Object a = b9f.a(data2, this);
                if (a == r13Var) {
                    return r13Var;
                }
                return a;
        }
    }
}
