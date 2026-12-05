package defpackage;

import android.util.Log;
public final class pqa extends hnb implements lv4 {
    public boolean a;
    public pp4 b;
    public Throwable c;
    public final uqa d;

    public pqa(uqa uqaVar, wy2 wy2Var) {
        super(3, wy2Var);
        this.d = uqaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        pqa pqaVar = new pqa(this.d, (wy2) obj3);
        pqaVar.b = (pp4) obj;
        pqaVar.c = (Throwable) obj2;
        return pqaVar.invokeSuspend(vgc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                e6f.b(obj);
            } else {
                xob.c("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            e6f.b(obj);
            pp4 pp4Var = this.b;
            Throwable th = this.c;
            mga a = this.d.b.a(null);
            iga igaVar = new iga(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = pp4Var.c(igaVar, this);
            sz2 sz2Var = sz2.a;
            if (c == sz2Var) {
                return sz2Var;
            }
        }
        return vgc.a;
    }
}
