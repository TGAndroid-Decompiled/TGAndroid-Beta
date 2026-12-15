package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class ela extends fqb implements jw4 {
    public final byte a;
    public boolean b;
    public final gla c;

    public ela(gla glaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = glaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        gla glaVar = this.c;
        switch (b) {
            case 0:
                return new ela(glaVar, qz2Var, (byte) 0);
            default:
                return new ela(glaVar, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((ela) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
            default:
                return ((ela) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gla glaVar = this.c;
        m03 m03Var = m03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e9f.b(obj);
                    } else {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    e9f.b(obj);
                    kq4 data = glaVar.b.getData();
                    final AtomicReference atomicReference = glaVar.c;
                    lq4 lq4Var = new lq4() {
                        @Override
                        public final Object c(Object obj2, qz2 qz2Var) {
                            atomicReference.set((tia) obj2);
                            return qjc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof lq4) && (obj2 instanceof dla)) {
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
                return qjc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        e9f.b(obj);
                        return obj;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                kq4 data2 = glaVar.b.getData();
                this.b = true;
                Object a = iye.a(data2, this);
                if (a == m03Var) {
                    return m03Var;
                }
                return a;
        }
    }
}
