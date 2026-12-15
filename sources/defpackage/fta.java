package defpackage;

import android.util.Log;
public final class fta extends dqb implements hw4 {
    public final byte a;
    public boolean b;
    public final jta c;

    public fta(jta jtaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = jtaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        jta jtaVar = this.c;
        switch (b) {
            case 0:
                return new fta(jtaVar, qz2Var, (byte) 0);
            default:
                return new fta(jtaVar, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((fta) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
            default:
                return ((fta) create(l03Var, qz2Var)).invokeSuspend(ojcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        Object obj2 = m03.a;
        jta jtaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        c9f.b(obj);
                        return ojcVar;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c9f.b(obj);
                v37 v37Var = new v37(jtaVar.e.getData(), new eta(jtaVar, null), false, (byte) 28);
                ua3 ua3Var = new ua3(jtaVar, (byte) 2);
                this.b = true;
                if (v37Var.g(ua3Var, this) == obj2) {
                    return obj2;
                }
                return ojcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            c9f.b(obj);
                        } else {
                            trb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        c9f.b(obj);
                        ja3 ja3Var = jtaVar.e;
                        hta htaVar = new hta(jtaVar, null, (byte) 0);
                        this.b = true;
                        if (ja3Var.a(htaVar, this) == obj2) {
                            ojcVar = obj2;
                        }
                    }
                    return ojcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    uia uiaVar = jtaVar.h;
                    if (uiaVar != null) {
                        jtaVar.d.getClass();
                        jtaVar.h = uia.a(uiaVar, null, b2c.a(), null, 5);
                        return ojcVar;
                    }
                    ey5.e("localSessionData");
                    throw null;
                }
        }
    }
}
