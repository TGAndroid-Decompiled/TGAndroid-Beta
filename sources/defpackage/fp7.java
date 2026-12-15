package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class fp7 extends spb implements ew4 {
    public final byte a;
    public final jp7 b;

    public fp7(jp7 jp7Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.b = jp7Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        jp7 jp7Var = this.b;
        switch (b) {
            case 0:
                return new fp7(jp7Var, qz2Var, (byte) 0);
            default:
                return new fp7(jp7Var, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((fp7) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
            default:
                return ((fp7) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = eoa.b;
        jp7 jp7Var = this.b;
        q8f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((eoa) jp7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((eoa) jp7Var.i.getValue()).a));
        }
    }
}
