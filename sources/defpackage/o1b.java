package defpackage;

import android.util.Log;
public final class o1b extends bzb implements o15 {
    public final byte a;
    public boolean b;
    public final s1b c;

    public o1b(s1b s1bVar, v13 v13Var, byte b) {
        super(2, v13Var);
        this.a = b;
        this.c = s1bVar;
    }

    @Override
    public final v13 create(Object obj, v13 v13Var) {
        byte b = this.a;
        s1b s1bVar = this.c;
        switch (b) {
            case 0:
                return new o1b(s1bVar, v13Var, (byte) 0);
            default:
                return new o1b(s1bVar, v13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        etc etcVar = etc.a;
        q23 q23Var = (q23) obj;
        v13 v13Var = (v13) obj2;
        switch (b) {
            case 0:
                return ((o1b) create(q23Var, v13Var)).invokeSuspend(etcVar);
            default:
                return ((o1b) create(q23Var, v13Var)).invokeSuspend(etcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        etc etcVar = etc.a;
        Object obj2 = r23.a;
        s1b s1bVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        blf.b(obj);
                        return etcVar;
                    }
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                blf.b(obj);
                at4 at4Var = new at4(s1bVar.e.getData(), new n1b(s1bVar, null), (byte) 1);
                cd3 cd3Var = new cd3(s1bVar, (byte) 2);
                this.b = true;
                if (at4Var.e(cd3Var, this) == obj2) {
                    return obj2;
                }
                return etcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            blf.b(obj);
                        } else {
                            qac.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        blf.b(obj);
                        rc3 rc3Var = s1bVar.e;
                        q1b q1bVar = new q1b(s1bVar, null, (byte) 0);
                        this.b = true;
                        if (rc3Var.a(q1bVar, this) == obj2) {
                            etcVar = obj2;
                        }
                    }
                    return etcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    kra kraVar = s1bVar.h;
                    if (kraVar != null) {
                        s1bVar.d.getClass();
                        s1bVar.h = kra.a(kraVar, null, cbc.a(), null, 5);
                        return etcVar;
                    }
                    n46.e("localSessionData");
                    throw null;
                }
        }
    }
}
