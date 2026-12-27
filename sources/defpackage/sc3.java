package defpackage;

import android.util.Log;
public final class sc3 extends b0c implements k15 {
    public final byte a;
    public Object b;

    public sc3(zra zraVar, p13 p13Var) {
        super(2, p13Var);
        this.a = (byte) 2;
        this.b = zraVar;
    }

    @Override
    public final p13 create(Object obj, p13 p13Var) {
        switch (this.a) {
            case 0:
                sc3 sc3Var = new sc3(2, p13Var, (byte) 0);
                sc3Var.b = obj;
                return sc3Var;
            case 1:
                sc3 sc3Var2 = new sc3(2, p13Var, (byte) 1);
                sc3Var2.b = obj;
                return sc3Var2;
            default:
                return new sc3((zra) this.b, p13Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                return ((sc3) create((rjb) obj, (p13) obj2)).invokeSuspend(rdeVar);
            case 1:
                ((sc3) create((String) obj, (p13) obj2)).invokeSuspend(rdeVar);
                return rdeVar;
            default:
                return ((sc3) create((zra) obj, (p13) obj2)).invokeSuspend(rdeVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                q5h.b(obj);
                return Boolean.valueOf(!(((rjb) this.b) instanceof hq4));
            case 1:
                q5h.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return rde.a;
            default:
                q5h.b(obj);
                return (zra) this.b;
        }
    }

    public sc3(int i, p13 p13Var, byte b) {
        super(i, p13Var);
        this.a = b;
    }
}
