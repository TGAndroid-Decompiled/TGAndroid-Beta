package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class iha extends ulb implements av4 {
    public final byte a;
    public boolean b;
    public final kha c;

    public iha(kha khaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = khaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        kha khaVar = this.c;
        switch (b) {
            case 0:
                return new iha(khaVar, wy2Var, (byte) 0);
            default:
                return new iha(khaVar, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((iha) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
            default:
                return ((iha) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        kha khaVar = this.c;
        sz2 sz2Var = sz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        k4f.b(obj);
                    } else {
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    k4f.b(obj);
                    fp4 data = khaVar.b.getData();
                    final AtomicReference atomicReference = khaVar.c;
                    gp4 gp4Var = new gp4() {
                        @Override
                        public final Object c(Object obj2, wy2 wy2Var) {
                            atomicReference.set((yea) obj2);
                            return gfc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof gp4) && (obj2 instanceof hha)) {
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
                    if (data.k(gp4Var, this) == sz2Var) {
                        return sz2Var;
                    }
                }
                return gfc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        k4f.b(obj);
                        return obj;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
                fp4 data2 = khaVar.b.getData();
                this.b = true;
                Object a = rte.a(data2, this);
                if (a == sz2Var) {
                    return sz2Var;
                }
                return a;
        }
    }
}
