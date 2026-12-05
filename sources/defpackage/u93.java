package defpackage;

import android.util.Log;
public final class u93 extends hnb implements jv4 {
    public final byte a;
    public Object b;

    public u93(fga fgaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.a = (byte) 2;
        this.b = fgaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        switch (this.a) {
            case 0:
                u93 u93Var = new u93(2, wy2Var, (byte) 0);
                u93Var.b = obj;
                return u93Var;
            case 1:
                u93 u93Var2 = new u93(2, wy2Var, (byte) 1);
                u93Var2.b = obj;
                return u93Var2;
            default:
                return new u93((fga) this.b, wy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        switch (b) {
            case 0:
                return ((u93) create((o7b) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            case 1:
                ((u93) create((String) obj, (wy2) obj2)).invokeSuspend(vgcVar);
                return vgcVar;
            default:
                return ((u93) create((fga) obj, (wy2) obj2)).invokeSuspend(vgcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                e6f.b(obj);
                return Boolean.valueOf(!(((o7b) this.b) instanceof yk4));
            case 1:
                e6f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return vgc.a;
            default:
                e6f.b(obj);
                return (fga) this.b;
        }
    }

    public u93(int i, wy2 wy2Var, byte b) {
        super(i, wy2Var);
        this.a = b;
    }
}
