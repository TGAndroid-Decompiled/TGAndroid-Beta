package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class iea extends oib implements ft4 {
    public final byte a;
    public boolean b;
    public final kea c;

    public iea(kea keaVar, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = keaVar;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        kea keaVar = this.c;
        switch (b) {
            case 0:
                return new iea(keaVar, ix2Var, (byte) 0);
            default:
                return new iea(keaVar, ix2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        dy2 dy2Var = (dy2) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
            case 0:
                return ((iea) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
            default:
                return ((iea) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kea keaVar = this.c;
        ey2 ey2Var = ey2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        k0f.b(obj);
                    } else {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    k0f.b(obj);
                    jn4 data = keaVar.b.getData();
                    final AtomicReference atomicReference = keaVar.c;
                    kn4 kn4Var = new kn4() {
                        @Override
                        public final Object c(Object obj2, ix2 ix2Var) {
                            atomicReference.set((yba) obj2);
                            return xbc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof kn4) && (obj2 instanceof hea)) {
                                return new fa(atomicReference).equals(new fa(atomicReference));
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
                    if (data.k(kn4Var, this) == ey2Var) {
                        return ey2Var;
                    }
                }
                return xbc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k0f.b(obj);
                        return obj;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                jn4 data2 = keaVar.b.getData();
                this.b = true;
                Object a = npe.a(data2, this);
                if (a == ey2Var) {
                    return ey2Var;
                }
                return a;
        }
    }
}
