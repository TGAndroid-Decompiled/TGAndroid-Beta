package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class il7 extends vjb implements kt4 {
    public final byte a;
    public final ml7 b;

    public il7(ml7 ml7Var, kx2 kx2Var, byte b) {
        super(2, kx2Var);
        this.a = b;
        this.b = ml7Var;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        byte b = this.a;
        ml7 ml7Var = this.b;
        switch (b) {
            case 0:
                return new il7(ml7Var, kx2Var, (byte) 0);
            default:
                return new il7(ml7Var, kx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        fy2 fy2Var = (fy2) obj;
        kx2 kx2Var = (kx2) obj2;
        switch (b) {
            case 0:
                return ((il7) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
            default:
                return ((il7) create(fy2Var, kx2Var)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = ria.b;
        ml7 ml7Var = this.b;
        e2f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((ria) ml7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((ria) ml7Var.i.getValue()).a));
        }
    }
}
