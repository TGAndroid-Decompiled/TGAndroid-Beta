package defpackage;

import android.util.Log;
public final class f2b extends b0c implements m15 {
    public boolean a;
    public dv4 b;
    public Throwable c;
    public final k2b d;

    public f2b(k2b k2bVar, p13 p13Var) {
        super(3, p13Var);
        this.d = k2bVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        f2b f2bVar = new f2b(this.d, (p13) obj3);
        f2bVar.b = (dv4) obj;
        f2bVar.c = (Throwable) obj2;
        return f2bVar.invokeSuspend(rde.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                q5h.b(obj);
            } else {
                dld.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            q5h.b(obj);
            dv4 dv4Var = this.b;
            Throwable th = this.c;
            gsa a = this.d.b.a(null);
            csa csaVar = new csa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = dv4Var.c(csaVar, this);
            l23 l23Var = l23.a;
            if (c == l23Var) {
                return l23Var;
            }
        }
        return rde.a;
    }
}
