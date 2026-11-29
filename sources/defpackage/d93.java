package defpackage;

import android.util.Log;
public final class d93 extends yib implements kt4 {
    public final byte a;
    public Object b;

    public d93(eca ecaVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.a = (byte) 2;
        this.b = ecaVar;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        switch (this.a) {
            case 0:
                d93 d93Var = new d93(2, fy2Var, (byte) 0);
                d93Var.b = obj;
                return d93Var;
            case 1:
                d93 d93Var2 = new d93(2, fy2Var, (byte) 1);
                d93Var2.b = obj;
                return d93Var2;
            default:
                return new d93((eca) this.b, fy2Var);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        switch (b) {
            case 0:
                return ((d93) create((c3b) obj, (fy2) obj2)).invokeSuspend(iccVar);
            case 1:
                ((d93) create((String) obj, (fy2) obj2)).invokeSuspend(iccVar);
                return iccVar;
            default:
                return ((d93) create((eca) obj, (fy2) obj2)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                w0f.b(obj);
                return Boolean.valueOf(!(((c3b) this.b) instanceof yi4));
            case 1:
                w0f.b(obj);
                Log.e("FirebaseSessions", "Error failed to fetch the remote configs: " + ((String) this.b));
                return icc.a;
            default:
                w0f.b(obj);
                return (eca) this.b;
        }
    }

    public d93(int i, fy2 fy2Var, byte b) {
        super(i, fy2Var);
        this.a = b;
    }
}
