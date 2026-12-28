package defpackage;

import android.util.Log;
public final class v93 extends dob implements kx4 {
    public final byte a;
    public Object b;

    public v93(rha rhaVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.a = (byte) 2;
        this.b = rhaVar;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        switch (this.a) {
            case 0:
                v93 v93Var = new v93(2, uy2Var, (byte) 0);
                v93Var.b = obj;
                return v93Var;
            case 1:
                v93 v93Var2 = new v93(2, uy2Var, (byte) 1);
                v93Var2.b = obj;
                return v93Var2;
            default:
                return new v93((rha) this.b, uy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        j4f j4fVar = j4f.a;
        switch (b) {
            case 0:
                return ((v93) create((n8b) obj, (uy2) obj2)).invokeSuspend(j4fVar);
            case 1:
                ((v93) create((String) obj, (uy2) obj2)).invokeSuspend(j4fVar);
                return j4fVar;
            default:
                return ((v93) create((rha) obj, (uy2) obj2)).invokeSuspend(j4fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                gwh.b(obj);
                return Boolean.valueOf(!(((n8b) this.b) instanceof nm4));
            case 1:
                gwh.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return j4f.a;
            default:
                gwh.b(obj);
                return (rha) this.b;
        }
    }

    public v93(int i, uy2 uy2Var, byte b) {
        super(i, uy2Var);
        this.a = b;
    }
}
