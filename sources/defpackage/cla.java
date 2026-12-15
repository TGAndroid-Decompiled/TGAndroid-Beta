package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class cla extends dqb implements hw4 {
    public final byte a;
    public boolean b;
    public final ela c;

    public cla(ela elaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = elaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ela elaVar = this.c;
        switch (b) {
            case 0:
                return new cla(elaVar, qz2Var, (byte) 0);
            default:
                return new cla(elaVar, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((cla) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
            default:
                return ((cla) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ela elaVar = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        c9f.b(obj);
                    } else {
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    c9f.b(obj);
                    kq4 data = elaVar.b.getData();
                    final AtomicReference atomicReference = elaVar.c;
                    lq4 lq4Var = new lq4() {
                        @Override
                        public final Object c(Object obj2, qz2 qz2Var) {
                            atomicReference.set((ria) obj2);
                            return ojc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof lq4) && (obj2 instanceof bla)) {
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
                    if (data.g(lq4Var, this) == m03Var) {
                        return m03Var;
                    }
                }
                return ojc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        c9f.b(obj);
                        return obj;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                kq4 data2 = elaVar.b.getData();
                this.b = true;
                Object a = gye.a(data2, this);
                if (a == m03Var) {
                    return m03Var;
                }
                return a;
        }
    }
}
