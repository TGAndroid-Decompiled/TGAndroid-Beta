package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class ip7 extends zpb implements gw4 {
    public final byte a;
    public final mp7 b;

    public ip7(mp7 mp7Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.b = mp7Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        mp7 mp7Var = this.b;
        switch (b) {
            case 0:
                return new ip7(mp7Var, qz2Var, (byte) 0);
            default:
                return new ip7(mp7Var, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((ip7) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
            default:
                return ((ip7) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = hoa.b;
        mp7 mp7Var = this.b;
        a9f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((hoa) mp7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((hoa) mp7Var.i.getValue()).a));
        }
    }
}
