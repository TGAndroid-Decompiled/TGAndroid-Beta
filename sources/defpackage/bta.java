package defpackage;

import android.util.Log;
public final class bta extends spb implements ew4 {
    public final byte a;
    public boolean b;
    public final fta c;

    public bta(fta ftaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = ftaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                return new bta(ftaVar, qz2Var, (byte) 0);
            default:
                return new bta(ftaVar, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((bta) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
            default:
                return ((bta) create(l03Var, qz2Var)).invokeSuspend(fjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        Object obj2 = m03.a;
        fta ftaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        q8f.b(obj);
                        return fjcVar;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q8f.b(obj);
                r37 r37Var = new r37(ftaVar.e.getData(), new ata(ftaVar, null), false, (byte) 28);
                ua3 ua3Var = new ua3(ftaVar, (byte) 2);
                this.b = true;
                if (r37Var.g(ua3Var, this) == obj2) {
                    return obj2;
                }
                return fjcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            q8f.b(obj);
                        } else {
                            irb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        q8f.b(obj);
                        ja3 ja3Var = ftaVar.e;
                        dta dtaVar = new dta(ftaVar, null, (byte) 0);
                        this.b = true;
                        if (ja3Var.a(dtaVar, this) == obj2) {
                            fjcVar = obj2;
                        }
                    }
                    return fjcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    qia qiaVar = ftaVar.h;
                    if (qiaVar != null) {
                        ftaVar.d.getClass();
                        ftaVar.h = qia.a(qiaVar, null, s1c.a(), null, 5);
                        return fjcVar;
                    }
                    by5.e("localSessionData");
                    throw null;
                }
        }
    }
}
