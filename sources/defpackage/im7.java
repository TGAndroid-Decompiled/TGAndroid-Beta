package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class im7 extends ajb implements vu4 {
    public final byte a;
    public final mm7 b;

    public im7(mm7 mm7Var, hx2 hx2Var, byte b) {
        super(2, hx2Var);
        this.a = b;
        this.b = mm7Var;
    }

    @Override
    public final hx2 create(Object obj, hx2 hx2Var) {
        byte b = this.a;
        mm7 mm7Var = this.b;
        switch (b) {
            case 0:
                return new im7(mm7Var, hx2Var, (byte) 0);
            default:
                return new im7(mm7Var, hx2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        cy2 cy2Var = (cy2) obj;
        hx2 hx2Var = (hx2) obj2;
        switch (b) {
            case 0:
                return ((im7) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
            default:
                return ((im7) create(cy2Var, hx2Var)).invokeSuspend(fgfVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = pia.b;
        mm7 mm7Var = this.b;
        x7i.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((pia) mm7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((pia) mm7Var.i.getValue()).a));
        }
    }
}
