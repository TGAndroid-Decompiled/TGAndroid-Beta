package defpackage;

import android.util.Log;
public final class ea3 extends lob implements tv4 {
    public final byte a;
    public Object b;

    public ea3(lha lhaVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.a = (byte) 2;
        this.b = lhaVar;
    }

    @Override
    public final gz2 create(Object obj, gz2 gz2Var) {
        switch (this.a) {
            case 0:
                ea3 ea3Var = new ea3(2, gz2Var, (byte) 0);
                ea3Var.b = obj;
                return ea3Var;
            case 1:
                ea3 ea3Var2 = new ea3(2, gz2Var, (byte) 1);
                ea3Var2.b = obj;
                return ea3Var2;
            default:
                return new ea3((lha) this.b, gz2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        whc whcVar = whc.a;
        switch (b) {
            case 0:
                return ((ea3) create((t8b) obj, (gz2) obj2)).invokeSuspend(whcVar);
            case 1:
                ((ea3) create((String) obj, (gz2) obj2)).invokeSuspend(whcVar);
                return whcVar;
            default:
                return ((ea3) create((lha) obj, (gz2) obj2)).invokeSuspend(whcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                f7f.b(obj);
                return Boolean.valueOf(!(((t8b) this.b) instanceof el4));
            case 1:
                f7f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return whc.a;
            default:
                f7f.b(obj);
                return (lha) this.b;
        }
    }

    public ea3(int i, gz2 gz2Var, byte b) {
        super(i, gz2Var);
        this.a = b;
    }
}
