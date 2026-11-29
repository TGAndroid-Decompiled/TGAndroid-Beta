package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class bl7 extends yib implements kt4 {
    public final byte a;
    public final fl7 b;

    public bl7(fl7 fl7Var, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.b = fl7Var;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        fl7 fl7Var = this.b;
        switch (b) {
            case 0:
                return new bl7(fl7Var, fy2Var, (byte) 0);
            default:
                return new bl7(fl7Var, fy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
            case 0:
                return ((bl7) create(az2Var, fy2Var)).invokeSuspend(iccVar);
            default:
                return ((bl7) create(az2Var, fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = sha.b;
        fl7 fl7Var = this.b;
        w0f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((sha) fl7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((sha) fl7Var.i.getValue()).a));
        }
    }
}
