package defpackage;

import android.util.Log;
public final class e83 extends oib implements ft4 {
    public final byte a;
    public Object b;

    public e83(yba ybaVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.a = (byte) 2;
        this.b = ybaVar;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        switch (this.a) {
            case 0:
                e83 e83Var = new e83(2, ix2Var, (byte) 0);
                e83Var.b = obj;
                return e83Var;
            case 1:
                e83 e83Var2 = new e83(2, ix2Var, (byte) 1);
                e83Var2.b = obj;
                return e83Var2;
            default:
                return new e83((yba) this.b, ix2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        switch (b) {
            case 0:
                return ((e83) create((w2b) obj, (ix2) obj2)).invokeSuspend(xbcVar);
            case 1:
                ((e83) create((String) obj, (ix2) obj2)).invokeSuspend(xbcVar);
                return xbcVar;
            default:
                return ((e83) create((yba) obj, (ix2) obj2)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                k0f.b(obj);
                return Boolean.valueOf(!(((w2b) this.b) instanceof pi4));
            case 1:
                k0f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return xbc.a;
            default:
                k0f.b(obj);
                return (yba) this.b;
        }
    }

    public e83(int i, ix2 ix2Var, byte b) {
        super(i, ix2Var);
        this.a = b;
    }
}
