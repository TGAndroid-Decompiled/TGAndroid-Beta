package defpackage;

import android.util.Log;
public final class pma extends yib implements kt4 {
    public final byte a;
    public boolean b;
    public final tma c;

    public pma(tma tmaVar, fy2 fy2Var, byte b) {
        super(2, fy2Var);
        this.a = b;
        this.c = tmaVar;
    }

    @Override
    public final fy2 create(Object obj, fy2 fy2Var) {
        byte b = this.a;
        tma tmaVar = this.c;
        switch (b) {
            case 0:
                return new pma(tmaVar, fy2Var, (byte) 0);
            default:
                return new pma(tmaVar, fy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        icc iccVar = icc.a;
        az2 az2Var = (az2) obj;
        fy2 fy2Var = (fy2) obj2;
        switch (b) {
            case 0:
                return ((pma) create(az2Var, fy2Var)).invokeSuspend(iccVar);
            default:
                return ((pma) create(az2Var, fy2Var)).invokeSuspend(iccVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        icc iccVar = icc.a;
        Object obj2 = bz2.a;
        tma tmaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w0f.b(obj);
                        return iccVar;
                    }
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w0f.b(obj);
                nz6 nz6Var = new nz6(tmaVar.e.getData(), new oma(tmaVar, null), (byte) 29);
                h93 h93Var = new h93(tmaVar, (byte) 2);
                this.b = true;
                if (nz6Var.j(h93Var, this) == obj2) {
                    return obj2;
                }
                return iccVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            w0f.b(obj);
                        } else {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        w0f.b(obj);
                        w83 w83Var = tmaVar.e;
                        rma rmaVar = new rma(tmaVar, null, (byte) 0);
                        this.b = true;
                        if (w83Var.a(rmaVar, this) == obj2) {
                            iccVar = obj2;
                        }
                    }
                    return iccVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    hca hcaVar = tmaVar.h;
                    if (hcaVar != null) {
                        tmaVar.d.getClass();
                        tmaVar.h = hca.a(hcaVar, null, uub.a(), null, 5);
                        return iccVar;
                    }
                    pt5.e("localSessionData");
                    throw null;
                }
        }
    }
}
