package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class jp7 extends dob implements kx4 {
    public final byte a;
    public final np7 b;

    public jp7(np7 np7Var, uy2 uy2Var, byte b) {
        super(2, uy2Var);
        this.a = b;
        this.b = np7Var;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        byte b = this.a;
        np7 np7Var = this.b;
        switch (b) {
            case 0:
                return new jp7(np7Var, uy2Var, (byte) 0);
            default:
                return new jp7(np7Var, uy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        pz2 pz2Var = (pz2) obj;
        uy2 uy2Var = (uy2) obj2;
        switch (b) {
            case 0:
                return ((jp7) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
            default:
                return ((jp7) create(pz2Var, uy2Var)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = gna.b;
        np7 np7Var = this.b;
        gwh.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((gna) np7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((gna) np7Var.i.getValue()).a));
        }
    }
}
