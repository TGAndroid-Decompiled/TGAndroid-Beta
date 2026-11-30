package defpackage;

import android.util.Log;
public final class gma extends oib implements ft4 {
    public final byte a;
    public boolean b;
    public final kma c;

    public gma(kma kmaVar, ix2 ix2Var, byte b) {
        super(2, ix2Var);
        this.a = b;
        this.c = kmaVar;
    }

    @Override
    public final ix2 create(Object obj, ix2 ix2Var) {
        byte b = this.a;
        kma kmaVar = this.c;
        switch (b) {
            case 0:
                return new gma(kmaVar, ix2Var, (byte) 0);
            default:
                return new gma(kmaVar, ix2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        dy2 dy2Var = (dy2) obj;
        ix2 ix2Var = (ix2) obj2;
        switch (b) {
            case 0:
                return ((gma) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
            default:
                return ((gma) create(dy2Var, ix2Var)).invokeSuspend(xbcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        xbc xbcVar = xbc.a;
        Object obj2 = ey2.a;
        kma kmaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        k0f.b(obj);
                        return xbcVar;
                    }
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k0f.b(obj);
                rn4 rn4Var = new rn4(kmaVar.e.getData(), new fma(kmaVar, null), (byte) 0);
                i83 i83Var = new i83(kmaVar, (byte) 2);
                this.b = true;
                if (rn4Var.k(i83Var, this) == obj2) {
                    return obj2;
                }
                return xbcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            k0f.b(obj);
                        } else {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        k0f.b(obj);
                        x73 x73Var = kmaVar.e;
                        ima imaVar = new ima(kmaVar, null, (byte) 0);
                        this.b = true;
                        if (x73Var.a(imaVar, this) == obj2) {
                            xbcVar = obj2;
                        }
                    }
                    return xbcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    bca bcaVar = kmaVar.h;
                    if (bcaVar != null) {
                        kmaVar.d.getClass();
                        kmaVar.h = bca.a(bcaVar, null, iub.a(), null, 5);
                        return xbcVar;
                    }
                    us5.e("localSessionData");
                    throw null;
                }
        }
    }
}
