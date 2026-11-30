package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class gk7 extends oib implements ft4 {
    public final byte a;
    public final kk7 b;

    public gk7(kk7 kk7Var, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.b = kk7Var;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        kk7 kk7Var = this.b;
        switch (b) {
            case 0:
                return new gk7(kk7Var, ix2Var, (byte) 0);
            default:
                return new gk7(kk7Var, ix2Var, (byte) 1);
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
                return ((gk7) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
            default:
                return ((gk7) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = lha.b;
        kk7 kk7Var = this.b;
        k0f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((lha) kk7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((lha) kk7Var.i.getValue()).a));
        }
    }
}
