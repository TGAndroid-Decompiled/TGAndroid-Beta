package defpackage;

import android.util.Log;
public final class a1b extends gyb implements l05 {
    public final byte a;
    public boolean b;
    public final e1b c;

    public a1b(e1b e1bVar, v03 v03Var, byte b) {
        super(2, v03Var);
        this.a = b;
        this.c = e1bVar;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        byte b = this.a;
        e1b e1bVar = this.c;
        switch (b) {
            case 0:
                return new a1b(e1bVar, v03Var, (byte) 0);
            default:
                return new a1b(e1bVar, v03Var, (byte) 1);
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        q13 q13Var = (q13) obj;
        v03 v03Var = (v03) obj2;
        switch (b) {
            case 0:
                return ((a1b) create(q13Var, v03Var)).invokeSuspend(fscVar);
            default:
                return ((a1b) create(q13Var, v03Var)).invokeSuspend(fscVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        Object obj2 = r13.a;
        e1b e1bVar = this.c;
        switch (b) {
            case 0:
                boolean z = this.b;
                if (z) {
                    if (z) {
                        wjf.b(obj);
                        return fscVar;
                    }
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wjf.b(obj);
                lu4 lu4Var = new lu4(e1bVar.e.getData(), new z0b(e1bVar, null), (byte) 0);
                ac3 ac3Var = new ac3(e1bVar, (byte) 2);
                this.b = true;
                if (lu4Var.d(ac3Var, this) == obj2) {
                    return obj2;
                }
                return fscVar;
            default:
                boolean z2 = this.b;
                try {
                    if (z2) {
                        if (z2) {
                            wjf.b(obj);
                        } else {
                            wzb.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    } else {
                        wjf.b(obj);
                        pb3 pb3Var = e1bVar.e;
                        c1b c1bVar = new c1b(e1bVar, null, (byte) 0);
                        this.b = true;
                        if (pb3Var.a(c1bVar, this) == obj2) {
                            fscVar = obj2;
                        }
                    }
                    return fscVar;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    tqa tqaVar = e1bVar.h;
                    if (tqaVar != null) {
                        e1bVar.d.getClass();
                        e1bVar.h = tqa.a(tqaVar, null, lac.a(), null, 5);
                        return fscVar;
                    }
                    j36.e("localSessionData");
                    throw null;
                }
        }
    }
}
