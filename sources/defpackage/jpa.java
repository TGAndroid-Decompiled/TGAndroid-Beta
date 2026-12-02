package defpackage;

import android.util.Log;
public final class jpa extends ulb implements av4 {
    public final byte a;
    public boolean b;
    public final npa c;

    public jpa(npa npaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = npaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        npa npaVar = this.c;
        switch (b) {
            case 0:
                return new jpa(npaVar, wy2Var, (byte) 0);
            default:
                return new jpa(npaVar, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((jpa) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
            default:
                return ((jpa) create(rz2Var, wy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj2 = sz2.a;
        npa npaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        k4f.b(obj);
                        return gfcVar;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k4f.b(obj);
                n17 n17Var = new n17(npaVar.e.getData(), new ipa(npaVar, null), false, (byte) 29);
                y93 y93Var = new y93(npaVar, (byte) 2);
                this.b = true;
                if (n17Var.k(y93Var, this) == obj2) {
                    return obj2;
                }
                return gfcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            k4f.b(obj);
                        } else {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        k4f.b(obj);
                        n93 n93Var = npaVar.e;
                        lpa lpaVar = new lpa(npaVar, null, (byte) 0);
                        this.b = true;
                        if (n93Var.a(lpaVar, this) == obj2) {
                            gfcVar = obj2;
                        }
                    }
                    return gfcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    bfa bfaVar = npaVar.h;
                    if (bfaVar != null) {
                        npaVar.d.getClass();
                        npaVar.h = bfa.a(bfaVar, null, pxb.a(), null, 5);
                        return gfcVar;
                    }
                    pv5.e("localSessionData");
                    throw null;
                }
        }
    }
}
