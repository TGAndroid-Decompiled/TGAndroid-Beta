package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class tua extends i0c implements q15 {
    public final byte a;
    public boolean b;
    public final vua c;

    public tua(vua vuaVar, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = vuaVar;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        vua vuaVar = this.c;
        switch (b) {
            case 0:
                return new tua(vuaVar, x13Var, (byte) 0);
            default:
                return new tua(vuaVar, x13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
            case 0:
                return ((tua) create(s23Var, x13Var)).invokeSuspend(nucVar);
            default:
                return ((tua) create(s23Var, x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        vua vuaVar = this.c;
        t23 t23Var = t23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        jmf.b(obj);
                    } else {
                        w5c.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    jmf.b(obj);
                    iv4 data = vuaVar.b.getData();
                    final AtomicReference atomicReference = vuaVar.c;
                    jv4 jv4Var = new jv4() {
                        @Override
                        public final Object c(Object obj2, x13 x13Var) {
                            atomicReference.set((hsa) obj2);
                            return nuc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof jv4) && (obj2 instanceof sua)) {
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
                    if (data.e(jv4Var, this) == t23Var) {
                        return t23Var;
                    }
                }
                return nuc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        jmf.b(obj);
                        return obj;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                iv4 data2 = vuaVar.b.getData();
                this.b = true;
                Object a = obf.a(data2, this);
                if (a == t23Var) {
                    return t23Var;
                }
                return a;
        }
    }
}
