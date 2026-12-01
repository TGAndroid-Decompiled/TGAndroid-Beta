package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class im7 extends alb implements hu4 {
    public final byte a;
    public final mm7 b;

    public im7(mm7 mm7Var, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.b = mm7Var;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        mm7 mm7Var = this.b;
        switch (b) {
            case 0:
                return new im7(mm7Var, dy2Var, (byte) 0);
            default:
                return new im7(mm7Var, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((im7) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
            default:
                return ((im7) create(yy2Var, dy2Var)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = wja.b;
        mm7 mm7Var = this.b;
        l3f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((wja) mm7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((wja) mm7Var.i.getValue()).a));
        }
    }
}
