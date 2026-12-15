package defpackage;

import android.util.Log;
public final class qa3 extends zpb implements gw4 {
    public final byte a;
    public Object b;

    public qa3(qia qiaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.a = (byte) 2;
        this.b = qiaVar;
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
                return new qa3((qia) this.b, qz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        switch (b) {
            case 0:
                return ((qa3) create((eab) obj, (qz2) obj2)).invokeSuspend(mjcVar);
            case 1:
                ((qa3) create((String) obj, (qz2) obj2)).invokeSuspend(mjcVar);
                return mjcVar;
            default:
                return ((qa3) create((qia) obj, (qz2) obj2)).invokeSuspend(mjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                a9f.b(obj);
                return Boolean.valueOf(!(((eab) this.b) instanceof sl4));
            case 1:
                a9f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return mjc.a;
            default:
                a9f.b(obj);
                return (qia) this.b;
        }
    }

    public qa3(int i, qz2 qz2Var, byte b) {
        super(i, qz2Var);
        this.a = b;
    }
}
