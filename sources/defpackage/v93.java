package defpackage;

import android.util.Log;
public final class v93 extends ulb implements bv4 {
    public final byte a;
    public Object b;

    public v93(yea yeaVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.a = (byte) 2;
        this.b = yeaVar;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        switch (this.a) {
            case 0:
                v93 v93Var = new v93(2, xy2Var, (byte) 0);
                v93Var.b = obj;
                return v93Var;
            case 1:
                v93 v93Var2 = new v93(2, xy2Var, (byte) 1);
                v93Var2.b = obj;
                return v93Var2;
            default:
                return new v93((yea) this.b, xy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((v93) create((a6b) obj, (xy2) obj2)).invokeSuspend(gfcVar);
            case 1:
                ((v93) create((String) obj, (xy2) obj2)).invokeSuspend(gfcVar);
                return gfcVar;
            default:
                return ((v93) create((yea) obj, (xy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                j4f.b(obj);
                return Boolean.valueOf(!(((a6b) this.b) instanceof nk4));
            case 1:
                j4f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return gfc.a;
            default:
                j4f.b(obj);
                return (yea) this.b;
        }
    }

    public v93(int i, xy2 xy2Var, byte b) {
        super(i, xy2Var);
        this.a = b;
    }
}
