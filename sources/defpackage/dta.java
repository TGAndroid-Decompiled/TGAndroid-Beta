package defpackage;

import android.util.Log;
public final class dta extends zpb implements iw4 {
    public boolean a;
    public kq4 b;
    public Throwable c;
    public final ita d;

    public dta(ita itaVar, qz2 qz2Var) {
        super(3, qz2Var);
        this.d = itaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        dta dtaVar = new dta(this.d, (qz2) obj3);
        dtaVar.b = (kq4) obj;
        dtaVar.c = (Throwable) obj2;
        return dtaVar.invokeSuspend(mjc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                a9f.b(obj);
            } else {
                prb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            a9f.b(obj);
            kq4 kq4Var = this.b;
            Throwable th = this.c;
            xia a = this.d.b.a(null);
            tia tiaVar = new tia(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = kq4Var.c(tiaVar, this);
            m03 m03Var = m03.a;
            if (c == m03Var) {
                return m03Var;
            }
        }
        return mjc.a;
    }
}
