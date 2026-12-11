package defpackage;

import android.util.Log;
public final class sra extends hob implements rv4 {
    public final byte a;
    public boolean b;
    public final wra c;

    public sra(wra wraVar, dz2 dz2Var, byte b) {
        super(2, dz2Var);
        this.a = b;
        this.c = wraVar;
    }

    @Override
    public final dz2 create(Object obj, dz2 dz2Var) {
        byte b = this.a;
        wra wraVar = this.c;
        switch (b) {
            case 0:
                return new sra(wraVar, dz2Var, (byte) 0);
            default:
                return new sra(wraVar, dz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        yz2 yz2Var = (yz2) obj;
        dz2 dz2Var = (dz2) obj2;
        switch (b) {
            case 0:
                return ((sra) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
            default:
                return ((sra) create(yz2Var, dz2Var)).invokeSuspend(mhcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        mhc mhcVar = mhc.a;
        Object obj2 = zz2.a;
        wra wraVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        w6f.b(obj);
                        return mhcVar;
                    }
                    xpb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                w6f.b(obj);
                w27 w27Var = new w27(wraVar.e.getData(), new rra(wraVar, null), false, (byte) 28);
                ga3 ga3Var = new ga3(wraVar, (byte) 2);
                this.b = true;
                if (w27Var.i(ga3Var, this) == obj2) {
                    return obj2;
                }
                return mhcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            w6f.b(obj);
                        } else {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        w6f.b(obj);
                        v93 v93Var = wraVar.e;
                        ura uraVar = new ura(wraVar, null, (byte) 0);
                        this.b = true;
                        if (v93Var.a(uraVar, this) == obj2) {
                            mhcVar = obj2;
                        }
                    }
                    return mhcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    gha ghaVar = wraVar.h;
                    if (ghaVar != null) {
                        wraVar.d.getClass();
                        wraVar.h = gha.a(ghaVar, null, b0c.a(), null, 5);
                        return mhcVar;
                    }
                    fx5.e("localSessionData");
                    throw null;
                }
        }
    }
}
