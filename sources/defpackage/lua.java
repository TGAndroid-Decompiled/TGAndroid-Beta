package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class lua extends b0c implements k15 {
    public final byte a;
    public boolean b;
    public final nua c;

    public lua(nua nuaVar, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.c = nuaVar;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        nua nuaVar = this.c;
        switch (b) {
            case 0:
                return new lua(nuaVar, p13Var, (byte) 0);
            default:
                return new lua(nuaVar, p13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        k23 k23Var = (k23) obj;
        p13 p13Var = (p13) obj2;
        switch (b) {
            case 0:
                return ((lua) create(k23Var, p13Var)).invokeSuspend(rdeVar);
            default:
                return ((lua) create(k23Var, p13Var)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        nua nuaVar = this.c;
        l23 l23Var = l23.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        q5h.b(obj);
                    } else {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    q5h.b(obj);
                    cv4 data = nuaVar.b.getData();
                    final AtomicReference atomicReference = nuaVar.c;
                    dv4 dv4Var = new dv4() {
                        @Override
                        public final Object c(Object obj2, p13 p13Var) {
                            atomicReference.set((zra) obj2);
                            return rde.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof dv4) && (obj2 instanceof kua)) {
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
                    if (data.f(dv4Var, this) == l23Var) {
                        return l23Var;
                    }
                }
                return rde.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        q5h.b(obj);
                        return obj;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q5h.b(obj);
                cv4 data2 = nuaVar.b.getData();
                this.b = true;
                Object a = vug.a(data2, this);
                if (a == l23Var) {
                    return l23Var;
                }
                return a;
        }
    }
}
