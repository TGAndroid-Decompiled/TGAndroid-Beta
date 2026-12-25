package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class dw7 extends bzb implements o15 {
    public final byte a;
    public final hw7 b;

    public dw7(hw7 hw7Var, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.b = hw7Var;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        hw7 hw7Var = this.b;
        switch (b) {
            case 0:
                return new dw7(hw7Var, v13Var, (byte) 0);
            default:
                return new dw7(hw7Var, v13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
            case 0:
                return ((dw7) create(q23Var, v13Var)).invokeSuspend(etcVar);
            default:
                return ((dw7) create(q23Var, v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = ywa.b;
        hw7 hw7Var = this.b;
        blf.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((ywa) hw7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((ywa) hw7Var.i.getValue()).a));
        }
    }
}
