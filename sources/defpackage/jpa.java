package defpackage;

import android.util.Log;
public final class jpa extends ulb implements bv4 {
    public final byte a;
    public boolean b;
    public final npa c;

    public jpa(npa npaVar, xy2 xy2Var, byte b) {
        super(2, xy2Var);
        this.a = b;
        this.c = npaVar;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        byte b = this.a;
        npa npaVar = this.c;
        switch (b) {
            case 0:
                return new jpa(npaVar, xy2Var, (byte) 0);
            default:
                return new jpa(npaVar, xy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = (sz2) obj;
        xy2 xy2Var = (xy2) obj2;
        switch (b) {
            case 0:
                return ((jpa) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
            default:
                return ((jpa) create(sz2Var, xy2Var)).invokeSuspend(gfcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        Object obj2 = tz2.a;
        npa npaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        j4f.b(obj);
                        return gfcVar;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j4f.b(obj);
                o17 o17Var = new o17(npaVar.e.getData(), new ipa(npaVar, null), false, (byte) 29);
                z93 z93Var = new z93(npaVar, (byte) 2);
                this.b = true;
                if (o17Var.k(z93Var, this) == obj2) {
                    return obj2;
                }
                return gfcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            j4f.b(obj);
                        } else {
                            knb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        j4f.b(obj);
                        o93 o93Var = npaVar.e;
                        lpa lpaVar = new lpa(npaVar, null, (byte) 0);
                        this.b = true;
                        if (o93Var.a(lpaVar, this) == obj2) {
                            gfcVar = obj2;
                        }
                    }
                    return gfcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    bfa bfaVar = npaVar.h;
                    if (bfaVar != null) {
                        npaVar.d.getClass();
                        npaVar.h = bfa.a(bfaVar, null, oxb.a(), null, 5);
                        return gfcVar;
                    }
                    qv5.e("localSessionData");
                    throw null;
                }
        }
    }
}
