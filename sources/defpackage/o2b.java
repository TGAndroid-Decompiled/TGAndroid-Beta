package defpackage;

import android.util.Log;
public final class o2b extends i0c implements q15 {
    public final byte a;
    public boolean b;
    public final s2b c;

    public o2b(s2b s2bVar, x13 x13Var, byte b) {
        super(2, x13Var);
        this.a = b;
        this.c = s2bVar;
    }

    @Override
    public final x13 create(Object obj, x13 x13Var) {
        byte b = this.a;
        s2b s2bVar = this.c;
        switch (b) {
            case 0:
                return new o2b(s2bVar, x13Var, (byte) 0);
            default:
                return new o2b(s2bVar, x13Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        s23 s23Var = (s23) obj;
        x13 x13Var = (x13) obj2;
        switch (b) {
            case 0:
                return ((o2b) create(s23Var, x13Var)).invokeSuspend(nucVar);
            default:
                return ((o2b) create(s23Var, x13Var)).invokeSuspend(nucVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        nuc nucVar = nuc.a;
        Object obj2 = t23.a;
        s2b s2bVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        jmf.b(obj);
                        return nucVar;
                    }
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jmf.b(obj);
                ct4 ct4Var = new ct4(s2bVar.e.getData(), new n2b(s2bVar, null), (byte) 1);
                ed3 ed3Var = new ed3(s2bVar, (byte) 2);
                this.b = true;
                if (ct4Var.e(ed3Var, this) == obj2) {
                    return obj2;
                }
                return nucVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            jmf.b(obj);
                        } else {
                            w5c.h("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        jmf.b(obj);
                        tc3 tc3Var = s2bVar.e;
                        q2b q2bVar = new q2b(s2bVar, null, (byte) 0);
                        this.b = true;
                        if (tc3Var.a(q2bVar, this) == obj2) {
                            nucVar = obj2;
                        }
                    }
                    return nucVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    ksa ksaVar = s2bVar.h;
                    if (ksaVar != null) {
                        s2bVar.d.getClass();
                        s2bVar.h = ksa.a(ksaVar, null, ncc.a(), null, 5);
                        return nucVar;
                    }
                    q46.e("localSessionData");
                    throw null;
                }
        }
    }
}
