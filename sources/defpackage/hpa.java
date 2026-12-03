package defpackage;

import android.util.Log;
public final class hpa extends tlb implements bv4 {
    public boolean a;
    public fp4 b;
    public Throwable c;
    public final mpa d;

    public hpa(mpa mpaVar, wy2 wy2Var) {
        super(3, wy2Var);
        this.d = mpaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        hpa hpaVar = new hpa(this.d, (wy2) obj3);
        hpaVar.b = (fp4) obj;
        hpaVar.c = (Throwable) obj2;
        return hpaVar.invokeSuspend(ffc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                j4f.b(obj);
            } else {
                jnb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            j4f.b(obj);
            fp4 fp4Var = this.b;
            Throwable th = this.c;
            efa a = this.d.b.a(null);
            afa afaVar = new afa(a, null, null);
            Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
            this.b = null;
            this.a = true;
            Object c = fp4Var.c(afaVar, this);
            sz2 sz2Var = sz2.a;
            if (c == sz2Var) {
                return sz2Var;
            }
        }
        return ffc.a;
    }
}
