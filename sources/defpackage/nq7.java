package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class nq7 extends lsb implements ow4 {
    public final byte a;
    public final rq7 b;

    public nq7(rq7 rq7Var, nz2 nz2Var, byte b) {
        super(2, nz2Var);
        this.a = b;
        this.b = rq7Var;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        byte b = this.a;
        rq7 rq7Var = this.b;
        switch (b) {
            case 0:
                return new nq7(rq7Var, nz2Var, (byte) 0);
            default:
                return new nq7(rq7Var, nz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        i03 i03Var = (i03) obj;
        nz2 nz2Var = (nz2) obj2;
        switch (b) {
            case 0:
                return ((nq7) create(i03Var, nz2Var)).invokeSuspend(emcVar);
            default:
                return ((nq7) create(i03Var, nz2Var)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = iqa.b;
        rq7 rq7Var = this.b;
        jcf.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((iqa) rq7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((iqa) rq7Var.i.getValue()).a));
        }
    }
}
