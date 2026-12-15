package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class lp7 extends fqb implements jw4 {
    public final byte a;
    public final pp7 b;

    public lp7(pp7 pp7Var, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.b = pp7Var;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        pp7 pp7Var = this.b;
        switch (b) {
            case 0:
                return new lp7(pp7Var, qz2Var, (byte) 0);
            default:
                return new lp7(pp7Var, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((lp7) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
            default:
                return ((lp7) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = koa.b;
        pp7 pp7Var = this.b;
        e9f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((koa) pp7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((koa) pp7Var.i.getValue()).a));
        }
    }
}
