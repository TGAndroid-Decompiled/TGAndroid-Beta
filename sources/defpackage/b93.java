package defpackage;

import android.util.Log;
public final class b93 extends alb implements hu4 {
    public final byte a;
    public Object b;

    public b93(iea ieaVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.a = (byte) 2;
        this.b = ieaVar;
    }

    @Override
    public final dy2 create(Object obj, dy2 dy2Var) {
        switch (this.a) {
            case 0:
                b93 b93Var = new b93(2, dy2Var, (byte) 0);
                b93Var.b = obj;
                return b93Var;
            case 1:
                b93 b93Var2 = new b93(2, dy2Var, (byte) 1);
                b93Var2.b = obj;
                return b93Var2;
            default:
                return new b93((iea) this.b, dy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        jec jecVar = jec.a;
        switch (b) {
            case 0:
                return ((b93) create((g5b) obj, (dy2) obj2)).invokeSuspend(jecVar);
            case 1:
                ((b93) create((String) obj, (dy2) obj2)).invokeSuspend(jecVar);
                return jecVar;
            default:
                return ((b93) create((iea) obj, (dy2) obj2)).invokeSuspend(jecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                l3f.b(obj);
                return Boolean.valueOf(!(((g5b) this.b) instanceof tj4));
            case 1:
                l3f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return jec.a;
            default:
                l3f.b(obj);
                return (iea) this.b;
        }
    }

    public b93(int i, dy2 dy2Var, byte b) {
        super(i, dy2Var);
        this.a = b;
    }
}
