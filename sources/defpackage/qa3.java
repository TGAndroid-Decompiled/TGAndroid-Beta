package defpackage;

import android.util.Log;
public final class qa3 extends dqb implements hw4 {
    public final byte a;
    public Object b;

    public qa3(ria riaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.a = (byte) 2;
        this.b = riaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        switch (this.a) {
            case 0:
                qa3 qa3Var = new qa3(2, qz2Var, (byte) 0);
                qa3Var.b = obj;
                return qa3Var;
            case 1:
                qa3 qa3Var2 = new qa3(2, qz2Var, (byte) 1);
                qa3Var2.b = obj;
                return qa3Var2;
            default:
                return new qa3((ria) this.b, qz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        switch (b) {
            case 0:
                return ((qa3) create((fab) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            case 1:
                ((qa3) create((String) obj, (qz2) obj2)).invokeSuspend(ojcVar);
                return ojcVar;
            default:
                return ((qa3) create((ria) obj, (qz2) obj2)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                c9f.b(obj);
                return Boolean.valueOf(!(((fab) this.b) instanceof tl4));
            case 1:
                c9f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return ojc.a;
            default:
                c9f.b(obj);
                return (ria) this.b;
        }
    }

    public qa3(int i, qz2 qz2Var, byte b) {
        super(i, qz2Var);
        this.a = b;
    }
}
