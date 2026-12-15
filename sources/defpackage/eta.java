package defpackage;

import android.util.Log;
public final class eta extends zpb implements gw4 {
    public final byte a;
    public boolean b;
    public final ita c;

    public eta(ita itaVar, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.c = itaVar;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        ita itaVar = this.c;
        switch (b) {
            case 0:
                return new eta(itaVar, qz2Var, (byte) 0);
            default:
                return new eta(itaVar, qz2Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        l03 l03Var = (l03) obj;
        qz2 qz2Var = (qz2) obj2;
        switch (b) {
            case 0:
                return ((eta) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
            default:
                return ((eta) create(l03Var, qz2Var)).invokeSuspend(mjcVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        mjc mjcVar = mjc.a;
        Object obj2 = m03.a;
        ita itaVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        a9f.b(obj);
                        return mjcVar;
                    }
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a9f.b(obj);
                u37 u37Var = new u37(itaVar.e.getData(), new dta(itaVar, null), false, (byte) 28);
                ua3 ua3Var = new ua3(itaVar, (byte) 2);
                this.b = true;
                if (u37Var.g(ua3Var, this) == obj2) {
                    return obj2;
                }
                return mjcVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            a9f.b(obj);
                        } else {
                            prb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        a9f.b(obj);
                        ja3 ja3Var = itaVar.e;
                        gta gtaVar = new gta(itaVar, null, (byte) 0);
                        this.b = true;
                        if (ja3Var.a(gtaVar, this) == obj2) {
                            mjcVar = obj2;
                        }
                    }
                    return mjcVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    tia tiaVar = itaVar.h;
                    if (tiaVar != null) {
                        itaVar.d.getClass();
                        itaVar.h = tia.a(tiaVar, null, z1c.a(), null, 5);
                        return mjcVar;
                    }
                    dy5.e("localSessionData");
                    throw null;
                }
        }
    }
}
