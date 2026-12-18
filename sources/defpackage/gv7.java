package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class gv7 extends gyb implements l05 {
    public final byte a;
    public final kv7 b;

    public gv7(kv7 kv7Var, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.b = kv7Var;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        kv7 kv7Var = this.b;
        switch (b) {
            case 0:
                return new gv7(kv7Var, v03Var, (byte) 0);
            default:
                return new gv7(kv7Var, v03Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
            case 0:
                return ((gv7) create(q13Var, v03Var)).invokeSuspend(fscVar);
            default:
                return ((gv7) create(q13Var, v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = iwa.b;
        kv7 kv7Var = this.b;
        wjf.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((iwa) kv7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((iwa) kv7Var.i.getValue()).a));
        }
    }
}
