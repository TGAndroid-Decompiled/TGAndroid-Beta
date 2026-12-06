package defpackage;

import android.util.Log;
public final class dra extends pnb implements ov4 {
    public final byte a;
    public boolean b;
    public final hra c;

    public dra(hra hraVar, bz2 bz2Var, byte b) {
        super(2, bz2Var);
        this.a = b;
        this.c = hraVar;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        byte b = this.a;
        hra hraVar = this.c;
        switch (b) {
            case 0:
                return new dra(hraVar, bz2Var, (byte) 0);
            default:
                return new dra(hraVar, bz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        chc chcVar = chc.a;
        wz2 wz2Var = (wz2) obj;
        bz2 bz2Var = (bz2) obj2;
        switch (b) {
            case 0:
                return ((dra) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
            default:
                return ((dra) create(wz2Var, bz2Var)).invokeSuspend(chcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        chc chcVar = chc.a;
        Object obj2 = xz2.a;
        hra hraVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        i6f.b(obj);
                        return chcVar;
                    }
                    fpb.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i6f.b(obj);
                e27 e27Var = new e27(hraVar.e.getData(), new cra(hraVar, null), false, (byte) 28);
                da3 da3Var = new da3(hraVar, (byte) 2);
                this.b = true;
                if (e27Var.j(da3Var, this) == obj2) {
                    return obj2;
                }
                return chcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            i6f.b(obj);
                        } else {
                            fpb.c("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        i6f.b(obj);
                        s93 s93Var = hraVar.e;
                        fra fraVar = new fra(hraVar, null, (byte) 0);
                        this.b = true;
                        if (s93Var.a(fraVar, this) == obj2) {
                            chcVar = obj2;
                        }
                    }
                    return chcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    tga tgaVar = hraVar.h;
                    if (tgaVar != null) {
                        hraVar.d.getClass();
                        hraVar.h = tga.a(tgaVar, null, mzb.a(), null, 5);
                        return chcVar;
                    }
                    dw5.e("localSessionData");
                    throw null;
                }
        }
    }
}
