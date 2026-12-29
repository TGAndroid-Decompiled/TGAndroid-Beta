package defpackage;

import android.util.Log;
public final class bta extends lqb implements lx4 {
    public final byte a;
    public boolean b;
    public final fta c;

    public bta(fta ftaVar, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.c = ftaVar;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                return new bta(ftaVar, wy2Var, (byte) 0);
            default:
                return new bta(ftaVar, wy2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((bta) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
            default:
                return ((bta) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        Object obj2 = sz2.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wzh.b(obj);
                        return a8fVar;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wzh.b(obj);
                kf4 kf4Var = new kf4(ftaVar.e.getData(), new ata(ftaVar, null), (byte) 3);
                aa3 aa3Var = new aa3(ftaVar, (byte) 2);
                this.b = true;
                if (kf4Var.f(aa3Var, this) == obj2) {
                    return obj2;
                }
                return a8fVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            wzh.b(obj);
                        } else {
                            rfe.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        wzh.b(obj);
                        p93 p93Var = ftaVar.e;
                        dta dtaVar = new dta(ftaVar, null, (byte) 0);
                        this.b = true;
                        if (p93Var.a(dtaVar, this) == obj2) {
                            a8fVar = obj2;
                        }
                    }
                    return a8fVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    oja ojaVar = ftaVar.h;
                    if (ojaVar != null) {
                        ftaVar.d.getClass();
                        ftaVar.h = oja.a(ojaVar, null, upe.a(), null, 5);
                        return a8fVar;
                    }
                    vy5.f("localSessionData");
                    throw null;
                }
        }
    }
}
