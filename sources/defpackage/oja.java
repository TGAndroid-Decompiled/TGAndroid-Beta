package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class oja extends hob implements rv4 {
    public final byte a;
    public boolean b;
    public final qja c;

    public oja(qja qjaVar, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = qjaVar;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        qja qjaVar = this.c;
        switch (b) {
            case 0:
                return new oja(qjaVar, dz2Var, (byte) 0);
            default:
                return new oja(qjaVar, dz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        yz2 yz2Var = (yz2) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
            case 0:
                return ((oja) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((oja) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qja qjaVar = this.c;
        zz2 zz2Var = zz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w6f.b(obj);
                    } else {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    w6f.b(obj);
                    up4 data = qjaVar.b.getData();
                    final AtomicReference atomicReference = qjaVar.c;
                    vp4 vp4Var = new vp4() {
                        @Override
                        public final Object c(Object obj2, dz2 dz2Var) {
                            atomicReference.set((dha) obj2);
                            return mhc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof vp4) && (obj2 instanceof nja)) {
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
                    if (data.i(vp4Var, this) == zz2Var) {
                        return zz2Var;
                    }
                }
                return mhc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        w6f.b(obj);
                        return obj;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                up4 data2 = qjaVar.b.getData();
                this.b = true;
                Object a = wve.a(data2, this);
                if (a == zz2Var) {
                    return zz2Var;
                }
                return a;
        }
    }
}
