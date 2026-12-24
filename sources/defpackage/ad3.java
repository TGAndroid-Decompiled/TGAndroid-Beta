package defpackage;

import android.util.Log;
public final class ad3 extends i0c implements q15 {
    public final byte a;
    public Object b;

    public ad3(hsa hsaVar, x13 x13Var) {
        super(2, x13Var);
        this.a = (byte) 2;
        this.b = hsaVar;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        switch (this.a) {
            case 0:
                ad3 ad3Var = new ad3(2, x13Var, (byte) 0);
                ad3Var.b = obj;
                return ad3Var;
            case 1:
                ad3 ad3Var2 = new ad3(2, x13Var, (byte) 1);
                ad3Var2.b = obj;
                return ad3Var2;
            default:
                return new ad3((hsa) this.b, x13Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        switch (b) {
            case 0:
                return ((ad3) create((yjb) obj, (x13) obj2)).invokeSuspend(nucVar);
            case 1:
                ((ad3) create((String) obj, (x13) obj2)).invokeSuspend(nucVar);
                return nucVar;
            default:
                return ((ad3) create((hsa) obj, (x13) obj2)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                jmf.b(obj);
                return Boolean.valueOf(!(((yjb) this.b) instanceof qq4));
            case 1:
                jmf.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return nuc.a;
            default:
                jmf.b(obj);
                return (hsa) this.b;
        }
    }

    public ad3(int i, x13 x13Var, byte b) {
        super(i, x13Var);
        this.a = b;
    }
}
