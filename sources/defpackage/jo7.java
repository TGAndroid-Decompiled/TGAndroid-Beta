package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class jo7 extends hob implements rv4 {
    public final byte a;
    public final no7 b;

    public jo7(no7 no7Var, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.b = no7Var;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        no7 no7Var = this.b;
        switch (b) {
            case 0:
                return new jo7(no7Var, dz2Var, (byte) 0);
            default:
                return new jo7(no7Var, dz2Var, (byte) 1);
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
                return ((jo7) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((jo7) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = vma.b;
        no7 no7Var = this.b;
        w6f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((vma) no7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((vma) no7Var.i.getValue()).a));
        }
    }
}
