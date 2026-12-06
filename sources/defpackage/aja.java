package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class aja extends pnb implements ov4 {
    public final byte a;
    public boolean b;
    public final cja c;

    public aja(cja cjaVar, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = cjaVar;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        cja cjaVar = this.c;
        switch (b) {
            case 0:
                return new aja(cjaVar, bz2Var, (byte) 0);
            default:
                return new aja(cjaVar, bz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
            case 0:
                return ((aja) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
            default:
                return ((aja) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        cja cjaVar = this.c;
        xz2 xz2Var = xz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        i6f.b(obj);
                    } else {
                        fpb.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    i6f.b(obj);
                    qp4 data = cjaVar.b.getData();
                    final AtomicReference atomicReference = cjaVar.c;
                    rp4 rp4Var = new rp4() {
                        @Override
                        public final Object c(Object obj2, bz2 bz2Var) {
                            atomicReference.set((qga) obj2);
                            return chc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof rp4) && (obj2 instanceof zia)) {
                                return new ia(atomicReference).equals(new ia(atomicReference));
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
                    if (data.j(rp4Var, this) == xz2Var) {
                        return xz2Var;
                    }
                }
                return chc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        i6f.b(obj);
                        return obj;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                qp4 data2 = cjaVar.b.getData();
                this.b = true;
                Object a = lve.a(data2, this);
                if (a == xz2Var) {
                    return xz2Var;
                }
                return a;
        }
    }
}
