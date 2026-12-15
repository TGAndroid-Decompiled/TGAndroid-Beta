package defpackage;

import android.util.Log;
public final class eta extends dqb implements jw4 {
    public boolean a;
    public lq4 b;
    public Throwable c;
    public final jta d;

    public eta(jta jtaVar, qz2 qz2Var) {
        super(3, qz2Var);
        this.d = jtaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        eta etaVar = new eta(this.d, (qz2) obj3);
        etaVar.b = (lq4) obj;
        etaVar.c = (Throwable) obj2;
        return etaVar.invokeSuspend(ojc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                c9f.b(obj);
            } else {
                trb.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            c9f.b(obj);
            lq4 lq4Var = this.b;
            Throwable th = this.c;
            yia a = this.d.b.a(null);
            uia uiaVar = new uia(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = lq4Var.c(uiaVar, this);
            m03 m03Var = m03.a;
            if (c == m03Var) {
                return m03Var;
            }
        }
        return ojc.a;
    }
}
