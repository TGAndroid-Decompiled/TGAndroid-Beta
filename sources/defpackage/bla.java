package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class bla extends zpb implements gw4 {
    public final byte a;
    public boolean b;
    public final dla c;

    public bla(dla dlaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = dlaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        dla dlaVar = this.c;
        switch (b) {
            case 0:
                return new bla(dlaVar, qz2Var, (byte) 0);
            default:
                return new bla(dlaVar, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((bla) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
            default:
                return ((bla) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        dla dlaVar = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        a9f.b(obj);
                    } else {
                        prb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    a9f.b(obj);
                    jq4 data = dlaVar.b.getData();
                    final AtomicReference atomicReference = dlaVar.c;
                    kq4 kq4Var = new kq4() {
                        @Override
                        public final Object c(Object obj2, qz2 qz2Var) {
                            atomicReference.set((qia) obj2);
                            return mjc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof kq4) && (obj2 instanceof ala)) {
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
                    if (data.g(kq4Var, this) == m03Var) {
                        return m03Var;
                    }
                }
                return mjc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        a9f.b(obj);
                        return obj;
                    }
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a9f.b(obj);
                jq4 data2 = dlaVar.b.getData();
                this.b = true;
                Object a = eye.a(data2, this);
                if (a == m03Var) {
                    return m03Var;
                }
                return a;
        }
    }
}
