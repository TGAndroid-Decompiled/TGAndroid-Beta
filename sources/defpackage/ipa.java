package defpackage;

import android.util.Log;
public final class ipa extends ulb implements dv4 {
    public boolean a;
    public hp4 b;
    public Throwable c;
    public final npa d;

    public ipa(npa npaVar, xy2 xy2Var) {
        super(3, xy2Var);
        this.d = npaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ipa ipaVar = new ipa(this.d, (xy2) obj3);
        ipaVar.b = (hp4) obj;
        ipaVar.c = (Throwable) obj2;
        return ipaVar.invokeSuspend(gfc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                j4f.b(obj);
            } else {
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            j4f.b(obj);
            hp4 hp4Var = this.b;
            Throwable th = this.c;
            ffa a = this.d.b.a(null);
            bfa bfaVar = new bfa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = hp4Var.c(bfaVar, this);
            tz2 tz2Var = tz2.a;
            if (c == tz2Var) {
                return tz2Var;
            }
        }
        return gfc.a;
    }
}
