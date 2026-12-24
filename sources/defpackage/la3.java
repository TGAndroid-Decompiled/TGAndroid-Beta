package defpackage;

import android.util.Log;
public final class la3 extends lsb implements ow4 {
    public final byte a;
    public Object b;

    public la3(pka pkaVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.a = (byte) 2;
        this.b = pkaVar;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        switch (this.a) {
            case 0:
                la3 la3Var = new la3(2, nz2Var, (byte) 0);
                la3Var.b = obj;
                return la3Var;
            case 1:
                la3 la3Var2 = new la3(2, nz2Var, (byte) 1);
                la3Var2.b = obj;
                return la3Var2;
            default:
                return new la3((pka) this.b, nz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        emc emcVar = emc.a;
        switch (b) {
            case 0:
                return ((la3) create((acb) obj, (nz2) obj2)).invokeSuspend(emcVar);
            case 1:
                ((la3) create((String) obj, (nz2) obj2)).invokeSuspend(emcVar);
                return emcVar;
            default:
                return ((la3) create((pka) obj, (nz2) obj2)).invokeSuspend(emcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                icf.b(obj);
                return Boolean.valueOf(!(((acb) this.b) instanceof pl4));
            case 1:
                icf.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return emc.a;
            default:
                icf.b(obj);
                return (pka) this.b;
        }
    }

    public la3(int i, nz2 nz2Var, byte b) {
        super(i, nz2Var);
        this.a = b;
    }
}
