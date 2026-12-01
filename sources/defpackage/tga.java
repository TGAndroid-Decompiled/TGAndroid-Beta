package defpackage;

import java.util.concurrent.atomic.AtomicReference;
public final class tga extends blb implements gu4 {
    public final byte a;
    public boolean b;
    public final vga c;

    public tga(vga vgaVar, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.c = vgaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        vga vgaVar = this.c;
        switch (b) {
            case 0:
                return new tga(vgaVar, dy2Var, (byte) 0);
            default:
                return new tga(vgaVar, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        lec lecVar = lec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((tga) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
            default:
                return ((tga) create(yy2Var, dy2Var)).invokeSuspend(lecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        vga vgaVar = this.c;
        zy2 zy2Var = zy2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        m3f.b(obj);
                    } else {
                        rmb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    m3f.b(obj);
                    lo4 data = vgaVar.b.getData();
                    final AtomicReference atomicReference = vgaVar.c;
                    mo4 mo4Var = new mo4() {
                        @Override
                        public final Object c(Object obj2, dy2 dy2Var) {
                            atomicReference.set((jea) obj2);
                            return lec.a;
                        }

                        public final boolean equals(Object obj2) {
                            if ((obj2 instanceof mo4) && (obj2 instanceof sga)) {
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
                    if (data.k(mo4Var, this) == zy2Var) {
                        return zy2Var;
                    }
                }
                return lec.a;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        m3f.b(obj);
                        return obj;
                    }
                    rmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m3f.b(obj);
                lo4 data2 = vgaVar.b.getData();
                this.b = true;
                Object a = sse.a(data2, this);
                if (a == zy2Var) {
                    return zy2Var;
                }
                return a;
        }
    }
}
