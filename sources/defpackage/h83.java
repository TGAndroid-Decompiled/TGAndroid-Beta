package defpackage;

import android.util.Log;
public final class h83 extends vjb implements kt4 {
    public final byte a;
    public Object b;

    public h83(eda edaVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.a = (byte) 2;
        this.b = edaVar;
    }

    @Override
    public final kx2 create(Object obj, kx2 kx2Var) {
        switch (this.a) {
            case 0:
                h83 h83Var = new h83(2, kx2Var, (byte) 0);
                h83Var.b = obj;
                return h83Var;
            case 1:
                h83 h83Var2 = new h83(2, kx2Var, (byte) 1);
                h83Var2.b = obj;
                return h83Var2;
            default:
                return new h83((eda) this.b, kx2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        edc edcVar = edc.a;
        switch (b) {
            case 0:
                return ((h83) create((c4b) obj, (kx2) obj2)).invokeSuspend(edcVar);
            case 1:
                ((h83) create((String) obj, (kx2) obj2)).invokeSuspend(edcVar);
                return edcVar;
            default:
                return ((h83) create((eda) obj, (kx2) obj2)).invokeSuspend(edcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                e2f.b(obj);
                return Boolean.valueOf(!(((c4b) this.b) instanceof wi4));
            case 1:
                e2f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return edc.a;
            default:
                e2f.b(obj);
                return (eda) this.b;
        }
    }

    public h83(int i, kx2 kx2Var, byte b) {
        super(i, kx2Var);
        this.a = b;
    }
}
