package defpackage;

import android.util.Log;
public final class b93 extends xkb implements gu4 {
    public final byte a;
    public Object b;

    public b93(fea feaVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.a = (byte) 2;
        this.b = feaVar;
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
                return new b93((fea) this.b, dy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gec gecVar = gec.a;
        switch (b) {
            case 0:
                return ((b93) create((d5b) obj, (dy2) obj2)).invokeSuspend(gecVar);
            case 1:
                ((b93) create((String) obj, (dy2) obj2)).invokeSuspend(gecVar);
                return gecVar;
            default:
                return ((b93) create((fea) obj, (dy2) obj2)).invokeSuspend(gecVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                i3f.b(obj);
                return Boolean.valueOf(!(((d5b) this.b) instanceof tj4));
            case 1:
                i3f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return gec.a;
            default:
                i3f.b(obj);
                return (fea) this.b;
        }
    }

    public b93(int i, dy2 dy2Var, byte b) {
        super(i, dy2Var);
        this.a = b;
    }
}
