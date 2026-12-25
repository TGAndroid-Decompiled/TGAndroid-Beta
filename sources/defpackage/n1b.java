package defpackage;

import android.util.Log;
public final class n1b extends bzb implements q15 {
    public boolean a;
    public hv4 b;
    public Throwable c;
    public final s1b d;

    public n1b(s1b s1bVar, v13 v13Var) {
        super(3, v13Var);
        this.d = s1bVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        n1b n1bVar = new n1b(this.d, (v13) obj3);
        n1bVar.b = (hv4) obj;
        n1bVar.c = (Throwable) obj2;
        return n1bVar.invokeSuspend(etc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                blf.b(obj);
            } else {
                qac.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            blf.b(obj);
            hv4 hv4Var = this.b;
            Throwable th = this.c;
            ora a = this.d.b.a(null);
            kra kraVar = new kra(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = hv4Var.c(kraVar, this);
            r23 r23Var = r23.a;
            if (c == r23Var) {
                return r23Var;
            }
        }
        return etc.a;
    }
}
