package defpackage;

import androidx.datastore.core.NativeSharedCounter;
public final class jn7 extends hnb implements jv4 {
    public final byte a;
    public final nn7 b;

    public jn7(nn7 nn7Var, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.b = nn7Var;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        nn7 nn7Var = this.b;
        switch (b) {
            case 0:
                return new jn7(nn7Var, wy2Var, (byte) 0);
            default:
                return new jn7(nn7Var, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((jn7) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
            default:
                return ((jn7) create(rz2Var, wy2Var)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        NativeSharedCounter nativeSharedCounter = ula.b;
        nn7 nn7Var = this.b;
        e6f.b(obj);
        switch (b) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((ula) nn7Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((ula) nn7Var.i.getValue()).a));
        }
    }
}
