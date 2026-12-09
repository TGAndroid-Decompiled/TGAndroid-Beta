package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class vja extends lob implements tv4 {
    public final byte a;
    public boolean b;
    public final xja c;

    public vja(xja xjaVar, gz2 gz2Var, byte b) {
        super(2, gz2Var);
        this.a = b;
        this.c = xjaVar;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        byte b = this.a;
        xja xjaVar = this.c;
        switch (b) {
            case 0:
                return new vja(xjaVar, gz2Var, (byte) 0);
            default:
                return new vja(xjaVar, gz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        b03 b03Var = (b03) obj;
        gz2 gz2Var = (gz2) obj2;
        switch (b) {
            case 0:
                return ((vja) create(b03Var, gz2Var)).invokeSuspend(whcVar);
            default:
                return ((vja) create(b03Var, gz2Var)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        xja xjaVar = this.c;
        c03 c03Var = c03.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        f7f.b(obj);
                    } else {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    f7f.b(obj);
                    wp4 data = xjaVar.b.getData();
                    final AtomicReference atomicReference = xjaVar.c;
                    xp4 xp4Var = new xp4() {
                        @Override
                        public final Object c(Object obj2, gz2 gz2Var) {
                            atomicReference.set((lha) obj2);
                            return whc.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof xp4) && (obj2 instanceof uja)) {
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
                    if (data.i(xp4Var, this) == c03Var) {
                        return c03Var;
                    }
                }
                return whc.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        f7f.b(obj);
                        return obj;
                    }
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f7f.b(obj);
                wp4 data2 = xjaVar.b.getData();
                this.b = true;
                Object a = ewe.a(data2, this);
                if (a == c03Var) {
                    return c03Var;
                }
                return a;
        }
    }
}
