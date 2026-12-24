package defpackage;

import android.util.Log;
public final class n2b extends i0c implements s15 {
    public boolean a;
    public jv4 b;
    public Throwable c;
    public final s2b d;

    public n2b(s2b s2bVar, x13 x13Var) {
        super(3, x13Var);
        this.d = s2bVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        n2b n2bVar = new n2b(this.d, (x13) obj3);
        n2bVar.b = (jv4) obj;
        n2bVar.c = (Throwable) obj2;
        return n2bVar.invokeSuspend(nuc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                jmf.b(obj);
            } else {
                w5c.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            jmf.b(obj);
            jv4 jv4Var = this.b;
            Throwable th = this.c;
            osa a = this.d.b.a(null);
            ksa ksaVar = new ksa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = jv4Var.c(ksaVar, this);
            t23 t23Var = t23.a;
            if (c == t23Var) {
                return t23Var;
            }
        }
        return nuc.a;
    }
}
