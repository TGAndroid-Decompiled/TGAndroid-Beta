package defpackage;

import android.util.Log;
public final class hta extends fqb implements jw4 {
    public final byte a;
    public boolean b;
    public final lta c;

    public hta(lta ltaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = ltaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        lta ltaVar = this.c;
        switch (b) {
            case 0:
                return new hta(ltaVar, qz2Var, (byte) 0);
            default:
                return new hta(ltaVar, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((hta) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
            default:
                return ((hta) create(l03Var, qz2Var)).invokeSuspend(qjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        qjc qjcVar = qjc.a;
        Object obj2 = m03.a;
        lta ltaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        e9f.b(obj);
                        return qjcVar;
                    }
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e9f.b(obj);
                x37 x37Var = new x37(ltaVar.e.getData(), new gta(ltaVar, null), false, (byte) 28);
                ua3 ua3Var = new ua3(ltaVar, (byte) 2);
                this.b = true;
                if (x37Var.g(ua3Var, this) == obj2) {
                    return obj2;
                }
                return qjcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            e9f.b(obj);
                        } else {
                            vrb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        e9f.b(obj);
                        ja3 ja3Var = ltaVar.e;
                        jta jtaVar = new jta(ltaVar, null, (byte) 0);
                        this.b = true;
                        if (ja3Var.a(jtaVar, this) == obj2) {
                            qjcVar = obj2;
                        }
                    }
                    return qjcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    wia wiaVar = ltaVar.h;
                    if (wiaVar != null) {
                        ltaVar.d.getClass();
                        ltaVar.h = wia.a(wiaVar, null, d2c.a(), null, 5);
                        return qjcVar;
                    }
                    gy5.e("localSessionData");
                    throw null;
                }
        }
    }
}
