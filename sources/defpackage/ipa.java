package defpackage;

import android.util.Log;
public final class ipa extends ulb implements cv4 {
    public boolean a;
    public gp4 b;
    public Throwable c;
    public final npa d;

    public ipa(npa npaVar, wy2 wy2Var) {
        super(3, wy2Var);
        this.d = npaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        ipa ipaVar = new ipa(this.d, (wy2) obj3);
        ipaVar.b = (gp4) obj;
        ipaVar.c = (Throwable) obj2;
        return ipaVar.invokeSuspend(gfc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                k4f.b(obj);
            } else {
                knb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            k4f.b(obj);
            gp4 gp4Var = this.b;
            Throwable th = this.c;
            ffa a = this.d.b.a(null);
            bfa bfaVar = new bfa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = gp4Var.c(bfaVar, this);
            sz2 sz2Var = sz2.a;
            if (c == sz2Var) {
                return sz2Var;
            }
        }
        return gfc.a;
    }
}
