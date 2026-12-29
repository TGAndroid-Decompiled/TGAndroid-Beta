package defpackage;

import android.util.Log;
public final class ata extends lqb implements nx4 {
    public boolean a;
    public gr4 b;
    public Throwable c;
    public final fta d;

    public ata(fta ftaVar, wy2 wy2Var) {
        super(3, wy2Var);
        this.d = ftaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ata ataVar = new ata(this.d, (wy2) obj3);
        ataVar.b = (gr4) obj;
        ataVar.c = (Throwable) obj2;
        return ataVar.invokeSuspend(a8f.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                wzh.b(obj);
            } else {
                rfe.b("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            wzh.b(obj);
            gr4 gr4Var = this.b;
            Throwable th = this.c;
            sja a = this.d.b.a(null);
            oja ojaVar = new oja(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = gr4Var.c(ojaVar, this);
            sz2 sz2Var = sz2.a;
            if (c == sz2Var) {
                return sz2Var;
            }
        }
        return a8f.a;
    }
}
