package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class rw7 extends i0c implements q15 {
    public final byte a;
    public final vw7 b;

    public rw7(vw7 vw7Var, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.b = vw7Var;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        vw7 vw7Var = this.b;
        switch (b) {
            case 0:
                return new rw7(vw7Var, x13Var, (byte) 0);
            default:
                return new rw7(vw7Var, x13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
            case 0:
                return ((rw7) create(s23Var, x13Var)).invokeSuspend(nucVar);
            default:
                return ((rw7) create(s23Var, x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = zxa.b;
        vw7 vw7Var = this.b;
        jmf.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((zxa) vw7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((zxa) vw7Var.i.getValue()).a));
        }
    }
}
