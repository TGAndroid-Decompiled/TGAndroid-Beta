package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class hm7 extends xkb implements gu4 {
    public final byte a;
    public final lm7 b;

    public hm7(lm7 lm7Var, dy2 dy2Var, byte b) {
        super(2, dy2Var);
        this.a = b;
        this.b = lm7Var;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        byte b = this.a;
        lm7 lm7Var = this.b;
        switch (b) {
            case 0:
                return new hm7(lm7Var, dy2Var, (byte) 0);
            default:
                return new hm7(lm7Var, dy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gec gecVar = gec.a;
        yy2 yy2Var = (yy2) obj;
        dy2 dy2Var = (dy2) obj2;
        switch (b) {
            case 0:
                return ((hm7) create(yy2Var, dy2Var)).invokeSuspend(gecVar);
            default:
                return ((hm7) create(yy2Var, dy2Var)).invokeSuspend(gecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = tja.b;
        lm7 lm7Var = this.b;
        i3f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((tja) lm7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((tja) lm7Var.i.getValue()).a));
        }
    }
}
