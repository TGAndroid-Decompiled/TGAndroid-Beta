package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
public final class nr8 extends hob implements rv4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final rv4 d;

    public nr8(rv4 rv4Var, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.d = rv4Var;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        rv4 rv4Var = this.d;
        switch (b) {
            case 0:
                nr8 nr8Var = new nr8(rv4Var, dz2Var, (byte) 0);
                nr8Var.c = obj;
                return nr8Var;
            default:
                nr8 nr8Var2 = new nr8(rv4Var, dz2Var, (byte) 1);
                nr8Var2.c = obj;
                return nr8Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        ep7 ep7Var = (ep7) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
            case 0:
                return ((nr8) create(ep7Var, dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((nr8) create(ep7Var, dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        rv4 rv4Var = this.d;
        zz2 zz2Var = zz2.a;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w6f.b(obj);
                    } else {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    w6f.b(obj);
                    this.b = true;
                    obj = rv4Var.invoke((ep7) this.c, this);
                    if (obj == zz2Var) {
                        return zz2Var;
                    }
                }
                ep7 ep7Var = (ep7) obj;
                ep7Var.getClass();
                ((AtomicBoolean) ep7Var.b.a).set(true);
                return ep7Var;
            default:
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        ep7 ep7Var2 = (ep7) this.c;
                        w6f.b(obj);
                        return ep7Var2;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                ep7 ep7Var3 = new ep7(new LinkedHashMap(((ep7) this.c).a()), false);
                this.c = ep7Var3;
                this.b = true;
                if (rv4Var.invoke(ep7Var3, this) == zz2Var) {
                    return zz2Var;
                }
                return ep7Var3;
        }
    }
}
